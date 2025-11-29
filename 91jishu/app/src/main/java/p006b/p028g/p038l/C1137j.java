package p006b.p028g.p038l;

import android.view.MotionEvent;

/* renamed from: b.g.l.j */
/* loaded from: classes.dex */
public final class C1137j {
    @Deprecated
    /* renamed from: a */
    public static int m21641a(MotionEvent motionEvent, int i) {
        return motionEvent.findPointerIndex(i);
    }

    @Deprecated
    /* renamed from: b */
    public static int m21640b(MotionEvent motionEvent) {
        return motionEvent.getActionIndex();
    }

    @Deprecated
    /* renamed from: c */
    public static int m21639c(MotionEvent motionEvent) {
        return motionEvent.getActionMasked();
    }

    @Deprecated
    /* renamed from: d */
    public static int m21638d(MotionEvent motionEvent, int i) {
        return motionEvent.getPointerId(i);
    }

    @Deprecated
    /* renamed from: e */
    public static float m21637e(MotionEvent motionEvent, int i) {
        return motionEvent.getY(i);
    }

    /* renamed from: f */
    public static boolean m21636f(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }
}
