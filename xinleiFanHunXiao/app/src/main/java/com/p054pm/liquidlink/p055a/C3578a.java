package com.p054pm.liquidlink.p055a;

/* renamed from: com.pm.liquidlink.a.a */
/* loaded from: classes7.dex */
public class C3578a {

    /* renamed from: a */
    public static final C3578a f1468a = new C3578a(1, "未初始化");

    /* renamed from: b */
    public static final C3578a f1469b = new C3578a(2, "正在初始化");

    /* renamed from: c */
    public static final C3578a f1470c = new C3578a(0, "初始化成功");

    /* renamed from: d */
    public static final C3578a f1471d = new C3578a(-1, "初始化失败");

    /* renamed from: e */
    public static final C3578a f1472e = new C3578a(-2, "初始化错误");

    /* renamed from: f */
    private int f1473f;

    /* renamed from: g */
    private String f1474g;

    C3578a(int i, String str) {
        this.f1473f = i;
        this.f1474g = str;
    }

    /* renamed from: a */
    public static C3578a m1417a(int i) {
        return i != -2 ? i != -1 ? i != 0 ? (i == 1 || i != 2) ? f1468a : f1469b : f1470c : f1471d : f1472e;
    }

    /* renamed from: a */
    public int m1418a() {
        return this.f1473f;
    }
}
