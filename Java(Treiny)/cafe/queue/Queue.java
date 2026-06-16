package cafe.queue;

import java.util.ArrayList;

import cafe.people.Visitor;

public class Queue {
    private ArrayList<Visitor> visitors = new ArrayList<Visitor>();

    public void addVisitor(Visitor visitor) {
        visitors.add(visitor);
        System.out.println(visitor.getName() + " встал(а) в очередь");
    }

    public Visitor getFirstVisitor() {
        if (visitors.size() == 0) {
            return null;
        }
        return visitors.get(0);
    }

    public Visitor removeFirstVisitor() {
        if (visitors.size() == 0) {
            return null;
        }
        Visitor visitor = visitors.remove(0);
        System.out.println(visitor.getName() + " вышел(а) из очереди");
        return visitor;
    }

    public boolean isEmpty() {
        return visitors.isEmpty();
    }

    public int size() {
        return visitors.size();
    }
}
