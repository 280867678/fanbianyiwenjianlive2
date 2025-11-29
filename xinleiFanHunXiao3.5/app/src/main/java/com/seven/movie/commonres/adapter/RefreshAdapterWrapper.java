package com.seven.movie.commonres.adapter;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class RefreshAdapterWrapper<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    protected List<T> mData = new ArrayList();

    public void setData(List<T> list) {
        this.mData.clear();
        this.mData.addAll(list);
        notifyDataSetChanged();
    }

    public List<T> getmData() {
        return this.mData;
    }

    public void setNextPageData(List<T> list) {
        int size = this.mData.size();
        this.mData.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }

    public void setNextPageData(List<T> list, boolean z) {
        int size = this.mData.size();
        if (z) {
            size++;
        }
        this.mData.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }
}
