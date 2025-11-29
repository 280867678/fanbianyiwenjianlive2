package com.chad.library.adapter.base.binder;

import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import com.chad.library.adapter.base.util.AdapterUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: QuickItemBinder.kt */
/* loaded from: classes.dex */
public abstract class QuickItemBinder<T> extends BaseItemBinder<T, BaseViewHolder> {
    @Override // com.chad.library.adapter.base.binder.BaseItemBinder
    @NotNull
    /* renamed from: a */
    public BaseViewHolder mo31906a(@NotNull ViewGroup parent, int i) {
        Intrinsics.m3921d(parent, "parent");
        return new BaseViewHolder(AdapterUtils.m31787a(parent, m31908e()));
    }

    @LayoutRes
    /* renamed from: e */
    public abstract int m31908e();
}
