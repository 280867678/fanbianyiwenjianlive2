package com.cxw.hv_lf.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_lf.R$id;
import com.cxw.hv_lf.R$layout;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class ActorPicAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public String OooOoOO;

    public ActorPicAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActorPicAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.lf_item_actor_pic_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, String str) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(str, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load(this.OooOoOO + str).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public final void Ooooooo(String str) {
        C1907tw.OooO0o0(str, "photoUrl");
        this.OooOoOO = str;
    }

    public ActorPicAdapter(int i) {
        super(i, null, 2, null);
        this.OooOoOO = "";
    }
}
