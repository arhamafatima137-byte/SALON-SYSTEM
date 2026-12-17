/** Remembers one supported action so that Undo can reverse it. */
public class UndoAction {

    enum Type { ADD_CUSTOMER, DELETE_CUSTOMER, UPDATE_CUSTOMER, BOOK_APPOINTMENT }

    final Type type;
    final Customer customer;        // added customer / deleted customer / OLD copy (update)
    final int index;                // old position (for delete)
    final Appointment appointment;

    private UndoAction(Type type, Customer customer, int index, Appointment appointment) {
        this.type = type;
        this.customer = customer;
        this.index = index;
        this.appointment = appointment;
    }

    static UndoAction addCustomer(Customer c) { return new UndoAction(Type.ADD_CUSTOMER, c, -1, null); }
    static UndoAction deleteCustomer(Customer c, int index) { return new UndoAction(Type.DELETE_CUSTOMER, c, index, null); }
    static UndoAction updateCustomer(Customer oldCopy) { return new UndoAction(Type.UPDATE_CUSTOMER, oldCopy, -1, null); }
    static UndoAction bookAppointment(Appointment a) { return new UndoAction(Type.BOOK_APPOINTMENT, null, -1, a); }
}