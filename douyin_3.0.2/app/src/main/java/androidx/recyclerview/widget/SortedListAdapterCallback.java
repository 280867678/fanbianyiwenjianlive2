package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SortedList;

/* renamed from: androidx.recyclerview.widget.ad */
/* loaded from: classes.dex */
public abstract class SortedListAdapterCallback<T2> extends SortedList.AbstractC0845b<T2> {

    /* renamed from: a */
    final RecyclerView.AbstractC0805a f6397a;

    public SortedListAdapterCallback(RecyclerView.AbstractC0805a aVar) {
        this.f6397a = aVar;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo32017a(int i, int i2) {
        this.f6397a.notifyItemRangeInserted(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: b */
    public void mo32015b(int i, int i2) {
        this.f6397a.notifyItemRangeRemoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: c */
    public void mo32014c(int i, int i2) {
        this.f6397a.notifyItemMoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.SortedList.AbstractC0845b
    /* renamed from: d */
    public void mo32306d(int i, int i2) {
        this.f6397a.notifyItemRangeChanged(i, i2);
    }

    @Override // androidx.recyclerview.widget.SortedList.AbstractC0845b, androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo32016a(int i, int i2, Object obj) {
        this.f6397a.notifyItemRangeChanged(i, i2, obj);
    }
}
