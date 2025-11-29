package uk.p611co.senab2.photoview2.p615a;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

@TargetApi(8)
/* renamed from: uk.co.senab2.photoview2.a.c */
/* loaded from: classes.dex */
public class C22281c extends C22280b {

    /* renamed from: f */
    protected final ScaleGestureDetector f67817f;

    public C22281c(Context context) {
        super(context);
        this.f67817f = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: uk.co.senab2.photoview2.a.c.1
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
                C22281c.this.f67807a.mo43a(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                return true;
            }
        });
    }

    @Override // uk.p611co.senab2.photoview2.p615a.C22279a, uk.p611co.senab2.photoview2.p615a.AbstractC22283d
    /* renamed from: a */
    public boolean mo70a() {
        return this.f67817f.isInProgress();
    }

    @Override // uk.p611co.senab2.photoview2.p615a.C22280b, uk.p611co.senab2.photoview2.p615a.C22279a, uk.p611co.senab2.photoview2.p615a.AbstractC22283d
    /* renamed from: c */
    public boolean mo68c(MotionEvent motionEvent) {
        try {
            this.f67817f.onTouchEvent(motionEvent);
            return super.mo68c(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }
}
