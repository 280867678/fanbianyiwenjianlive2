package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.b */
/* loaded from: classes.dex */
public final class AdapterListUpdateCallback implements ListUpdateCallback {
    @NonNull

    /* renamed from: a */
    private final RecyclerView.AbstractC0805a f6419a;

    public AdapterListUpdateCallback(@NonNull RecyclerView.AbstractC0805a aVar) {
        this.f6419a = aVar;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo32017a(int i, int i2) {
        this.f6419a.notifyItemRangeInserted(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: b */
    public void mo32015b(int i, int i2) {
        this.f6419a.notifyItemRangeRemoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: c */
    public void mo32014c(int i, int i2) {
        this.f6419a.notifyItemMoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo32016a(int i, int i2, Object obj) {
        this.f6419a.notifyItemRangeChanged(i, i2, obj);
    }
}
