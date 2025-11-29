package com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.footer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.api.RefreshFooter;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

/* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.footer.FalsifyFooter */
/* loaded from: classes11.dex */
public class FalsifyFooter extends InternalAbstract implements RefreshFooter {
    private RefreshKernel mRefreshKernel;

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
            int dp2px = SmartUtil.dp2px(5.0f);
            Context context = getContext();
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(-858993460);
            paint.setStrokeWidth(SmartUtil.dp2px(1.0f));
            float f = dp2px;
            paint.setPathEffect(new DashPathEffect(new float[]{f, f, f, f}, 1.0f));
            canvas.drawRect(f, f, getWidth() - dp2px, getBottom() - dp2px, paint);
            TextView textView = new TextView(context);
            textView.setText(context.getString(C6128R.string.fq_srl_component_falsify, FalsifyFooter.class.getSimpleName(), Float.valueOf(SmartUtil.px2dp(getHeight()))));
            textView.setTextColor(-858993460);
            textView.setGravity(17);
            textView.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            textView.layout(0, 0, getWidth(), getHeight());
            textView.draw(canvas);
        }
    }

    @Override // com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.mRefreshKernel = refreshKernel;
        refreshKernel.getRefreshLayout().setEnableAutoLoadMore(false);
    }

    @Override // com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        if (this.mRefreshKernel != null) {
            refreshLayout.closeHeaderOrFooter();
        }
    }
}
