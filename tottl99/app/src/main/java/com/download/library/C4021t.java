package com.download.library;

import android.content.Context;
import com.download.library.C4002k;
import java.util.HashMap;

/* renamed from: com.download.library.t */
/* loaded from: classes.dex */
public class C4021t<T extends C4002k> {

    /* renamed from: a */
    private C4002k f15115a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static C4021t m17675l(Context context) {
        C4021t c4021t = new C4021t();
        C4002k mo14363l = C4022u.m17689r().mo14363l();
        c4021t.f15115a = mo14363l;
        mo14363l.mo14278f0(context);
        return c4021t;
    }

    /* renamed from: a */
    public C4021t mo14339a(String str, String str2) {
        C4002k c4002k = this.f15115a;
        if (c4002k.f15099l == null) {
            c4002k.f15099l = new HashMap<>();
        }
        this.f15115a.f15099l.put(str, str2);
        return this;
    }

    /* renamed from: b */
    public C4021t mo14340b() {
        this.f15115a.mo14296v();
        return this;
    }

    /* renamed from: c */
    public void mo14341c(C3988g c3988g) {
        mo14345g(c3988g);
        C3986e.m17513d().mo14215b(this.f15115a);
    }

    /* renamed from: d */
    public C4002k mo14342d() {
        return this.f15115a;
    }

    /* renamed from: e */
    public C4021t mo14343e() {
        this.f15115a.mo14293t0(true);
        return this;
    }

    /* renamed from: f */
    public C4021t mo14344f(long j) {
        this.f15115a.f15103p = j;
        return this;
    }

    /* renamed from: g */
    public C4021t mo14345g(C3988g c3988g) {
        this.f15115a.mo14281h0(c3988g);
        return this;
    }

    /* renamed from: h */
    public C4021t mo14346h(boolean z) {
        this.f15115a.f15089b = z;
        return this;
    }

    /* renamed from: i */
    public C4021t mo14347i(boolean z) {
        this.f15115a.f15088a = z;
        return this;
    }

    /* renamed from: j */
    public C4021t mo14348j(int i) {
        this.f15115a.mo14297v0(i);
        return this;
    }

    /* renamed from: k */
    public C4021t mo14349k(String str) {
        this.f15115a.mo14305z0(str);
        return this;
    }
}
