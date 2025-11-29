package com.qq.ssw.v2.model.account;

import tencent.p583s1.outline;

/* renamed from: com.qq.ssw.v2.model.account.Account */
/* loaded from: classes.dex */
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
        StringBuilder T = outline.m3646T("Account{userName='");
        outline.m3604r0(T, this.userName, '\'', ", password='");
        outline.m3604r0(T, this.password, '\'', ", accountName='");
        T.append(this.accountName);
        T.append('\'');
        T.append('}');
        return T.toString();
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
