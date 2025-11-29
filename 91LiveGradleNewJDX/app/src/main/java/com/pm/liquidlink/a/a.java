package com.pm.liquidlink.a;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f587a = new a(1, "未初始化");

    /* renamed from: b  reason: collision with root package name */
    public static final a f588b = new a(2, "正在初始化");
    public static final a c = new a(0, "初始化成功");
    public static final a d = new a(-1, "初始化失败");
    public static final a e = new a(-2, "初始化错误");
    private int f;

    a(int i, String str) {
        this.f = i;
    }

    public static a a(int i) {
        return i != -2 ? i != -1 ? i != 0 ? (i == 1 || i != 2) ? f587a : f588b : c : d : e;
    }

    public int a() {
        return this.f;
    }
}
