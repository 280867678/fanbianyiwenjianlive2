package uk.p334co.senab.photoview;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;

/* renamed from: uk.co.senab.photoview.c */
/* loaded from: classes2.dex */
public class DefaultOnDoubleTapListener implements GestureDetector.OnDoubleTapListener {

    /* renamed from: a */
    private View$OnTouchListenerC6619e f34572a;

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    public DefaultOnDoubleTapListener(View$OnTouchListenerC6619e eVar) {
        m72a(eVar);
    }

    /* renamed from: a */
    public void m72a(View$OnTouchListenerC6619e eVar) {
        this.f34572a = eVar;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        RectF displayRect;
        View$OnTouchListenerC6619e eVar = this.f34572a;
        if (eVar == null) {
            return false;
        }
        ImageView c = eVar.m40c();
        if (!(this.f34572a.m35d() == null || (displayRect = this.f34572a.getDisplayRect()) == null)) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (displayRect.contains(x, y)) {
                this.f34572a.m35d().m5a(c, (x - displayRect.left) / displayRect.width(), (y - displayRect.top) / displayRect.height());
                return true;
            }
            this.f34572a.m35d().m6a();
        }
        if (this.f34572a.getOnViewTapListener() != null) {
            this.f34572a.getOnViewTapListener().m1a(c, motionEvent.getX(), motionEvent.getY());
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        View$OnTouchListenerC6619e eVar = this.f34572a;
        if (eVar == null) {
            return false;
        }
        try {
            float scale = eVar.getScale();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (scale < this.f34572a.getMediumScale()) {
                this.f34572a.mo59a(this.f34572a.getMediumScale(), x, y, true);
            } else if (scale < this.f34572a.getMediumScale() || scale >= this.f34572a.getMaximumScale()) {
                this.f34572a.mo59a(this.f34572a.getMinimumScale(), x, y, true);
            } else {
                this.f34572a.mo59a(this.f34572a.getMaximumScale(), x, y, true);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return true;
    }
}
