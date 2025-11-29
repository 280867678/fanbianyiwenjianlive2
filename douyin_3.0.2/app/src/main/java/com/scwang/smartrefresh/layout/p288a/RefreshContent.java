package com.scwang.smartrefresh.layout.p288a;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;

/* renamed from: com.scwang.smartrefresh.layout.a.e */
/* loaded from: classes2.dex */
public interface RefreshContent {
    /* renamed from: a */
    ValueAnimator.AnimatorUpdateListener mo5833a(int i);

    @NonNull
    /* renamed from: a */
    View mo5834a();

    /* renamed from: a */
    void mo5832a(int i, int i2, int i3);

    /* renamed from: a */
    void mo5831a(MotionEvent motionEvent);

    /* renamed from: a */
    void mo5827a(RefreshKernel iVar, View view, View view2);

    /* renamed from: a */
    void mo5826a(ScrollBoundaryDecider kVar);

    /* renamed from: a */
    void mo5825a(boolean z);

    @NonNull
    /* renamed from: b */
    View mo5823b();

    /* renamed from: c */
    boolean mo5822c();

    /* renamed from: d */
    boolean mo5821d();
}
