package com.cxw.hv_zy.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zy.R$id;
import com.cxw.hv_zy.R$layout;
import com.cxw.hv_zy.bean.ActressInfoEntity;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes6.dex */
public final class ActressInfoAdapter extends BaseQuickAdapter<ActressInfoEntity.AllContent, BaseViewHolder> {
    public ActressInfoAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActressInfoAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.zy_item_actress_info_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ActressInfoEntity.AllContent allContent) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(allContent, "item");
        baseViewHolder.setText(R$id.name, allContent.getContentName());
        RequestManager with = Glide.with(OooOOo());
        with.load("Mt" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "ZYImgUrl", null, 2, null) + WebvttCueParser.CHAR_SLASH + allContent.getHeadImg()).into((ImageView) baseViewHolder.getView(R$id.header_img));
    }

    public ActressInfoAdapter(int i) {
        super(i, null, 2, null);
    }
}
