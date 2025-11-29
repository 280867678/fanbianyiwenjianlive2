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
    final ActionBarContainer f1527a;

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
        this.f1527a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!this.f1527a.f902d) {
            if (this.f1527a.f899a != null) {
                this.f1527a.f899a.draw(canvas);
            }
            if (this.f1527a.f900b != null && this.f1527a.f903e) {
                this.f1527a.f900b.draw(canvas);
            }
        } else if (this.f1527a.f901c != null) {
            this.f1527a.f901c.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(21)
    public void getOutline(@NonNull Outline outline) {
        if (this.f1527a.f902d) {
            if (this.f1527a.f901c != null) {
                this.f1527a.f901c.getOutline(outline);
            }
        } else if (this.f1527a.f899a != null) {
            this.f1527a.f899a.getOutline(outline);
        }
    }
}
