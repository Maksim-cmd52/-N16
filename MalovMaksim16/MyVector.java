public class MyVector {
    private int[] buffer;
    private int size; 

    public MyVector() {
        this.buffer = new int[10];
        this.size = 0;
    }

    public void add(int element) {
        ensureCapacity();
        buffer[size] = element;
        size++;
    }

    public void add(int index, int element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Некоректний індекс для додавання: " + index);
        }
        ensureCapacity();
        
        for (int i = size; i > index; i--) {
            buffer[i] = buffer[i - 1];
        }
        buffer[index] = element;
        size++;
    }

    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Некоректний індекс для видалення: " + index);
        }
        
        for (int i = index; i < size - 1; i++) {
            buffer[i] = buffer[i + 1];
        }
        size--;
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Некоректний індекс для отримання елемента: " + index);
        }
        return buffer[index];
    }

    public int getSize() {
        return this.size;
    }

    public int getCapacity() {
        return this.buffer.length;
    }

    private void ensureCapacity() {
        if (size >= buffer.length) {
            int newCapacity = buffer.length * 2;
            int[] newBuffer = new int[newCapacity];
            
            for (int i = 0; i < buffer.length; i++) {
                newBuffer[i] = buffer[i];
            }
            buffer = newBuffer;
            System.out.println("[Система]: Буфер автоматично розширено до " + newCapacity);
        }
    }
}