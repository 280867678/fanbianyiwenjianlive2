package com.cxw.hv_km.adapter;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_km.R$id;
import com.cxw.hv_km.R$layout;
import com.cxw.hv_km.R$mipmap;
import com.cxw.hv_km.bean.VideosEntity;
import com.google.android.exoplayer2.util.C1448h;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class VideosAdapter extends BaseQuickAdapter<VideosEntity.C1004T, BaseViewHolder> {
    public VideosAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ VideosAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.km_item_video_list_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, VideosEntity.C1004T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.thumb);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        float OooO0OO = (C1448h.OooO0OO(OooOOo()) / 2.0f) - C1448h.OooO00o(OooOOo(), 2);
        int parseInt = Integer.parseInt(t.getMv_play_width());
        int parseInt2 = Integer.parseInt(t.getMv_play_height());
        if (parseInt2 / parseInt >= 1) {
            layoutParams.height = (int) ((OooO0OO * 4) / 3);
        } else {
            layoutParams.height = parseInt2;
        }
        imageView.setLayoutParams(layoutParams);
        Glide.with(OooOOo()).load(t.getMv_img_url()).override(layoutParams.width, layoutParams.height).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(R$mipmap.km_ic_logo)).into(imageView);
    }

    public VideosAdapter(int i) {
        super(i, null, 2, null);
    }
}
