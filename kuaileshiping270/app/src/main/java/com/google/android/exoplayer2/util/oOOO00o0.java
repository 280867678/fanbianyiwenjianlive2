package com.google.android.exoplayer2.util;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/* loaded from: classes3.dex */
public abstract class oOOO00o0 {
    public void OooO00o(BaseViewHolder baseViewHolder, int i, oOOO0O0o oooo0o0o) {
        C1907tw.OooO0o(baseViewHolder, "holder");
        C1907tw.OooO0o(oooo0o0o, "loadMoreStatus");
        int i2 = oOOO00Oo.OooO00o[oooo0o0o.ordinal()];
        if (i2 == 1) {
            OooO0oO(OooO0o0(baseViewHolder), false);
            OooO0oO(OooO0O0(baseViewHolder), true);
            OooO0oO(OooO0Oo(baseViewHolder), false);
            OooO0oO(OooO0OO(baseViewHolder), false);
        } else if (i2 == 2) {
            OooO0oO(OooO0o0(baseViewHolder), true);
            OooO0oO(OooO0O0(baseViewHolder), false);
            OooO0oO(OooO0Oo(baseViewHolder), false);
            OooO0oO(OooO0OO(baseViewHolder), false);
        } else if (i2 == 3) {
            OooO0oO(OooO0o0(baseViewHolder), false);
            OooO0oO(OooO0O0(baseViewHolder), false);
            OooO0oO(OooO0Oo(baseViewHolder), true);
            OooO0oO(OooO0OO(baseViewHolder), false);
        } else if (i2 == 4) {
            OooO0oO(OooO0o0(baseViewHolder), false);
            OooO0oO(OooO0O0(baseViewHolder), false);
            OooO0oO(OooO0Oo(baseViewHolder), false);
            OooO0oO(OooO0OO(baseViewHolder), true);
        }
    }

    public abstract View OooO0O0(BaseViewHolder baseViewHolder);

    public abstract View OooO0OO(BaseViewHolder baseViewHolder);

    public abstract View OooO0Oo(BaseViewHolder baseViewHolder);

    public abstract View OooO0o(ViewGroup viewGroup);

    public abstract View OooO0o0(BaseViewHolder baseViewHolder);

    public final void OooO0oO(View view, boolean z) {
        view.setVisibility(z ? 0 : 8);
    }
}
