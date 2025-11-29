package com.umeng.analytics.pro;

/* compiled from: TApplicationException.java */
/* loaded from: classes6.dex */
public class au extends bb {

    /* renamed from: a  reason: collision with root package name */
    public static final int f4980a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f4981b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 6;
    public static final int h = 7;
    private static final bz j = new bz("TApplicationException");
    private static final bp k = new bp("message", (byte) 11, 1);
    private static final bp l = new bp("type", (byte) 8, 2);
    private static final long m = 1;
    protected int i;

    public au() {
        this.i = 0;
    }

    public au(int i) {
        this.i = 0;
        this.i = i;
    }

    public au(int i, String str) {
        super(str);
        this.i = 0;
        this.i = i;
    }

    public au(String str) {
        super(str);
        this.i = 0;
    }

    public int a() {
        return this.i;
    }

    public static au a(bu buVar) throws bb {
        buVar.j();
        String str = null;
        int i = 0;
        while (true) {
            bp l2 = buVar.l();
            if (l2.f5014b != 0) {
                short s = l2.c;
                if (s != 1) {
                    if (s == 2) {
                        if (l2.f5014b == 8) {
                            i = buVar.w();
                        } else {
                            bx.a(buVar, l2.f5014b);
                        }
                    } else {
                        bx.a(buVar, l2.f5014b);
                    }
                } else if (l2.f5014b == 11) {
                    str = buVar.z();
                } else {
                    bx.a(buVar, l2.f5014b);
                }
                buVar.m();
            } else {
                buVar.k();
                return new au(i, str);
            }
        }
    }

    public void b(bu buVar) throws bb {
        buVar.a(j);
        if (getMessage() != null) {
            buVar.a(k);
            buVar.a(getMessage());
            buVar.c();
        }
        buVar.a(l);
        buVar.a(this.i);
        buVar.c();
        buVar.d();
        buVar.b();
    }
}
