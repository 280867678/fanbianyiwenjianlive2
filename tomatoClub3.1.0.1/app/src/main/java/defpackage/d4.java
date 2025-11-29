package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.contrarywind.view.WheelView;

/* compiled from: LoopViewGestureListener.java */
/* renamed from: d4  reason: default package */
/* loaded from: classes.dex */
public final class d4 extends GestureDetector.SimpleOnGestureListener {
    private final WheelView a;

    public d4(WheelView wheelView) {
        this.a = wheelView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.a.a(f2);
        return true;
    }
}
