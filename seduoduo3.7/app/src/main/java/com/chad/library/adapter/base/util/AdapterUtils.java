package com.chad.library.adapter.base.util;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.chad.library.adapter.base.util.AdapterUtilsKt */
/* loaded from: classes.dex */
public final class AdapterUtils {
    @NotNull
    /* renamed from: a */
    public static final View m31787a(@NotNull ViewGroup getItemView, @LayoutRes int i) {
        Intrinsics.m3921d(getItemView, "$this$getItemView");
        View inflate = LayoutInflater.from(getItemView.getContext()).inflate(i, getItemView, false);
        Intrinsics.m3932a((Object) inflate, "LayoutInflater.from(this…layoutResId, this, false)");
        return inflate;
    }
}
