public class Main {
    public static void main(String[] args) {
        Robot r = new Robot("R2D2");
        Postamat post = new Postamat("Баумана 5", 3);

        Box b1 = r.makeBox("Посылка-1", "Озон", "Дима", "Мышка");
        r.getBox(b1);
        r.editInside("Мышка и коврик");
        r.editTo("Дмитрий К.");
        r.send(post);

        System.out.println();
        b1.showLog();
    }
}
