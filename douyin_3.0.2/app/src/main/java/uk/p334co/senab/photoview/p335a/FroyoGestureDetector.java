package uk.p334co.senab.photoview.p335a;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

@TargetApi(8)
/* renamed from: uk.co.senab.photoview.a.c */
/* loaded from: classes2.dex */
public class FroyoGestureDetector extends EclairGestureDetector {

    /* renamed from: f */
    protected final ScaleGestureDetector f34565f;

    public FroyoGestureDetector(Context context) {
        super(context);
        this.f34565f = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: uk.co.senab.photoview.a.c.1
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
                FroyoGestureDetector.this.f34555a.mo45b(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }
        });
    }

    @Override // uk.p334co.senab.photoview.p335a.CupcakeGestureDetector, uk.p334co.senab.photoview.p335a.GestureDetector
    /* renamed from: a */
    public boolean mo100a() {
        return this.f34565f.isInProgress();
    }

    @Override // uk.p334co.senab.photoview.p335a.EclairGestureDetector, uk.p334co.senab.photoview.p335a.CupcakeGestureDetector, uk.p334co.senab.photoview.p335a.GestureDetector
    /* renamed from: c */
    public boolean mo97c(MotionEvent motionEvent) {
        try {
            this.f34565f.onTouchEvent(motionEvent);
            return super.mo97c(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }
}
