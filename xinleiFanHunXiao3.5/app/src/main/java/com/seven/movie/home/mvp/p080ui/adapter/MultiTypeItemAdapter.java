package com.seven.movie.home.mvp.p080ui.adapter;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.mvp.listener.UpPlayerOperaListener;
import java.util.ArrayList;

/* renamed from: com.seven.movie.home.mvp.ui.adapter.MultiTypeItemAdapter */
/* loaded from: classes12.dex */
public class MultiTypeItemAdapter extends MultipleItemRvAdapter<MultiTypeItem, HLWBaseViewHolder> {
    UpPlayerOperaListener listener;

    public MultiTypeItemAdapter() {
        super(new ArrayList());
        this.listener = null;
        finishInitialize();
    }

    public MultiTypeItemAdapter(UpPlayerOperaListener upPlayerOperaListener) {
        super(new ArrayList());
        this.listener = null;
        this.listener = upPlayerOperaListener;
        finishInitialize();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public RecyclerView getRecyclerView() {
        return super.getRecyclerView();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return super.getItemViewType(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getViewType(MultiTypeItem multiTypeItem) {
        return multiTypeItem.getItemType();
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public void registerItemProvider() {
        this.mProviderDelegate.registerProvider(new RecommendItemProvider());
        this.mProviderDelegate.registerProvider(new NewItemProvider(3));
        this.mProviderDelegate.registerProvider(new NewItemProvider());
        this.mProviderDelegate.registerProvider(new TitleItemProvider());
        this.mProviderDelegate.registerProvider(new GameItemProvider());
        this.mProviderDelegate.registerProvider(new UpItemProvider(this.listener));
        this.mProviderDelegate.registerProvider(new UpBannerItemProvider());
        this.mProviderDelegate.registerProvider(new UpAdProvider());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.seven.movie.home.mvp.ui.adapter.MultiTypeItemAdapter.1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    int spanCount = gridLayoutManager.getSpanCount();
                    if (1 == MultiTypeItemAdapter.this.getItem(i).getItemType() && MultiTypeItemAdapter.this.getItem(i).isGroupFirstItem()) {
                        return spanCount / 1;
                    }
                    if (1 == MultiTypeItemAdapter.this.getItem(i).getItemType()) {
                        return spanCount / 3;
                    }
                    if (MultiTypeItemAdapter.this.getItem(i).getItemType() == 2 || MultiTypeItemAdapter.this.getItem(i).getItemType() == 3) {
                        return spanCount / 2;
                    }
                    if (99999 == MultiTypeItemAdapter.this.getItem(i).getItemType()) {
                        return spanCount / 1;
                    }
                    if (11 == MultiTypeItemAdapter.this.getItem(i).getItemType()) {
                        return spanCount / 3;
                    }
                    return (21 == MultiTypeItemAdapter.this.getItem(i).getItemType() || 22 == MultiTypeItemAdapter.this.getItem(i).getItemType() || 23 == MultiTypeItemAdapter.this.getItem(i).getItemType()) ? spanCount / 1 : spanCount;
                }
            });
        }
    }
}
