package com.cxw.hv_khsp.adapter;

import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.video.JZMediaHlsExo;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_khsp.R$id;
import com.cxw.hv_khsp.R$layout;
import com.cxw.hv_khsp.bean.PageEntity;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1519j1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class ShortVideoAdapter extends BaseQuickAdapter<PageEntity.Record, BaseViewHolder> {
    public ShortVideoAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ShortVideoAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.khsp_item_short_video_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, PageEntity.Record record) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(record, "item");
        TikTokPlayer tikTokPlayer = (TikTokPlayer) baseViewHolder.getView(R$id.video);
        tikTokPlayer.setUp(C1766py.OooOOOO(record.getUrl(), C1519j1.OooO00o.OooO00o(record.getUrl()), C1450h1.OooO0Oo(C1450h1.OooO0O0, "KhSpM3u8Url", null, 2, null), false, 4, null), record.getTitle(), 0, JZMediaHlsExo.class);
        Glide.with(tikTokPlayer.getContext()).load(record.getCover()).into(tikTokPlayer.posterImageView);
    }

    public ShortVideoAdapter(int i) {
        super(i, null, 2, null);
    }
}
