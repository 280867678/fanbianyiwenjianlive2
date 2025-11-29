package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ViewOffsetHelper.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final View f6793a;

    /* renamed from: b  reason: collision with root package name */
    private int f6794b;

    /* renamed from: c  reason: collision with root package name */
    private int f6795c;

    /* renamed from: d  reason: collision with root package name */
    private int f6796d;
    private int e;

    public a(View view) {
        this.f6793a = view;
    }

    private void f() {
        View view = this.f6793a;
        ViewCompat.h(view, this.f6796d - (view.getTop() - this.f6794b));
        View view2 = this.f6793a;
        ViewCompat.g(view2, this.e - (view2.getLeft() - this.f6795c));
    }

    public boolean a(int i) {
        if (this.e == i) {
            return false;
        }
        this.e = i;
        f();
        return true;
    }

    public boolean b(int i) {
        if (this.f6796d == i) {
            return false;
        }
        this.f6796d = i;
        f();
        return true;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.f6796d;
    }

    public void e() {
        this.f6794b = this.f6793a.getTop();
        this.f6795c = this.f6793a.getLeft();
        f();
    }

    public int a() {
        return this.f6795c;
    }

    public int b() {
        return this.f6794b;
    }
}
