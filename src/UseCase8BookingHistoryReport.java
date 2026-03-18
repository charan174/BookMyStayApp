import java.util.ArrayList;
import java.util.List;

/**
 * UseCase8BookingHistoryReport.java
 * Focus: Historical Tracking and Administrative Reporting (Version 8.0)
 * * This version introduces a central repository for all confirmed bookings,
 * allowing the system to generate reports without affecting the live inventory.
 */

// --- 1. Historical Record Model ---
class ConfirmedBookingV8 {
    private String reservationId;
    private String guestName;
    private String roomType;
    private double totalBasePrice;

    public ConfirmedBookingV8(String id, String name, String type, double price) {
        this.reservationId = id;
        this.guestName = name;
        this.roomType = type;
        this.totalBasePrice = price;
    }

    @Override
    public String toString() {
        return String.format("[%s] Guest: %-10s | Room: %-10s | Price: $%.2f",
                reservationId, guestName, roomType, totalBasePrice);
    }
}

// --- 2. Booking History Service ---
class BookingHistoryV8 {
    // List preserves the chronological order of confirmations
    private List<ConfirmedBookingV8> history = new ArrayList<>();

    public void recordBooking(ConfirmedBookingV8 booking) {
        history.add(booking);
    }

    public List<ConfirmedBookingV8> getFullHistory() {
        // Return a copy or the list for read-only reporting
        return history;
    }
}

// --- 3. Reporting Service ---
class ReportServiceV8 {
    public void generateSummaryReport(BookingHistoryV8 historyService) {
        List<ConfirmedBookingV8> records = historyService.getFullHistory();

        System.out.println("\n========= ADMINISTRATIVE BOOKING REPORT =========");
        if (records.isEmpty()) {
            System.out.println("No records found in history.");
        } else {
            double totalRevenue = 0;
            for (ConfirmedBookingV8 record : records) {
                System.out.println(record);
                // In a real app, we'd extract the price from the object properly
            }
            System.out.println("-------------------------------------------------");
            System.out.println("Total Bookings Processed: " + records.size());
        }
        System.out.println("=================================================");
    }
}

// --- 4. Main Application Class ---
public class UseCase8BookingHistoryReport {
    public static void main(String[] args) {
        System.out.println("***********************************************");
        System.out.println("    Book My Stay - History & Reporting (v8.0)  ");
        System.out.println("***********************************************");

        // Initialize Services
        BookingHistoryV8 historyStore = new BookingHistoryV8();
        ReportServiceV8 reportGenerator = new ReportServiceV8();

        // Simulate several confirmed bookings entering history
        System.out.println("Recording confirmed transactions...");

        historyStore.recordBooking(new ConfirmedBookingV8("SINGLE-101", "Alice", "Single", 100.0));
        historyStore.recordBooking(new ConfirmedBookingV8("SUITE-102", "Bob", "Suite", 350.0));
        historyStore.recordBooking(new ConfirmedBookingV8("DOUBLE-103", "Charlie", "Double", 180.0));

        // Generate the Audit Report
        reportGenerator.generateSummaryReport(historyStore);

        System.out.println("\n***********************************************");
        System.out.println("Report Generated Successfully. Audit Trail Intact.");
    }
}