package uk.p361co.senab.photoview.p362a;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.MotionEvent;

@TargetApi(5)
/* renamed from: uk.co.senab.photoview.a.b */
/* loaded from: classes2.dex */
public class EclairGestureDetector extends CupcakeGestureDetector {

    /* renamed from: f */
    private static final int f38080f = -1;

    /* renamed from: g */
    private int f38081g = -1;

    /* renamed from: h */
    private int f38082h = 0;

    public EclairGestureDetector(Context context) {
        super(context);
    }

    @Override // uk.p361co.senab.photoview.p362a.CupcakeGestureDetector
    /* renamed from: a */
    float mo102a(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f38082h);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    @Override // uk.p361co.senab.photoview.p362a.CupcakeGestureDetector
    /* renamed from: b */
    float mo101b(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f38082h);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    @Override // uk.p361co.senab.photoview.p362a.CupcakeGestureDetector, uk.p361co.senab.photoview.p362a.GestureDetector
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo97c(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 3
            r2 = 1
            r3 = -1
            r4 = 0
            if (r0 == r1) goto L_0x0042
            r1 = 6
            if (r0 == r1) goto L_0x001a
            switch(r0) {
                case 0: goto L_0x0013;
                case 1: goto L_0x0042;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0044
        L_0x0013:
            int r0 = r7.getPointerId(r4)
            r6.f38081g = r0
            goto L_0x0044
        L_0x001a:
            int r0 = r7.getAction()
            int r0 = uk.p361co.senab.photoview.C7685b.m89a(r0)
            int r1 = r7.getPointerId(r0)
            int r5 = r6.f38081g
            if (r1 != r5) goto L_0x0044
            if (r0 != 0) goto L_0x002e
            r0 = 1
            goto L_0x002f
        L_0x002e:
            r0 = 0
        L_0x002f:
            int r1 = r7.getPointerId(r0)
            r6.f38081g = r1
            float r1 = r7.getX(r0)
            r6.f38074b = r1
            float r0 = r7.getY(r0)
            r6.f38075c = r0
            goto L_0x0044
        L_0x0042:
            r6.f38081g = r3
        L_0x0044:
            int r0 = r6.f38081g
            if (r0 == r3) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r0 = 0
        L_0x004a:
            int r0 = r7.findPointerIndex(r0)
            r6.f38082h = r0
            boolean r7 = super.mo97c(r7)     // Catch: IllegalArgumentException -> 0x0055
            return r7
        L_0x0055:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.p361co.senab.photoview.p362a.EclairGestureDetector.mo97c(android.view.MotionEvent):boolean");
    }
}
