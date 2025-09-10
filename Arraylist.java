public class Arraylist {
    private String[] elementData;
    private int size = 0;

    public void add (String e) {
        if (size == 0) {
            elementData = new String[1];
            elementData[0] = e;
            size++;
        } else {
            String[] newElementData = new String[size + 1];
            for (int i = 0; i < size; i++) {
                newElementData[i] = elementData[i];
            }
            newElementData[size] = e;
            elementData = newElementData;
            size++;
        }
    }

    public String[] show () {
        return elementData;
    }
}
