package com;

import java.util.concurrent.TimeUnit;

/* compiled from: ۖۖۢۖۖۢۢۢۢۖۢۢۖۖۖۖۢۖۖۢۖۢۖۖۖۢۢۖۖۖ */
/* renamed from: com.le */
/* loaded from: classes6.dex */
public final class C8061le {

    /* renamed from: a */
    public final boolean f26216a;

    /* renamed from: b */
    public final boolean f26217b;

    /* renamed from: c */
    public final int f26218c;

    /* renamed from: d */
    public final int f26219d;

    /* renamed from: e */
    public final boolean f26220e;

    /* renamed from: f */
    public final boolean f26221f;

    /* renamed from: g */
    public final boolean f26222g;

    /* renamed from: h */
    public final int f26223h;

    /* renamed from: i */
    public final int f26224i;

    /* renamed from: j */
    public final boolean f26225j;

    /* renamed from: k */
    public final boolean f26226k;

    /* renamed from: l */
    public String f26227l;

    static {
        C8060ld ldVar = new C8060ld();
        ldVar.f26209a = true;
        new C8061le(ldVar);
        C8060ld ldVar2 = new C8060ld();
        ldVar2.f26214f = true;
        int i = Integer.MAX_VALUE;
        long seconds = TimeUnit.SECONDS.toSeconds(Integer.MAX_VALUE);
        if (seconds <= 2147483647L) {
            i = (int) seconds;
        }
        ldVar2.f26212d = i;
        new C8061le(ldVar2);
    }

    public C8061le(C8060ld ldVar) {
        this.f26216a = ldVar.f26209a;
        this.f26217b = ldVar.f26210b;
        this.f26218c = ldVar.f26211c;
        this.f26219d = -1;
        this.f26220e = false;
        this.f26221f = false;
        this.f26222g = false;
        this.f26223h = ldVar.f26212d;
        this.f26224i = ldVar.f26213e;
        this.f26225j = ldVar.f26214f;
        this.f26226k = ldVar.f26215g;
    }

    public C8061le(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, String str) {
        this.f26216a = z;
        this.f26217b = z2;
        this.f26218c = i;
        this.f26219d = i2;
        this.f26220e = z3;
        this.f26221f = z4;
        this.f26222g = z5;
        this.f26223h = i3;
        this.f26224i = i4;
        this.f26225j = z6;
        this.f26226k = z7;
        this.f26227l = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.C8061le m43519a(com.C3966cg r21) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C8061le.m43519a(com.cg):com.le");
    }

    public String toString() {
        String str = this.f26227l;
        if (str == null) {
            StringBuilder sb = new StringBuilder();
            if (this.f26216a) {
                sb.append("no-cache, ");
            }
            if (this.f26217b) {
                sb.append("no-store, ");
            }
            if (this.f26218c != -1) {
                sb.append("max-age=");
                sb.append(this.f26218c);
                sb.append(", ");
            }
            if (this.f26219d != -1) {
                sb.append("s-maxage=");
                sb.append(this.f26219d);
                sb.append(", ");
            }
            if (this.f26220e) {
                sb.append("private, ");
            }
            if (this.f26221f) {
                sb.append("public, ");
            }
            if (this.f26222g) {
                sb.append("must-revalidate, ");
            }
            if (this.f26223h != -1) {
                sb.append("max-stale=");
                sb.append(this.f26223h);
                sb.append(", ");
            }
            if (this.f26224i != -1) {
                sb.append("min-fresh=");
                sb.append(this.f26224i);
                sb.append(", ");
            }
            if (this.f26225j) {
                sb.append("only-if-cached, ");
            }
            if (this.f26226k) {
                sb.append("no-transform, ");
            }
            if (sb.length() == 0) {
                str = "";
            } else {
                sb.delete(sb.length() - 2, sb.length());
                str = sb.toString();
            }
            this.f26227l = str;
        }
        return str;
    }
}
