package com.chad.library.adapter.base;

import android.util.SparseArray;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseProviderMultiAdapter.kt */
/* loaded from: classes.dex */
final class BaseProviderMultiAdapter$mItemProviders$2 extends Lambda implements Functions<SparseArray<BaseItemProvider<T>>> {

    /* renamed from: b */
    public static final BaseProviderMultiAdapter$mItemProviders$2 f12409b = new BaseProviderMultiAdapter$mItemProviders$2();

    public BaseProviderMultiAdapter$mItemProviders$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Functions
    @NotNull
    /* renamed from: c */
    public final SparseArray<BaseItemProvider<T>> mo3658c() {
        return new SparseArray<>();
    }
}
