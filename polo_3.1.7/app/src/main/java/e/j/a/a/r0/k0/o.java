package e.j.a.a.r0.k0;

import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import e.j.a.a.w0.f0;

/* compiled from: TimestampAdjusterProvider.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final SparseArray<f0> f10183a = new SparseArray<>();

    public f0 a(int i2) {
        f0 f0Var = this.f10183a.get(i2);
        if (f0Var != null) {
            return f0Var;
        }
        f0 f0Var2 = new f0(RecyclerView.FOREVER_NS);
        this.f10183a.put(i2, f0Var2);
        return f0Var2;
    }

    public void a() {
        this.f10183a.clear();
    }
}
