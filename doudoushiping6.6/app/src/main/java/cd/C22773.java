package cd;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.support.p022v7.widget.ActionBarContainer;

@AbstractC22935(9)
/* renamed from: cd.̗̖̙̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22773 extends Drawable {

    /* renamed from: ̗̙̗̖̙̖̖  reason: not valid java name and contains not printable characters */
    final ActionBarContainer f68908;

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

    public C22773(ActionBarContainer actionBarContainer) {
        this.f68908 = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!this.f68908.̗̖̗̙̖̙̙) {
            if (this.f68908.̗̙̙̗̙̗̗ != null) {
                this.f68908.̗̙̙̗̙̗̗.draw(canvas);
            }
            if (this.f68908.̗̙̗̖̙̙̗ != null && this.f68908.̗̙̗̖̖̙̖) {
                this.f68908.̗̙̗̖̙̙̗.draw(canvas);
            }
        } else if (this.f68908.̗̖̖̗̗̗̗ != null) {
            this.f68908.̗̖̖̗̗̗̗.draw(canvas);
        }
    }
}
