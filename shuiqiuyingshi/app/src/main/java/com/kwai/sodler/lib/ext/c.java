package com.kwai.sodler.lib.ext;

import com.kuaishou.weapon.p0.C0224;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final int f3986a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3987b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private String l;
    private byte[] m;
    private boolean n;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: b  reason: collision with root package name */
        private String f3989b;
        private String k;
        private byte[] l;
        private boolean m;
        private boolean n;

        /* renamed from: a  reason: collision with root package name */
        private int f3988a = 3;
        private String c = "sodler";
        private String d = "code-cache";
        private String e = "lib";
        private String f = "temp";
        private String g = "base-1.apk";
        private String h = C0224.f705;
        private boolean i = false;
        private boolean j = false;

        public final a a(int i) {
            if (i > 0) {
                this.f3988a = i;
            }
            return this;
        }

        public final a a(String str) {
            this.c = str;
            return this;
        }

        public final a a(boolean z) {
            this.m = false;
            return this;
        }

        public final c a() {
            return new c(this.j, this.i, this.f3989b, this.c, this.d, this.e, this.f, this.h, this.g, this.f3988a, this.k, this.l, this.m, this.n, (byte) 0);
        }

        public final a b(boolean z) {
            this.n = z;
            return this;
        }
    }

    private c(boolean z, boolean z2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, byte[] bArr, boolean z3, boolean z4) {
        this.f3986a = i;
        this.f3987b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str;
        this.i = z;
        this.j = z2;
        this.l = str8;
        this.m = bArr;
        this.n = z3;
        this.k = z4;
    }

    /* synthetic */ c(boolean z, boolean z2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, byte[] bArr, boolean z3, boolean z4, byte b2) {
        this(z, z2, str, str2, str3, str4, str5, str6, str7, i, str8, bArr, z3, z4);
    }

    public final int a() {
        return this.f3986a;
    }

    public final String b() {
        return this.f3987b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public final String e() {
        return this.e;
    }

    public final String f() {
        return this.f;
    }

    public final String g() {
        return this.g;
    }

    public final boolean h() {
        return this.j;
    }

    public final boolean i() {
        return this.k;
    }
}
