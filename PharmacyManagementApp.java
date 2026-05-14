    import java.util.ArrayList;
    import java.util.List;
    import java.util.Scanner;
    // Medicine class to manage stock
    class Medicine {
        private String medicineId;
        private String name;
        private int stock;

        public Medicine(String medicineId, String name, int stock) {
            this.medicineId = medicineId;
            this.name = name;
            this.stock = stock;
        }

        public String getMedicineId() {
            return medicineId;
        }

        public String getName() {
            return name;
        }

        public int getStock() {
            return stock;
        }

        public void setStock(int stock) {
            this.stock = stock;
        }

        public void printMedicineDetails() {
            System.out.println("Medicine ID: " + medicineId + ", Name: " + name + ", Stock: " + stock);
        }
    }

    // Prescription class
    class Prescription {
        private String prescriptionId;
        @SuppressWarnings("unused")
        private String patientName;
        private String medicationName;
        @SuppressWarnings("unused")
        private String dosage;
        @SuppressWarnings("unused")
        private String doctorId;
        private boolean isVerified;
        private boolean isDispensed;

        public Prescription(String prescriptionId, String patientName, String medicationName, String dosage, String doctorId) {
            this.prescriptionId = prescriptionId;
            this.patientName = patientName;
            this.medicationName = medicationName;
            this.dosage = dosage;
            this.doctorId = doctorId;
            this.isVerified = false;
            this.isDispensed = false;
        }

        public String getPrescriptionId() {
            return prescriptionId;
        }

        public String getMedicationName() {
            return medicationName;
        }

        public boolean isVerified() {
            return isVerified;
        }

        public boolean isDispensed() {
            return isDispensed;
        }

        public void verifyPrescription() {
            this.isVerified = true;
        }

        public void dispensePrescription() {
            if (isVerified) {
                this.isDispensed = true;
            }
        }
        
        public Object getPatientId() {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'getPatientId'");
        }
        
        public Object getDosage() {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'getDosage'");
        }
    }

    // Admin, Doctor, and Pharmacist classes for authentication
    class User {
        protected String id;
        protected String name;
        protected String password;

        public User(String id, String name, String password) {
            this.id = id;
            this.name = name;
            this.password = password;
        }

        public boolean authenticate(String id, String password) {
            return this.id.equals(id) && this.password.equals(password);
        }
    }

    class Doctor extends User {
        public Doctor(String id, String name, String password) {
            super(id, name, password);
        }
    }

    class Pharmacist extends User {
        public Pharmacist(String id, String name, String password) {
            super(id, name, password);
        }
    }

    class Admin extends User {
        public Admin(String id, String password) {
            super(id, "Admin", password);
        }

        public void addDoctor(List<Doctor> doctors, Doctor doctor) {
            doctors.add(doctor);
            System.out.println("Doctor added successfully.");
        }

        public void removeDoctor(List<Doctor> doctors, String doctorId) {
            doctors.removeIf(doctor -> doctor.id.equals(doctorId));
            System.out.println("Doctor removed successfully.");
        }

        public void viewAllDoctors(List<Doctor> doctors) {
            System.out.println("List of Doctors:");
            for (Doctor doctor : doctors) {
                System.out.println("Doctor ID: " + doctor.id + ", Name: " + doctor.name);
            }
        }

        public void addPharmacist(List<Pharmacist> pharmacists, Pharmacist pharmacist) {
            pharmacists.add(pharmacist);
            System.out.println("Pharmacist added successfully.");
        }

        public void removePharmacist(List<Pharmacist> pharmacists, String pharmacistId) {
            pharmacists.removeIf(pharmacist -> pharmacist.id.equals(pharmacistId));
            System.out.println("Pharmacist removed successfully.");
        }

        public void viewAllPharmacists(List<Pharmacist> pharmacists) {
            System.out.println("List of Pharmacists:");
            for (Pharmacist pharmacist : pharmacists) {
                System.out.println("Pharmacist ID: " + pharmacist.id + ", Name: " + pharmacist.name);
            }
        }
    }

    // PharmacyManagementSystem class
    class PharmacyManagementSystem {
        private List<Prescription> prescriptions;
        private List<Doctor> doctors;
        private List<Pharmacist> pharmacists;
        private List<Medicine> medicines; // For stock management
        private Admin admin;

        public PharmacyManagementSystem(Admin admin) {
            this.prescriptions = new ArrayList<>();
            this.doctors = new ArrayList<>();
            this.pharmacists = new ArrayList<>();
            this.medicines = new ArrayList<>();
            this.admin = admin;
        }

        public Admin getAdmin() {
            return admin;
        }

        public List<Doctor> getDoctors() {
            return doctors;
        }

        public List<Pharmacist> getPharmacists() {
            return pharmacists;
        }

        // Medicine management methods
        public void addMedicine(Medicine medicine) {
            medicines.add(medicine);
            System.out.println("Medicine added successfully: " + medicine.getName());
        }

        public void updateMedicineStock(String medicineId, int quantity) {
            for (Medicine medicine : medicines) {
                if (medicine.getMedicineId().equals(medicineId)) {
                    medicine.setStock(medicine.getStock() + quantity);
                    System.out.println("Stock updated for Medicine ID " + medicineId + ": New Stock = " + medicine.getStock());
                    return;
                }
            }
            System.out.println("Medicine ID not found.");
        }

        public void checkMedicineStock(String medicineId) {
            for (Medicine medicine : medicines) {
                if (medicine.getMedicineId().equals(medicineId)) {
                    medicine.printMedicineDetails();
                    return;
                }
            }
            System.out.println("Medicine ID not found.");
        }

        // Prescription and user authentication
        public void addPrescription(Prescription prescription, String doctorPassword) {
            prescriptions.add(prescription);
            System.out.println("Prescription added successfully.");
        }

        public boolean authenticateDoctor(String doctorId, String password) {
            for (Doctor doctor : doctors) {
                if (doctor.authenticate(doctorId, password)) {
                    return true;
                }
            }
            return false;
        }

        public boolean authenticatePharmacist(String pharmacistId, String password) {
            for (Pharmacist pharmacist : pharmacists) {
                if (pharmacist.authenticate(pharmacistId, password)) {
                    return true;
                }
            }
            return false;
        }

        // Dispense prescription and update stock
        public void dispensePrescription(String prescriptionId, String pharmacistId, String password) {
            if (authenticatePharmacist(pharmacistId, password)) {
                for (Prescription prescription : prescriptions) {
                    if (prescription.getPrescriptionId().equals(prescriptionId)) {
                        if (prescription.isVerified()) {
                            updateMedicineStock(prescription.getMedicationName(), -1); // Reducing stock by 1
                            prescription.dispensePrescription();
                            System.out.println("Prescription dispensed.");
                        } else {
                            System.out.println("Prescription not verified.");
                        }
                        return;
                    }
                }
                System.out.println("Prescription ID not found.");
            } else {
                System.out.println("Pharmacist authentication failed.");
            }
        }

        public void verifyPrescription(String prescriptionId, String pharmacistId, String password) {
            if (authenticatePharmacist(pharmacistId, password)) {
                for (Prescription prescription : prescriptions) {
                    if (prescription.getPrescriptionId().equals(prescriptionId)) {
                        prescription.verifyPrescription();
                        System.out.println("Prescription verified.");
                        return;
                    }
                }
                System.out.println("Prescription ID not found.");
            } else {
                System.out.println("Pharmacist authentication failed.");
            }
        }
    };

    public class PharmacyManagementApp {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            Admin admin = new Admin("admin", "admin123");
            PharmacyManagementSystem pms = new PharmacyManagementSystem(admin);

            boolean exit = false;

            while (!exit) {
                System.out.println("1. Admin Login");
                System.out.println("2. Doctor Login");
                System.out.println("3. Pharmacist Login");
                System.out.println("4. Exit");
                System.out.print("Choose an option: ");
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter Admin ID: ");
                        String adminId = scanner.nextLine();
                        System.out.print("Enter Admin Password: ");
                        String adminPassword = scanner.nextLine();

                        if (pms.getAdmin().authenticate(adminId, adminPassword)) {
                            System.out.println("Admin logged in.");
                            boolean adminExit = false;
                            while (!adminExit) {
                                System.out.println("\nAdmin Menu:");
                                System.out.println("1. Add Doctor");
                                System.out.println("2. Remove Doctor");
                                System.out.println("3. View All Doctors");
                                System.out.println("4. Add Pharmacist");
                                System.out.println("5. Remove Pharmacist");
                                System.out.println("6. View All Pharmacists");
                                System.out.println("7. Add Medicine");
                                System.out.println("8. Update Medicine Stock");
                                System.out.println("9. Check Medicine Stock");
                                System.out.println("10. Logout");
                                System.out.print("Choose an option: ");
                                int adminOption = Integer.parseInt(scanner.nextLine());

                                switch (adminOption) {
                                    case 1:
                                        System.out.print("Enter Doctor ID: ");
                                        String doctorId = scanner.nextLine();
                                        System.out.print("Enter Doctor Name: ");
                                        String doctorName = scanner.nextLine();
                                        System.out.print("Enter Doctor Password: ");
                                        String doctorPassword = scanner.nextLine();
                                        Doctor doctor = new Doctor(doctorId, doctorName, doctorPassword);
                                        pms.getAdmin().addDoctor(pms.getDoctors(), doctor);
                                        break;
                                    case 2:
                                        System.out.print("Enter Doctor ID to remove: ");
                                        String removeDoctorId = scanner.nextLine();
                                        pms.getAdmin().removeDoctor(pms.getDoctors(), removeDoctorId);
                                        break;
                                    case 3:
                                        pms.getAdmin().viewAllDoctors(pms.getDoctors());
                                        break;
                                    case 4:
                                        System.out.print("Enter Pharmacist ID: ");
                                        String pharmacistId = scanner.nextLine();
                                        System.out.print("Enter Pharmacist Name: ");
                                        String pharmacistName = scanner.nextLine();
                                        System.out.print("Enter Pharmacist Password: ");
                                        String pharmacistPassword = scanner.nextLine();
                                        Pharmacist pharmacist = new Pharmacist(pharmacistId, pharmacistName, pharmacistPassword);
                                        pms.getAdmin().addPharmacist(pms.getPharmacists(), pharmacist);
                                        break;
                                    case 5:
                                        System.out.print("Enter Pharmacist ID to remove: ");
                                        String removePharmacistId = scanner.nextLine();
                                        pms.getAdmin().removePharmacist(pms.getPharmacists(), removePharmacistId);
                                        break;
                                    case 6:
                                        pms.getAdmin().viewAllPharmacists(pms.getPharmacists());
                                        break;
                                    case 7:
                                        System.out.print("Enter Medicine ID: ");
                                        String medicineId = scanner.nextLine();
                                        System.out.print("Enter Medicine Name: ");
                                        String medicineName = scanner.nextLine();
                                        System.out.print("Enter Initial Stock: ");
                                        int stock = Integer.parseInt(scanner.nextLine());
                                        Medicine medicine = new Medicine(medicineId, medicineName, stock);
                                        pms.addMedicine(medicine);
                                        break;
                                    case 8:
                                        System.out.print("Enter Medicine ID to update stock: ");
                                        String updateMedicineId = scanner.nextLine();
                                        System.out.print("Enter Quantity to add (negative to reduce): ");
                                        int quantity = Integer.parseInt(scanner.nextLine());
                                        pms.updateMedicineStock(updateMedicineId, quantity);
                                        break;
                                    case 9:
                                        System.out.print("Enter Medicine ID to check stock: ");
                                        String checkMedicineId = scanner.nextLine();
                                        pms.checkMedicineStock(checkMedicineId);
                                        break;
                                    case 10:
                                        adminExit = true;
                                        break;
                                }
                            }
                        } else {
                            System.out.println("Invalid Admin credentials.");
                        }
                        break;

                    case 2:
                        System.out.print("Enter Doctor ID: ");
                        String doctorId = scanner.nextLine();
                        System.out.print("Enter Doctor Password: ");
                        String doctorPassword = scanner.nextLine();

                        if (pms.authenticateDoctor(doctorId, doctorPassword)) {
                            System.out.println("Doctor logged in.");
                            System.out.print("Enter Prescription ID: ");
                            String prescriptionId = scanner.nextLine();
                            System.out.print("Enter Patient Name: ");
                            String patientName = scanner.nextLine();
                            System.out.print("Enter Medication Name: ");
                            String medicationName = scanner.nextLine();
                            System.out.print("Enter Dosage: ");
                            String dosage = scanner.nextLine();

                            Prescription prescription = new Prescription(prescriptionId, patientName, medicationName, dosage, doctorId);
                            pms.addPrescription(prescription, doctorPassword);
                        } else {
                            System.out.println("Invalid Doctor credentials.");
                        }
                        break;

                    case 3:
                        System.out.print("Enter Pharmacist ID: ");
                        String pharmacistId = scanner.nextLine();
                        System.out.print("Enter Pharmacist Password: ");
                        String pharmacistPassword = scanner.nextLine();

                        if (pms.authenticatePharmacist(pharmacistId, pharmacistPassword)) {
                            System.out.println("Pharmacist logged in.");
                            System.out.print("Enter Prescription ID to verify: ");
                            String verifyPrescriptionId = scanner.nextLine();
                            pms.verifyPrescription(verifyPrescriptionId, pharmacistId, pharmacistPassword);
                            System.out.println("Medicine dispenced");
                        } else {
                            System.out.println("Invalid Pharmacist credentials.");
                        }
                        break;

                    case 4:
                    System.out.println("exited");
                        exit = true;
                        break;
                }
            }

            scanner.close();
        }
    }