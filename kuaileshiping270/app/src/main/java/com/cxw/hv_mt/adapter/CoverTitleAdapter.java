package com.cxw.hv_mt.adapter;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mt.R$id;
import com.cxw.hv_mt.R$layout;
import com.cxw.hv_mt.R$mipmap;
import com.cxw.hv_mt.bean.CoverTitleEntity;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes5.dex */
public final class CoverTitleAdapter extends BaseQuickAdapter<CoverTitleEntity, BaseViewHolder> {
    public int OooOoOO;

    public CoverTitleAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ CoverTitleAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mt_item_cover_title_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, CoverTitleEntity coverTitleEntity) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(coverTitleEntity, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.thumb);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.height = C1257bp.OooO0O0(this.OooOoOO);
        C2122zs zsVar = C2122zs.OooO00o;
        imageView.setLayoutParams(layoutParams);
        baseViewHolder.setText(R$id.title, coverTitleEntity.getTitle());
        RequestManager with = Glide.with(OooOOo());
        with.load("Mt" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "MtImgUrl", null, 2, null) + WebvttCueParser.CHAR_SLASH + coverTitleEntity.getCoverImg().get(0)).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(R$mipmap.mt_ic_default_cover)).into(imageView);
    }

    public final void Ooooooo(int i) {
        this.OooOoOO = i;
    }

    public CoverTitleAdapter(int i) {
        super(i, null, 2, null);
        this.OooOoOO = 200;
    }
}
