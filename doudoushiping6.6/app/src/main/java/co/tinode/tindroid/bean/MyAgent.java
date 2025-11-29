package co.tinode.tindroid.bean;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class MyAgent implements Serializable {

    /* renamed from: id */
    public int f3871id;
    public String logo;
    public String nickname;
    public int onlineStatus;
    public String tinodeIdEncode;
    public int workStatus;

    public int getId() {
        return this.f3871id;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getNickname() {
        return this.nickname;
    }

    public int getOnlineStatus() {
        return this.onlineStatus;
    }

    public String getTinodeIdEncode() {
        return this.tinodeIdEncode;
    }

    public int getWorkStatus() {
        return this.workStatus;
    }

    public void setId(int i) {
        this.f3871id = i;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setOnlineStatus(int i) {
        this.onlineStatus = i;
    }

    public void setTinodeIdEncode(String str) {
        this.tinodeIdEncode = str;
    }

    public void setWorkStatus(int i) {
        this.workStatus = i;
    }
}
