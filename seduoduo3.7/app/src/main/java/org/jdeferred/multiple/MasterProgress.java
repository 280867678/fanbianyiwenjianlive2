package org.jdeferred.multiple;

/* loaded from: classes3.dex */
public class MasterProgress {

    /* renamed from: a */
    public final int f44400a;

    /* renamed from: b */
    public final int f44401b;

    /* renamed from: c */
    public final int f44402c;

    public MasterProgress(int i, int i2, int i3) {
        this.f44400a = i;
        this.f44401b = i2;
        this.f44402c = i3;
    }

    /* renamed from: a */
    public int m311a() {
        return this.f44400a;
    }

    /* renamed from: b */
    public int m310b() {
        return this.f44401b;
    }

    /* renamed from: c */
    public int m309c() {
        return this.f44402c;
    }

    public String toString() {
        return "MasterProgress [done=" + this.f44400a + ", fail=" + this.f44401b + ", total=" + this.f44402c + "]";
    }
}
