# Activité Pratique N°3 – Pattern Adapter

**Réalisé par :** Chaimaa Zandar – GLSID3, ENSET Mohammedia
**Encadrant :** Pr. Mohamed YOUSSFI
**Vidéo de référence :** [Design Pattern Adapter – YouTube](https://www.youtube.com/watch?v=C42naMy7Wfo)

---

## 1. Objectif

Mettre en œuvre le design pattern **Adapter** en Java : permettre à deux classes aux interfaces **incompatibles** de collaborer, sans modifier leur code, en ajoutant une classe intermédiaire (l'adaptateur). Le pattern est réalisé de deux façons : par **composition** et par **héritage**.

## 2. Présentation du pattern Adapter

Le pattern **Adapter** est un pattern **structurel** du GoF. Il convertit l'interface d'une classe existante en une autre interface attendue par le client.

**Exemple utilisé :** une `UniteCentrale` ne possède qu'une sortie **VGA** : elle ne sait travailler qu'avec un objet de type `Vga`. On souhaite pourtant afficher sur une **TV**, un **vidéoprojecteur** ou un **SuperVP**, qui sont des appareils **HDMI**. Un adaptateur **HDMI → VGA** permet de les brancher sans modifier ni l'unité centrale ni les appareils.

**Participants :**
| Participant | Rôle | Dans le projet |
|---|---|---|
| Client | Utilise l'interface cible | `UniteCentrale` |
| Target (cible) | Interface attendue par le client | `Vga` |
| Adaptee (adapté) | Interface/classe existante incompatible | `Hdmi`, `TV`, `VideoProjecteur`, `SuperVP` |
| Adapter | Convertit les appels de la cible vers l'adapté | `HdmiVgaAdapter` (composition), `HdmiVgaAdapterHeritage` (héritage) |

## 3. Diagramme de classes

```mermaid
classDiagram
    class Vga {
        <<interface>>
        +print(String message) void
    }
    class Hdmi {
        <<interface>>
        +view(byte[] data) void
    }
    class UniteCentrale {
        -Vga vga
        +setVga(Vga vga) void
        +print(String message) void
    }
    class Ecran {
        +print(String message) void
    }
    class TV {
        +view(byte[] data) void
    }
    class VideoProjecteur {
        +view(byte[] data) void
    }
    class SuperVP {
        +view(byte[] data) void
        +ajusterLuminosite(int niveau) void
    }
    class HdmiVgaAdapter {
        -Hdmi hdmi
        +HdmiVgaAdapter(Hdmi hdmi)
        +setHdmi(Hdmi hdmi) void
        +print(String message) void
    }
    class HdmiVgaAdapterHeritage {
        +print(String message) void
    }

    UniteCentrale o--> Vga : utilise
    Vga <|.. Ecran
    Hdmi <|.. TV
    Hdmi <|.. VideoProjecteur
    Hdmi <|.. SuperVP
    Vga <|.. HdmiVgaAdapter
    HdmiVgaAdapter o--> Hdmi : adapte (composition)
    Vga <|.. HdmiVgaAdapterHeritage
    SuperVP <|-- HdmiVgaAdapterHeritage : adapte (héritage)
```

## 4. Structure du projet

```
tp-adapter-pattern
├── captures
│   ├── composition.png
│   └── heritage.png
├── src/main/java/ma/enset/adapter
│   ├── Vga.java
│   ├── Hdmi.java
│   ├── UniteCentrale.java
│   ├── Ecran.java
│   ├── TV.java
│   ├── VideoProjecteur.java
│   ├── SuperVP.java
│   ├── Main.java
│   └── adapters
│       ├── HdmiVgaAdapter.java
│       └── HdmiVgaAdapterHeritage.java
├── pom.xml
└── README.md
```

## 5. Implémentation

### 5.1 Les deux interfaces incompatibles
```java
public interface Vga {
    void print(String message);
}

public interface Hdmi {
    void view(byte[] data);
}
```
`Vga` reçoit une chaîne de caractères, tandis que `Hdmi` reçoit un tableau d'octets : les deux interfaces sont incompatibles.

### 5.2 Le client : `UniteCentrale`
```java
public class UniteCentrale {
    private Vga vga;

    public void setVga(Vga vga) { this.vga = vga; }

    public void print(String message) {
        if (vga == null) {
            System.out.println("Aucun périphérique VGA branché !");
            return;
        }
        vga.print(message);
    }
}
```
L'unité centrale ne connaît que `Vga`. L'`Ecran` (VGA) se branche directement, mais une `TV` (HDMI) provoque une erreur de compilation :
```java
uc.setVga(new Ecran()); // OK
uc.setVga(new TV());    // ERREUR : TV n'est pas un Vga
```

### 5.3 Adaptateur par composition : `HdmiVgaAdapter`
```java
public class HdmiVgaAdapter implements Vga {
    private Hdmi hdmi;

    public HdmiVgaAdapter(Hdmi hdmi) { this.hdmi = hdmi; }

    public void setHdmi(Hdmi hdmi) { this.hdmi = hdmi; }

    @Override
    public void print(String message) {
        byte[] data = message.getBytes();
        hdmi.view(data);
    }
}
```
L'adaptateur **implémente** `Vga` et **contient** un objet `Hdmi`. Il convertit le message (`String`) en octets (`byte[]`) puis délègue l'affichage à l'appareil HDMI. Il fonctionne avec **n'importe quel** appareil `Hdmi` (TV, vidéoprojecteur…), qui peut même être changé à l'exécution avec `setHdmi()`.

### 5.4 Adaptateur par héritage : `HdmiVgaAdapterHeritage`
```java
public class HdmiVgaAdapterHeritage extends SuperVP implements Vga {
    @Override
    public void print(String message) {
        byte[] data = message.getBytes();
        view(data); // méthode héritée de SuperVP
    }
}
```
L'adaptateur **hérite** de `SuperVP` et **implémente** `Vga`. Il est à la fois un `SuperVP` et un `Vga` : il appelle directement la méthode `view()` héritée et peut aussi utiliser les autres méthodes de `SuperVP` (par exemple `ajusterLuminosite()`).

## 6. Tests

### 6.1 Adaptateur par composition
L'écran VGA est branché directement, puis la TV et le vidéoprojecteur HDMI sont branchés à l'unité centrale à travers le même adaptateur `HdmiVgaAdapter`.

![Test composition](captures/composition.png)

*Figure 1 : Branchement d'appareils HDMI avec l'adaptateur par composition*

### 6.2 Adaptateur par héritage
Le `SuperVP` HDMI est branché à l'unité centrale grâce à `HdmiVgaAdapterHeritage`, qui utilise aussi la méthode héritée `ajusterLuminosite()`.

![Test héritage](captures/heritage.png)

*Figure 2 : Exécution complète, avec le branchement du SuperVP via l'adaptateur par héritage*

## 7. Comparaison : composition vs héritage

| Critère | Composition (`HdmiVgaAdapter`) | Héritage (`HdmiVgaAdapterHeritage`) |
|---|---|---|
| Relation avec l'adapté | Contient un `Hdmi` | Hérite de `SuperVP` |
| Appareils supportés | Tous les appareils `Hdmi` | Uniquement `SuperVP` |
| Changement à l'exécution | Possible avec `setHdmi()` | Impossible |
| Accès aux méthodes de l'adapté | Seulement celles de l'interface `Hdmi` | Toutes les méthodes publiques de `SuperVP` |
| Limite en Java | Aucune | Un seul `extends` possible |
| Couplage | Faible | Fort |

L'adaptation par **composition** est en général préférée, car elle est plus flexible et respecte le principe « privilégier la composition à l'héritage ».

## 8. Conclusion

Ce TP a permis de mettre en pratique le pattern **Adapter** :
- deux interfaces incompatibles (`Vga` et `Hdmi`) ont pu collaborer sans modifier le code de l'unité centrale ni celui des appareils ;
- l'adaptateur par **composition** permet d'adapter n'importe quel appareil HDMI et d'en changer à l'exécution ;
- l'adaptateur par **héritage** est plus direct, mais il est lié à une seule classe et limité par l'héritage simple de Java.

Ce pattern est très utile pour intégrer des bibliothèques ou des composants existants dont l'interface ne correspond pas à celle attendue par l'application.