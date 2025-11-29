package com.one.cucumber.entity.main;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class BankBean implements Serializable {
    private String bankCode;
    private String name;

    public String getBankCode() {
        return this.bankCode;
    }

    public void setBankCode(String str) {
        this.bankCode = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }
}
