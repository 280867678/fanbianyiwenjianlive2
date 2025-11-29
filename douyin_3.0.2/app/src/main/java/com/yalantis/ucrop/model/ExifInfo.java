package com.yalantis.ucrop.model;

/* renamed from: com.yalantis.ucrop.model.b */
/* loaded from: classes2.dex */
public class ExifInfo {

    /* renamed from: a */
    private int f31432a;

    /* renamed from: b */
    private int f31433b;

    /* renamed from: c */
    private int f31434c;

    public ExifInfo(int i, int i2, int i3) {
        this.f31432a = i;
        this.f31433b = i2;
        this.f31434c = i3;
    }

    /* renamed from: a */
    public int m4177a() {
        return this.f31432a;
    }

    /* renamed from: b */
    public int m4175b() {
        return this.f31433b;
    }

    /* renamed from: c */
    public int m4173c() {
        return this.f31434c;
    }

    /* renamed from: a */
    public void m4176a(int i) {
        this.f31432a = i;
    }

    /* renamed from: b */
    public void m4174b(int i) {
        this.f31433b = i;
    }

    /* renamed from: c */
    public void m4172c(int i) {
        this.f31434c = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ExifInfo bVar = (ExifInfo) obj;
        return this.f31432a == bVar.f31432a && this.f31433b == bVar.f31433b && this.f31434c == bVar.f31434c;
    }

    public int hashCode() {
        return (((this.f31432a * 31) + this.f31433b) * 31) + this.f31434c;
    }
}
