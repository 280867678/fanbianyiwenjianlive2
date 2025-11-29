package com.google.android.exoplayer2.util;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$layout;
import com.cxw.hv_fulao2.bean.Title;

/* renamed from: com.google.android.exoplayer2.util.u3 */
/* loaded from: classes4.dex */
public final class C1915u3 extends ooooO000<Title> {
    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, Title title) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(title, "data");
        baseViewHolder.setText(R$id.title, title.getTitle()).setGone(R$id.more, !title.getShowMore());
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.fl2_binder_rec_title_layout;
    }
}
