package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e0;

/* compiled from: SortedListAdapterCallback.java */
/* loaded from: classes.dex */
public abstract class f0<T2> extends e0.b<T2> {
    final RecyclerView.Adapter o0;

    public f0(RecyclerView.Adapter adapter) {
        this.o0 = adapter;
    }

    @Override // androidx.recyclerview.widget.t
    public void a(int i, int i2) {
        this.o0.notifyItemMoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.t
    public void b(int i, int i2) {
        this.o0.notifyItemRangeInserted(i, i2);
    }

    @Override // androidx.recyclerview.widget.t
    public void c(int i, int i2) {
        this.o0.notifyItemRangeRemoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.e0.b
    public void d(int i, int i2) {
        this.o0.notifyItemRangeChanged(i, i2);
    }

    @Override // androidx.recyclerview.widget.e0.b, androidx.recyclerview.widget.t
    public void a(int i, int i2, Object obj) {
        this.o0.notifyItemRangeChanged(i, i2, obj);
    }
}
