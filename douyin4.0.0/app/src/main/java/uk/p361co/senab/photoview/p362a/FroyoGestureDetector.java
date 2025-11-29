package uk.p361co.senab.photoview.p362a;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

@TargetApi(8)
/* renamed from: uk.co.senab.photoview.a.c */
/* loaded from: classes2.dex */
public class FroyoGestureDetector extends EclairGestureDetector {

    /* renamed from: f */
    protected final ScaleGestureDetector f38083f;

    public FroyoGestureDetector(Context context) {
        super(context);
        this.f38083f = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: uk.co.senab.photoview.a.c.1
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
                FroyoGestureDetector.this.f38073a.mo45b(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }
        });
    }

    @Override // uk.p361co.senab.photoview.p362a.CupcakeGestureDetector, uk.p361co.senab.photoview.p362a.GestureDetector
    /* renamed from: a */
    public boolean mo100a() {
        return this.f38083f.isInProgress();
    }

    @Override // uk.p361co.senab.photoview.p362a.EclairGestureDetector, uk.p361co.senab.photoview.p362a.CupcakeGestureDetector, uk.p361co.senab.photoview.p362a.GestureDetector
    /* renamed from: c */
    public boolean mo97c(MotionEvent motionEvent) {
        try {
            this.f38083f.onTouchEvent(motionEvent);
            return super.mo97c(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }
}
