package com.yalantis.ucrop.p389l;

/* renamed from: com.yalantis.ucrop.l.c */
/* loaded from: classes.dex */
public class C6826c {

    /* renamed from: a */
    private int f25632a;

    /* renamed from: b */
    private int f25633b;

    /* renamed from: c */
    private int f25634c;

    public C6826c(int i, int i2, int i3) {
        this.f25632a = i;
        this.f25633b = i2;
        this.f25634c = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6826c.class != obj.getClass()) {
            return false;
        }
        C6826c c6826c = (C6826c) obj;
        return this.f25632a == c6826c.f25632a && this.f25633b == c6826c.f25633b && this.f25634c == c6826c.f25634c;
    }

    public int hashCode() {
        return (((this.f25632a * 31) + this.f25633b) * 31) + this.f25634c;
    }
}
