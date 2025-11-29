package uk.p611co.senab.photoview.p612a;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import uk.p611co.senab.photoview.C22257b;

@TargetApi(5)
/* renamed from: uk.co.senab.photoview.a.b */
/* loaded from: classes.dex */
public class C22251b extends C22250a {

    /* renamed from: f */
    private static final int f67739f = -1;

    /* renamed from: g */
    private int f67740g = -1;

    /* renamed from: h */
    private int f67741h = 0;

    public C22251b(Context context) {
        super(context);
    }

    @Override // uk.p611co.senab.photoview.p612a.C22250a
    /* renamed from: a */
    float mo150a(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f67741h);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    @Override // uk.p611co.senab.photoview.p612a.C22250a
    /* renamed from: b */
    float mo149b(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f67741h);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    @Override // uk.p611co.senab.photoview.p612a.C22250a, uk.p611co.senab.photoview.p612a.AbstractC22254d
    /* renamed from: c */
    public boolean mo146c(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f67740g = motionEvent.getPointerId(0);
        } else if (action == 1 || action == 3) {
            this.f67740g = -1;
        } else if (action == 6) {
            int a = C22257b.m144a(motionEvent.getAction());
            if (motionEvent.getPointerId(a) == this.f67740g) {
                int i = a == 0 ? 1 : 0;
                this.f67740g = motionEvent.getPointerId(i);
                this.f67733b = motionEvent.getX(i);
                this.f67734c = motionEvent.getY(i);
            }
        }
        int i2 = this.f67740g;
        if (i2 == -1) {
            i2 = 0;
        }
        this.f67741h = motionEvent.findPointerIndex(i2);
        try {
            return super.mo146c(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }
}
