package com.cxw.hv_zy.adapter;

import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.video.PlayVideo;
import com.cxw.comment.video.PropertyJZMediaExo;
import com.cxw.hv_zy.R$id;
import com.cxw.hv_zy.R$layout;
import com.cxw.hv_zy.bean.Video;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes6.dex */
public final class FilmAdapter extends BaseQuickAdapter<Video, BaseViewHolder> {
    public FilmAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ FilmAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.zy_item_videos_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, Video video) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(video, "item");
        baseViewHolder.setText(R$id.name, video.getTitle());
        PlayVideo playVideo = (PlayVideo) baseViewHolder.getView(R$id.video);
        playVideo.setUp("https://avapp.clapia.me/api/m3u8/decode/brush?path=" + video.getVideoUrl(), "", 0, PropertyJZMediaExo.class);
        RequestManager with = Glide.with(playVideo.getContext());
        with.load("Mt" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "ZYImgUrl", null, 2, null) + WebvttCueParser.CHAR_SLASH + video.getCoverImg().get(0)).into(playVideo.posterImageView);
    }

    public FilmAdapter(int i) {
        super(i, null, 2, null);
    }
}
