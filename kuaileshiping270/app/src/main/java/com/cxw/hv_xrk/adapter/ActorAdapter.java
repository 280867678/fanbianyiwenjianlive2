package com.cxw.hv_xrk.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_xrk.R$id;
import com.cxw.hv_xrk.bean.ActorSection;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class ActorAdapter extends BaseSectionQuickAdapter<ActorSection, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActorAdapter(int i, int i2, List<ActorSection> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, ActorSection actorSection) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(actorSection, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("SG" + actorSection.getCover()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        baseViewHolder.setText(R$id.name, actorSection.getName());
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, ActorSection actorSection) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(actorSection, "item");
        baseViewHolder.setText(R$id.title, actorSection.getTitle());
    }
}
