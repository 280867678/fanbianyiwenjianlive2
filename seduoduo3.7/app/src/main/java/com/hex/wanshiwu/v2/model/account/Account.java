package com.hex.wanshiwu.v2.model.account;

/* renamed from: com.hex.wanshiwu.v2.model.account.Account */
/* loaded from: classes2.dex */
public class Account {
    public String accountName;
    public String password;
    public String userName;

    public Account() {
        this.userName = "";
        this.password = "";
        this.accountName = "";
    }

    public String toString() {
        return "Account{userName='" + this.userName + "', password='" + this.password + "', accountName='" + this.accountName + "'}";
    }

    public Account(String str, String str2, String str3) {
        this.userName = "";
        this.password = "";
        this.accountName = "";
        this.userName = str;
        this.password = str2;
        this.accountName = str3;
    }
}
