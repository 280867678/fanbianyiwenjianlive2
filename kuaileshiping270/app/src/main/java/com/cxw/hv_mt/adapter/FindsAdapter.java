package com.cxw.hv_mt.adapter;

import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.video.PlayVideo;
import com.cxw.comment.video.PropertyJZMediaExo;
import com.cxw.hv_mt.R$id;
import com.cxw.hv_mt.R$layout;
import com.cxw.hv_mt.R$mipmap;
import com.cxw.hv_mt.bean.PageEntity;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class FindsAdapter extends BaseQuickAdapter<PageEntity.Data, BaseViewHolder> {
    public FindsAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ FindsAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mt_item_finds_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, PageEntity.Data data) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(data, "item");
        baseViewHolder.setText(R$id.vod_title, data.getTitle());
        PlayVideo playVideo = (PlayVideo) baseViewHolder.getView(R$id.player);
        playVideo.setUp("https://mtapp.mtaoi.me/api/m3u8/decode/brush?path=" + data.getVideoUrl(), "", 0, PropertyJZMediaExo.class);
        RequestManager with = Glide.with(playVideo.getContext());
        with.load("Mt" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "MtImgUrl", null, 2, null) + WebvttCueParser.CHAR_SLASH + data.getCoverImg().get(0)).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(R$mipmap.mt_ic_default_cover)).into(playVideo.posterImageView);
    }

    public FindsAdapter(int i) {
        super(i, null, 2, null);
    }
}
