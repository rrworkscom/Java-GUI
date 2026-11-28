package Backend;

public class Member {

    private int id;
    private String name;
    private String address;
    private String phoneNum;
    private String email;
    private String membershipType;
    private String registrationDate;
    private String status;

    public Member(int id, String name, String address, String phoneNum, String email,
                  String membershipType, String registrationDate, String status) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phoneNum = phoneNum;
        this.email = email;
        this.membershipType = membershipType;
        this.registrationDate = registrationDate;
        this.status = status;
    }

    public Member(String name, String address, String phoneNum, String email,
                  String membershipType, String registrationDate, String status) {
        this.name = name;
        this.address = address;
        this.phoneNum = phoneNum;
        this.email = email;
        this.membershipType = membershipType;
        this.registrationDate = registrationDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public String getEmail() {
        return email;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public void setRegistrationDate(String registrationDate) {
        this.registrationDate = registrationDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}