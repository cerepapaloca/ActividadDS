package co.edu.unicartagena.valueobjects;

public record Plate(String plate) {
    public int getNumbers(){
        return Integer.parseInt(plate.substring(0, 3));
    }

    public char[] getChar(){
        return plate.substring(3, 6).toCharArray();
    }
}
