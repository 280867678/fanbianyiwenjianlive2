package com.toad.jccustomer.bean;

import java.io.Serializable;

/* loaded from: classes5.dex */
public class CustomerBean implements Serializable {
    public String logo;
    public String nickname;
    public String tinodeIdEncode;

    public String getLogo() {
        return this.logo;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getTinodeIdEncode() {
        return this.tinodeIdEncode;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setTinodeIdEncode(String str) {
        this.tinodeIdEncode = str;
    }
}
