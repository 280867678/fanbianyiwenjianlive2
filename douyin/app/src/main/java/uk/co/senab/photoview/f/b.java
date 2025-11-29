package uk.co.senab.photoview.f;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;

/* compiled from: EclairGestureDetector.java */
@TargetApi(5)
/* loaded from: classes2.dex */
public class b extends a {
    private static final int k = -1;
    private int i = -1;
    private int j = 0;

    public b(Context context) {
        super(context);
    }

    @Override // uk.co.senab.photoview.f.a, uk.co.senab.photoview.f.d
    public boolean a(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.i = motionEvent.getPointerId(0);
        } else if (action == 1 || action == 3) {
            this.i = -1;
        } else if (action == 6) {
            int a2 = uk.co.senab.photoview.b.a(motionEvent.getAction());
            if (motionEvent.getPointerId(a2) == this.i) {
                int i = a2 == 0 ? 1 : 0;
                this.i = motionEvent.getPointerId(i);
                this.f10740b = motionEvent.getX(i);
                this.f10741c = motionEvent.getY(i);
            }
        }
        int i2 = this.i;
        if (i2 == -1) {
            i2 = 0;
        }
        this.j = motionEvent.findPointerIndex(i2);
        try {
            return super.a(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    @Override // uk.co.senab.photoview.f.a
    float b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.j);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    @Override // uk.co.senab.photoview.f.a
    float c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.j);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }
}
