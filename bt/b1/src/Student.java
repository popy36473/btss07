import java.time.LocalDate;

public class Student {
    private Integer studentId;
    private String fullName;
    private LocalDate dateOfBirth;
    private String email;
    private Integer phoneNumber;

    //ham constructor
    public Student() {
    }

    public Student(Integer studentId, String fullName, LocalDate dateOfBirth, String email, Integer phoneNumber) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
    //getter va setter
    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(Integer phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    //cac phuong thuc
    public void registerCourse(){

    }

    public void viewGrades(){

    }

    public void updateInfo(){

    }
}




/* Hãy thiết kế sơ đồ lớp cho đối tượng Student với các thông tin sau:

Thuộc tính:
mã sinh viên
họ tên
ngày sinh
Email
số điện thoại
Phương thức:
đăng ký môn học
xem điểm
cập nhật thông tin


Yêu cầu:

Vẽ 1 lớp duy nhất
Thể hiện đầy đủ: tên lớp, thuộc tính, phương thức
Ghi rõ phạm vi truy cập (public/private)
*/