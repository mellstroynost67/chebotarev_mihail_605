class Postamat {
    String street;
    Box[] list;
    int n = 0;

    Postamat(String street, int size) {
        this.street = street;
        this.list = new Box[size];
    }

    void addBox(Box b) {
        if (n < list.length) {
            list[n] = b;
            n++;
            b.writeLog("Доставлено в постамат на " + street + " (ячейка " + n + ")");
            System.out.println("Постамат принял посылку в ячейку " + n);
        } else {
            System.out.println("Мест нет");
        }
    }
}
