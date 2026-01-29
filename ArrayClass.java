public class ArrayClass {
    private long[] arr;
    private int nElems;

    public ArrayClass(int max) {
        arr = new long[max];
        nElems = 0;
    }

    public long getMax() {
        if (nElems == 0) return -1;
        long max = arr[0];
        for (int i = 1; i < nElems; i++)
            if (arr[i] > max) max = arr[i];
        return max;
    }

    public long removeMax() {
        if (nElems == 0) return -1;
        int maxIndex = 0;
        for (int i = 1; i < nElems; i++)
            if (arr[i] > arr[maxIndex]) maxIndex = i;
        long maxValue = arr[maxIndex];
        for (int j = maxIndex; j < nElems - 1; j++)
            arr[j] = arr[j + 1];
        nElems--;
        return maxValue;
    }

    public void noDups() {
        for (int i = 0; i < nElems; i++) {
            for (int j = i + 1; j < nElems; j++) {
                if (arr[j] == arr[i]) {
                    for (int k = j; k < nElems - 1; k++)
                        arr[k] = arr[k + 1];
                    nElems--;
                    j--;
                }
            }
        }
    }

    public void insert(long value) {
        arr[nElems] = value;
        nElems++;
    }

    public void display() {
        for (int i = 0; i < nElems; i++)
            System.out.print(arr[i] + " ");
        System.out.println();
    }

    public int size() {
        return nElems;
    }
}