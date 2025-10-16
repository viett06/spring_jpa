package com.codedaily.spring_data_jppa.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(
        name = "tbl_student",
        uniqueConstraints = @UniqueConstraint(
                name = "emailid_unique",
                columnNames = "email_address"

        )
)
public class Student {
    @Id
    @SequenceGenerator(
            name = "student_sequence",       // Tên tham chiếu trong Java (generator name)
            sequenceName = "student_sequence", // Tên sequence thực tế trong DB
            allocationSize = 1                // Số lượng giá trị lấy về mỗi lần
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "student_sequence"
    )
    private Long studentID;
    private String firstName;
    private String lastName;
    @Column(name = "email_address",
    nullable = false)
    private String emailId;
    @Embedded
    private Guardian guardian;

    @Override
    public String toString() {
        return "Student{" + "studentID=" + studentID + ", firstName='" + firstName  + ", lastName='" + lastName + ", emailId='" + emailId + ", guardian=" + guardian + '}';
    }
}
