package com.seven.movie.commonres.adapter;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import java.util.List;

/* loaded from: classes10.dex */
public class FilterClassificationVertcalAdapter extends BaseQuickAdapter<List<SearchTypep>, BaseViewHolder> {
    FilterClassificationHorizontalAdapter mFilterClassificationHorizontalAdapter;
    RecyclerView.LayoutManager mLayoutManager;
    OnItemChildClickListener onItemFilterClickListener;

    /* loaded from: classes10.dex */
    public interface OnItemChildClickListener {
        void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i, int i2);
    }

    public FilterClassificationVertcalAdapter() {
        super(C4053R.C4060layout.item_filter_vertical_classifcation);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(final BaseViewHolder baseViewHolder, List<SearchTypep> list) {
        this.mLayoutManager = new LinearLayoutManager(this.mContext);
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(C4053R.C4058id.item_rv_list);
        recyclerView.setLayoutManager(this.mLayoutManager);
        this.mFilterClassificationHorizontalAdapter = new FilterClassificationHorizontalAdapter(2);
        recyclerView.setAdapter(this.mFilterClassificationHorizontalAdapter);
        this.mFilterClassificationHorizontalAdapter.setNewData(list);
        this.mFilterClassificationHorizontalAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.commonres.adapter.FilterClassificationVertcalAdapter.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                OnItemChildClickListener onItemChildClickListener = FilterClassificationVertcalAdapter.this.onItemFilterClickListener;
                if (onItemChildClickListener != null) {
                    onItemChildClickListener.onItemChildClick(baseQuickAdapter, view, baseViewHolder.getLayoutPosition(), i);
                }
            }
        });
    }

    public void setOnItemFilterClickListener(OnItemChildClickListener onItemChildClickListener) {
        this.onItemFilterClickListener = onItemChildClickListener;
    }
}
