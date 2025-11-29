package com.niming.weipa.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.y;
import com.niming.weipa.utils.u;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyLinearSnapHelper.kt */
/* loaded from: classes2.dex */
public class d extends r {

    /* renamed from: d  reason: collision with root package name */
    private y f9383d;
    private y e;

    public int a(@NotNull RecyclerView.m layoutManager, @NotNull View targetView, @NotNull y helper) {
        int i;
        Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
        Intrinsics.checkParameterIsNotNull(targetView, "targetView");
        Intrinsics.checkParameterIsNotNull(helper, "helper");
        int d2 = helper.d(targetView) + (helper.b(targetView) / 2);
        if (layoutManager.getClipToPadding()) {
            i = helper.g() + (helper.h() / 2);
        } else {
            i = helper.a() / 2;
        }
        return d2 - i;
    }

    @Override // androidx.recyclerview.widget.r, androidx.recyclerview.widget.d0
    @Nullable
    public int[] calculateDistanceToFinalSnap(@NotNull RecyclerView.m layoutManager, @NotNull View targetView) {
        Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
        Intrinsics.checkParameterIsNotNull(targetView, "targetView");
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = a(layoutManager, targetView, getHorizontalHelper(layoutManager));
            u.a("calculateDistanceToFinalSnap", "targetView.width = " + targetView.getWidth());
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = a(layoutManager, targetView, getVerticalHelper(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @NotNull
    public y getHorizontalHelper(@NotNull RecyclerView.m layoutManager) {
        Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
        if (this.e == null) {
            this.e = y.a(layoutManager);
        }
        y yVar = this.e;
        if (yVar == null) {
            Intrinsics.throwNpe();
        }
        return yVar;
    }

    @NotNull
    public y getVerticalHelper(@NotNull RecyclerView.m layoutManager) {
        Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
        if (this.f9383d == null) {
            this.f9383d = y.b(layoutManager);
        }
        y yVar = this.f9383d;
        if (yVar == null) {
            Intrinsics.throwNpe();
        }
        return yVar;
    }
}
