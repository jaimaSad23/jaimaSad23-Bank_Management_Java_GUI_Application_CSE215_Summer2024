
package bankmanagement;

import java.io.Serializable;
public class UserInformation implements java.io.Serializable {

    private String name;
    private String dateOfBirth;
    private int age;
    private String gender;
    private String nationality;
    private String city;
    private String address;
    private String phoneNumber;
    private String email;
    private long nationalIdNumber;
    private String birthCertificateNumber;
    private static final long serialVersionUID = 1L;
    private LoanManagement loanManagement;

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String DateOfBirth) {
        this.dateOfBirth = DateOfBirth;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getNationalIdNumber() {
        return nationalIdNumber;
    }

    public void setNationalIdNumber(long nationalIdNumber) {
        this.nationalIdNumber = nationalIdNumber;
    }

    public String getBirthCertificateNumber() {
        return birthCertificateNumber;
    }

    public void setBirthCertificateNumber(String birthCertificateNumber) {
        this.birthCertificateNumber = birthCertificateNumber;
    }


}
