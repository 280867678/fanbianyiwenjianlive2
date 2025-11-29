package com.cxw.hv_yxfm.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_yxfm.R$id;
import com.cxw.hv_yxfm.R$layout;
import com.cxw.hv_yxfm.bean.TypeListEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes7.dex */
public final class BaseRadioAdapter extends BaseQuickAdapter<TypeListEntity.C1034T, BaseViewHolder> {
    public BaseRadioAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ BaseRadioAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.yxfm_item_base_radio_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, TypeListEntity.C1034T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        BaseViewHolder text = baseViewHolder.setText(R$id.title, t.getName());
        int i = R$id.author_name;
        BaseViewHolder text2 = text.setText(i, "声优: " + t.getHost_name());
        int i2 = R$id.episodes;
        text2.setText(i2, "集数: " + t.getRadio_count() + (char) 38598);
        Glide.with(OooOOo()).load(t.getCover_img()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public BaseRadioAdapter(int i) {
        super(i, null, 2, null);
    }
}
