package com.scwang.smartrefresh.layout.p317a;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;

/* renamed from: com.scwang.smartrefresh.layout.a.e */
/* loaded from: classes2.dex */
public interface RefreshContent {
    /* renamed from: a */
    ValueAnimator.AnimatorUpdateListener mo5754a(int i);

    @NonNull
    /* renamed from: a */
    View mo5755a();

    /* renamed from: a */
    void mo5753a(int i, int i2, int i3);

    /* renamed from: a */
    void mo5752a(MotionEvent motionEvent);

    /* renamed from: a */
    void mo5748a(RefreshKernel iVar, View view, View view2);

    /* renamed from: a */
    void mo5747a(ScrollBoundaryDecider kVar);

    /* renamed from: a */
    void mo5746a(boolean z);

    @NonNull
    /* renamed from: b */
    View mo5744b();

    /* renamed from: c */
    boolean mo5743c();

    /* renamed from: d */
    boolean mo5742d();
}
