import java.util.NoSuchElementException;

public class Boarding {
     public static class Queue {
        private static class Node {
            private final User data;
            Node prev;
            Node next;

            Node(User user) {
                this.data = user;
            }
        }
        private Node head;
        private Node tail;
        private int size;

        void addFirst(User user) {
            Node node = new Node(user);
            if (head == null) {
                head = node;
                tail = node;
            } else {
                node.next = head;
                head.prev = node;
                head = node;
            }
            size++;
        }

        void addLast(User user) {
            Node node = new Node(user);
            if (tail == null) {
                head = node;
                tail = node;
            } else {
                node.prev = tail;
                tail.next = node;
                tail = node;
            }
            size++;
        }

        User removeFirst() {
            if (head == null) {
                return null;
            }
            Node removed = head;
            head = head.next;
            if (head == null) {
                tail = null;
            } else {
                head.prev = null;
            }
            size--;
            return removed.data;
        }

        User peekFirst() {
            if (head == null) {
                return null;
            }
                return head.data;
        }

        User peekLast() {
            if (tail == null) {
                return null;
            }
                return tail.data;
        }

        int indexOf(User user) {
            int i = 0;
            for (Node n = head; n != null; n = n.next) {
                if (n.data == user) {
                    return i;
                }
                i++;
            }
            return -1;
        }

        int size() {
            return size;
        }

        boolean isEmpty() {
            return size == 0;
        }

        public boolean contains(User user) {
            return indexOf(user) != -1;
        }

        void clear() {
            head = null;
            tail = null;
            size = 0;
        }
    }

    private final Queue[] queues = new Queue[4];
    private final Queue boarded = new Queue();
    private boolean open;


    public Boarding() {
        for (int i = 0; i < 4; i++) {
            queues[i] = new Queue();
        }
    }

    public Queue getQueue(int boardingGroup) {
        return queues[boardingGroup];
    }

    public void addToLine(User user) {
        int g = getGroupOf(user);
        if (queues[g].contains(user) || boarded.contains(user)) {
            throw new IllegalArgumentException("That user is already in a line");
        }
        queues[g].addLast(user);
    }

    public void addToLineFirst(User user) {
        int g = getGroupOf(user);
        if (queues[g].contains(user) || boarded.contains(user)) {
            throw new IllegalArgumentException("That user is already in a line");
        }
        queues[g].addFirst(user);
    }

    public User dequeue() {
        for (int g = 0; g < 4; g++) {
            if (!queues[g].isEmpty()) {
                return queues[g].removeFirst();
            }
        }
        throw new NoSuchElementException("Nobody is waiting to board");
    }

    public User peek() {
        for (int g = 0; g < 4; g++) {
            if (!queues[g].isEmpty()) {
                return queues[g].peekFirst();
            }
        }
        throw new NoSuchElementException("Nobody is waiting to board");
    }

    public boolean isEmpty() {
        for (int g = 0; g < 4; g++) {
            if (!queues[g].isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /** Puts the pilot and crew at the front of PRIORITY. Returns the player's status array. */
    public void openBoarding(User player) {
        if (open) {
            throw new IllegalStateException("Boarding is already open");
        }
        if (player == null) {
            throw new IllegalArgumentException("A player is required");
        }
        if (queues[getGroupOf(player)].indexOf(player)== -1) {
            throw new IllegalArgumentException("That user is not in a boarding line");
        }
        addToLineFirst(new User("Flight attendant", 0, false, false, true));
        addToLineFirst(new User("Flight attendant", 0, false, false, true));
        addToLineFirst(new User("Captain", 0, false, false, true));
        open = true;
    }

    /** Boards the next person in line. Returns the player's updated status array. */
    public void boardNext(User player) {
        if (!open) {
            throw new IllegalStateException("Boarding has not opened yet");
        }
        User next = dequeue();
        boarded.addLast(next);
    }
    
    public int getGroupOf(User u) {
        if (u == null) {
            throw new IllegalArgumentException("Cannot queue a null user");
        }
        if (u.crew) {
            return 0;
        }
        if (u.getTicket() == null) {
            throw new IllegalArgumentException("Only users with a ticket can board");
        }
        return u.getTicket().getBoardingGroup();
    }
    
    public int getIndexOf(User u) {
        return queues[getGroupOf(u)].indexOf(u);
    }
    
    public int getPeopleAheadOf(User u) {
        int ahead = getIndexOf(u);
        for (int i = 0; i < getGroupOf(u); i++) {
            ahead += queues[i].size();
        }
        return ahead;
    }
    
    public boolean IsUserBoarded(User u) {
        return boarded.contains(u);
    }

    public void clearBoarded() {
        boarded.clear();
    }

    public static int groupFor(boolean vip, boolean randomSeat, boolean rearHalf) {
        if (vip) {
            return 0;
        }
        if (randomSeat) {
            return 3;
        }
        if (rearHalf) {
            return 1;
        }
        return 2;
    }
}
