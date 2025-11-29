package e.t.a.h.f.k.x.e;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;

/* compiled from: LoopViewGestureListener.java */
/* loaded from: classes2.dex */
public final class a extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: b  reason: collision with root package name */
    public final WheelView f13678b;

    public a(WheelView wheelView) {
        this.f13678b = wheelView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        this.f13678b.a(f3);
        return true;
    }
}
