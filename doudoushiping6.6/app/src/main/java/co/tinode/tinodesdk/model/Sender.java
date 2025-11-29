package co.tinode.tinodesdk.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class Sender implements Serializable {

    /* renamed from: fn */
    String f3993fn;
    String photo;

    public Sender() {
    }

    public Sender(String str, String str2) {
        this.f3993fn = str;
        this.photo = str2;
    }

    public String getFn() {
        return this.f3993fn;
    }

    public void setFn(String str) {
        this.f3993fn = str;
    }

    public String getPhoto() {
        return this.photo;
    }

    public void setPhoto(String str) {
        this.photo = str;
    }
}
