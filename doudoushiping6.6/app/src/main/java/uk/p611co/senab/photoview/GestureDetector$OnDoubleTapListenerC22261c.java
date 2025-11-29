package uk.p611co.senab.photoview;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;

/* renamed from: uk.co.senab.photoview.c */
/* loaded from: classes.dex */
public class GestureDetector$OnDoubleTapListenerC22261c implements GestureDetector.OnDoubleTapListener {

    /* renamed from: a */
    private View$OnTouchListenerC22267e f67746a;

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    public GestureDetector$OnDoubleTapListenerC22261c(View$OnTouchListenerC22267e eVar) {
        m127a(eVar);
    }

    /* renamed from: a */
    public void m127a(View$OnTouchListenerC22267e eVar) {
        this.f67746a = eVar;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        RectF displayRect;
        View$OnTouchListenerC22267e eVar = this.f67746a;
        if (eVar == null) {
            return false;
        }
        ImageView c = eVar.m102c();
        if (!(this.f67746a.getOnPhotoTapListener() == null || (displayRect = this.f67746a.getDisplayRect()) == null)) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (displayRect.contains(x, y)) {
                this.f67746a.getOnPhotoTapListener().m83a(c, (x - displayRect.left) / displayRect.width(), (y - displayRect.top) / displayRect.height());
                return true;
            }
            this.f67746a.getOnPhotoTapListener().m84a();
        }
        if (this.f67746a.getOnViewTapListener() != null) {
            this.f67746a.getOnViewTapListener().m80a(c, motionEvent.getX(), motionEvent.getY());
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        View$OnTouchListenerC22267e eVar = this.f67746a;
        if (eVar == null) {
            return false;
        }
        try {
            float scale = eVar.getScale();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (scale < this.f67746a.getMediumScale()) {
                this.f67746a.setScale(this.f67746a.getMediumScale(), x, y, true);
            } else if (scale < this.f67746a.getMediumScale() || scale >= this.f67746a.getMaximumScale()) {
                this.f67746a.setScale(this.f67746a.getMinimumScale(), x, y, true);
            } else {
                this.f67746a.setScale(this.f67746a.getMaximumScale(), x, y, true);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return true;
    }
}
