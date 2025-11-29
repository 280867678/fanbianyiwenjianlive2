package com.slzhibo.library.utils.adapter.diff;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;

public final class BaseQuickAdapterListUpdateCallback implements ListUpdateCallback {
    @NonNull
    private final BaseQuickAdapter mAdapter;

    public BaseQuickAdapterListUpdateCallback(@NonNull BaseQuickAdapter baseQuickAdapter) {
        this.mAdapter = baseQuickAdapter;
    }

    public void onInserted(int i, int i2) {
        Adapter adapter = this.mAdapter;
        adapter.notifyItemRangeInserted(i + adapter.getHeaderLayoutCount(), i2);
    }

    public void onRemoved(int i, int i2) {
        Adapter adapter = this.mAdapter;
        adapter.notifyItemRangeRemoved(i + adapter.getHeaderLayoutCount(), i2);
    }

    public void onMoved(int i, int i2) {
        Adapter adapter = this.mAdapter;
        adapter.notifyItemMoved(i + adapter.getHeaderLayoutCount(), i2 + this.mAdapter.getHeaderLayoutCount());
    }

    public void onChanged(int i, int i2, @Nullable Object obj) {
        Adapter adapter = this.mAdapter;
        adapter.notifyItemRangeChanged(i + adapter.getHeaderLayoutCount(), i2, obj);
    }
}
