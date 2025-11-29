package android.support.p025v4.view;

import android.view.MotionEvent;

/* renamed from: android.support.v4.view.i */
/* loaded from: classes.dex */
public final class MotionEventCompat {
    @Deprecated
    /* renamed from: a */
    public static int m23733a(MotionEvent motionEvent) {
        return motionEvent.getActionIndex();
    }

    @Deprecated
    /* renamed from: b */
    public static int m23731b(MotionEvent motionEvent) {
        return motionEvent.getPointerCount();
    }

    /* renamed from: a */
    public static boolean m23732a(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }
}
