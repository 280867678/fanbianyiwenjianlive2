package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.one.tomato.R$id;
import com.one.tomato.utils.DisplayMetricsUtils;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$initVipPackage$3 */
/* compiled from: VipActivity.kt */
public final class VipActivity$initVipPackage$3 extends RecyclerView.OnScrollListener {
    final /* synthetic */ VipActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    VipActivity$initVipPackage$3(VipActivity vipActivity) {
        this.this$0 = vipActivity;
    }

    @Override // android.support.p005v7.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        float computeHorizontalScrollRange = (float) recyclerView.computeHorizontalScrollRange();
        if (computeHorizontalScrollRange > DisplayMetricsUtils.getWidth()) {
            FrameLayout frameLayout = (FrameLayout) this.this$0._$_findCachedViewById(R$id.lay_slip);
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
        } else {
            FrameLayout frameLayout2 = (FrameLayout) this.this$0._$_findCachedViewById(R$id.lay_slip);
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        float f = (float) 10;
        float density = ((computeHorizontalScrollRange + (DisplayMetricsUtils.getDensity() * f)) - DisplayMetricsUtils.getWidth()) - f;
        VipActivity vipActivity = this.this$0;
        vipActivity.endX = vipActivity.endX + ((float) i);
        float f2 = this.this$0.endX / density;
        View _$_findCachedViewById = this.this$0._$_findCachedViewById(R$id.view_slip_front);
        Intrinsics.checkExpressionValueIsNotNull(_$_findCachedViewById, "view_slip_front");
        ViewParent parent = _$_findCachedViewById.getParent();
        if (parent != null) {
            int width = ((ViewGroup) parent).getWidth();
            View _$_findCachedViewById2 = this.this$0._$_findCachedViewById(R$id.view_slip_front);
            Intrinsics.checkExpressionValueIsNotNull(_$_findCachedViewById2, "view_slip_front");
            int width2 = width - _$_findCachedViewById2.getWidth();
            View _$_findCachedViewById3 = this.this$0._$_findCachedViewById(R$id.view_slip_front);
            Intrinsics.checkExpressionValueIsNotNull(_$_findCachedViewById3, "view_slip_front");
            _$_findCachedViewById3.setTranslationX(((float) width2) * f2);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
    }
}
