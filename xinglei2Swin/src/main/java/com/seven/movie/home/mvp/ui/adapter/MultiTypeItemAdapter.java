package com.seven.movie.home.mvp.ui.adapter;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.mvp.listener.UpPlayerOperaListener;
import com.seven.movie.home.mvp.ui.adapter.oldmulti.MultiTypeItemHelper;
import java.util.ArrayList;

public class MultiTypeItemAdapter extends MultipleItemRvAdapter<MultiTypeItem, HLWBaseViewHolder> {
    UpPlayerOperaListener listener = null;

    public MultiTypeItemAdapter() {
        super(new ArrayList());
        finishInitialize();
    }

    public MultiTypeItemAdapter(UpPlayerOperaListener upPlayerOperaListener) {
        super(new ArrayList());
        this.listener = upPlayerOperaListener;
        finishInitialize();
    }

    public RecyclerView getRecyclerView() {
        return super.getRecyclerView();
    }

    public int getItemViewType(int i) {
        return super.getItemViewType(i);
    }

    protected int getViewType(MultiTypeItem multiTypeItem) {
        return multiTypeItem.getItemType();
    }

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

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView = recyclerView.getLayoutManager();
        if (recyclerView instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView;
            gridLayoutManager.setSpanSizeLookup(new SpanSizeLookup() {
                public int getSpanSize(int i) {
                    int spanCount = gridLayoutManager.getSpanCount();
                    if (1 == ((MultiTypeItem) MultiTypeItemAdapter.this.getItem(i)).getItemType() && ((MultiTypeItem) MultiTypeItemAdapter.this.getItem(i)).isGroupFirstItem()) {
                        return spanCount / 1;
                    }
                    if (1 == ((MultiTypeItem) MultiTypeItemAdapter.this.getItem(i)).getItemType()) {
                        return spanCount / 3;
                    }
                    if (((MultiTypeItem) MultiTypeItemAdapter.this.getItem(i)).getItemType() != 2) {
                        if (((MultiTypeItem) MultiTypeItemAdapter.this.getItem(i)).getItemType() != 3) {
                            if (MultiTypeItemHelper.ITEM_TYPE_BASE_TITLE == ((MultiTypeItem) MultiTypeItemAdapter.this.getItem(i)).getItemType()) {
                                return spanCount / 1;
                            }
                            if (11 == ((MultiTypeItem) MultiTypeItemAdapter.this.getItem(i)).getItemType()) {
                                return spanCount / 3;
                            }
                            if (!(21 == ((MultiTypeItem) MultiTypeItemAdapter.this.getItem(i)).getItemType() || 22 == ((MultiTypeItem) MultiTypeItemAdapter.this.getItem(i)).getItemType())) {
                                if (23 != ((MultiTypeItem) MultiTypeItemAdapter.this.getItem(i)).getItemType()) {
                                    return spanCount;
                                }
                            }
                            return spanCount / 1;
                        }
                    }
                    return spanCount / 2;
                }
            });
        }
    }
}
