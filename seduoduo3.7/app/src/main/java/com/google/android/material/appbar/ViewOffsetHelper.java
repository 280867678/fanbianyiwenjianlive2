package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class ViewOffsetHelper {

    /* renamed from: a */
    public final View f22247a;

    /* renamed from: b */
    public int f22248b;

    /* renamed from: c */
    public int f22249c;

    /* renamed from: d */
    public int f22250d;

    /* renamed from: e */
    public int f22251e;

    /* renamed from: f */
    public boolean f22252f = true;

    /* renamed from: g */
    public boolean f22253g = true;

    public ViewOffsetHelper(View view) {
        this.f22247a = view;
    }

    /* renamed from: a */
    public void m21687a() {
        View view = this.f22247a;
        ViewCompat.m39609e(view, this.f22250d - (view.getTop() - this.f22248b));
        View view2 = this.f22247a;
        ViewCompat.m39612d(view2, this.f22251e - (view2.getLeft() - this.f22249c));
    }

    /* renamed from: b */
    public boolean m21684b(int i) {
        if (!this.f22252f || this.f22250d == i) {
            return false;
        }
        this.f22250d = i;
        m21687a();
        return true;
    }

    /* renamed from: c */
    public int m21683c() {
        return this.f22250d;
    }

    /* renamed from: d */
    public void m21682d() {
        this.f22248b = this.f22247a.getTop();
        this.f22249c = this.f22247a.getLeft();
    }

    /* renamed from: a */
    public boolean m21686a(int i) {
        if (!this.f22253g || this.f22251e == i) {
            return false;
        }
        this.f22251e = i;
        m21687a();
        return true;
    }

    /* renamed from: b */
    public int m21685b() {
        return this.f22248b;
    }
}
