package com.cxw.hv_lsj.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_lsj.R$id;
import com.cxw.hv_lsj.R$layout;
import com.cxw.hv_lsj.R$mipmap;
import com.cxw.hv_lsj.bean.UpActivityEntity;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class UpActivityAdapter extends BaseQuickAdapter<UpActivityEntity.Activity.Video, BaseViewHolder> {
    public UpActivityAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ UpActivityAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.lsj_item_up_activity_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, UpActivityEntity.Activity.Video video) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(video, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("Lsj" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "LsjImgUrl", null, 2, null) + video.getCoverImg().get(0)).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(R$mipmap.lsj_ic_default_cover_h)).into((ImageView) baseViewHolder.getView(R$id.thumb));
        baseViewHolder.setText(R$id.name, video.getNickName()).setText(R$id.title, video.getTitle());
    }

    public UpActivityAdapter(int i) {
        super(i, null, 2, null);
    }
}
