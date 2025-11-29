package com.google.android.exoplayer2.util;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.R$id;
import com.chad.library.R$layout;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/* loaded from: classes3.dex */
public final class oOOO0OO0 extends oOOO00o0 {
    @Override // com.google.android.exoplayer2.util.oOOO00o0
    public View OooO0O0(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        return baseViewHolder.getView(R$id.load_more_load_complete_view);
    }

    @Override // com.google.android.exoplayer2.util.oOOO00o0
    public View OooO0OO(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        return baseViewHolder.getView(R$id.load_more_load_end_view);
    }

    @Override // com.google.android.exoplayer2.util.oOOO00o0
    public View OooO0Oo(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        return baseViewHolder.getView(R$id.load_more_load_fail_view);
    }

    @Override // com.google.android.exoplayer2.util.oOOO00o0
    public View OooO0o(ViewGroup viewGroup) {
        C1907tw.OooO0o(viewGroup, "parent");
        return oo000000.OooO00o(viewGroup, R$layout.brvah_quick_view_load_more);
    }

    @Override // com.google.android.exoplayer2.util.oOOO00o0
    public View OooO0o0(BaseViewHolder baseViewHolder) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        return baseViewHolder.getView(R$id.load_more_loading_view);
    }
}
