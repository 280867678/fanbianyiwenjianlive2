package com.p054pm.liquidlink.p055a;

/* renamed from: com.pm.liquidlink.a.a */
/* loaded from: classes8.dex */
public class C3566a {

    /* renamed from: a */
    public static final C3566a f1467a = new C3566a(1, "未初始化");

    /* renamed from: b */
    public static final C3566a f1468b = new C3566a(2, "正在初始化");

    /* renamed from: c */
    public static final C3566a f1469c = new C3566a(0, "初始化成功");

    /* renamed from: d */
    public static final C3566a f1470d = new C3566a(-1, "初始化失败");

    /* renamed from: e */
    public static final C3566a f1471e = new C3566a(-2, "初始化错误");

    /* renamed from: f */
    private int f1472f;

    /* renamed from: g */
    private String f1473g;

    C3566a(int i, String str) {
        this.f1472f = i;
        this.f1473g = str;
    }

    /* renamed from: a */
    public static C3566a m1290a(int i) {
        return i != -2 ? i != -1 ? i != 0 ? (i == 1 || i != 2) ? f1467a : f1468b : f1469c : f1470d : f1471e;
    }

    /* renamed from: a */
    public int m1291a() {
        return this.f1472f;
    }
}
