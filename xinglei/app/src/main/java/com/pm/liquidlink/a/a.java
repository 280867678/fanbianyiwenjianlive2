package com.pm.liquidlink.a;

/* loaded from: classes7.dex */
public class a {
    public static final a a = new a(1, "未初始化");
    public static final a b = new a(2, "正在初始化");
    public static final a c = new a(0, "初始化成功");
    public static final a d = new a(-1, "初始化失败");
    public static final a e = new a(-2, "初始化错误");
    private int f;
    private String g;

    a(int i, String str) {
        this.f = i;
        this.g = str;
    }

    public static a a(int i) {
        return i != -2 ? i != -1 ? i != 0 ? (i == 1 || i != 2) ? a : b : c : d : e;
    }

    public int a() {
        return this.f;
    }
}
