package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p018ui.adapter.SearchAllAnchorAdapter;
import com.slzhibo.library.p018ui.view.divider.RVDividerRecommendSearchGrid;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.headview.SearchAllHeadView */
/* loaded from: classes2.dex */
public class SearchAllHeadView extends LinearLayout {

    /* renamed from: b */
    public LinearLayout f7962b;

    /* renamed from: c */
    public LinearLayout f7963c;

    /* renamed from: d */
    public RecyclerView f7964d;

    /* renamed from: e */
    public SearchAllAnchorAdapter f7965e;

    /* renamed from: f */
    public AbstractC2820b f7966f;

    /* renamed from: com.slzhibo.library.ui.view.headview.SearchAllHeadView$a */
    /* loaded from: classes2.dex */
    public class C2819a implements BaseQuickAdapter.OnItemClickListener {
        public C2819a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            if (SearchAllHeadView.this.f7966f != null) {
                SearchAllHeadView.this.f7966f.mo4289a((AnchorEntity) baseQuickAdapter.getItem(i), i);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.headview.SearchAllHeadView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2820b {
        /* renamed from: a */
        void mo4289a(AnchorEntity anchorEntity, int i);
    }

    public SearchAllHeadView(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public final void m14473b() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_head_view_search_all, this);
        this.f7964d = (RecyclerView) findViewById(R$id.recycler_view);
        this.f7963c = (LinearLayout) findViewById(R$id.ll_live_bg);
        this.f7962b = (LinearLayout) findViewById(R$id.ll_anchor_bg);
        m14476a();
    }

    /* renamed from: c */
    public boolean m14472c() {
        SearchAllAnchorAdapter searchAllAnchorAdapter = this.f7965e;
        return searchAllAnchorAdapter != null && searchAllAnchorAdapter.getData().size() > 0;
    }

    public AbstractC2820b getAnchorItemClickListener() {
        return this.f7966f;
    }

    public void setAnchorItemClickListener(AbstractC2820b bVar) {
        this.f7966f = bVar;
    }

    public void setHideAnchorBg(boolean z) {
        int i = 8;
        this.f7962b.setVisibility(z ? 8 : 0);
        RecyclerView recyclerView = this.f7964d;
        if (!z) {
            i = 0;
        }
        recyclerView.setVisibility(i);
    }

    public void setHideLiveBg(boolean z) {
        this.f7963c.setVisibility(z ? 4 : 0);
    }

    public SearchAllHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m14476a() {
        this.f7964d.setLayoutManager(new GridLayoutManager(getContext(), 3));
        this.f7964d.addItemDecoration(new RVDividerRecommendSearchGrid(getContext(), R$color.fq_colorWhite));
        this.f7965e = new SearchAllAnchorAdapter(R$layout.fq_item_list_search_anchor);
        this.f7964d.setAdapter(this.f7965e);
        this.f7965e.bindToRecyclerView(this.f7964d);
        this.f7965e.setOnItemClickListener(new C2819a());
    }

    public SearchAllHeadView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14473b();
    }

    /* renamed from: a */
    public void m14474a(List<AnchorEntity> list, String str) {
        this.f7965e.m16899a(str);
        if (list.size() > 3) {
            this.f7965e.setNewData(list.subList(0, 3));
        } else {
            this.f7965e.setNewData(list);
        }
    }
}
