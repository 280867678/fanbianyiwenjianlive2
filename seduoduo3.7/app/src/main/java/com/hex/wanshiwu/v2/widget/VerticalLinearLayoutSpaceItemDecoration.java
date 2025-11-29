package com.hex.wanshiwu.v2.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VerticalLinearLayoutSpaceItemDecoration.kt */
/* renamed from: com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration */
/* loaded from: classes2.dex */
public final class VerticalLinearLayoutSpaceItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f32362a;

    /* renamed from: b */
    public final int f32363b;

    /* renamed from: c */
    public final int f32364c;

    public /* synthetic */ VerticalLinearLayoutSpaceItemDecoration(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* renamed from: a */
    public void mo8803a(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.m3923c(outRect, "outRect");
        Intrinsics.m3923c(view, "view");
        Intrinsics.m3923c(parent, "parent");
        Intrinsics.m3923c(state, "state");
        if (parent.m37496f(view) == 0) {
            outRect.top = this.f32363b;
        }
        outRect.bottom = this.f32362a;
        int i = this.f32364c;
        outRect.left = i;
        outRect.right = i;
    }

    public VerticalLinearLayoutSpaceItemDecoration(int i, int i2, int i3) {
        this.f32362a = i;
        this.f32363b = i2;
        this.f32364c = i3;
    }
}
