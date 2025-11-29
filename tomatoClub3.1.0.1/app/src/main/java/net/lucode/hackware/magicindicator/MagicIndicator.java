package net.lucode.hackware.magicindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public class MagicIndicator extends FrameLayout {
    private hw a;

    public MagicIndicator(Context context) {
        super(context);
    }

    public void a(int i, float f, int i2) {
        hw hwVar = this.a;
        if (hwVar != null) {
            hwVar.onPageScrolled(i, f, i2);
        }
    }

    public void b(int i) {
        hw hwVar = this.a;
        if (hwVar != null) {
            hwVar.onPageSelected(i);
        }
    }

    public hw getNavigator() {
        return this.a;
    }

    public void setNavigator(hw hwVar) {
        hw hwVar2 = this.a;
        if (hwVar2 != hwVar) {
            if (hwVar2 != null) {
                hwVar2.b();
            }
            this.a = hwVar;
            removeAllViews();
            if (this.a instanceof View) {
                addView((View) this.a, new FrameLayout.LayoutParams(-1, -1));
                this.a.a();
            }
        }
    }

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a(int i) {
        hw hwVar = this.a;
        if (hwVar != null) {
            hwVar.onPageScrollStateChanged(i);
        }
    }
}
