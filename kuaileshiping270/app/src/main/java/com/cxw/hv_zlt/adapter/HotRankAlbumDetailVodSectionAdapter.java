package com.cxw.hv_zlt.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.bean.HotRankAlbumSection;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class HotRankAlbumDetailVodSectionAdapter extends BaseSectionQuickAdapter<HotRankAlbumSection, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotRankAlbumDetailVodSectionAdapter(int i, int i2, List<HotRankAlbumSection> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, HotRankAlbumSection hotRankAlbumSection) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(hotRankAlbumSection, "item");
        baseViewHolder.setText(R$id.title, hotRankAlbumSection.getVodName());
        RequestManager with = Glide.with(OooOOo());
        with.load("Zlt" + hotRankAlbumSection.getCoverImg()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, HotRankAlbumSection hotRankAlbumSection) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(hotRankAlbumSection, "item");
        baseViewHolder.setText(R$id.title, hotRankAlbumSection.getTitle());
    }
}
