package org.example.demo.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
@Entity
@Table(name = "messages")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Kérjük, adja meg a nevét!")
    @Size(max = 100, message = "A név legfeljebb 100 karakter lehet.")
    private String name;
    @NotBlank(message = "Kérjük, adja meg az e-mail címét!")
    @Email(message = "Kérjük, érvényes e-mail címet adjon meg!")
    private String email;
    @NotBlank(message = "Kérjük, adja meg az üzenet tárgyát!")
    @Size(max = 100, message = "A tárgy legfeljebb 100 karakter lehet.")
    private String subject;
    @NotBlank(message = "Kérjük, írja be az üzenetét!")
    @Size(max = 2000, message = "Az üzenet legfeljebb 2000 karakter lehet.")
    @Column(length = 2000)
    private String text;
    @Column(nullable = false)
    private LocalDateTime sentAt;

    public Message() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }
}
