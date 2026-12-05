class Box {
    String name;
    String from;
    String to;
    String inside;
    String log;

    Box(String name, String from, String to, String inside) {
        this.name = name;
        this.from = from;
        this.to = to;
        this.inside = inside;
        this.log = "Создана коробка: " + name + " (" + inside + ")\n";
    }

    void writeLog(String text) {
        log = log + text + "\n";
    }

    void showLog() {
        System.out.println("--- История коробки " + name + " ---");
        System.out.println("От: " + from + " | Кому: " + to);
        System.out.print(log);
    }
}

