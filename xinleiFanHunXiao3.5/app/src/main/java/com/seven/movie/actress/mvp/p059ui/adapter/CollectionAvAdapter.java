package com.seven.movie.actress.mvp.p059ui.adapter;

import androidx.recyclerview.widget.GridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;

/* renamed from: com.seven.movie.actress.mvp.ui.adapter.CollectionAvAdapter */
/* loaded from: classes8.dex */
public class CollectionAvAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, String str) {
    }

    public CollectionAvAdapter(int i) {
        super(i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void onBindViewHolder(BaseViewHolder baseViewHolder, int i) {
        super.onBindViewHolder((CollectionAvAdapter) baseViewHolder, i);
        boolean z = getRecyclerView().getLayoutManager() instanceof GridLayoutManager;
    }
}
