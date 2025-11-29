package com.google.android.exoplayer2.util;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.bean.Album;
import com.cxw.hv_zlt.p027ui.activity.HotRankAlbumDetailActivity;

/* renamed from: com.google.android.exoplayer2.util.l6 */
/* loaded from: classes6.dex */
public final class C1595l6 extends ooooO000<Album> {
    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, Album album) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(album, "data");
        Glide.with(OooO0oo()).load(album.getAlbum().get(0).getThumb()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.zlt_find_item_binder_pic_layout;
    }

    /* renamed from: OooOo0O */
    public void OooOO0o(BaseViewHolder baseViewHolder, View view, Album album, int i) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(view, "view");
        C1907tw.OooO0o0(album, "data");
        super.OooOO0o(baseViewHolder, view, album, i);
        OooO0oo().startActivity(new Intent(OooO0oo(), HotRankAlbumDetailActivity.class));
    }
}
