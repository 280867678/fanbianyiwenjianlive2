package com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api;

import android.animation.ValueAnimator;
import android.support.annotation.NonNull;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;

/* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel */
/* loaded from: classes2.dex */
public interface RefreshKernel {
    ValueAnimator animSpinner(int i);

    RefreshKernel finishTwoLevel();

    @NonNull
    RefreshContent getRefreshContent();

    @NonNull
    RefreshLayout getRefreshLayout();

    RefreshKernel moveSpinner(int i, boolean z);

    RefreshKernel requestDefaultTranslationContentFor(@NonNull RefreshInternal refreshInternal, boolean z);

    RefreshKernel requestDrawBackgroundFor(@NonNull RefreshInternal refreshInternal, int i);

    RefreshKernel requestFloorParams(int i, float f, float f2);

    RefreshKernel requestNeedTouchEventFor(@NonNull RefreshInternal refreshInternal, boolean z);

    RefreshKernel requestRemeasureHeightFor(@NonNull RefreshInternal refreshInternal);

    RefreshKernel setState(@NonNull RefreshState refreshState);

    RefreshKernel startTwoLevel(boolean z);
}
