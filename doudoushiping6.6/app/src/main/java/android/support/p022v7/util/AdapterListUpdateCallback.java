package android.support.p022v7.util;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;

/* renamed from: android.support.v7.util.AdapterListUpdateCallback */
/* loaded from: classes2.dex */
public final class AdapterListUpdateCallback implements ListUpdateCallback {
    @AbstractC0208af
    private final RecyclerView.Adapter mAdapter;

    public AdapterListUpdateCallback(@AbstractC0208af RecyclerView.Adapter adapter) {
        this.mAdapter = adapter;
    }

    @Override // android.support.p022v7.util.ListUpdateCallback
    public void onInserted(int i, int i2) {
        this.mAdapter.notifyItemRangeInserted(i, i2);
    }

    @Override // android.support.p022v7.util.ListUpdateCallback
    public void onRemoved(int i, int i2) {
        this.mAdapter.notifyItemRangeRemoved(i, i2);
    }

    @Override // android.support.p022v7.util.ListUpdateCallback
    public void onMoved(int i, int i2) {
        this.mAdapter.notifyItemMoved(i, i2);
    }

    @Override // android.support.p022v7.util.ListUpdateCallback
    public void onChanged(int i, int i2, Object obj) {
        this.mAdapter.notifyItemRangeChanged(i, i2, obj);
    }
}
