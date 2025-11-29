package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.b */
/* loaded from: classes.dex */
public final class AdapterListUpdateCallback implements ListUpdateCallback {
    @NonNull

    /* renamed from: a */
    private final RecyclerView.Adapter f7701a;

    public AdapterListUpdateCallback(@NonNull RecyclerView.Adapter adapter) {
        this.f7701a = adapter;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo27026a(int i, int i2) {
        this.f7701a.notifyItemRangeInserted(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: b */
    public void mo27024b(int i, int i2) {
        this.f7701a.notifyItemRangeRemoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: c */
    public void mo27023c(int i, int i2) {
        this.f7701a.notifyItemMoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo27025a(int i, int i2, Object obj) {
        this.f7701a.notifyItemRangeChanged(i, i2, obj);
    }
}
