package com.cxw.hv_khsp.adapter;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_khsp.R$id;
import com.cxw.hv_khsp.R$layout;
import com.cxw.hv_khsp.bean.ChannelEntity;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes4.dex */
public final class ChannelAdapter extends BaseQuickAdapter<ChannelEntity.ChannelEntityItem, BaseViewHolder> {
    public ChannelAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ChannelAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.khsp_item_cover_title_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ChannelEntity.ChannelEntityItem channelEntityItem) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(channelEntityItem, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.thumb);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.height = C1257bp.OooO0O0(94);
        C2122zs zsVar = C2122zs.OooO00o;
        imageView.setLayoutParams(layoutParams);
        Glide.with(OooOOo()).load(channelEntityItem.getImage()).into(imageView);
        baseViewHolder.setText(R$id.title, channelEntityItem.getChannelName());
    }

    public ChannelAdapter(int i) {
        super(i, null, 2, null);
    }
}
