package e.r.a.a.a;

import android.animation.ValueAnimator;
import android.support.annotation.NonNull;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: RefreshContent.java */
/* loaded from: classes.dex */
public interface e {
    void a(i iVar, View view, View view2);

    void a(k kVar);

    boolean canLoadMore();

    boolean canRefresh();

    @NonNull
    View getScrollableView();

    @NonNull
    View getView();

    void moveSpinner(int i2, int i3, int i4);

    void onActionDown(MotionEvent motionEvent);

    ValueAnimator.AnimatorUpdateListener scrollContentWhenFinished(int i2);

    void setEnableLoadMoreWhenContentNotFull(boolean z);
}
