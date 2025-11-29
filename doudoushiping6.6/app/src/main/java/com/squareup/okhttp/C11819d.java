package com.squareup.okhttp;

import com.squareup.okhttp.internal.p331a.C11838c;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;

/* renamed from: com.squareup.okhttp.d */
/* loaded from: classes5.dex */
public final class C11819d {

    /* renamed from: a */
    private final boolean f40129a;

    /* renamed from: b */
    private final boolean f40130b;

    /* renamed from: c */
    private final int f40131c;

    /* renamed from: d */
    private final int f40132d;

    /* renamed from: e */
    private final boolean f40133e;

    /* renamed from: f */
    private final boolean f40134f;

    /* renamed from: g */
    private final int f40135g;

    /* renamed from: h */
    private final int f40136h;

    /* renamed from: i */
    private final boolean f40137i;

    private C11819d(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, int i3, int i4, boolean z5) {
        this.f40129a = z;
        this.f40130b = z2;
        this.f40131c = i;
        this.f40132d = i2;
        this.f40133e = z3;
        this.f40134f = z4;
        this.f40135g = i3;
        this.f40136h = i4;
        this.f40137i = z5;
    }

    /* renamed from: a */
    public boolean m32713a() {
        return this.f40129a;
    }

    /* renamed from: b */
    public boolean m32711b() {
        return this.f40130b;
    }

    /* renamed from: c */
    public int m32710c() {
        return this.f40131c;
    }

    /* renamed from: d */
    public int m32709d() {
        return this.f40132d;
    }

    /* renamed from: e */
    public boolean m32708e() {
        return this.f40133e;
    }

    /* renamed from: f */
    public boolean m32707f() {
        return this.f40134f;
    }

    /* renamed from: g */
    public int m32706g() {
        return this.f40135g;
    }

    /* renamed from: h */
    public int m32705h() {
        return this.f40136h;
    }

    /* renamed from: i */
    public boolean m32704i() {
        return this.f40137i;
    }

    /* renamed from: a */
    public static C11819d m32712a(C11942n nVar) {
        int i;
        String str;
        boolean z = false;
        boolean z2 = false;
        int i2 = -1;
        int i3 = -1;
        boolean z3 = false;
        boolean z4 = false;
        int i4 = -1;
        int i5 = -1;
        boolean z5 = false;
        for (int i6 = 0; i6 < nVar.m32080a(); i6++) {
            if (nVar.m32079a(i6).equalsIgnoreCase("Cache-Control") || nVar.m32079a(i6).equalsIgnoreCase(C20552k.f63614d)) {
                String b = nVar.m32074b(i6);
                boolean z6 = z5;
                int i7 = i5;
                int i8 = i4;
                boolean z7 = z4;
                boolean z8 = z3;
                int i9 = i3;
                int i10 = i2;
                boolean z9 = z2;
                boolean z10 = z;
                for (int i11 = 0; i11 < b.length(); i11 = i) {
                    int a = C11838c.m32627a(b, i11, "=,;");
                    String trim = b.substring(i11, a).trim();
                    if (a == b.length() || b.charAt(a) == ',' || b.charAt(a) == ';') {
                        i = a + 1;
                        str = null;
                    } else {
                        int a2 = C11838c.m32628a(b, a + 1);
                        if (a2 >= b.length() || b.charAt(a2) != '\"') {
                            i = C11838c.m32627a(b, a2, ",;");
                            str = b.substring(a2, i).trim();
                        } else {
                            int i12 = a2 + 1;
                            int a3 = C11838c.m32627a(b, i12, "\"");
                            str = b.substring(i12, a3);
                            i = a3 + 1;
                        }
                    }
                    if (C20551j.f63435j.equalsIgnoreCase(trim)) {
                        z10 = true;
                    } else if ("no-store".equalsIgnoreCase(trim)) {
                        z9 = true;
                    } else if ("max-age".equalsIgnoreCase(trim)) {
                        i10 = C11838c.m32629a(str);
                    } else if ("s-maxage".equalsIgnoreCase(trim)) {
                        i9 = C11838c.m32629a(str);
                    } else if ("public".equalsIgnoreCase(trim)) {
                        z8 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(trim)) {
                        z7 = true;
                    } else if ("max-stale".equalsIgnoreCase(trim)) {
                        i8 = C11838c.m32629a(str);
                    } else if ("min-fresh".equalsIgnoreCase(trim)) {
                        i7 = C11838c.m32629a(str);
                    } else if ("only-if-cached".equalsIgnoreCase(trim)) {
                        z6 = true;
                    }
                }
                z = z10;
                z2 = z9;
                i2 = i10;
                i3 = i9;
                z3 = z8;
                z4 = z7;
                i4 = i8;
                i5 = i7;
                z5 = z6;
            }
        }
        return new C11819d(z, z2, i2, i3, z3, z4, i4, i5, z5);
    }
}
