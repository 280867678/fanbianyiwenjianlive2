package com.cxw.hv_hjt.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_hjt.R$id;
import com.cxw.hv_hjt.R$layout;
import com.cxw.hv_hjt.bean.ActorEntity;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class ActorAdapter extends BaseQuickAdapter<ActorEntity.Info, BaseViewHolder> {
    public ActorAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActorAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.hjt_item_actor_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ActorEntity.Info info) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(info, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("Hjt" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "HjtImgUrl", null, 2, null) + info.getLogo()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        int i = R$id.info;
        baseViewHolder.setText(i, info.getNickName() + "\n年龄:" + info.getAge() + "\n地址:" + info.getCityName() + "\n服务项目:" + info.getInfo());
    }

    public ActorAdapter(int i) {
        super(i, null, 2, null);
    }
}
