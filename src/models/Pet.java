package models;

public class Pet {
    private String name;
    private String species;
    private String imageUrl;

    public Pet(String name, String species, String imageUrl) {
        this.name = name;
        this.species = species;
        this.imageUrl = imageUrl;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
