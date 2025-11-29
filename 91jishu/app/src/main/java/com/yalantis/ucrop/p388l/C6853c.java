package com.yalantis.ucrop.p388l;

/* renamed from: com.yalantis.ucrop.l.c */
/* loaded from: classes.dex */
public class C6853c {

    /* renamed from: a */
    private int f28481a;

    /* renamed from: b */
    private int f28482b;

    /* renamed from: c */
    private int f28483c;

    public C6853c(int i, int i2, int i3) {
        this.f28481a = i;
        this.f28482b = i2;
        this.f28483c = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6853c.class != obj.getClass()) {
            return false;
        }
        C6853c c6853c = (C6853c) obj;
        return this.f28481a == c6853c.f28481a && this.f28482b == c6853c.f28482b && this.f28483c == c6853c.f28483c;
    }

    public int hashCode() {
        return (((this.f28481a * 31) + this.f28482b) * 31) + this.f28483c;
    }
}
