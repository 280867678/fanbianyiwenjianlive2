package uk.co.senab.photoview.f;

import android.view.MotionEvent;

/* compiled from: RotateGestureDetector.java */
/* loaded from: classes2.dex */
public class h implements e {

    /* renamed from: a  reason: collision with root package name */
    private int f10744a = 0;

    /* renamed from: b  reason: collision with root package name */
    private f f10745b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f10746c;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
        if (r10 != 6) goto L_0x008b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean b(android.view.MotionEvent r10) {
        /*
            r9 = this;
            int r0 = r10.getPointerCount()
            r1 = 2
            r2 = 0
            if (r0 == r1) goto L_0x0009
            return r2
        L_0x0009:
            float r0 = r10.getX(r2)
            r3 = 1
            float r4 = r10.getX(r3)
            float r0 = r0 + r4
            int r0 = (int) r0
            int r0 = r0 / r1
            float r4 = r10.getY(r2)
            float r5 = r10.getY(r3)
            float r4 = r4 + r5
            int r4 = (int) r4
            int r4 = r4 / r1
            float r5 = r10.getX(r2)
            float r6 = r10.getX(r3)
            float r5 = r5 - r6
            float r6 = r10.getY(r2)
            float r7 = r10.getY(r3)
            float r6 = r6 - r7
            float r6 = r6 / r5
            double r5 = (double) r6
            double r5 = java.lang.Math.atan(r5)
            r7 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r5 = r5 * r7
            r7 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r5 = r5 / r7
            int r5 = (int) r5
            int r10 = r10.getActionMasked()
            if (r10 == 0) goto L_0x0087
            if (r10 == r3) goto L_0x0084
            r6 = 5
            if (r10 == r1) goto L_0x0067
            r1 = 3
            if (r10 == r1) goto L_0x005f
            if (r10 == r6) goto L_0x005a
            r1 = 6
            if (r10 == r1) goto L_0x005f
            goto L_0x008b
        L_0x005a:
            r9.f10744a = r5
            r9.f10746c = r2
            goto L_0x008b
        L_0x005f:
            r9.f10746c = r2
            r9.a(r0, r4)
            r9.f10744a = r5
            goto L_0x008b
        L_0x0067:
            r9.f10746c = r3
            int r10 = r9.f10744a
            int r10 = r5 - r10
            r1 = 45
            if (r10 <= r1) goto L_0x0076
            r10 = -5
            r9.a(r10, r0, r4)
            goto L_0x0081
        L_0x0076:
            r1 = -45
            if (r10 >= r1) goto L_0x007e
            r9.a(r6, r0, r4)
            goto L_0x0081
        L_0x007e:
            r9.a(r10, r0, r4)
        L_0x0081:
            r9.f10744a = r5
            goto L_0x008b
        L_0x0084:
            r9.f10746c = r2
            goto L_0x008b
        L_0x0087:
            r9.f10744a = r5
            r9.f10746c = r2
        L_0x008b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.co.senab.photoview.f.h.b(android.view.MotionEvent):boolean");
    }

    public void a(f fVar) {
        this.f10745b = fVar;
    }

    @Override // uk.co.senab.photoview.f.e
    public boolean a(MotionEvent motionEvent) {
        return b(motionEvent);
    }

    @Override // uk.co.senab.photoview.f.e
    public boolean a() {
        return this.f10746c;
    }

    private void a(int i, int i2, int i3) {
        f fVar = this.f10745b;
        if (fVar != null) {
            fVar.a(i, i2, i3);
        }
    }

    private void a(int i, int i2) {
        f fVar = this.f10745b;
        if (fVar != null) {
            fVar.a(i, i2);
        }
    }
}
