package uk.p611co.senab.photoview.p612a;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

@TargetApi(8)
/* renamed from: uk.co.senab.photoview.a.c */
/* loaded from: classes.dex */
public class C22252c extends C22251b {

    /* renamed from: f */
    protected final ScaleGestureDetector f67742f;

    public C22252c(Context context) {
        super(context);
        this.f67742f = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: uk.co.senab.photoview.a.c.1
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                C22252c.this.f67732a.mo116a(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }
        });
    }

    @Override // uk.p611co.senab.photoview.p612a.C22250a, uk.p611co.senab.photoview.p612a.AbstractC22254d
    /* renamed from: a */
    public boolean mo148a() {
        return this.f67742f.isInProgress();
    }

    @Override // uk.p611co.senab.photoview.p612a.C22251b, uk.p611co.senab.photoview.p612a.C22250a, uk.p611co.senab.photoview.p612a.AbstractC22254d
    /* renamed from: c */
    public boolean mo146c(MotionEvent motionEvent) {
        try {
            this.f67742f.onTouchEvent(motionEvent);
            return super.mo146c(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }
}
