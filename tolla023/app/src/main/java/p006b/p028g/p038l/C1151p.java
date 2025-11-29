package p006b.p028g.p038l;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: b.g.l.p */
/* loaded from: classes.dex */
public class C1151p {

    /* renamed from: a */
    private int f5761a;

    /* renamed from: b */
    private int f5762b;

    public C1151p(ViewGroup viewGroup) {
    }

    /* renamed from: a */
    public int m22656a() {
        return this.f5761a | this.f5762b;
    }

    /* renamed from: b */
    public void m22655b(View view, View view2, int i) {
        m22654c(view, view2, i, 0);
    }

    /* renamed from: c */
    public void m22654c(View view, View view2, int i, int i2) {
        if (i2 == 1) {
            this.f5762b = i;
        } else {
            this.f5761a = i;
        }
    }

    /* renamed from: d */
    public void m22653d(View view) {
        m22652e(view, 0);
    }

    /* renamed from: e */
    public void m22652e(View view, int i) {
        if (i == 1) {
            this.f5762b = 0;
        } else {
            this.f5761a = 0;
        }
    }
}
