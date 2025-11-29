package co.tinode.tindroid.bean;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class CurrencyBean implements Serializable {

    /* renamed from: id */
    public long f3870id;
    public String name;

    public CurrencyBean() {
    }

    public CurrencyBean(long j, String str) {
        this.f3870id = j;
        this.name = str;
    }

    public long getId() {
        return this.f3870id;
    }

    public String getName() {
        return this.name;
    }

    public void setId(long j) {
        this.f3870id = j;
    }

    public void setName(String str) {
        this.name = str;
    }
}
