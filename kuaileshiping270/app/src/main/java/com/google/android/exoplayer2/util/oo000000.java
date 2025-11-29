package com.google.android.exoplayer2.util;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;

/* loaded from: classes3.dex */
public final class oo000000 {
    public static final View OooO00o(ViewGroup viewGroup, @LayoutRes int i) {
        C1907tw.OooO0o(viewGroup, "$this$getItemView");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
        C1907tw.OooO0O0(inflate, "LayoutInflater.from(this…layoutResId, this, false)");
        return inflate;
    }
}
