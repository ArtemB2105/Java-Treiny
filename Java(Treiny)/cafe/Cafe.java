package cafe;

import java.util.ArrayList;

import cafe.coffee.Coffee;
import cafe.people.Visitor;
import cafe.queue.Queue;
import cafe.service.Kitchen;

public class Cafe {
    private final String name;
    private final Kitchen kitchen;
    private final Queue queue;
    private final ArrayList<Visitor> visitorsInCafe;

    public Cafe(String name) {
        this(name, new Kitchen(), new Queue());
    }

    public Cafe(String name, Kitchen kitchen, Queue queue) {
        this.name = name;
        this.kitchen = kitchen;
        this.queue = queue;
        this.visitorsInCafe = new ArrayList<Visitor>();
    }

    public void enter(Visitor visitor) {
        queue.addVisitor(visitor);
    }

    public void serveNextVisitor() {
        if (queue.isEmpty()) {
            System.out.println("Очередь пустая");
            return;
        }

        Visitor visitor = queue.getFirstVisitor();
        Coffee coffee = kitchen.giveCoffee(visitor);
        queue.removeFirstVisitor();
        visitor.takeCoffee(coffee);
        visitorsInCafe.add(visitor);

        System.out.println(visitor.getName() + " пьет " + coffee.getName());
        System.out.println("Посетитель будет пить примерно " + visitor.getSecondsToDrink() + " сек.");
    }

    public void serveAllVisitorsFromQueue() {
        while (!queue.isEmpty()) {
            serveNextVisitor();
        }
    }

    public void workUntilClosed() {
        serveAllVisitorsFromQueue();

        int time = 0;
        while (!visitorsInCafe.isEmpty()) {
            time++;
            drinkOneSecond();
        }

        System.out.println("Кафе \"" + name + "\" опустело через " + time + " сек.");
    }

    public void drinkOneSecond() {
        for (int i = 0; i < visitorsInCafe.size(); i++) {
            Visitor visitor = visitorsInCafe.get(i);
            visitor.drinkOneSecond();

            if (visitor.isCoffeeFinished()) {
                System.out.println(visitor.getName() + " допил(а) " + visitor.getCoffee().getName() + " и ушел(ушла)");
                visitorsInCafe.remove(i);
                i--;
            }
        }
    }

    public Queue getQueue() {
        return queue;
    }

    public Kitchen getKitchen() {
        return kitchen;
    }
}
