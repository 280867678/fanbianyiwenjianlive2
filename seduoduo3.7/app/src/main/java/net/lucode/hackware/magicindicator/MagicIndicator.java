package net.lucode.hackware.magicindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import net.lucode.hackware.magicindicator.abs.IPagerNavigator;

/* loaded from: classes2.dex */
public class MagicIndicator extends FrameLayout {

    /* renamed from: a */
    public IPagerNavigator f41121a;

    public MagicIndicator(Context context) {
        super(context);
    }

    /* renamed from: a */
    public void m3514a(int i, float f, int i2) {
        IPagerNavigator iPagerNavigator = this.f41121a;
        if (iPagerNavigator != null) {
            iPagerNavigator.mo3485a(i, f, i2);
        }
    }

    /* renamed from: b */
    public void m3513b(int i) {
        IPagerNavigator iPagerNavigator = this.f41121a;
        if (iPagerNavigator != null) {
            iPagerNavigator.mo3480b(i);
        }
    }

    public IPagerNavigator getNavigator() {
        return this.f41121a;
    }

    public void setNavigator(IPagerNavigator iPagerNavigator) {
        IPagerNavigator iPagerNavigator2 = this.f41121a;
        if (iPagerNavigator2 != iPagerNavigator) {
            if (iPagerNavigator2 != null) {
                iPagerNavigator2.mo3481b();
            }
            this.f41121a = iPagerNavigator;
            removeAllViews();
            if (this.f41121a instanceof View) {
                addView((View) this.f41121a, new FrameLayout.LayoutParams(-1, -1));
                this.f41121a.mo3487a();
            }
        }
    }

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
    public void m3515a(int i) {
        IPagerNavigator iPagerNavigator = this.f41121a;
        if (iPagerNavigator != null) {
            iPagerNavigator.mo3486a(i);
        }
    }
}
