package com.example.redzapp.models;

public class ContactModel {

    private int id;
    private String name;
    private String phonePersonal;
    private String phoneWork;
    private String emailPersonal;
    private String emailWork;
    private String linkedin;
    private String facebook;
    private String telegram;
    private String description;

    public ContactModel() {}

    public ContactModel(String name, String phonePersonal, String phoneWork,
                        String emailPersonal, String emailWork, String linkedin,
                        String facebook, String telegram, String description) {
        this.name = name;
        this.phonePersonal = phonePersonal;
        this.phoneWork = phoneWork;
        this.emailPersonal = emailPersonal;
        this.emailWork = emailWork;
        this.linkedin = linkedin;
        this.facebook = facebook;
        this.telegram = telegram;
        this.description = description;
    }

    // Getters e Setters

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhonePersonal() { return phonePersonal; }
    public void setPhonePersonal(String phonePersonal) { this.phonePersonal = phonePersonal; }

    public String getPhoneWork() { return phoneWork; }
    public void setPhoneWork(String phoneWork) { this.phoneWork = phoneWork; }

    public String getEmailPersonal() { return emailPersonal; }
    public void setEmailPersonal(String emailPersonal) { this.emailPersonal = emailPersonal; }

    public String getEmailWork() { return emailWork; }
    public void setEmailWork(String emailWork) { this.emailWork = emailWork; }

    public String getLinkedin() { return linkedin; }
    public void setLinkedin(String linkedin) { this.linkedin = linkedin; }

    public String getFacebook() { return facebook; }
    public void setFacebook(String facebook) { this.facebook = facebook; }

    public String getTelegram() { return telegram; }
    public void setTelegram(String telegram) { this.telegram = telegram; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
