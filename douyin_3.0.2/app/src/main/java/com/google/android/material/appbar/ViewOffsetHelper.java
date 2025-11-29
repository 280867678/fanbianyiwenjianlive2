package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.appbar.a */
/* loaded from: classes.dex */
public class ViewOffsetHelper {

    /* renamed from: a */
    private final View f21797a;

    /* renamed from: b */
    private int f21798b;

    /* renamed from: c */
    private int f21799c;

    /* renamed from: d */
    private int f21800d;

    /* renamed from: e */
    private int f21801e;

    public ViewOffsetHelper(View view) {
        this.f21797a = view;
    }

    /* renamed from: a */
    public void m15393a() {
        this.f21798b = this.f21797a.getTop();
        this.f21799c = this.f21797a.getLeft();
        m15386f();
    }

    /* renamed from: f */
    private void m15386f() {
        View view = this.f21797a;
        ViewCompat.m35195n(view, this.f21800d - (view.getTop() - this.f21798b));
        View view2 = this.f21797a;
        ViewCompat.m35192o(view2, this.f21801e - (view2.getLeft() - this.f21799c));
    }

    /* renamed from: a */
    public boolean m15392a(int i) {
        if (this.f21800d == i) {
            return false;
        }
        this.f21800d = i;
        m15386f();
        return true;
    }

    /* renamed from: b */
    public boolean m15390b(int i) {
        if (this.f21801e == i) {
            return false;
        }
        this.f21801e = i;
        m15386f();
        return true;
    }

    /* renamed from: b */
    public int m15391b() {
        return this.f21800d;
    }

    /* renamed from: c */
    public int m15389c() {
        return this.f21801e;
    }

    /* renamed from: d */
    public int m15388d() {
        return this.f21798b;
    }

    /* renamed from: e */
    public int m15387e() {
        return this.f21799c;
    }
}
