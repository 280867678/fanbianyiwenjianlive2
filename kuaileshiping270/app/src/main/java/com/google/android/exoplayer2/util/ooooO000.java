package com.google.android.exoplayer2.util;

import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/* loaded from: classes3.dex */
public abstract class ooooO000<T> extends oOO00OO<T, BaseViewHolder> {
    @Override // com.google.android.exoplayer2.util.oOO00OO
    public BaseViewHolder OooOOO0(ViewGroup viewGroup, int i) {
        C1907tw.OooO0o(viewGroup, "parent");
        return new BaseViewHolder(oo000000.OooO00o(viewGroup, OooOo00()));
    }

    @LayoutRes
    public abstract int OooOo00();
}
