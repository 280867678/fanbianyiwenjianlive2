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
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m3936d2 = {"Lcom/niming/weipa/widget/MyLinearSnapHelper;", "Landroidx/recyclerview/widget/LinearSnapHelper;", "()V", "mHorizontalHelper2", "Landroidx/recyclerview/widget/OrientationHelper;", "mVerticalHelper2", "calculateDistanceToFinalSnap", "", "layoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "targetView", "Landroid/view/View;", "distanceToCenter2", "", "helper", "getHorizontalHelper", "getVerticalHelper", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.widget.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class MyLinearSnapHelper extends LinearSnapHelper {

    /* renamed from: c */
    private OrientationHelper f29417c;

    /* renamed from: d */
    private OrientationHelper f29418d;

    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    @Nullable
    /* renamed from: a */
    public int[] mo6193a(@NotNull RecyclerView.AbstractC0811g layoutManager, @NotNull View targetView) {
        Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
        Intrinsics.checkParameterIsNotNull(targetView, "targetView");
        int[] iArr = new int[2];
        if (layoutManager.mo11857h()) {
            iArr[0] = m6192a(layoutManager, targetView, m6190e(layoutManager));
            L.m6387a("calculateDistanceToFinalSnap", "targetView.width = " + targetView.getWidth());
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.mo7841i()) {
            iArr[1] = m6192a(layoutManager, targetView, m6191d(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @NotNull
    /* renamed from: d */
    public OrientationHelper m6191d(@NotNull RecyclerView.AbstractC0811g layoutManager) {
        Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
        if (this.f29417c == null) {
            this.f29417c = OrientationHelper.m31980b(layoutManager);
        }
        OrientationHelper wVar = this.f29417c;
        if (wVar == null) {
            Intrinsics.throwNpe();
        }
        return wVar;
    }

    @NotNull
    /* renamed from: e */
    public OrientationHelper m6190e(@NotNull RecyclerView.AbstractC0811g layoutManager) {
        Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
        if (this.f29418d == null) {
            this.f29418d = OrientationHelper.m31983a(layoutManager);
        }
        OrientationHelper wVar = this.f29418d;
        if (wVar == null) {
            Intrinsics.throwNpe();
        }
        return wVar;
    }

    /* renamed from: a */
    public int m6192a(@NotNull RecyclerView.AbstractC0811g layoutManager, @NotNull View targetView, @NotNull OrientationHelper helper) {
        int i;
        Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
        Intrinsics.checkParameterIsNotNull(targetView, "targetView");
        Intrinsics.checkParameterIsNotNull(helper, "helper");
        int a = helper.mo31977a(targetView) + (helper.mo31970e(targetView) / 2);
        if (layoutManager.m32830B()) {
            i = helper.mo31973d() + (helper.mo31967g() / 2);
        } else {
            i = helper.mo31969f() / 2;
        }
        return a - i;
    }
}
