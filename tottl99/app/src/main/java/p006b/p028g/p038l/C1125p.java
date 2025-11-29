package p006b.p028g.p038l;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: b.g.l.p */
/* loaded from: classes.dex */
public class C1125p {

    /* renamed from: a */
    private int f5770a;

    /* renamed from: b */
    private int f5771b;

    public C1125p(ViewGroup viewGroup) {
    }

    /* renamed from: a */
    public int mo6089a() {
        return this.f5770a | this.f5771b;
    }

    /* renamed from: b */
    public void mo6090b(View view, View view2, int i) {
        mo6091c(view, view2, i, 0);
    }

    /* renamed from: c */
    public void mo6091c(View view, View view2, int i, int i2) {
        if (i2 == 1) {
            this.f5771b = i;
        } else {
            this.f5770a = i;
        }
    }

    /* renamed from: d */
    public void mo6092d(View view) {
        mo6093e(view, 0);
    }

    /* renamed from: e */
    public void mo6093e(View view, int i) {
        if (i == 1) {
            this.f5771b = 0;
        } else {
            this.f5770a = 0;
        }
    }
}
