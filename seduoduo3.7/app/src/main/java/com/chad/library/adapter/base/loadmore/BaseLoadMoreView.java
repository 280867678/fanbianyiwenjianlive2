package com.chad.library.adapter.base.loadmore;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseLoadMoreView.kt */
/* loaded from: classes.dex */
public abstract class BaseLoadMoreView {

    /* loaded from: classes.dex */
    public final /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12494a = new int[LoadMoreStatus.values().length];

        static {
            f12494a[LoadMoreStatus.Complete.ordinal()] = 1;
            f12494a[LoadMoreStatus.Loading.ordinal()] = 2;
            f12494a[LoadMoreStatus.Fail.ordinal()] = 3;
            f12494a[LoadMoreStatus.End.ordinal()] = 4;
        }
    }

    @NotNull
    /* renamed from: a */
    public abstract View mo31853a(@NotNull ViewGroup viewGroup);

    @NotNull
    /* renamed from: a */
    public abstract View mo31852a(@NotNull BaseViewHolder baseViewHolder);

    /* renamed from: a */
    public void m31854a(@NotNull BaseViewHolder holder, int i, @NotNull LoadMoreStatus loadMoreStatus) {
        Intrinsics.m3921d(holder, "holder");
        Intrinsics.m3921d(loadMoreStatus, "loadMoreStatus");
        int i2 = WhenMappings.f12494a[loadMoreStatus.ordinal()];
        if (i2 == 1) {
            m31855a(mo31849d(holder), false);
            m31855a(mo31852a(holder), true);
            m31855a(mo31850c(holder), false);
            m31855a(mo31851b(holder), false);
        } else if (i2 == 2) {
            m31855a(mo31849d(holder), true);
            m31855a(mo31852a(holder), false);
            m31855a(mo31850c(holder), false);
            m31855a(mo31851b(holder), false);
        } else if (i2 == 3) {
            m31855a(mo31849d(holder), false);
            m31855a(mo31852a(holder), false);
            m31855a(mo31850c(holder), true);
            m31855a(mo31851b(holder), false);
        } else if (i2 == 4) {
            m31855a(mo31849d(holder), false);
            m31855a(mo31852a(holder), false);
            m31855a(mo31850c(holder), false);
            m31855a(mo31851b(holder), true);
        }
    }

    @NotNull
    /* renamed from: b */
    public abstract View mo31851b(@NotNull BaseViewHolder baseViewHolder);

    @NotNull
    /* renamed from: c */
    public abstract View mo31850c(@NotNull BaseViewHolder baseViewHolder);

    @NotNull
    /* renamed from: d */
    public abstract View mo31849d(@NotNull BaseViewHolder baseViewHolder);

    /* renamed from: a */
    public final void m31855a(@NotNull View view, boolean z) {
        view.setVisibility(z ? 0 : 8);
    }
}
