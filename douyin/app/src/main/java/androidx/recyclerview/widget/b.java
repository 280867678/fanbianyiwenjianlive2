package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: AdapterListUpdateCallback.java */
/* loaded from: classes.dex */
public final class b implements t {
    @NonNull
    private final RecyclerView.Adapter o0;

    public b(@NonNull RecyclerView.Adapter adapter) {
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

    @Override // androidx.recyclerview.widget.t
    public void a(int i, int i2, Object obj) {
        this.o0.notifyItemRangeChanged(i, i2, obj);
    }
}
