public class MaxHeap {
    int[] heap;
    int size;

    MaxHeap(int capacity) {
        heap = new int[capacity];
        size = 0;
    }

    // Parent index
    int parent(int i) {
        return (i - 1) / 2;
    }

    // Left child index
    int left(int i) {
        return 2 * i + 1;
    }

    // Right child index
    int right(int i) {
        return 2 * i + 2;
    }

    // Insert element
    void insert(int value) {
        heap[size] = value;
        int current = size;
        size++;

        // Move upward
        while (current > 0 && heap[current] > heap[parent(current)]) {
            int temp = heap[current];
            heap[current] = heap[parent(current)];
            heap[parent(current)] = temp;

            current = parent(current);
        }
    }

}

