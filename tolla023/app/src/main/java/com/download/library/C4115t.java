package com.download.library;

import android.content.Context;
import com.download.library.C4096k;
import java.util.HashMap;

/* renamed from: com.download.library.t */
/* loaded from: classes.dex */
public class C4115t<T extends C4096k> {

    /* renamed from: a */
    private C4096k f15299a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static C4115t m13640l(Context context) {
        C4115t c4115t = new C4115t();
        C4096k m13624l = C4116u.m13618r().m13624l();
        c4115t.f15299a = m13624l;
        m13624l.m13737f0(context);
        return c4115t;
    }

    /* renamed from: a */
    public C4115t m13651a(String str, String str2) {
        C4096k c4096k = this.f15299a;
        if (c4096k.f15283l == null) {
            c4096k.f15283l = new HashMap<>();
        }
        this.f15299a.f15283l.put(str, str2);
        return this;
    }

    /* renamed from: b */
    public C4115t m13650b() {
        this.f15299a.m13720v();
        return this;
    }

    /* renamed from: c */
    public void m13649c(C4082g c4082g) {
        m13645g(c4082g);
        C4080e.m13808d().m13810b(this.f15299a);
    }

    /* renamed from: d */
    public C4096k m13648d() {
        return this.f15299a;
    }

    /* renamed from: e */
    public C4115t m13647e() {
        this.f15299a.m13723t0(true);
        return this;
    }

    /* renamed from: f */
    public C4115t m13646f(long j) {
        this.f15299a.f15287p = j;
        return this;
    }

    /* renamed from: g */
    public C4115t m13645g(C4082g c4082g) {
        this.f15299a.m13735h0(c4082g);
        return this;
    }

    /* renamed from: h */
    public C4115t m13644h(boolean z) {
        this.f15299a.f15273b = z;
        return this;
    }

    /* renamed from: i */
    public C4115t m13643i(boolean z) {
        this.f15299a.f15272a = z;
        return this;
    }

    /* renamed from: j */
    public C4115t m13642j(int i) {
        this.f15299a.m13719v0(i);
        return this;
    }

    /* renamed from: k */
    public C4115t m13641k(String str) {
        this.f15299a.m13711z0(str);
        return this;
    }
}
