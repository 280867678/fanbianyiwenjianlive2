package uk.p611co.senab2.photoview2.p615a;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;
import uk.p611co.senab2.photoview2.C22278a;

@TargetApi(5)
/* renamed from: uk.co.senab2.photoview2.a.b */
/* loaded from: classes.dex */
public class C22280b extends C22279a {

    /* renamed from: f */
    private static final int f67814f = -1;

    /* renamed from: g */
    private int f67815g = -1;

    /* renamed from: h */
    private int f67816h = 0;

    public C22280b(Context context) {
        super(context);
    }

    @Override // uk.p611co.senab2.photoview2.p615a.C22279a
    /* renamed from: a */
    float mo72a(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f67816h);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    @Override // uk.p611co.senab2.photoview2.p615a.C22279a
    /* renamed from: b */
    float mo71b(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f67816h);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    @Override // uk.p611co.senab2.photoview2.p615a.C22279a, uk.p611co.senab2.photoview2.p615a.AbstractC22283d
    /* renamed from: c */
    public boolean mo68c(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f67815g = motionEvent.getPointerId(0);
        } else if (action == 1 || action == 3) {
            this.f67815g = -1;
        } else if (action == 6) {
            int a = C22278a.m77a(motionEvent.getAction());
            if (motionEvent.getPointerId(a) == this.f67815g) {
                int i = a == 0 ? 1 : 0;
                this.f67815g = motionEvent.getPointerId(i);
                this.f67808b = motionEvent.getX(i);
                this.f67809c = motionEvent.getY(i);
            }
        }
        int i2 = this.f67815g;
        if (i2 == -1) {
            i2 = 0;
        }
        this.f67816h = motionEvent.findPointerIndex(i2);
        try {
            return super.mo68c(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }
}
