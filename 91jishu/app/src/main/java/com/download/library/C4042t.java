package com.download.library;

import android.content.Context;
import com.download.library.C4023k;
import java.util.HashMap;

/* renamed from: com.download.library.t */
/* loaded from: classes.dex */
public class C4042t<T extends C4023k> {

    /* renamed from: a */
    private C4023k f15126a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static C4042t m12729l(Context context) {
        C4042t c4042t = new C4042t();
        C4023k m12713l = C4043u.m12707r().m12713l();
        c4042t.f15126a = m12713l;
        m12713l.m12826f0(context);
        return c4042t;
    }

    /* renamed from: a */
    public C4042t m12740a(String str, String str2) {
        C4023k c4023k = this.f15126a;
        if (c4023k.f15110l == null) {
            c4023k.f15110l = new HashMap<>();
        }
        this.f15126a.f15110l.put(str, str2);
        return this;
    }

    /* renamed from: b */
    public C4042t m12739b() {
        this.f15126a.m12809v();
        return this;
    }

    /* renamed from: c */
    public void m12738c(C4009g c4009g) {
        m12734g(c4009g);
        C4007e.m12897d().m12899b(this.f15126a);
    }

    /* renamed from: d */
    public C4023k m12737d() {
        return this.f15126a;
    }

    /* renamed from: e */
    public C4042t m12736e() {
        this.f15126a.m12812t0(true);
        return this;
    }

    /* renamed from: f */
    public C4042t m12735f(long j) {
        this.f15126a.f15114p = j;
        return this;
    }

    /* renamed from: g */
    public C4042t m12734g(C4009g c4009g) {
        this.f15126a.m12824h0(c4009g);
        return this;
    }

    /* renamed from: h */
    public C4042t m12733h(boolean z) {
        this.f15126a.f15100b = z;
        return this;
    }

    /* renamed from: i */
    public C4042t m12732i(boolean z) {
        this.f15126a.f15099a = z;
        return this;
    }

    /* renamed from: j */
    public C4042t m12731j(int i) {
        this.f15126a.m12808v0(i);
        return this;
    }

    /* renamed from: k */
    public C4042t m12730k(String str) {
        this.f15126a.m12800z0(str);
        return this;
    }
}
