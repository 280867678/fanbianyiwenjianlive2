package tencent.p180f1;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: OrientationHelper.java */
/* renamed from: tencent.f1.p */
/* loaded from: classes.dex */
public abstract class AbstractC1819p {

    /* renamed from: a */
    public final RecyclerView.AbstractC0169o f8719a;

    /* renamed from: b */
    public int f8720b = Integer.MIN_VALUE;

    /* renamed from: c */
    public final Rect f8721c = new Rect();

    public AbstractC1819p(RecyclerView.AbstractC0169o oVar, OrientationHelper nVar) {
        this.f8719a = oVar;
    }

    /* renamed from: a */
    public static AbstractC1819p m8789a(RecyclerView.AbstractC0169o oVar, int i) {
        if (i == 0) {
            return new OrientationHelper(oVar);
        }
        if (i == 1) {
            return new C1818o(oVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* renamed from: b */
    public abstract int mo8788b(View view);

    /* renamed from: c */
    public abstract int mo8787c(View view);

    /* renamed from: d */
    public abstract int mo8786d(View view);

    /* renamed from: e */
    public abstract int mo8785e(View view);

    /* renamed from: f */
    public abstract int mo8784f();

    /* renamed from: g */
    public abstract int mo8783g();

    /* renamed from: h */
    public abstract int mo8782h();

    /* renamed from: i */
    public abstract int mo8781i();

    /* renamed from: j */
    public abstract int mo8780j();

    /* renamed from: k */
    public abstract int mo8779k();

    /* renamed from: l */
    public abstract int mo8778l();

    /* renamed from: m */
    public int m8777m() {
        if (Integer.MIN_VALUE == this.f8720b) {
            return 0;
        }
        return mo8778l() - this.f8720b;
    }

    /* renamed from: n */
    public abstract int mo8776n(View view);

    /* renamed from: o */
    public abstract int mo8775o(View view);

    /* renamed from: p */
    public abstract void mo8774p(int i);
}
