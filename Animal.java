public class Animal {
    private String species;

    public Animal() {
        this.species = "Unknown";
    }

    public Animal(String species) {
        this.species = species;
    }

    public String getSpecies() {
        return species;
    }

    public void displayAnimal() {
        System.out.println("Animal: " + species);
    }
}
