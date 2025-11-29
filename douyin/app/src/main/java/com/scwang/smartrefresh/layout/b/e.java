package com.scwang.smartrefresh.layout.b;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: RefreshContent.java */
/* loaded from: classes2.dex */
public interface e {
    ValueAnimator.AnimatorUpdateListener a(int i);

    @NonNull
    View a();

    void a(int i, int i2, int i3);

    void a(MotionEvent motionEvent);

    void a(i iVar, View view, View view2);

    void a(k kVar);

    void b(boolean z);

    boolean b();

    boolean c();

    @NonNull
    View getView();
}
