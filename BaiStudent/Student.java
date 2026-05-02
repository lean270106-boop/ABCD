public class Student {
    private String firstName;
    private String lastName;
    private Address homeAddress;
    private Address schoolAddress;

    public Student(String firstName, String lastName, Address homeAddress, Address schoolAddress){
        this.firstName = firstName;
        this.lastName = lastName;
        this.homeAddress = homeAddress;
        this.schoolAddress = schoolAddress;
    }

    public String toString(){
        return "Ten: " + firstName + " " + lastName +
               "\nĐia chi nha: " + homeAddress +
               "\nĐia chi truong: " + schoolAddress;
    }


}
