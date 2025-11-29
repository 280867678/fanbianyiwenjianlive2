package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* renamed from: androidx.appcompat.widget.b */
/* loaded from: classes.dex */
class ActionBarBackgroundDrawable extends Drawable {

    /* renamed from: a */
    final ActionBarContainer f1533a;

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
        this.f1533a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!this.f1533a.f909d) {
            if (this.f1533a.f906a != null) {
                this.f1533a.f906a.draw(canvas);
            }
            if (this.f1533a.f907b != null && this.f1533a.f910e) {
                this.f1533a.f907b.draw(canvas);
            }
        } else if (this.f1533a.f908c != null) {
            this.f1533a.f908c.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(21)
    public void getOutline(@NonNull Outline outline) {
        if (this.f1533a.f909d) {
            if (this.f1533a.f908c != null) {
                this.f1533a.f908c.getOutline(outline);
            }
        } else if (this.f1533a.f906a != null) {
            this.f1533a.f906a.getOutline(outline);
        }
    }
}
