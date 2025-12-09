# 🧮 Sérialisation
## Description
Ce projet illustre deux approches de la sérialisation en Java :

- Sérialisation classique avec Serializable et personnalisation via writeObject / readObject

- Sérialisation personnalisée avec Externalizable pour un contrôle total du format

- Gestion sécurisée des données sensibles (mot de passe chiffré en Base64)

- Sauvegarde et restauration d’un historique de discussion (chat)
## Project Structure
```
projets/
├── SerialisationDeserialisation/
│   └── src/
│       └── com.exemple.tp/
│           ├── Employee.java
│           ├── SerializationUtil.java
│           └── Main.java
├── SerialisationAvancee/
│   └── src/
│       └── com.example.tp/
│           ├── ChatMessage.java
│           ├── ChatHistory.java
│           └── Main.java
└── README.md

```
## ⚙️ Features

### **1.** Sérialisation et Désérialisation
Classe Employee (Serializable)
Attributs :

- id (int), name (String), salary (double), password (transient String)

Méthodes :

- getId(), getName(), getSalary(), getPassword()

- writeObject(ObjectOutputStream) : sérialisation avec chiffrement Base64 du mot de passe

- readObject(ObjectInputStream) : désérialisation avec déchiffrement Base64

- toString() : représentation textuelle

Classe SerializationUtil
Méthodes :

- serializeEmployees(path, List<Employee>) : sérialisation d’une liste d’employés

- deserializeEmployees(path) : désérialisation d’une liste d’employés

- serializeEmployeesMap(path, Map<Integer, Employee>) : sérialisation d’une map d’employés

- deserializeEmployeesMap(path) : désérialisation d’une map d’employés

Programme principal Main
- Création d’une liste et d’une map d’employés

- Sérialisation et désérialisation avec affichage des objets restaurés

- Chiffrement/déchiffrement du mot de passe avec Base64

### **2.** Sérialisation Avancée avec Externalizable et Contrôle de Flux
Classe ChatMessage (Externalizable)
Attributs :

- user (String), message (String), timestamp (Instant), length (transient int)

Méthodes :

- writeExternal(ObjectOutput) : sérialisation personnalisée avec version de format

- readExternal(ObjectInput) : désérialisation avec vérification de version et calcul de la longueur du message

- getUser(), getMessage(), getTimestamp(), getLength()

- toString() : affichage formaté du message

Classe ChatHistory
Méthodes :

- save(path, List<ChatMessage>) : sauvegarde d’un historique de messages

- load(path) : chargement d’un historique de messages

Programme principal Main
- Création d’un historique de discussion (liste de messages)

- Sauvegarde dans un fichier .ser

- Chargement et affichage des messages avec leur longueur
## 🖥️ Example Execution

### Sérialisation et Désérialisation :
- <img width="480" height="504" alt="image" src="https://github.com/user-attachments/assets/c54be7d3-808c-4cda-b345-11025b9addda" />
#### les fichier serialisee :
- <img width="480" height="504" alt="image" src="https://github.com/user-attachments/assets/aaf6ec9d-9fce-4397-a37d-013bb8f7d8ee" />
### Sérialisation Avancée avec Externalizable et Contrôle de Flux : 
- <img width="480" height="504" alt="image" src="https://github.com/user-attachments/assets/4050b1cb-c13b-4eed-9d07-1fe9b350c29e" />
#### les fichier serialisee :
- <img width="480" height="504" alt="image" src="https://github.com/user-attachments/assets/69b4f7f4-06cd-497d-a478-c10a7007dcdc" />
## 💡 Concepts Practiced

- Différence entre Serializable et Externalizable

- Importance de la sécurité des données sensibles (mot de passe chiffré)

- Utilisation des collections (List, Map) pour gérer des ensembles d’objets sérialisés

- Vérification de version pour assurer la compatibilité des formats de sérialisation
## 🧑‍💻 Author

- 👤 Agouram Hassan
- 🏫 Programmation orientée objet : java
- 🎓 Instructor	Mr.LACHGAR
- 📅 09 décembre 2025
