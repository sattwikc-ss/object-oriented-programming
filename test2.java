class dfd {
    private static int objectCount = 0;

    public dfd() {
        objectCount++;
    }

    public static int getObjectCount() {
        return objectCount;
    }
}

public class test2 {
    public static void main(String[] args) {
        dfd obj1 = new dfd();
        dfd obj2 = new dfd();
        dfd obj3 = new dfd();

        int count = dfd.getObjectCount();

        System.out.println("objects created: " + count);
    }
}
