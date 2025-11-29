package com.yalantis.ucrop.model;

/* renamed from: com.yalantis.ucrop.model.b */
/* loaded from: classes2.dex */
public class ExifInfo {

    /* renamed from: a */
    private int f35058a;

    /* renamed from: b */
    private int f35059b;

    /* renamed from: c */
    private int f35060c;

    public ExifInfo(int i, int i2, int i3) {
        this.f35058a = i;
        this.f35059b = i2;
        this.f35060c = i3;
    }

    /* renamed from: a */
    public int m4104a() {
        return this.f35058a;
    }

    /* renamed from: b */
    public int m4102b() {
        return this.f35059b;
    }

    /* renamed from: c */
    public int m4100c() {
        return this.f35060c;
    }

    /* renamed from: a */
    public void m4103a(int i) {
        this.f35058a = i;
    }

    /* renamed from: b */
    public void m4101b(int i) {
        this.f35059b = i;
    }

    /* renamed from: c */
    public void m4099c(int i) {
        this.f35060c = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ExifInfo bVar = (ExifInfo) obj;
        return this.f35058a == bVar.f35058a && this.f35059b == bVar.f35059b && this.f35060c == bVar.f35060c;
    }

    public int hashCode() {
        return (((this.f35058a * 31) + this.f35059b) * 31) + this.f35060c;
    }
}
