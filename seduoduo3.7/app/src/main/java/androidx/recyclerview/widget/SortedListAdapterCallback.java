package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SortedList;

/* loaded from: classes.dex */
public abstract class SortedListAdapterCallback<T2> extends SortedList.Callback<T2> {

    /* renamed from: a */
    public final RecyclerView.Adapter f5445a;

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo31889a(int i, int i2) {
        this.f5445a.m37429c(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: b */
    public void mo31887b(int i, int i2) {
        this.f5445a.m37426d(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: c */
    public void mo31886c(int i, int i2) {
        this.f5445a.m37439a(i, i2);
    }

    @Override // androidx.recyclerview.widget.SortedList.Callback
    /* renamed from: d */
    public void mo37143d(int i, int i2) {
        this.f5445a.m37433b(i, i2);
    }

    @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
    /* renamed from: a */
    public void mo31888a(int i, int i2, Object obj) {
        this.f5445a.m37438a(i, i2, obj);
    }
}
