package com.google.android.material.appbar;

import android.view.View;
import p006b.p028g.p038l.C1158w;

/* renamed from: com.google.android.material.appbar.d */
/* loaded from: classes.dex */
class C4747d {

    /* renamed from: a */
    private final View f18229a;

    /* renamed from: b */
    private int f18230b;

    /* renamed from: c */
    private int f18231c;

    /* renamed from: d */
    private int f18232d;

    /* renamed from: e */
    private int f18233e;

    /* renamed from: f */
    private boolean f18234f = true;

    /* renamed from: g */
    private boolean f18235g = true;

    public C4747d(View view) {
        this.f18229a = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m11327a() {
        View view = this.f18229a;
        C1158w.m22603Y(view, this.f18232d - (view.getTop() - this.f18230b));
        View view2 = this.f18229a;
        C1158w.m22604X(view2, this.f18233e - (view2.getLeft() - this.f18231c));
    }

    /* renamed from: b */
    public int m11326b() {
        return this.f18230b;
    }

    /* renamed from: c */
    public int m11325c() {
        return this.f18232d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m11324d() {
        this.f18230b = this.f18229a.getTop();
        this.f18231c = this.f18229a.getLeft();
    }

    /* renamed from: e */
    public boolean m11323e(int i) {
        if (!this.f18235g || this.f18233e == i) {
            return false;
        }
        this.f18233e = i;
        m11327a();
        return true;
    }

    /* renamed from: f */
    public boolean m11322f(int i) {
        if (!this.f18234f || this.f18232d == i) {
            return false;
        }
        this.f18232d = i;
        m11327a();
        return true;
    }
}
