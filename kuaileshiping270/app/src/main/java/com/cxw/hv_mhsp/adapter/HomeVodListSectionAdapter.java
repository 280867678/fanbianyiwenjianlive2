package com.cxw.hv_mhsp.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mhsp.R$id;
import com.cxw.hv_mhsp.bean.HomeVodListT;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes7.dex */
public final class HomeVodListSectionAdapter extends BaseSectionQuickAdapter<HomeVodListT, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeVodListSectionAdapter(int i, int i2, List<HomeVodListT> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, HomeVodListT homeVodListT) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(homeVodListT, "item");
        baseViewHolder.setText(R$id.name, homeVodListT.getVod_name());
        RequestManager with = Glide.with(OooOOo());
        with.load("MhSp" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "MhSpImageUrl", null, 2, null) + homeVodListT.getVod_pic()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, HomeVodListT homeVodListT) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(homeVodListT, "item");
        BaseViewHolder text = baseViewHolder.setText(R$id.title, homeVodListT.getTitle());
        int i = R$id.count;
        StringBuilder sb = new StringBuilder();
        sb.append(homeVodListT.getCount());
        sb.append((char) 37096);
        text.setText(i, sb.toString());
    }
}
