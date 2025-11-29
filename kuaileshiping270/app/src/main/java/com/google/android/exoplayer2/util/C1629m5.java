package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mhsp.R$id;
import com.cxw.hv_mhsp.R$layout;
import com.cxw.hv_mhsp.bean.TitleItemBinderBean;
import com.cxw.hv_mhsp.p017ui.activity.ColumnActorActivity;

/* renamed from: com.google.android.exoplayer2.util.m5 */
/* loaded from: classes5.dex */
public final class C1629m5 extends ooooO000<TitleItemBinderBean> {
    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, TitleItemBinderBean titleItemBinderBean) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(titleItemBinderBean, "data");
        baseViewHolder.setText(R$id.title, titleItemBinderBean.getTitle()).setGone(R$id.more, !titleItemBinderBean.getShowMore());
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.mhsp_item_binder_title;
    }

    /* renamed from: OooOo0O */
    public void OooOO0o(BaseViewHolder baseViewHolder, View view, TitleItemBinderBean titleItemBinderBean, int i) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(view, "view");
        C1907tw.OooO0o0(titleItemBinderBean, "data");
        View view2 = baseViewHolder.itemView;
        C1907tw.OooO0Oo(view2, "holder.itemView");
        Context context = view2.getContext();
        View view3 = baseViewHolder.itemView;
        C1907tw.OooO0Oo(view3, "holder.itemView");
        context.startActivity(new Intent(view3.getContext(), ColumnActorActivity.class));
    }
}
