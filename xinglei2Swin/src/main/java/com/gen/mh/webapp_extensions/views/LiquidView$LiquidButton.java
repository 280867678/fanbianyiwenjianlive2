package com.gen.mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.widget.RelativeLayout.LayoutParams;
import com.gen.mh.webapp_extensions.views.LiquidView.CircleView;
import com.gen.mh.webapp_extensions.views.LiquidView.DotView;
import com.gen.mh.webapps.utils.Utils;

class LiquidView$LiquidButton extends CircleView {
    CircleView dot1;
    DotView dot2;
    CircleView dot3;
    private float progress;
    int strokeWidth;
    final /* synthetic */ LiquidView this$0;

    public LiquidView$LiquidButton(LiquidView liquidView, Context context) {
        this.this$0 = liquidView;
        super(context);
        this.progress = 0.0f;
        this.paint = new Paint();
        this.paint.setStyle(Style.FILL);
        this.paint.setColor(1275068416);
        this.paint.setAntiAlias(true);
        this.paint.setDither(true);
        liquidView.circlePaint = new Paint();
        liquidView.circlePaint.setColor(-1);
        liquidView.circlePaint.setStyle(Style.STROKE);
        this.strokeWidth = (int) Utils.d2p(getContext(), 1);
        liquidView.circlePaint.setStrokeWidth((float) this.strokeWidth);
        liquidView.circlePaint.setAntiAlias(true);
        liquidView.circlePaint.setDither(true);
        this.dot1 = new CircleView(context);
        this.dot2 = new DotView(liquidView, context);
        this.dot3 = new CircleView(context);
        liquidView = new Paint();
        liquidView.setStyle(Style.FILL);
        liquidView.setColor(-1);
        liquidView.setAntiAlias(true);
        liquidView.setDither(true);
        context = this.dot1;
        DotView dotView = this.dot2;
        this.dot3.paint = liquidView;
        dotView.paint = liquidView;
        context.paint = liquidView;
        liquidView = Utils.d2p(getContext(), 1);
        int i = (int) (4.0f * liquidView);
        context = new LayoutParams(i, i);
        context.addRule(13, -1);
        this.dot1.setLayoutParams(context);
        addView(this.dot1);
        liquidView = (int) (liquidView * 16.0f);
        context = new LayoutParams(liquidView, liquidView);
        context.addRule(13, -1);
        this.dot2.setLayoutParams(context);
        addView(this.dot2);
        liquidView = new LayoutParams(i, i);
        liquidView.addRule(13, -1);
        this.dot3.setLayoutParams(liquidView);
        addView(this.dot3);
        update();
    }

    public float getProgress() {
        return this.progress;
    }

    public void setProgress(float f) {
        if (this.progress != f) {
            this.progress = f;
            update();
        }
    }

    private void update() {
        float d2p = Utils.d2p(getContext(), 1);
        this.dot1.setTranslationX(((this.progress * 10.0f) - 0.4375f) * d2p);
        this.dot2.setTranslationX(0.0f);
        this.dot3.setTranslationX((10.0f - (this.progress * 10.0f)) * d2p);
        this.paint.setColor(-1291845632);
        invalidate();
        d2p = this.progress;
        if (((double) d2p) < 0.2d) {
            this.dot2.setProgress(0.0f);
        } else {
            this.dot2.setProgress((d2p - 0.2f) / 0.8f);
        }
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        float f = (float) width;
        canvas.drawCircle(f, f, (float) (width - (this.strokeWidth / 2)), this.this$0.circlePaint);
    }
}
