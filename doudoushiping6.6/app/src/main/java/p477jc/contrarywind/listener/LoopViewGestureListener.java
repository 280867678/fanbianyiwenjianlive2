package p477jc.contrarywind.listener;

import android.view.GestureDetector;
import android.view.MotionEvent;
import p477jc.contrarywind.view.WheelView;

/* renamed from: jc.contrarywind.listener.LoopViewGestureListener */
/* loaded from: classes.dex */
public final class LoopViewGestureListener extends GestureDetector.SimpleOnGestureListener {
    private final WheelView wheelView;

    public LoopViewGestureListener(WheelView wheelView) {
        this.wheelView = wheelView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.wheelView.scrollBy(f2);
        return true;
    }
}
