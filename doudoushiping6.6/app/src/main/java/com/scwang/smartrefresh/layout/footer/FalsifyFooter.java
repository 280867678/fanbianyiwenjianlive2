package com.scwang.smartrefresh.layout.footer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.support.annotation.AbstractC0208af;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.scwang.smartrefresh.layout.C11503R;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p316a.AbstractC11532f;
import com.scwang.smartrefresh.layout.p316a.AbstractC11535i;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p318c.animationInterpolatorC11547b;

/* loaded from: classes4.dex */
public class FalsifyFooter extends InternalAbstract implements AbstractC11532f {

    /* renamed from: a */
    private AbstractC11535i f39552a;

    public FalsifyFooter(Context context) {
        this(context, null);
    }

    public FalsifyFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int a = animationInterpolatorC11547b.m33316a(5.0f);
            Context context = getContext();
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(-858993460);
            paint.setStrokeWidth(animationInterpolatorC11547b.m33316a(1.0f));
            float f = a;
            paint.setPathEffect(new DashPathEffect(new float[]{f, f, f, f}, 1.0f));
            canvas.drawRect(f, f, getWidth() - a, getBottom() - a, paint);
            TextView textView = new TextView(context);
            textView.setText(context.getString(C11503R.string.srl_component_falsify, getClass().getSimpleName(), Float.valueOf(animationInterpolatorC11547b.m33315a(getHeight()))));
            textView.setTextColor(-858993460);
            textView.setGravity(17);
            textView.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            textView.layout(0, 0, getWidth(), getHeight());
            textView.draw(canvas);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public void mo33248a(@AbstractC0208af AbstractC11535i iVar, int i, int i2) {
        this.f39552a = iVar;
        iVar.mo33399a().mo33353f(false);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public void mo33247a(@AbstractC0208af AbstractC11536j jVar, int i, int i2) {
        if (this.f39552a != null) {
            jVar.mo33352g();
        }
    }
}
