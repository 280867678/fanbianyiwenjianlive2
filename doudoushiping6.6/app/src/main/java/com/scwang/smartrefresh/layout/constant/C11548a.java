package com.scwang.smartrefresh.layout.constant;

/* renamed from: com.scwang.smartrefresh.layout.constant.a */
/* loaded from: classes4.dex */
public class C11548a {

    /* renamed from: a */
    public static final C11548a f39503a = new C11548a(0, false);

    /* renamed from: b */
    public static final C11548a f39504b = new C11548a(1, true);

    /* renamed from: c */
    public static final C11548a f39505c = new C11548a(2, false);

    /* renamed from: d */
    public static final C11548a f39506d = new C11548a(3, true);

    /* renamed from: e */
    public static final C11548a f39507e = new C11548a(4, false);

    /* renamed from: f */
    public static final C11548a f39508f = new C11548a(5, true);

    /* renamed from: g */
    public static final C11548a f39509g = new C11548a(6, false);

    /* renamed from: h */
    public static final C11548a f39510h = new C11548a(7, true);

    /* renamed from: i */
    public static final C11548a f39511i = new C11548a(8, false);

    /* renamed from: j */
    public static final C11548a f39512j = new C11548a(9, true);

    /* renamed from: k */
    public static final C11548a f39513k = new C11548a(10, false);

    /* renamed from: l */
    public static final C11548a f39514l = new C11548a(10, true);

    /* renamed from: o */
    public static final C11548a[] f39515o = {f39503a, f39504b, f39505c, f39506d, f39507e, f39508f, f39509g, f39510h, f39511i, f39512j, f39513k, f39514l};

    /* renamed from: m */
    public final int f39516m;

    /* renamed from: n */
    public final boolean f39517n;

    private C11548a(int i, boolean z) {
        this.f39516m = i;
        this.f39517n = z;
    }

    /* renamed from: a */
    public C11548a m33304a() {
        if (!this.f39517n) {
            return this;
        }
        C11548a aVar = f39515o[this.f39516m - 1];
        return !aVar.f39517n ? aVar : f39503a;
    }

    /* renamed from: b */
    public C11548a m33302b() {
        return !this.f39517n ? f39515o[this.f39516m + 1] : this;
    }

    /* renamed from: a */
    public boolean m33303a(C11548a aVar) {
        return this.f39516m < aVar.f39516m || ((!this.f39517n || f39512j == this) && this.f39516m == aVar.f39516m);
    }
}
