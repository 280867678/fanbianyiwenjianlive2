package com.one.cucumber.adapter.square.child;

import android.support.annotation.AbstractC0208af;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.ShortVideoBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;

/* loaded from: classes4.dex */
public class HotShortVideoChildAdapter extends QuickListRecyclerAdapter<ShortVideoBean> {
    public HotShortVideoChildAdapter() {
        super(C8607R.C8611layout.item_square_hot_short_video_child);
    }

    @Override // com.one.cucumber.recycler.QuickListRecyclerAdapter
    @AbstractC0208af
    /* renamed from: a */
    public RecyclerViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        RecyclerViewHolder a = super.onCreateViewHolder(viewGroup, i);
        ImageView imageView = (ImageView) a.m40604d(C8607R.C8610id.iv_cover);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = (int) (viewGroup.getContext().getResources().getDisplayMetrics().widthPixels * 0.27f);
        imageView.setLayoutParams(layoutParams);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, ShortVideoBean shortVideoBean) {
        C8930b.m41333c((ImageView) recyclerViewHolder.m40604d(C8607R.C8610id.iv_cover), shortVideoBean.getCover());
        ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_like_count)).setText(String.valueOf(shortVideoBean.getFavorCnt()));
        ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_desc)).setText(shortVideoBean.getMovName());
    }

    @Override // com.one.cucumber.recycler.ListRecyclerAdapter, android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return Math.min(5, super.getItemCount());
    }
}
