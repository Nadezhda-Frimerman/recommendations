package ru_sky_recommendations.entity;

import java.util.Objects;
import java.util.UUID;

public class Recommendation {

    private UUID id;
    private final String name;
    private String text;

    public Recommendation( UUID id, String name, String text) {
        this.id = id;
        this.name = name;
        this.text = text;
    }

    public String getName() {
        return name;
    }

    public UUID getId() {
        return id;
    }

    public String getText() {
        return text;
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Recommendation that = (Recommendation) o;
        return Objects.equals(name, that.name)
                && Objects.equals(id, that.id)
                && Objects.equals(text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash( id, name,text);
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", text='" + text + '\'' +
                '}';
    }


}
