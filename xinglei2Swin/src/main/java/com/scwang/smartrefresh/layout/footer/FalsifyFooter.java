package com.scwang.smartrefresh.layout.footer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.R;
import com.scwang.smartrefresh.layout.api.RefreshFooter;
import com.scwang.smartrefresh.layout.api.RefreshKernel;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.util.DensityUtil;

public class FalsifyFooter extends InternalAbstract implements RefreshFooter {
    private RefreshKernel mRefreshKernel;

    public boolean setNoMoreData(boolean z) {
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

    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int dp2px = DensityUtil.dp2px(5.0f);
            Context context = getContext();
            Paint paint = new Paint();
            paint.setStyle(Style.STROKE);
            paint.setColor(-858993460);
            paint.setStrokeWidth((float) DensityUtil.dp2px(1.0f));
            r4 = new float[4];
            float f = (float) dp2px;
            r4[0] = f;
            r4[1] = f;
            r4[2] = f;
            r4[3] = f;
            paint.setPathEffect(new DashPathEffect(r4, 1.0f));
            canvas.drawRect(f, f, (float) (getWidth() - dp2px), (float) (getBottom() - dp2px), paint);
            View textView = new TextView(context);
            textView.setText(context.getString(R.string.srl_component_falsify, new Object[]{FalsifyFooter.class.getSimpleName(), Float.valueOf(DensityUtil.px2dp(getHeight()))}));
            textView.setTextColor(-858993460);
            textView.setGravity(17);
            textView.measure(MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            textView.layout(0, 0, getWidth(), getHeight());
            textView.draw(canvas);
        }
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.mRefreshKernel = refreshKernel;
        refreshKernel.getRefreshLayout().setEnableAutoLoadMore(0);
    }

    public void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        refreshLayout = this.mRefreshKernel;
        if (refreshLayout != null) {
            refreshLayout.setState(RefreshState.None);
            this.mRefreshKernel.setState(RefreshState.LoadFinish);
        }
    }
}
