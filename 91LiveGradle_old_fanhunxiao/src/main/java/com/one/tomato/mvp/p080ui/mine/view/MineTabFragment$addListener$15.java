package com.one.tomato.mvp.p080ui.mine.view;

import android.graphics.Color;
import android.support.constraint.ConstraintLayout;
import android.support.design.widget.AppBarLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$15 */
/* compiled from: MineTabFragment.kt */
public final class MineTabFragment$addListener$15 implements AppBarLayout.OnOffsetChangedListener {
    final /* synthetic */ MineTabFragment this$0;

    MineTabFragment$addListener$15(MineTabFragment mineTabFragment) {
        this.this$0 = mineTabFragment;
    }

    @Override // android.support.design.widget.AppBarLayout.BaseOnOffsetChangedListener, android.support.design.widget.AppBarLayout.OnOffsetChangedListener
    public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        Intrinsics.checkExpressionValueIsNotNull(appBarLayout, "appBarLayout");
        int totalScrollRange = (int) (((double) 255) * (((double) (-i)) / ((double) appBarLayout.getTotalScrollRange())));
        int argb = Color.argb(totalScrollRange, 255, 255, 255);
        int argb2 = Color.argb(totalScrollRange, 0, 0, 0);
        if (i == 0) {
            ((ConstraintLayout) this.this$0._$_findCachedViewById(R$id.cl_title)).setBackgroundColor(this.this$0.getResources().getColor(R.color.transparent));
            ((TextView) this.this$0._$_findCachedViewById(R$id.tv_title)).setTextColor(this.this$0.getResources().getColor(R.color.transparent));
            return;
        }
        ((ConstraintLayout) this.this$0._$_findCachedViewById(R$id.cl_title)).setBackgroundColor(argb);
        ((TextView) this.this$0._$_findCachedViewById(R$id.tv_title)).setTextColor(argb2);
    }
}
