package com.googlecode.mp4parser.p249d.p250a;

/* renamed from: com.googlecode.mp4parser.d.a.a */
/* loaded from: classes4.dex */
public class C7444a {

    /* renamed from: a */
    public static final C7444a f24793a = new C7444a(255);

    /* renamed from: b */
    private int f24794b;

    private C7444a(int i) {
        this.f24794b = i;
    }

    /* renamed from: a */
    public static C7444a m45210a(int i) {
        C7444a aVar = f24793a;
        return i == aVar.f24794b ? aVar : new C7444a(i);
    }

    /* renamed from: a */
    public int m45211a() {
        return this.f24794b;
    }

    public String toString() {
        return "AspectRatio{value=" + this.f24794b + '}';
    }
}
