package com.googlecode.mp4parser.p249d.p250a;

/* renamed from: com.googlecode.mp4parser.d.a.c */
/* loaded from: classes4.dex */
public class C7446c {

    /* renamed from: a */
    public static C7446c f24795a = new C7446c(0, 0, 0);

    /* renamed from: b */
    public static C7446c f24796b = new C7446c(1, 2, 2);

    /* renamed from: c */
    public static C7446c f24797c = new C7446c(2, 2, 1);

    /* renamed from: d */
    public static C7446c f24798d = new C7446c(3, 1, 1);

    /* renamed from: e */
    private int f24799e;

    /* renamed from: f */
    private int f24800f;

    /* renamed from: g */
    private int f24801g;

    public C7446c(int i, int i2, int i3) {
        this.f24799e = i;
        this.f24800f = i2;
        this.f24801g = i3;
    }

    /* renamed from: a */
    public static C7446c m45208a(int i) {
        C7446c cVar = f24795a;
        if (i == cVar.f24799e) {
            return cVar;
        }
        C7446c cVar2 = f24796b;
        if (i == cVar2.f24799e) {
            return cVar2;
        }
        C7446c cVar3 = f24797c;
        if (i == cVar3.f24799e) {
            return cVar3;
        }
        C7446c cVar4 = f24798d;
        if (i == cVar4.f24799e) {
            return cVar4;
        }
        return null;
    }

    /* renamed from: a */
    public int m45209a() {
        return this.f24799e;
    }

    /* renamed from: b */
    public int m45207b() {
        return this.f24800f;
    }

    /* renamed from: c */
    public int m45206c() {
        return this.f24801g;
    }

    public String toString() {
        return "ChromaFormat{\nid=" + this.f24799e + ",\n subWidth=" + this.f24800f + ",\n subHeight=" + this.f24801g + '}';
    }
}
