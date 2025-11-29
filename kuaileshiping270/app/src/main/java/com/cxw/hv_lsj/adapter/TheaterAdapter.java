package com.cxw.hv_lsj.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_lsj.R$id;
import com.cxw.hv_lsj.R$mipmap;
import com.cxw.hv_lsj.bean.TheaterT;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOOo0000;
import java.util.List;

/* loaded from: classes4.dex */
public final class TheaterAdapter extends BaseSectionQuickAdapter<TheaterT, BaseViewHolder> implements oOOo0000 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterAdapter(int i, int i2, List<TheaterT> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, TheaterT theaterT) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(theaterT, "item");
        baseViewHolder.setText(R$id.title, theaterT.getTitle());
        RequestManager with = Glide.with(OooOOo());
        with.load("Lsj" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "LsjImgUrl", null, 2, null) + theaterT.getCoverImg()).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(R$mipmap.lsj_ic_default_cover_h)).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, TheaterT theaterT) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(theaterT, "item");
        baseViewHolder.setText(R$id.title, theaterT.getStationName());
    }
}
