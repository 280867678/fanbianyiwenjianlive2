package com.google.android.material.appbar;

import android.view.View;
import p006b.p028g.p038l.C1150w;

/* renamed from: com.google.android.material.appbar.d */
/* loaded from: classes.dex */
class C4674d {

    /* renamed from: a */
    private final View f18056a;

    /* renamed from: b */
    private int f18057b;

    /* renamed from: c */
    private int f18058c;

    /* renamed from: d */
    private int f18059d;

    /* renamed from: e */
    private int f18060e;

    /* renamed from: f */
    private boolean f18061f = true;

    /* renamed from: g */
    private boolean f18062g = true;

    public C4674d(View view) {
        this.f18056a = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10417a() {
        View view = this.f18056a;
        C1150w.m21558Y(view, this.f18059d - (view.getTop() - this.f18057b));
        View view2 = this.f18056a;
        C1150w.m21559X(view2, this.f18060e - (view2.getLeft() - this.f18058c));
    }

    /* renamed from: b */
    public int m10416b() {
        return this.f18057b;
    }

    /* renamed from: c */
    public int m10415c() {
        return this.f18059d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m10414d() {
        this.f18057b = this.f18056a.getTop();
        this.f18058c = this.f18056a.getLeft();
    }

    /* renamed from: e */
    public boolean m10413e(int i) {
        if (!this.f18062g || this.f18060e == i) {
            return false;
        }
        this.f18060e = i;
        m10417a();
        return true;
    }

    /* renamed from: f */
    public boolean m10412f(int i) {
        if (!this.f18061f || this.f18059d == i) {
            return false;
        }
        this.f18059d = i;
        m10417a();
        return true;
    }
}
