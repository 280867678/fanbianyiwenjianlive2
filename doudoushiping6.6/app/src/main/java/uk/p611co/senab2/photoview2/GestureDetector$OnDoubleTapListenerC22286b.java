package uk.p611co.senab2.photoview2;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;

/* renamed from: uk.co.senab2.photoview2.b */
/* loaded from: classes.dex */
public class GestureDetector$OnDoubleTapListenerC22286b implements GestureDetector.OnDoubleTapListener {

    /* renamed from: a */
    private View$OnTouchListenerC22295d f67819a;

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    public GestureDetector$OnDoubleTapListenerC22286b(View$OnTouchListenerC22295d dVar) {
        m66a(dVar);
    }

    /* renamed from: a */
    public void m66a(View$OnTouchListenerC22295d dVar) {
        this.f67819a = dVar;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        RectF displayRect;
        View$OnTouchListenerC22295d dVar = this.f67819a;
        if (dVar == null) {
            return false;
        }
        ImageView c = dVar.m28c();
        if (!(this.f67819a.m24d() == null || (displayRect = this.f67819a.getDisplayRect()) == null)) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (displayRect.contains(x, y)) {
                this.f67819a.m24d().mo3a(c, (x - displayRect.left) / displayRect.width(), (y - displayRect.top) / displayRect.height());
                return true;
            }
            this.f67819a.m24d().mo4a();
        }
        if (this.f67819a.m20e() != null) {
            this.f67819a.m20e().mo0a(c, motionEvent.getX(), motionEvent.getY());
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        View$OnTouchListenerC22295d dVar = this.f67819a;
        if (dVar == null) {
            return false;
        }
        try {
            float scale = dVar.getScale();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (scale < this.f67819a.getMediumScale()) {
                this.f67819a.setScale(this.f67819a.getMediumScale(), x, y, true);
            } else if (scale < this.f67819a.getMediumScale() || scale >= this.f67819a.getMaximumScale()) {
                this.f67819a.setScale(this.f67819a.getMinimumScale(), x, y, true);
            } else {
                this.f67819a.setScale(this.f67819a.getMaximumScale(), x, y, true);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return true;
    }
}
