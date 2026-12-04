package ua.edu.ucu.apps.flowerstore.user;

import java.util.List;
import java.util.ArrayList;

/**
 * A "bloated" class: four constructors, and every new field adds more.
 * Uses the Builder below and is immutable
 * (no setters, no public constructors). UserBuilderTest shows the exact API.
 */
public class User {
    private final String name;
    private final int age;
    private final Gender gender;
    private final double weight;
    private final double height;
    private final List<String> occupations;

    private User(Builder builder) {
        name = builder.name;
        age = builder.age;
        gender = builder.gender;
        weight = builder.weight;
        height = builder.height;
        occupations = List.copyOf(builder.occupations);
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Gender getGender() {
        return gender;
    }

    public double getWeight() {
        return weight;
    }

    public double getHeight() {
        return height;
    }

    public List<String> getOccupations() {
        return occupations;
    }

    public static final class Builder {
        private String name;
        private int age;
        private Gender gender;
        private double weight;
        private double height;
        private final List<String> occupations = new ArrayList<>();

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder age(int age) {
            if (age < 0) {
                throw new IllegalArgumentException("Age cannot be negative");
            }
            this.age = age;
            return this;
        }

        public Builder gender(Gender gender) {
            this.gender = gender;
            return this;
        }

        public Builder weight(double weight) {
            this.weight = weight;
            return this;
        }

        public Builder height(double height) {
            this.height = height;
            return this;
        }

        /** Adds one occupation (like Lombok's @Singular). */
        public Builder occupation(String occupation) {
            occupations.add(occupation);
            return this;
        }

        public User build() {
            if (name == null) {
                throw new IllegalStateException("Name is required");
            }
            return new User(this);
        }
    }
}
