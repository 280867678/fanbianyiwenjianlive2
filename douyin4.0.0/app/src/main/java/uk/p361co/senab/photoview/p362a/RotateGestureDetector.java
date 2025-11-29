package uk.p361co.senab.photoview.p362a;

import android.view.MotionEvent;

/* renamed from: uk.co.senab.photoview.a.h */
/* loaded from: classes2.dex */
public class RotateGestureDetector implements IRotateDetector {

    /* renamed from: a */
    private int f38085a = 0;

    /* renamed from: b */
    private IRotateListener f38086b;

    /* renamed from: c */
    private boolean f38087c;

    /* renamed from: a */
    public void m92a(IRotateListener fVar) {
        this.f38086b = fVar;
    }

    @Override // uk.p361co.senab.photoview.p362a.IRotateDetector
    /* renamed from: a */
    public boolean mo93a(MotionEvent motionEvent) {
        return m91b(motionEvent);
    }

    @Override // uk.p361co.senab.photoview.p362a.IRotateDetector
    /* renamed from: a */
    public boolean mo96a() {
        return this.f38087c;
    }

    /* renamed from: b */
    private boolean m91b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2) {
            return false;
        }
        int x = ((int) (motionEvent.getX(0) + motionEvent.getX(1))) / 2;
        int y = ((int) (motionEvent.getY(0) + motionEvent.getY(1))) / 2;
        int atan = (int) ((Math.atan((motionEvent.getY(0) - motionEvent.getY(1)) / (motionEvent.getX(0) - motionEvent.getX(1))) * 180.0d) / 3.141592653589793d);
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f38085a = atan;
                this.f38087c = false;
                break;
            case 1:
                this.f38087c = false;
                break;
            case 2:
                this.f38087c = true;
                int i = atan - this.f38085a;
                if (i > 45) {
                    m94a(-5, x, y);
                } else if (i < -45) {
                    m94a(5, x, y);
                } else {
                    m94a(i, x, y);
                }
                this.f38085a = atan;
                break;
            case 3:
            case 6:
                this.f38087c = false;
                m95a(x, y);
                this.f38085a = atan;
                break;
            case 5:
                this.f38085a = atan;
                this.f38087c = false;
                break;
        }
        return true;
    }

    /* renamed from: a */
    private void m94a(int i, int i2, int i3) {
        IRotateListener fVar = this.f38086b;
        if (fVar != null) {
            fVar.mo11a(i, i2, i3);
        }
    }

    /* renamed from: a */
    private void m95a(int i, int i2) {
        IRotateListener fVar = this.f38086b;
        if (fVar != null) {
            fVar.mo12a(i, i2);
        }
    }
}
