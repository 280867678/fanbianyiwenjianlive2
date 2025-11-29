package com.one.cucumber.adapter.square.holder;

import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.square.child.HotShortVideoChildAdapter;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.ShortVideoBean;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.p292ui.main.MainActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recycler.ListRecyclerAdapter;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes4.dex */
public class HotShortVideoViewHolder extends BaseSquareViewHolder {

    /* renamed from: a */
    private HotShortVideoChildAdapter f28668a = new HotShortVideoChildAdapter();

    @Override // com.one.cucumber.adapter.square.holder.BaseSquareViewHolder
    /* renamed from: a */
    public boolean mo41579a(SquareBean squareBean, Object obj, int i) {
        return false;
    }

    public HotShortVideoViewHolder(RecyclerView.Adapter<?> adapter, @AbstractC0208af final ViewGroup viewGroup) {
        super(adapter, viewGroup, C8607R.C8611layout.item_square_hot_short_video);
        RecyclerView recyclerView = (RecyclerView) m40604d(C8607R.C8610id.recycler_short_video);
        recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext(), 0, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.adapter.square.holder.HotShortVideoViewHolder.1

            /* renamed from: c */
            private final int f28671c;

            {
                this.f28671c = viewGroup.getContext().getResources().getDimensionPixelOffset(C8607R.dimen.dp_10);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                rect.left = this.f28671c;
                if (recyclerView2.getChildAdapterPosition(view) == recyclerView2.getAdapter().getItemCount() - 1) {
                    rect.right = this.f28671c;
                }
            }
        });
        recyclerView.setAdapter(this.f28668a);
        this.f28668a.setOnItemClickListener(new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.adapter.square.holder.HotShortVideoViewHolder.2
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
                ArrayList arrayList = new ArrayList();
                for (ShortVideoBean shortVideoBean : HotShortVideoViewHolder.this.f28668a.m40612c()) {
                    MyVideoBean myVideoBean = new MyVideoBean();
                    AddressBean addressBean = new AddressBean();
                    addressBean.set_$480P(shortVideoBean.getVideo());
                    myVideoBean.setAddress(addressBean);
                    myVideoBean.setUploadInviteCode(shortVideoBean.getInviteCode());
                    myVideoBean.setCover(shortVideoBean.getCover());
                    myVideoBean.setMovDesc(shortVideoBean.getMovDesc());
                    myVideoBean.setTag(shortVideoBean.getTag());
                    myVideoBean.setMovName(shortVideoBean.getMovName());
                    myVideoBean.setMovId(shortVideoBean.getId());
                    myVideoBean.setFavorCnt(shortVideoBean.getFavorCnt());
                    myVideoBean.setCommentCnt(shortVideoBean.getCommentCnt());
                    arrayList.add(myVideoBean);
                }
                ShortVideoSecondLevelActivity.m37395a(view.getContext(), "", arrayList, i, true, 1, (MyVideoBean) arrayList.get(i), 1, false);
            }
        });
    }

    @Override // com.one.cucumber.adapter.square.holder.BaseSquareViewHolder
    /* renamed from: a */
    public void mo41580a(SquareBean squareBean, int i) {
        this.f28668a.mo40618a((Collection) squareBean.getData());
        m40604d(C8607R.C8610id.tv_title).setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.adapter.square.holder.HotShortVideoViewHolder.3
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                MainActivity.m39413b(HotShortVideoViewHolder.this.m40605b(), 100);
            }
        });
    }
}
