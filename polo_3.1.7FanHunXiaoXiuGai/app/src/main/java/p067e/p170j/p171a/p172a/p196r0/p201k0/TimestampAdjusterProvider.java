package p067e.p170j.p171a.p172a.p196r0.p201k0;

import android.support.p004v7.widget.RecyclerView;
import android.util.SparseArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.r0.k0.o */
/* loaded from: classes.dex */
public final class TimestampAdjusterProvider {

    /* renamed from: a */
    public final SparseArray<TimestampAdjuster> f15413a = new SparseArray<>();

    /* renamed from: a */
    public TimestampAdjuster m7239a(int i) {
        TimestampAdjuster f0Var = this.f15413a.get(i);
        if (f0Var != null) {
            return f0Var;
        }
        TimestampAdjuster f0Var2 = new TimestampAdjuster(RecyclerView.FOREVER_NS);
        this.f15413a.put(i, f0Var2);
        return f0Var2;
    }

    /* renamed from: a */
    public void m7240a() {
        this.f15413a.clear();
    }
}
