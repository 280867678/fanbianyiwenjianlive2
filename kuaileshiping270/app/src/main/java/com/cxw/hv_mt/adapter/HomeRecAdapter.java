package com.cxw.hv_mt.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mt.R$id;
import com.cxw.hv_mt.R$mipmap;
import com.cxw.hv_mt.bean.HomeRecSection;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class HomeRecAdapter extends BaseSectionQuickAdapter<HomeRecSection, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeRecAdapter(int i, int i2, List<HomeRecSection> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, HomeRecSection homeRecSection) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(homeRecSection, "item");
        baseViewHolder.setText(R$id.title, homeRecSection.getTitle());
        RequestManager with = Glide.with(OooOOo());
        with.load("Mt" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "MtImgUrl", null, 2, null) + WebvttCueParser.CHAR_SLASH + homeRecSection.getThumb()).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(R$mipmap.mt_ic_default_cover)).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, HomeRecSection homeRecSection) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(homeRecSection, "item");
        baseViewHolder.setText(R$id.title, homeRecSection.getStationName());
    }
}
