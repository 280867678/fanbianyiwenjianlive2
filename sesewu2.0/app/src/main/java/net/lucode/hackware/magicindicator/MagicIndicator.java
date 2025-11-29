package net.lucode.hackware.magicindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import tencent.p208ft.IPagerNavigator;

/* loaded from: classes.dex */
public class MagicIndicator extends FrameLayout {

    /* renamed from: a */
    public IPagerNavigator f5002a;

    public MagicIndicator(Context context) {
        super(context);
    }

    public IPagerNavigator getNavigator() {
        return this.f5002a;
    }

    public void setNavigator(IPagerNavigator aVar) {
        IPagerNavigator aVar2 = this.f5002a;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.mo8528b();
            }
            this.f5002a = aVar;
            removeAllViews();
            if (this.f5002a instanceof View) {
                addView((View) this.f5002a, new FrameLayout.LayoutParams(-1, -1));
                this.f5002a.mo8529a();
            }
        }
    }

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
