package android.support.p036v7.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* renamed from: android.support.v7.widget.b */
/* loaded from: classes.dex */
class ActionBarBackgroundDrawable extends Drawable {

    /* renamed from: a */
    final ActionBarContainer f4020a;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public ActionBarBackgroundDrawable(ActionBarContainer actionBarContainer) {
        this.f4020a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!this.f4020a.f3343d) {
            if (this.f4020a.f3340a != null) {
                this.f4020a.f3340a.draw(canvas);
            }
            if (this.f4020a.f3341b != null && this.f4020a.f3344e) {
                this.f4020a.f3341b.draw(canvas);
            }
        } else if (this.f4020a.f3342c != null) {
            this.f4020a.f3342c.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f4020a.f3343d) {
            if (this.f4020a.f3342c != null) {
                this.f4020a.f3342c.getOutline(outline);
            }
        } else if (this.f4020a.f3340a != null) {
            this.f4020a.f3340a.getOutline(outline);
        }
    }
}
