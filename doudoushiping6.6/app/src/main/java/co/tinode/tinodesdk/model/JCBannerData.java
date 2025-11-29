package co.tinode.tinodesdk.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class JCBannerData implements Serializable {

    /* renamed from: id */
    int f3966id;
    String logo;
    String name;
    String redirectUrl;

    public int getId() {
        return this.f3966id;
    }

    public void setId(int i) {
        this.f3966id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getLogo() {
        return this.logo;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public String getRedirectUrl() {
        return this.redirectUrl;
    }

    public void setRedirectUrl(String str) {
        this.redirectUrl = str;
    }
}
