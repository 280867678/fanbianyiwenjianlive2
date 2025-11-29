package com.scwang.smart.refresh.layout.api;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.layout.listener.ScrollBoundaryDecider;

/* loaded from: classes2.dex */
public interface RefreshContent {
    /* renamed from: a */
    ValueAnimator.AnimatorUpdateListener mo8468a(int i);

    @NonNull
    /* renamed from: a */
    View mo8469a();

    /* renamed from: a */
    void mo8467a(int i, int i2, int i3);

    /* renamed from: a */
    void mo8466a(MotionEvent motionEvent);

    /* renamed from: a */
    void mo8462a(RefreshKernel refreshKernel, View view, View view2);

    /* renamed from: a */
    void mo8461a(ScrollBoundaryDecider scrollBoundaryDecider);

    /* renamed from: a */
    void mo8460a(boolean z);

    /* renamed from: b */
    boolean mo8458b();

    /* renamed from: c */
    boolean mo8457c();

    @NonNull
    View getView();
}
