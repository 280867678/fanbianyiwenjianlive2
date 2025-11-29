package p067e.p282r.p283a.p284a.p285a;

import android.animation.ValueAnimator;
import android.support.annotation.NonNull;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: e.r.a.a.a.e */
/* loaded from: classes.dex */
public interface RefreshContent {
    /* renamed from: a */
    void mo4733a(RefreshKernel iVar, View view, View view2);

    /* renamed from: a */
    void mo4732a(ScrollBoundaryDecider kVar);

    boolean canLoadMore();

    boolean canRefresh();

    @NonNull
    View getScrollableView();

    @NonNull
    View getView();

    void moveSpinner(int i, int i2, int i3);

    void onActionDown(MotionEvent motionEvent);

    ValueAnimator.AnimatorUpdateListener scrollContentWhenFinished(int i);

    void setEnableLoadMoreWhenContentNotFull(boolean z);
}
