package p006b.p028g.p038l;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: b.g.l.p */
/* loaded from: classes.dex */
public class C1143p {

    /* renamed from: a */
    private int f5776a;

    /* renamed from: b */
    private int f5777b;

    public C1143p(ViewGroup viewGroup) {
    }

    /* renamed from: a */
    public int m21611a() {
        return this.f5776a | this.f5777b;
    }

    /* renamed from: b */
    public void m21610b(View view, View view2, int i) {
        m21609c(view, view2, i, 0);
    }

    /* renamed from: c */
    public void m21609c(View view, View view2, int i, int i2) {
        if (i2 == 1) {
            this.f5777b = i;
        } else {
            this.f5776a = i;
        }
    }

    /* renamed from: d */
    public void m21608d(View view) {
        m21607e(view, 0);
    }

    /* renamed from: e */
    public void m21607e(View view, int i) {
        if (i == 1) {
            this.f5777b = 0;
        } else {
            this.f5776a = 0;
        }
    }
}
