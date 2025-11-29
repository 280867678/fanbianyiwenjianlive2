package com.cxw.hv_lf.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_lf.R$id;
import com.cxw.hv_lf.R$layout;
import com.cxw.hv_lf.bean.LfEntity;
import com.google.android.exoplayer2.util.C1555k1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1801qy;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class ActorAdapter extends BaseQuickAdapter<LfEntity.ActorInfoItem, BaseViewHolder> {
    public ActorAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActorAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.lf_item_actor_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, LfEntity.ActorInfoItem actorInfoItem) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(actorInfoItem, "item");
        baseViewHolder.setText(R$id.title, actorInfoItem.getTitle()).setText(R$id.desc, actorInfoItem.getDescd()).setText(R$id.city, actorInfoItem.getAddress().length() == 0 ? "暂无详细地址" : actorInfoItem.getAddress()).setText(R$id.time, C1555k1.OooO00o.OooO00o(actorInfoItem.getCreatedTime(), "yyyy-MM-dd"));
        RequestManager with = Glide.with(OooOOo());
        with.load(actorInfoItem.getPhotoUrl() + ((String) C1801qy.OoooO0(actorInfoItem.getPhoto(), new String[]{","}, false, 0, 6, null).get(0))).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public ActorAdapter(int i) {
        super(i, null, 2, null);
        OooO0OO(R$id.thumb);
    }
}
