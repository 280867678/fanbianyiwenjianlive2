package tencent.p488p;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* renamed from: tencent.p.b */
/* loaded from: classes.dex */
public class ActionBarBackgroundDrawable extends Drawable {

    /* renamed from: a */
    public final ActionBarContainer f16642a;

    public ActionBarBackgroundDrawable(ActionBarContainer actionBarContainer) {
        this.f16642a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f16642a;
        if (actionBarContainer.f158h) {
            Drawable drawable = actionBarContainer.f157g;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f155e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.f16642a;
        Drawable drawable3 = actionBarContainer2.f156f;
        if (drawable3 != null && actionBarContainer2.f159i) {
            drawable3.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f16642a;
        if (actionBarContainer.f158h) {
            Drawable drawable = actionBarContainer.f157g;
            if (drawable != null) {
                drawable.getOutline(outline);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f155e;
        if (drawable2 != null) {
            drawable2.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
