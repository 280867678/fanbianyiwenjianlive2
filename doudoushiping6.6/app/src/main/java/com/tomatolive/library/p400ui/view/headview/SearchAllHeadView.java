package com.tomatolive.library.p400ui.view.headview;

import android.content.Context;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.p400ui.adapter.SearchAllAnchorAdapter;
import com.tomatolive.library.p400ui.view.divider.RVDividerRecommendSearchGrid;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.view.headview.SearchAllHeadView */
/* loaded from: classes5.dex */
public class SearchAllHeadView extends LinearLayout {
    private SearchAllAnchorAdapter adapter;
    private AnchorItemClickListener anchorItemClickListener;
    private LinearLayout llAnchorBg;
    private LinearLayout llLiveBg;
    private RecyclerView recyclerView;

    /* renamed from: com.tomatolive.library.ui.view.headview.SearchAllHeadView$AnchorItemClickListener */
    /* loaded from: classes5.dex */
    public interface AnchorItemClickListener {
        void onAnchorItemClickListener(AnchorEntity anchorEntity, int i);
    }

    public SearchAllHeadView(Context context) {
        this(context, null);
    }

    public SearchAllHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SearchAllHeadView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    private void initView() {
        inflate(getContext(), C14375R.C14379layout.fq_layout_head_view_search_all, this);
        this.recyclerView = (RecyclerView) findViewById(C14375R.C14378id.recycler_view);
        this.llLiveBg = (LinearLayout) findViewById(C14375R.C14378id.ll_live_bg);
        this.llAnchorBg = (LinearLayout) findViewById(C14375R.C14378id.ll_anchor_bg);
        initAdapter();
    }

    private void initAdapter() {
        this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        this.recyclerView.addItemDecoration(new RVDividerRecommendSearchGrid(getContext(), C14375R.color.fq_colorWhite));
        this.adapter = new SearchAllAnchorAdapter(C14375R.C14379layout.fq_item_list_search_anchor);
        this.recyclerView.setAdapter(this.adapter);
        this.adapter.bindToRecyclerView(this.recyclerView);
        this.adapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.tomatolive.library.ui.view.headview.SearchAllHeadView.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (SearchAllHeadView.this.anchorItemClickListener != null) {
                    SearchAllHeadView.this.anchorItemClickListener.onAnchorItemClickListener((AnchorEntity) baseQuickAdapter.getItem(i), i);
                }
            }
        });
    }

    public void initData(List<AnchorEntity> list, String str) {
        this.adapter.setKeyword(str);
        if (list.size() > 3) {
            this.adapter.setNewData(list.subList(0, 3));
        } else {
            this.adapter.setNewData(list);
        }
    }

    public void setHideLiveBg(boolean z) {
        this.llLiveBg.setVisibility(z ? 4 : 0);
    }

    public void setHideAnchorBg(boolean z) {
        int i = 8;
        this.llAnchorBg.setVisibility(z ? 8 : 0);
        RecyclerView recyclerView = this.recyclerView;
        if (!z) {
            i = 0;
        }
        recyclerView.setVisibility(i);
    }

    public boolean isAnchorListData() {
        SearchAllAnchorAdapter searchAllAnchorAdapter = this.adapter;
        return searchAllAnchorAdapter != null && searchAllAnchorAdapter.getData().size() > 0;
    }

    public AnchorItemClickListener getAnchorItemClickListener() {
        return this.anchorItemClickListener;
    }

    public void setAnchorItemClickListener(AnchorItemClickListener anchorItemClickListener) {
        this.anchorItemClickListener = anchorItemClickListener;
    }
}
