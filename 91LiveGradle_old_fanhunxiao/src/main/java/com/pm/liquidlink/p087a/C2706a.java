package com.pm.liquidlink.p087a;

/* renamed from: com.pm.liquidlink.a.a */
public class C2706a {

    /* renamed from: a */
    public static final C2706a f1779a = new C2706a(1, "未初始化");

    /* renamed from: b */
    public static final C2706a f1780b = new C2706a(2, "正在初始化");

    /* renamed from: c */
    public static final C2706a f1781c = new C2706a(0, "初始化成功");

    /* renamed from: d */
    public static final C2706a f1782d = new C2706a(-1, "初始化失败");

    /* renamed from: e */
    public static final C2706a f1783e = new C2706a(-2, "初始化错误");

    /* renamed from: f */
    private int f1784f;

    C2706a(int i, String str) {
        this.f1784f = i;
    }

    /* renamed from: a */
    public static C2706a m2064a(int i) {
        return i != -2 ? i != -1 ? i != 0 ? (i == 1 || i != 2) ? f1779a : f1780b : f1781c : f1782d : f1783e;
    }

    /* renamed from: a */
    public int mo39744a() {
        return this.f1784f;
    }
}
