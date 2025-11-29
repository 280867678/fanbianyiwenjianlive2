package p477jc.photoview.gestures;

import android.view.MotionEvent;

/* renamed from: jc.photoview.gestures.GestureDetector */
/* loaded from: classes.dex */
public interface GestureDetector {
    boolean isDragging();

    boolean isScaling();

    boolean onTouchEvent(MotionEvent motionEvent);

    void setOnGestureListener(OnGestureListener onGestureListener);
}
