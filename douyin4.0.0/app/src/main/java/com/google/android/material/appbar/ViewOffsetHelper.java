package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.appbar.a */
/* loaded from: classes.dex */
public class ViewOffsetHelper {

    /* renamed from: a */
    private final View f23823a;

    /* renamed from: b */
    private int f23824b;

    /* renamed from: c */
    private int f23825c;

    /* renamed from: d */
    private int f23826d;

    /* renamed from: e */
    private int f23827e;

    public ViewOffsetHelper(View view) {
        this.f23823a = view;
    }

    /* renamed from: a */
    public void m17978a() {
        this.f23824b = this.f23823a.getTop();
        this.f23825c = this.f23823a.getLeft();
        m17971f();
    }

    /* renamed from: f */
    private void m17971f() {
        View view = this.f23823a;
        ViewCompat.m38957n(view, this.f23826d - (view.getTop() - this.f23824b));
        View view2 = this.f23823a;
        ViewCompat.m38954o(view2, this.f23827e - (view2.getLeft() - this.f23825c));
    }

    /* renamed from: a */
    public boolean m17977a(int i) {
        if (this.f23826d == i) {
            return false;
        }
        this.f23826d = i;
        m17971f();
        return true;
    }

    /* renamed from: b */
    public boolean m17975b(int i) {
        if (this.f23827e == i) {
            return false;
        }
        this.f23827e = i;
        m17971f();
        return true;
    }

    /* renamed from: b */
    public int m17976b() {
        return this.f23826d;
    }

    /* renamed from: c */
    public int m17974c() {
        return this.f23827e;
    }

    /* renamed from: d */
    public int m17973d() {
        return this.f23824b;
    }

    /* renamed from: e */
    public int m17972e() {
        return this.f23825c;
    }
}
