package net.lucode.hackware.magicindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import net.lucode.hackware.magicindicator.g.a;

/* loaded from: classes.dex */
public class MagicIndicator extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private a f13001a;

    public MagicIndicator(Context context) {
        super(context);
    }

    public void a(int i2, float f2, int i3) {
        a aVar = this.f13001a;
        if (aVar != null) {
            aVar.onPageScrolled(i2, f2, i3);
        }
    }

    public void b(int i2) {
        a aVar = this.f13001a;
        if (aVar != null) {
            aVar.onPageSelected(i2);
        }
    }

    public a getNavigator() {
        return this.f13001a;
    }

    public void setNavigator(a aVar) {
        a aVar2 = this.f13001a;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.c();
            }
            this.f13001a = aVar;
            removeAllViews();
            if (this.f13001a instanceof View) {
                addView((View) this.f13001a, new FrameLayout.LayoutParams(-1, -1));
                this.f13001a.b();
            }
        }
    }

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a(int i2) {
        a aVar = this.f13001a;
        if (aVar != null) {
            aVar.onPageScrollStateChanged(i2);
        }
    }
}
