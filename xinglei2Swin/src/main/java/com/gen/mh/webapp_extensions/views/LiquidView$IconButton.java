package com.gen.mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.widget.ImageView.ScaleType;
import android.widget.RelativeLayout.LayoutParams;
import com.gen.mh.webapp_extensions.views.LiquidView.CircleView;
import com.gen.mh.webapps.utils.Utils;

public class LiquidView$IconButton extends CircleView {
    private float fromX;
    private float fromY;
    ImageView imageView;
    private float positionX;
    private float positionY;
    private float toX;
    private float toY;

    public LiquidView$IconButton(Context context) {
        super(context);
        this.paint = new Paint();
        this.paint.setStyle(Style.FILL);
        this.paint.setColor(1275068416);
        this.paint.setAntiAlias(true);
        this.paint.setDither(true);
        this.imageView = new ImageView(context);
        context = new LayoutParams(-2, -2);
        context.addRule(13, -1);
        this.imageView.setLayoutParams(context);
        addView(this.imageView);
        this.imageView.imageView.setScaleType(ScaleType.CENTER_INSIDE);
    }

    public ImageView getImageView() {
        return this.imageView;
    }

    public void setPosition(float f, float f2) {
        this.positionX = f;
        this.positionY = f2;
        float d2p = (float) ((int) Utils.d2p(getContext(), 20));
        setTranslationX(f - d2p);
        setTranslationY(f2 - d2p);
    }

    public void setTarget(float f, float f2, float f3, float f4) {
        this.fromX = f;
        this.fromY = f2;
        this.toX = f3;
        this.toY = f4;
    }

    public void setProgress(float f) {
        setAlpha(f);
        float f2 = 1.0f - f;
        setPosition((this.fromX * f2) + (this.toX * f), (this.fromY * f2) + (this.toY * f));
        setRotation((f2 * 180.0f) * 8.0f);
        Paint paint = this.paint;
        double d = (double) f;
        Double.isNaN(d);
        paint.setColor((((int) (((d * 0.3d) + 0.3d) * 255.0d)) << 24) | 0);
        invalidate();
    }
}
