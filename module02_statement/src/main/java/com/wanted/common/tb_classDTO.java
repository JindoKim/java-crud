package com.wanted.common;

import java.util.Date;

public class tb_classDTO {
     private String DEPARTMENT_NO;
     private String DEPARTMENT_NAME;
     private String CATEGORY;
     private String OPEN_YN;
     private String CAPACITY;

    public tb_classDTO(String DEPARTMENT_NO) {
        this.DEPARTMENT_NO = DEPARTMENT_NO;
    }

    @Override
    public String toString() {
        return "tb_classDTO{" +
                "DEPARTMENT_NO='" + DEPARTMENT_NO + '\'' +
                ", DEPARTMENT_NAME='" + DEPARTMENT_NAME + '\'' +
                ", CATEGORY='" + CATEGORY + '\'' +
                ", OPEN_YN='" + OPEN_YN + '\'' +
                ", CAPACITY='" + CAPACITY + '\'' +
                '}';
    }

    public String getDEPARTMENT_NO() {
        return DEPARTMENT_NO;
    }

    public void setDEPARTMENT_NO(String DEPARTMENT_NO) {
        this.DEPARTMENT_NO = DEPARTMENT_NO;
    }

    public String getDEPARTMENT_NAME() {
        return DEPARTMENT_NAME;
    }

    public void setDEPARTMENT_NAME(String DEPARTMENT_NAME) {
        this.DEPARTMENT_NAME = DEPARTMENT_NAME;
    }

    public String getCATEGORY() {
        return CATEGORY;
    }

    public void setCATEGORY(String CATEGORY) {
        this.CATEGORY = CATEGORY;
    }

    public String getOPEN_YN() {
        return OPEN_YN;
    }

    public void setOPEN_YN(String OPEN_YN) {
        this.OPEN_YN = OPEN_YN;
    }

    public String getCAPACITY() {
        return CAPACITY;
    }

    public void setCAPACITY(String CAPACITY) {
        this.CAPACITY = CAPACITY;
    }

    public tb_classDTO(String DEPARTMENT_NO, String DEPARTMENT_NAME, String CATEGORY, String OPEN_YN, String CAPACITY) {
        this.DEPARTMENT_NO = DEPARTMENT_NO;
        this.DEPARTMENT_NAME = DEPARTMENT_NAME;
        this.CATEGORY = CATEGORY;
        this.OPEN_YN = OPEN_YN;
        this.CAPACITY = CAPACITY;
    }
}
