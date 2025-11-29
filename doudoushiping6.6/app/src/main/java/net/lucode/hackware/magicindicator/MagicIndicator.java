package net.lucode.hackware.magicindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import net.lucode.hackware.magicindicator.p523a.AbstractC19946a;

/* loaded from: classes.dex */
public class MagicIndicator extends FrameLayout {

    /* renamed from: a */
    private AbstractC19946a f61171a;

    public MagicIndicator(Context context) {
        super(context);
    }

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
    public void m8686a(int i, float f, int i2) {
        AbstractC19946a aVar = this.f61171a;
        if (aVar != null) {
            aVar.mo8658a(i, f, i2);
        }
    }

    /* renamed from: a */
    public void m8687a(int i) {
        AbstractC19946a aVar = this.f61171a;
        if (aVar != null) {
            aVar.mo8659a(i);
        }
    }

    /* renamed from: b */
    public void m8685b(int i) {
        AbstractC19946a aVar = this.f61171a;
        if (aVar != null) {
            aVar.mo8655b(i);
        }
    }

    public AbstractC19946a getNavigator() {
        return this.f61171a;
    }

    public void setNavigator(AbstractC19946a aVar) {
        AbstractC19946a aVar2 = this.f61171a;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.mo8656b();
            }
            this.f61171a = aVar;
            removeAllViews();
            if (this.f61171a instanceof View) {
                addView((View) this.f61171a, new FrameLayout.LayoutParams(-1, -1));
                this.f61171a.mo8660a();
            }
        }
    }
}
