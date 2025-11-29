package co.tinode.tindroid.bean;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class OnLineBean implements Serializable {
    public String logo;
    public String nickname;
    public int onlineStatus;

    public String getLogo() {
        return this.logo;
    }

    public String getNickname() {
        return this.nickname;
    }

    public int getOnlineStatus() {
        return this.onlineStatus;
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
}
