package com.one.cucumber.adapter;

import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.CreativeCenterRankBean;
import com.one.cucumber.entity.CreativeCenterRankItemBean;
import com.one.cucumber.p292ui.create.CreativeRankListActivity;
import com.one.cucumber.recycler.ListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import java.util.Collection;

/* loaded from: classes4.dex */
public class CreativeRankAdapter extends ListRecyclerAdapter<CreativeCenterRankBean, C8689a> {
    @AbstractC0208af
    /* renamed from: a */
    public C8689a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        return new C8689a(viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo38040a(@AbstractC0208af C8689a aVar, int i, CreativeCenterRankBean creativeCenterRankBean) {
        aVar.m41888a(i, creativeCenterRankBean);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.CreativeRankAdapter$a */
    /* loaded from: classes4.dex */
    public static class C8689a extends RecyclerViewHolder {

        /* renamed from: a */
        private LinearLayout f28128a = (LinearLayout) m40604d(C8607R.C8610id.layout_title);

        /* renamed from: b */
        private TextView f28129b = (TextView) m40604d(C8607R.C8610id.tv_title);

        /* renamed from: c */
        private RecyclerView f28130c = (RecyclerView) m40604d(C8607R.C8610id.recycler_list);

        /* renamed from: d */
        private CreativeRankListAdapter f28131d = new CreativeRankListAdapter() { // from class: com.one.cucumber.adapter.CreativeRankAdapter.a.2
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter, android.support.p022v7.widget.RecyclerView.Adapter
            public int getItemCount() {
                return 3;
            }

            /* renamed from: a */
            public CreativeCenterRankItemBean mo40616b(int i) {
                if (i < m40617b()) {
                    return (CreativeCenterRankItemBean) super.mo40616b(i);
                }
                return new CreativeCenterRankItemBean();
            }
        };

        public C8689a(@AbstractC0208af ViewGroup viewGroup) {
            super(viewGroup, C8607R.C8611layout.item_creative_center_rank);
            this.f28130c.setLayoutManager(new LinearLayoutManager(m40605b(), 1, false));
            this.f28130c.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.adapter.CreativeRankAdapter.a.1

                /* renamed from: b */
                private final int f28133b;

                {
                    this.f28133b = C8689a.this.m40607a().getDimensionPixelOffset(C8607R.dimen.dp_10);
                }

                @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                    int i = this.f28133b;
                    rect.top = i;
                    rect.bottom = i;
                }
            });
            this.f28130c.setAdapter(this.f28131d);
            LinearLayout linearLayout = (LinearLayout) m40604d(C8607R.C8610id.layout_item);
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.width = (int) (m40607a().getDisplayMetrics().widthPixels * 0.8f);
            linearLayout.setLayoutParams(layoutParams);
        }

        /* renamed from: a */
        public void m41888a(int i, final CreativeCenterRankBean creativeCenterRankBean) {
            this.f28128a.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.adapter.CreativeRankAdapter.a.3
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    CreativeRankListActivity.m39961a(C8689a.this.m40605b(), creativeCenterRankBean.getType(), creativeCenterRankBean.getList());
                }
            });
            int type = creativeCenterRankBean.getType();
            if (type == 1) {
                this.f28129b.setText(C8607R.string.creative_center_rank2);
            } else if (type == 2) {
                this.f28129b.setText(C8607R.string.creative_center_rank3);
            } else if (type != 3) {
                this.f28129b.setText(C8607R.string.creative_center_rank1);
            } else {
                this.f28129b.setText(C8607R.string.creative_center_rank4);
            }
            this.f28131d.m41885c(creativeCenterRankBean.getType());
            this.f28131d.mo40618a((Collection) creativeCenterRankBean.getList());
        }
    }
}
