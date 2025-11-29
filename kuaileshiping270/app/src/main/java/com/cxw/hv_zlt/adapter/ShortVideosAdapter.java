package com.cxw.hv_zlt.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.video.JZMediaSecretIjk;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.bean.RecShortVideosEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes6.dex */
public final class ShortVideosAdapter extends BaseQuickAdapter<RecShortVideosEntity.C1037T, BaseViewHolder> {
    public ShortVideosAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ShortVideosAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.zlt_item_short_videos_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, RecShortVideosEntity.C1037T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        TikTokPlayer tikTokPlayer = (TikTokPlayer) baseViewHolder.getView(R$id.vod);
        tikTokPlayer.setUp(t.getEncryption_video_url(), "", 0, JZMediaSecretIjk.class);
        RequestManager with = Glide.with(tikTokPlayer.getContext());
        with.load("Zlt" + t.getImg()).into(tikTokPlayer.posterImageView);
        BaseViewHolder text = baseViewHolder.setText(R$id.vod_title, t.getTitle());
        int i = R$id.nick_name;
        text.setText(i, '@' + t.getName());
        RequestManager with2 = Glide.with(OooOOo());
        with2.load("Zlt" + t.getImg()).into((ImageView) baseViewHolder.getView(R$id.f1068ci));
    }

    public ShortVideosAdapter(int i) {
        super(i, null, 2, null);
        OooO0OO(R$id.f1068ci);
    }
}
