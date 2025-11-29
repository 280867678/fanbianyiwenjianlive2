package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.C5598R;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p288a.RefreshHeader;
import com.scwang.smartrefresh.layout.p288a.RefreshKernel;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p290c.DensityUtil;

/* loaded from: classes2.dex */
public class FalsifyHeader extends InternalAbstract implements RefreshHeader {

    /* renamed from: a */
    protected RefreshKernel f29909a;

    public FalsifyHeader(Context context) {
        this(context, null);
    }

    public FalsifyHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FalsifyHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int a = DensityUtil.m5885a(5.0f);
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(-858993460);
            paint.setStrokeWidth(DensityUtil.m5885a(1.0f));
            float f = a;
            paint.setPathEffect(new DashPathEffect(new float[]{f, f, f, f}, 1.0f));
            canvas.drawRect(f, f, getWidth() - a, getBottom() - a, paint);
            TextView textView = new TextView(getContext());
            textView.setText(getResources().getString(C5598R.string.srl_component_falsify, getClass().getSimpleName(), Float.valueOf(DensityUtil.m5884a(getHeight()))));
            textView.setTextColor(-858993460);
            textView.setGravity(17);
            textView.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            textView.layout(0, 0, getWidth(), getHeight());
            textView.draw(canvas);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public void mo5813a(@NonNull RefreshKernel iVar, int i, int i2) {
        this.f29909a = iVar;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public void mo5812a(@NonNull RefreshLayout jVar, int i, int i2) {
        RefreshKernel iVar = this.f29909a;
        if (iVar != null) {
            iVar.mo5963a(RefreshState.None);
            this.f29909a.mo5963a(RefreshState.RefreshFinish);
        }
    }
}
