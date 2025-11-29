package com.limit.cache.adapter;

import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.HotChannel;
import com.p490wr.p491xf0493707.R;

/* loaded from: classes.dex */
public class ChannelSpecialAdapter extends BaseQuickAdapter<HotChannel, BaseViewHolder> {
    public ChannelSpecialAdapter() {
        super((int) R.layout.item_channel_special);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, HotChannel hotChannel) {
        ComponentCallbacks2C3509c.m15083u(ApplicationC5437b.f23061h).mo8357x(hotChannel.getIcon()).mo8406d().mo8397h().m14929B0((ImageView) baseViewHolder.getView(R.id.iv_type));
        baseViewHolder.setText(R.id.tx_type, hotChannel.getTitle());
    }
}
