package com.google.android.material.appbar;

import android.view.View;
import p006b.p028g.p038l.C1132w;

/* renamed from: com.google.android.material.appbar.d */
/* loaded from: classes.dex */
class C4652d {

    /* renamed from: a */
    private final View f18043a;

    /* renamed from: b */
    private int f18044b;

    /* renamed from: c */
    private int f18045c;

    /* renamed from: d */
    private int f18046d;

    /* renamed from: e */
    private int f18047e;

    /* renamed from: f */
    private boolean f18048f = true;

    /* renamed from: g */
    private boolean f18049g = true;

    public C4652d(View view) {
        this.f18043a = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo16280a() {
        View view = this.f18043a;
        C1132w.m6290Y(view, this.f18046d - (view.getTop() - this.f18044b));
        View view2 = this.f18043a;
        C1132w.m6289X(view2, this.f18047e - (view2.getLeft() - this.f18045c));
    }

    /* renamed from: b */
    public int mo16281b() {
        return this.f18044b;
    }

    /* renamed from: c */
    public int mo16282c() {
        return this.f18046d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo16283d() {
        this.f18044b = this.f18043a.getTop();
        this.f18045c = this.f18043a.getLeft();
    }

    /* renamed from: e */
    public boolean mo16284e(int i) {
        if (!this.f18049g || this.f18047e == i) {
            return false;
        }
        this.f18047e = i;
        mo16280a();
        return true;
    }

    /* renamed from: f */
    public boolean mo16285f(int i) {
        if (!this.f18048f || this.f18046d == i) {
            return false;
        }
        this.f18046d = i;
        mo16280a();
        return true;
    }
}
