package android.support.design.widget;

import android.support.p025v4.view.ViewCompat;
import android.view.View;

/* renamed from: android.support.design.widget.p */
/* loaded from: classes.dex */
class ViewOffsetHelper {

    /* renamed from: a */
    private final View f1511a;

    /* renamed from: b */
    private int f1512b;

    /* renamed from: c */
    private int f1513c;

    /* renamed from: d */
    private int f1514d;

    /* renamed from: e */
    private int f1515e;

    public ViewOffsetHelper(View view) {
        this.f1511a = view;
    }

    /* renamed from: a */
    public void m24940a() {
        this.f1512b = this.f1511a.getTop();
        this.f1513c = this.f1511a.getLeft();
        m24935d();
    }

    /* renamed from: d */
    private void m24935d() {
        View view = this.f1511a;
        ViewCompat.m23672e(view, this.f1514d - (view.getTop() - this.f1512b));
        View view2 = this.f1511a;
        ViewCompat.m23670f(view2, this.f1515e - (view2.getLeft() - this.f1513c));
    }

    /* renamed from: a */
    public boolean m24939a(int i) {
        if (this.f1514d == i) {
            return false;
        }
        this.f1514d = i;
        m24935d();
        return true;
    }

    /* renamed from: b */
    public boolean m24937b(int i) {
        if (this.f1515e == i) {
            return false;
        }
        this.f1515e = i;
        m24935d();
        return true;
    }

    /* renamed from: b */
    public int m24938b() {
        return this.f1514d;
    }

    /* renamed from: c */
    public int m24936c() {
        return this.f1512b;
    }
}
