package com.scwang.smartrefresh.layout.footer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.C6668R;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p317a.RefreshFooter;
import com.scwang.smartrefresh.layout.p317a.RefreshKernel;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p319c.C6692b;

/* loaded from: classes2.dex */
public class FalsifyFooter extends InternalAbstract implements RefreshFooter {

    /* renamed from: a */
    private RefreshKernel f33488a;

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshFooter
    /* renamed from: a */
    public boolean mo5756a(boolean z) {
        return false;
    }

    public FalsifyFooter(Context context) {
        this(context, null);
    }

    public FalsifyFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FalsifyFooter(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int a = C6692b.m5806a(5.0f);
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(-858993460);
            paint.setStrokeWidth(C6692b.m5806a(1.0f));
            float f = a;
            paint.setPathEffect(new DashPathEffect(new float[]{f, f, f, f}, 1.0f));
            canvas.drawRect(f, f, getWidth() - a, getBottom() - a, paint);
            TextView textView = new TextView(getContext());
            textView.setText(getResources().getString(C6668R.string.srl_component_falsify, getClass().getSimpleName(), Float.valueOf(C6692b.m5805a(getHeight()))));
            textView.setTextColor(-858993460);
            textView.setGravity(17);
            textView.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            textView.layout(0, 0, getWidth(), getHeight());
            textView.draw(canvas);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public void mo5734a(@NonNull RefreshKernel iVar, int i, int i2) {
        this.f33488a = iVar;
        iVar.mo5890a().mo5866M(false);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public void mo5733a(@NonNull RefreshLayout jVar, int i, int i2) {
        RefreshKernel iVar = this.f33488a;
        if (iVar != null) {
            iVar.mo5884a(RefreshState.None);
            this.f33488a.mo5884a(RefreshState.LoadFinish);
        }
    }
}
