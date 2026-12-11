class PatientRecord<T1, T2>{
    T1 patientID;
    T2 doctorAssigned;

    void addRecord(T1 patientID, T2 doctorAssigned){
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    void displayRecord(){
        System.out.println("Patient ID : " + patientID);
        System.out.println("Doctor Assigned : " + doctorAssigned);  
    }

}

public class Gnes{
    public static void main(String args[]){
        PatientRecord<String, String> p1 = new PatientRecord<String, String>();
        p1.addRecord("P001", "Dr. Rajesh");
        PatientRecord<String, String> p2 = new PatientRecord<String, String>();
        p2.addRecord("0008", "Dr. Mocha");

        p1.displayRecord();
        p2.displayRecord();
    }
}