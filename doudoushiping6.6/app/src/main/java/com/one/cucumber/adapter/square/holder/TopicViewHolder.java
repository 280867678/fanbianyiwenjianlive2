package com.one.cucumber.adapter.square.holder;

import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.square.child.TopicChildAdapter;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.p292ui.mine.TopicListActivity;
import com.one.cucumber.p292ui.topic.TopicDetailsActivity;
import com.one.cucumber.recycler.ListRecyclerAdapter;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import java.util.Collection;

/* loaded from: classes4.dex */
public class TopicViewHolder extends BaseSquareViewHolder {

    /* renamed from: a */
    private TopicChildAdapter f28711a = new TopicChildAdapter();

    @Override // com.one.cucumber.adapter.square.holder.BaseSquareViewHolder
    /* renamed from: a */
    public boolean mo41579a(SquareBean squareBean, Object obj, int i) {
        return false;
    }

    public TopicViewHolder(RecyclerView.Adapter<?> adapter, @AbstractC0208af final ViewGroup viewGroup) {
        super(adapter, viewGroup, C8607R.C8611layout.item_square_topic);
        RecyclerView recyclerView = (RecyclerView) m40604d(C8607R.C8610id.recycler_topic);
        recyclerView.setLayoutManager(new LinearLayoutManager(m40605b(), 0, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.adapter.square.holder.TopicViewHolder.1

            /* renamed from: c */
            private final int f28714c;

            {
                this.f28714c = viewGroup.getContext().getResources().getDimensionPixelOffset(C8607R.dimen.dp_10);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                rect.left = this.f28714c;
                if (recyclerView2.getChildAdapterPosition(view) == recyclerView2.getAdapter().getItemCount() - 1) {
                    rect.right = this.f28714c;
                }
            }
        });
        recyclerView.setAdapter(this.f28711a);
        this.f28711a.setOnItemClickListener(new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.adapter.square.holder.TopicViewHolder.2
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
                TopicDetailsActivity.m37940a(TopicViewHolder.this.m40605b(), TopicViewHolder.this.f28711a.mo40616b(i).getId());
            }
        });
    }

    @Override // com.one.cucumber.adapter.square.holder.BaseSquareViewHolder
    /* renamed from: a */
    public void mo41580a(SquareBean squareBean, int i) {
        this.f28711a.mo40618a((Collection) squareBean.getData());
        m40604d(C8607R.C8610id.tv_title).setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.adapter.square.holder.TopicViewHolder.3
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                TopicListActivity.m38812b(TopicViewHolder.this.m40605b());
            }
        });
    }
}
