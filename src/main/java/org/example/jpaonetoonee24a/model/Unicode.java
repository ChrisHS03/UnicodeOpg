package org.example.jpaonetoonee24a.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Unicode")
public class Unicode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int unicode;
    private char characterChar;
    private String description;


    public char getCharacterChar() {
        return characterChar;
    }

    public void setCharacterChar(char characterChar) {
        this.characterChar = characterChar;
    }

    public int getUnicode() {
        return unicode;
    }

    public void setUnicode(int unicode) {
        this.unicode = unicode;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
