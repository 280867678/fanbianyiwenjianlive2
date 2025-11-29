package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.b */
/* loaded from: classes.dex */
public class C0210b extends Drawable {

    /* renamed from: a */
    final ActionBarContainer f1082a;

    public C0210b(ActionBarContainer actionBarContainer) {
        this.f1082a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f1082a;
        if (actionBarContainer.f659h) {
            Drawable drawable = actionBarContainer.f658g;
            if (drawable == null) {
                return;
            }
            drawable.draw(canvas);
            return;
        }
        Drawable drawable2 = actionBarContainer.f656e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.f1082a;
        Drawable drawable3 = actionBarContainer2.f657f;
        if (drawable3 == null || !actionBarContainer2.f660i) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable;
        ActionBarContainer actionBarContainer = this.f1082a;
        if (actionBarContainer.f659h) {
            drawable = actionBarContainer.f658g;
            if (drawable == null) {
                return;
            }
        } else {
            drawable = actionBarContainer.f656e;
            if (drawable == null) {
                return;
            }
        }
        drawable.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
