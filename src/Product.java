import java.io.IOException;
import java.io.RandomAccessFile;

public class Product {

    public static final int NAME_LENGTH = 35;
    public static final int DESCRIPTION_LENGTH = 75;
    public static final int ID_LENGTH = 6;

    private static final int COST_BYTES = 8;
    private static final int CHAR_BYTES = 2;

    public static final int RECORD_SIZE = (NAME_LENGTH * CHAR_BYTES) + (DESCRIPTION_LENGTH * CHAR_BYTES)
            + (ID_LENGTH * CHAR_BYTES) + COST_BYTES;



    private String name;
    private String description;
    private String ID;
    private double cost;

    public Product() {
        this.name = "";
        this.description = "";
        this.ID = "";
        this.cost = 0.0;
    }

    public Product(String name, String description, String ID, double cost) {
        this.name = name;
        this.description = description;
        this.ID = ID;
        this.cost = cost;
    }

    public String getName() {
        return name.trim();
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description.trim();
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getID() {
        return ID.trim();
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public void write(RandomAccessFile raf) throws IOException {
        raf.writeChars(padString(this.name, NAME_LENGTH));
        raf.writeChars(padString(this.description, DESCRIPTION_LENGTH));
        raf.writeChars(padString(this.ID, ID_LENGTH));
        raf.writeDouble(this.cost);
    }

    public void read(RandomAccessFile raf) throws IOException {
        this.name = readFixedString(NAME_LENGTH, raf);
        this.description = readFixedString(DESCRIPTION_LENGTH, raf);
        this.ID = readFixedString(ID_LENGTH, raf);
        this.cost = raf.readDouble();
    }

    private String padString(String str, int length) {
        StringBuilder sb = new StringBuilder(str);
        sb.setLength(length);

        for (int i = str.length(); i < length; i++) {
            sb.setCharAt(i, ' ');
        }
        return sb.toString();
    }

    private String readFixedString(int length, RandomAccessFile raf) throws IOException {
        char[] chars = new char[length];
        for (int i = 0; i < length; i++) {
            chars[i] = raf.readChar();
        }

        return new String(chars).trim();
    }

    public String toString() {
        return "Product{" +
                "name='" + getName() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", ID='" + getID() + '\'' +
                ", cost=" + cost +
                '}';
    }





}