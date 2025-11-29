package com.yalantis.ucrop.model;

/* compiled from: ExifInfo.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f9777a;

    /* renamed from: b  reason: collision with root package name */
    private int f9778b;

    /* renamed from: c  reason: collision with root package name */
    private int f9779c;

    public b(int i, int i2, int i3) {
        this.f9777a = i;
        this.f9778b = i2;
        this.f9779c = i3;
    }

    public int a() {
        return this.f9778b;
    }

    public int b() {
        return this.f9777a;
    }

    public int c() {
        return this.f9779c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9777a == bVar.f9777a && this.f9778b == bVar.f9778b && this.f9779c == bVar.f9779c;
    }

    public int hashCode() {
        return (((this.f9777a * 31) + this.f9778b) * 31) + this.f9779c;
    }

    public void a(int i) {
        this.f9778b = i;
    }

    public void b(int i) {
        this.f9777a = i;
    }

    public void c(int i) {
        this.f9779c = i;
    }
}
