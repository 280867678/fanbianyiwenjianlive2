package p006b.p028g.p038l;

import android.view.MotionEvent;

/* renamed from: b.g.l.j */
/* loaded from: classes.dex */
public final class C1119j {
    @Deprecated
    /* renamed from: a */
    public static int m6206a(MotionEvent motionEvent, int i) {
        return motionEvent.findPointerIndex(i);
    }

    @Deprecated
    /* renamed from: b */
    public static int m6207b(MotionEvent motionEvent) {
        return motionEvent.getActionIndex();
    }

    @Deprecated
    /* renamed from: c */
    public static int m6208c(MotionEvent motionEvent) {
        return motionEvent.getActionMasked();
    }

    @Deprecated
    /* renamed from: d */
    public static int m6209d(MotionEvent motionEvent, int i) {
        return motionEvent.getPointerId(i);
    }

    @Deprecated
    /* renamed from: e */
    public static float m6210e(MotionEvent motionEvent, int i) {
        return motionEvent.getY(i);
    }

    /* renamed from: f */
    public static boolean m6211f(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }
}
