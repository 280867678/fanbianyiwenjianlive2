package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SortedList;

/* renamed from: androidx.recyclerview.widget.af */
/* loaded from: classes.dex */
public abstract class SortedListAdapterCallback<T2> extends SortedList.AbstractC0973b<T2> {

    /* renamed from: a */
    final RecyclerView.Adapter f7663a;

    public SortedListAdapterCallback(RecyclerView.Adapter adapter) {
        this.f7663a = adapter;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo27026a(int i, int i2) {
        this.f7663a.notifyItemRangeInserted(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: b */
    public void mo27024b(int i, int i2) {
        this.f7663a.notifyItemRangeRemoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: c */
    public void mo27023c(int i, int i2) {
        this.f7663a.notifyItemMoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.SortedList.AbstractC0973b
    /* renamed from: d */
    public void mo36382d(int i, int i2) {
        this.f7663a.notifyItemRangeChanged(i, i2);
    }

    @Override // androidx.recyclerview.widget.SortedList.AbstractC0973b, androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo27025a(int i, int i2, Object obj) {
        this.f7663a.notifyItemRangeChanged(i, i2, obj);
    }
}
