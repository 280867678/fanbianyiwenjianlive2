package com.niming.weipa.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.niming.weipa.utils.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyLinearSnapHelper.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m3940d2 = {"Lcom/niming/weipa/widget/MyLinearSnapHelper;", "Landroidx/recyclerview/widget/LinearSnapHelper;", "()V", "mHorizontalHelper2", "Landroidx/recyclerview/widget/OrientationHelper;", "mVerticalHelper2", "calculateDistanceToFinalSnap", "", "layoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "targetView", "Landroid/view/View;", "distanceToCenter2", "", "helper", "getHorizontalHelper", "getVerticalHelper", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.widget.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class MyLinearSnapHelper extends LinearSnapHelper {

    /* renamed from: a */
    private OrientationHelper f33092a;

    /* renamed from: b */
    private OrientationHelper f33093b;

    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    @Nullable
    public int[] calculateDistanceToFinalSnap(@NotNull RecyclerView.AbstractC0938f layoutManager, @NotNull View targetView) {
        Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
        Intrinsics.checkParameterIsNotNull(targetView, "targetView");
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = m6068a(layoutManager, targetView, m6067b(layoutManager));
            L.m6439a("calculateDistanceToFinalSnap", "targetView.width = " + targetView.getWidth());
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = m6068a(layoutManager, targetView, m6069a(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @NotNull
    /* renamed from: a */
    public OrientationHelper m6069a(@NotNull RecyclerView.AbstractC0938f layoutManager) {
        Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
        if (this.f33092a == null) {
            this.f33092a = OrientationHelper.m36016b(layoutManager);
        }
        OrientationHelper yVar = this.f33092a;
        if (yVar == null) {
            Intrinsics.throwNpe();
        }
        return yVar;
    }

    @NotNull
    /* renamed from: b */
    public OrientationHelper m6067b(@NotNull RecyclerView.AbstractC0938f layoutManager) {
        Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
        if (this.f33093b == null) {
            this.f33093b = OrientationHelper.m36019a(layoutManager);
        }
        OrientationHelper yVar = this.f33093b;
        if (yVar == null) {
            Intrinsics.throwNpe();
        }
        return yVar;
    }

    /* renamed from: a */
    public int m6068a(@NotNull RecyclerView.AbstractC0938f layoutManager, @NotNull View targetView, @NotNull OrientationHelper helper) {
        int i;
        Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
        Intrinsics.checkParameterIsNotNull(targetView, "targetView");
        Intrinsics.checkParameterIsNotNull(helper, "helper");
        int a = helper.mo36013a(targetView) + (helper.mo36006e(targetView) / 2);
        if (layoutManager.getClipToPadding()) {
            i = helper.mo36009d() + (helper.mo36003g() / 2);
        } else {
            i = helper.mo36005f() / 2;
        }
        return a - i;
    }
}
