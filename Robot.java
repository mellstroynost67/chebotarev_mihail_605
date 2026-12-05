class Robot {
    String model;
    Box box;

    Robot(String model) {
        this.model = model;
    }

    Box makeBox(String name, String from, String to, String inside) {
        Box b = new Box(name, from, to, inside);
        b.writeLog("Сделал робот " + model);
        System.out.println(model + " собрал коробку " + name);
        return b;
    }

    void getBox(Box b) {
        this.box = b;
        b.writeLog("Принял робот " + model);
        System.out.println(model + " взял в работу " + b.name);
    }

    void editInside(String newInside) {
        if (box == null) {
            System.out.println("Нет коробки!");
            return;
        }
        box.inside = newInside;
        box.writeLog(model + " поменял содержимое на: " + newInside);
    }

    void editTo(String newTo) {
        if (box == null) {
            System.out.println("Нет коробки!");
            return;
        }
        box.to = newTo;
        box.writeLog(model + " сменил получателя на: " + newTo);
    }

    void editFrom(String newFrom) {
        if (box == null) {
            System.out.println("Нет коробки!");
            return;
        }
        box.from = newFrom;
        box.writeLog(model + " сменил отправителя на: " + newFrom);
    }

    void send(Postamat p) {
        if (box != null) {
            System.out.println(model + " отправил " + box.name + " в постамат");
            p.addBox(box);
            box = null;
        }
    }
}