package com.slzhibo.library.ui.view.widget.magicindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p067e.slzhibo.library.ui.view.widget.magicindicator.p393d.AbstractC5905a;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator */
/* loaded from: classes2.dex */
public class MagicIndicator extends FrameLayout {

    /* renamed from: b */
    public AbstractC5905a f8743b;

    public MagicIndicator(Context context) {
        super(context);
    }

    /* renamed from: a */
    public void m13846a(int i, float f, int i2) {
        AbstractC5905a aVar = this.f8743b;
        if (aVar != null) {
            aVar.onPageScrolled(i, f, i2);
        }
    }

    /* renamed from: b */
    public void m13845b(int i) {
        AbstractC5905a aVar = this.f8743b;
        if (aVar != null) {
            aVar.onPageSelected(i);
        }
    }

    public AbstractC5905a getNavigator() {
        return this.f8743b;
    }

    public void setNavigator(AbstractC5905a aVar) {
        AbstractC5905a aVar2 = this.f8743b;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.mo2077b();
            }
            this.f8743b = aVar;
            removeAllViews();
            if (this.f8743b instanceof View) {
                addView((View) this.f8743b, new FrameLayout.LayoutParams(-1, -1));
                this.f8743b.mo2078a();
            }
        }
    }

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
    public void m13847a(int i) {
        AbstractC5905a aVar = this.f8743b;
        if (aVar != null) {
            aVar.onPageScrollStateChanged(i);
        }
    }
}
