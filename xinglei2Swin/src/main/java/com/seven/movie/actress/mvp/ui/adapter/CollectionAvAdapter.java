package com.seven.movie.actress.mvp.ui.adapter;

import androidx.recyclerview.widget.GridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;

public class CollectionAvAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    protected void convert(BaseViewHolder baseViewHolder, String str) {
    }

    public CollectionAvAdapter(int i) {
        super(i);
    }

    public void onBindViewHolder(BaseViewHolder baseViewHolder, int i) {
        super.onBindViewHolder(baseViewHolder, i);
        baseViewHolder = getRecyclerView().getLayoutManager() instanceof GridLayoutManager;
    }
}
