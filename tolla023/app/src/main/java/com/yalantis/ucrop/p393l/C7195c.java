package com.yalantis.ucrop.p393l;

/* renamed from: com.yalantis.ucrop.l.c */
/* loaded from: classes2.dex */
public class C7195c {

    /* renamed from: a */
    private int f29239a;

    /* renamed from: b */
    private int f29240b;

    /* renamed from: c */
    private int f29241c;

    public C7195c(int i, int i2, int i3) {
        this.f29239a = i;
        this.f29240b = i2;
        this.f29241c = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7195c.class != obj.getClass()) {
            return false;
        }
        C7195c c7195c = (C7195c) obj;
        return this.f29239a == c7195c.f29239a && this.f29240b == c7195c.f29240b && this.f29241c == c7195c.f29241c;
    }

    public int hashCode() {
        return (((this.f29239a * 31) + this.f29240b) * 31) + this.f29241c;
    }
}
