package com.shizhefei.view.indicator.p400b;

import android.view.View;
import android.widget.TextView;
import com.shizhefei.view.indicator.Indicator;
import com.shizhefei.view.p398a.ColorGradient;

/* renamed from: com.shizhefei.view.indicator.b.a */
/* loaded from: classes.dex */
public class OnTransitionTextListener implements Indicator.AbstractC3807e {

    /* renamed from: c */
    private ColorGradient f17884c;

    /* renamed from: a */
    private float f17882a = -1.0f;

    /* renamed from: b */
    private float f17883b = -1.0f;

    /* renamed from: d */
    private float f17885d = -1.0f;

    /* renamed from: e */
    private boolean f17886e = false;

    /* renamed from: a */
    public final OnTransitionTextListener m6429a(int i, int i2) {
        this.f17884c = new ColorGradient(i2, i, 100);
        return this;
    }

    /* renamed from: a */
    public TextView m6428a(View view, int i) {
        return (TextView) view;
    }

    @Override // com.shizhefei.view.indicator.Indicator.AbstractC3807e
    /* renamed from: a */
    public void mo6424a(View view, int i, float f) {
        TextView a = m6428a(view, i);
        ColorGradient aVar = this.f17884c;
        if (aVar != null) {
            a.setTextColor(aVar.m6453a((int) (100.0f * f)));
        }
        float f2 = this.f17883b;
        if (f2 > 0.0f && this.f17882a > 0.0f) {
            if (this.f17886e) {
                a.setTextSize(0, f2 + (this.f17885d * f));
            } else {
                a.setTextSize(f2 + (this.f17885d * f));
            }
        }
    }
}
