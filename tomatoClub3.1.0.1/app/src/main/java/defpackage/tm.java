package defpackage;

import android.animation.ValueAnimator;
import android.support.annotation.NonNull;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: RefreshContent.java */
/* renamed from: tm  reason: default package */
/* loaded from: classes2.dex */
public interface tm {
    ValueAnimator.AnimatorUpdateListener a(int i);

    void a(int i, int i2, int i3);

    void a(MotionEvent motionEvent);

    void a(xm xmVar, View view, View view2);

    void a(zm zmVar);

    void a(boolean z);

    boolean a();

    boolean b();

    @NonNull
    View c();

    @NonNull
    View getView();
}
