package com.google.android.exoplayer2.util;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.bean.HotRankSectionToolbarEntity;
import com.cxw.hv_zlt.p027ui.activity.HotRankTopicMoreActivity;

/* renamed from: com.google.android.exoplayer2.util.m6 */
/* loaded from: classes6.dex */
public final class C1630m6 extends ooooO000<HotRankSectionToolbarEntity> {
    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, HotRankSectionToolbarEntity hotRankSectionToolbarEntity) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(hotRankSectionToolbarEntity, "data");
        baseViewHolder.setText(R$id.title, hotRankSectionToolbarEntity.getTitle()).setGone(R$id.more, !C1907tw.OooO00o(hotRankSectionToolbarEntity.getTitle(), "发现精彩"));
        Glide.with(OooO0oo()).load(Integer.valueOf(hotRankSectionToolbarEntity.getIcon())).into((ImageView) baseViewHolder.getView(R$id.icon));
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.zlt_hot_rank_item_binder_title_layout;
    }

    /* renamed from: OooOo0O */
    public void OooOO0o(BaseViewHolder baseViewHolder, View view, HotRankSectionToolbarEntity hotRankSectionToolbarEntity, int i) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(view, "view");
        C1907tw.OooO0o0(hotRankSectionToolbarEntity, "data");
        super.OooOO0o(baseViewHolder, view, hotRankSectionToolbarEntity, i);
        if (C1907tw.OooO00o(hotRankSectionToolbarEntity.getTitle(), "发现精彩")) {
            OooO0oo().startActivity(new Intent(OooO0oo(), HotRankTopicMoreActivity.class));
        }
    }
}
