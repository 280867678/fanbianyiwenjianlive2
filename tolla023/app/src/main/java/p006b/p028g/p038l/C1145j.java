package p006b.p028g.p038l;

import android.view.MotionEvent;

/* renamed from: b.g.l.j */
/* loaded from: classes.dex */
public final class C1145j {
    @Deprecated
    /* renamed from: a */
    public static int m22686a(MotionEvent motionEvent, int i) {
        return motionEvent.findPointerIndex(i);
    }

    @Deprecated
    /* renamed from: b */
    public static int m22685b(MotionEvent motionEvent) {
        return motionEvent.getActionIndex();
    }

    @Deprecated
    /* renamed from: c */
    public static int m22684c(MotionEvent motionEvent) {
        return motionEvent.getActionMasked();
    }

    @Deprecated
    /* renamed from: d */
    public static int m22683d(MotionEvent motionEvent, int i) {
        return motionEvent.getPointerId(i);
    }

    @Deprecated
    /* renamed from: e */
    public static float m22682e(MotionEvent motionEvent, int i) {
        return motionEvent.getY(i);
    }

    /* renamed from: f */
    public static boolean m22681f(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }
}
