package com.cxw.hv_zlt.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.bean.FindEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes6.dex */
public final class FindActressAdapter extends BaseQuickAdapter<FindEntity.OriGod, BaseViewHolder> {
    public FindActressAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ FindActressAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.zlt_item_actress_list_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, FindEntity.OriGod oriGod) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(oriGod, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("Zlt" + oriGod.getAuthor_img()).into((ImageView) baseViewHolder.getView(R$id.author_img));
        BaseViewHolder text = baseViewHolder.setText(R$id.author_name, oriGod.getAuthor_name());
        int i = R$id.vod_count;
        text.setText(i, oriGod.getVideo_num() + "\n作品数量");
    }

    public FindActressAdapter(int i) {
        super(i, null, 2, null);
        OooO0OO(R$id.head_img);
    }
}
