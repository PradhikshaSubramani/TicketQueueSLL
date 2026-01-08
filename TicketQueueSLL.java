class Ticket {
    int ticketId;
    String customerName;
    String issue;
    int priority;
    Ticket next;
    Ticket(int id, String name, String issue, int priority) {
        this.ticketId = id;
        this.customerName = name;
        this.issue = issue;
        this.priority = priority;
        this.next = null;
    }
}
public class TicketQueueSLL {
    Ticket head;
    void addTicket(int id, String name, String issue, int priority) {
        Ticket newTicket = new Ticket(id, name, issue, priority);
        if (head == null || priority > head.priority) {
            newTicket.next = head;
            head = newTicket;
            return;
        }
        Ticket temp = head;
        while (temp.next != null && temp.next.priority >= priority) {
            temp = temp.next;
        }
        newTicket.next = temp.next;
        temp.next = newTicket;
    }
    void resolveTicket() {
        if (head == null) {
            System.out.println("No tickets to resolve");
            return;
        }
        System.out.println("Resolved Ticket ID: " + head.ticketId);
        head = head.next;
    }
    void escalateTicket(int id) {
        if (head == null || head.ticketId == id) return;
        Ticket prev = null, curr = head;
        while (curr != null && curr.ticketId != id) {
            prev = curr;
            curr = curr.next;
        }
        if (curr == null) return;
        prev.next = curr.next;
        curr.next = head;
        head = curr;
    }
    void cancelTicket(int id) {
        if (head == null) return;
        if (head.ticketId == id) {
            head = head.next;
            return;
        }
        Ticket temp = head;
        while (temp.next != null && temp.next.ticketId != id) {
            temp = temp.next;
        }
        if (temp.next != null)
            temp.next = temp.next.next;
   }
    void findTicket(int id) {
        Ticket temp = head;
        int pos = 1;
        while (temp != null) {
            if (temp.ticketId == id) {
                System.out.println("Ticket " + id + " found at position " + pos);
                return;
            }
            temp = temp.next;
            pos++;
        }
        System.out.println("Ticket " + id + " not found");
    }
    void listTickets() {
        if (head == null) {
            System.out.println("No tickets in queue");
            return;
        }
        Ticket temp = head;
        while (temp != null) {
            System.out.println(temp.ticketId + " | " + temp.customerName +
                    " | Priority: " + temp.priority);
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        TicketQueueSLL queue = new TicketQueueSLL();
        queue.addTicket(101, "Arun", "Login issue", 1);
        queue.addTicket(102, "Divya", "Payment failed", 2);
        queue.addTicket(103, "Kumar", "App crash", 3);
        queue.addTicket(104, "Meena", "Password reset", 1);
        queue.listTickets();
        queue.resolveTicket();
        queue.listTickets();
        queue.escalateTicket(104);
        queue.listTickets();
        queue.cancelTicket(102);
        queue.listTickets();
        queue.findTicket(103);
    }
}
