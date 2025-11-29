package android.support.design.widget;

import android.support.p019v4.view.ViewCompat;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.design.widget.m */
/* loaded from: classes3.dex */
public class C0452m {

    /* renamed from: a */
    private final View f1624a;

    /* renamed from: b */
    private int f1625b;

    /* renamed from: c */
    private int f1626c;

    /* renamed from: d */
    private int f1627d;

    /* renamed from: e */
    private int f1628e;

    public C0452m(View view) {
        this.f1624a = view;
    }

    /* renamed from: a */
    public void m71141a() {
        this.f1625b = this.f1624a.getTop();
        this.f1626c = this.f1624a.getLeft();
        m71134f();
    }

    /* renamed from: f */
    private void m71134f() {
        View view = this.f1624a;
        ViewCompat.offsetTopAndBottom(view, this.f1627d - (view.getTop() - this.f1625b));
        View view2 = this.f1624a;
        ViewCompat.offsetLeftAndRight(view2, this.f1628e - (view2.getLeft() - this.f1626c));
    }

    /* renamed from: a */
    public boolean m71140a(int i) {
        if (this.f1627d == i) {
            return false;
        }
        this.f1627d = i;
        m71134f();
        return true;
    }

    /* renamed from: b */
    public boolean m71138b(int i) {
        if (this.f1628e == i) {
            return false;
        }
        this.f1628e = i;
        m71134f();
        return true;
    }

    /* renamed from: b */
    public int m71139b() {
        return this.f1627d;
    }

    /* renamed from: c */
    public int m71137c() {
        return this.f1628e;
    }

    /* renamed from: d */
    public int m71136d() {
        return this.f1625b;
    }

    /* renamed from: e */
    public int m71135e() {
        return this.f1626c;
    }
}
