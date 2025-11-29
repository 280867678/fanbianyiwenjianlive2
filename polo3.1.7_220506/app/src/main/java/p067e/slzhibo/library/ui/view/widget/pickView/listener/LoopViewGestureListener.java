package p067e.slzhibo.library.ui.view.widget.pickView.listener;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;

/* renamed from: e.t.a.h.f.k.x.e.a */
/* loaded from: classes2.dex */
public final class LoopViewGestureListener extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: b */
    public final WheelView f19816b;

    public LoopViewGestureListener(WheelView wheelView) {
        this.f19816b = wheelView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.f19816b.m13707a(f2);
        return true;
    }
}
