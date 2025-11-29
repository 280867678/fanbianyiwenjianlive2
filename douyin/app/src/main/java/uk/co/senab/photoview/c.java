package uk.co.senab.photoview;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: DefaultOnDoubleTapListener.java */
/* loaded from: classes2.dex */
public class c implements GestureDetector.OnDoubleTapListener {
    private e o0;

    public c(e eVar) {
        a(eVar);
    }

    public void a(e eVar) {
        this.o0 = eVar;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        e eVar = this.o0;
        if (eVar == null) {
            return false;
        }
        try {
            float scale = eVar.getScale();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (scale < this.o0.getMediumScale()) {
                this.o0.a(this.o0.getMediumScale(), x, y, true);
            } else if (scale < this.o0.getMediumScale() || scale >= this.o0.getMaximumScale()) {
                this.o0.a(this.o0.getMinimumScale(), x, y, true);
            } else {
                this.o0.a(this.o0.getMaximumScale(), x, y, true);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        RectF displayRect;
        e eVar = this.o0;
        if (eVar == null) {
            return false;
        }
        ImageView d2 = eVar.d();
        if (!(this.o0.e() == null || (displayRect = this.o0.getDisplayRect()) == null)) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (displayRect.contains(x, y)) {
                this.o0.e().a(d2, (x - displayRect.left) / displayRect.width(), (y - displayRect.top) / displayRect.height());
                return true;
            }
            this.o0.e().a();
        }
        if (this.o0.getOnViewTapListener() != null) {
            this.o0.getOnViewTapListener().a(d2, motionEvent.getX(), motionEvent.getY());
        }
        return false;
    }
}
