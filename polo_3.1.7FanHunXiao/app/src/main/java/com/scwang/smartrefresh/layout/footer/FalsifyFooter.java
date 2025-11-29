package com.scwang.smartrefresh.layout.footer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.support.annotation.NonNull;
import android.support.p001v4.widget.SlidingPaneLayout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.scwang.smartrefresh.layout.R$string;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import p067e.p282r.p283a.p284a.p285a.RefreshFooter;
import p067e.p282r.p283a.p284a.p285a.RefreshKernel;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p290f.SmartUtil;

/* loaded from: classes.dex */
public class FalsifyFooter extends InternalAbstract implements RefreshFooter {

    /* renamed from: e */
    public RefreshKernel f4429e;

    public FalsifyFooter(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    /* renamed from: a */
    public void mo4748a(@NonNull RefreshKernel iVar, int i, int i2) {
        this.f4429e = iVar;
        iVar.getRefreshLayout().setEnableAutoLoadMore(false);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    /* renamed from: b */
    public void mo4745b(@NonNull RefreshLayout jVar, int i, int i2) {
        if (this.f4429e != null) {
            jVar.closeHeaderOrFooter();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int a = SmartUtil.m4718a(5.0f);
            Context context = getContext();
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(SlidingPaneLayout.DEFAULT_FADE_COLOR);
            paint.setStrokeWidth(SmartUtil.m4718a(1.0f));
            float f = a;
            paint.setPathEffect(new DashPathEffect(new float[]{f, f, f, f}, 1.0f));
            canvas.drawRect(f, f, getWidth() - a, getBottom() - a, paint);
            TextView textView = new TextView(context);
            textView.setText(context.getString(R$string.srl_component_falsify, FalsifyFooter.class.getSimpleName(), Float.valueOf(SmartUtil.m4717a(getHeight()))));
            textView.setTextColor(SlidingPaneLayout.DEFAULT_FADE_COLOR);
            textView.setGravity(17);
            textView.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(getHeight(), AntiCollisionHashMap.MAXIMUM_CAPACITY));
            textView.layout(0, 0, getWidth(), getHeight());
            textView.draw(canvas);
        }
    }

    public FalsifyFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }
}
