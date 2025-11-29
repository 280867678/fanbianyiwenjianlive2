package com.limit.cache.p348ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.C0464b;
import com.p490wr.p491xf0493707.R;

/* renamed from: com.limit.cache.ui.widget.BorderImageView */
/* loaded from: classes.dex */
public class BorderImageView extends AppCompatImageView {

    /* renamed from: c */
    private int f25212c;

    /* renamed from: d */
    private int f25213d = 2;

    public BorderImageView(Context context) {
        super(context);
    }

    public BorderImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25212c = C0464b.m25682b(context, R.color.color_eeeeee);
        m5455c();
    }

    /* renamed from: c */
    private void m5455c() {
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = new Paint();
        int width = getWidth();
        int height = getHeight();
        paint.setAntiAlias(true);
        paint.setColor(this.f25212c);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f25213d);
        canvas.drawRoundRect(2.5f, 2.5f, width - 2.5f, height - 2.5f, 20.0f, 20.0f, paint);
    }

    public void setBorderColor(int i) {
        this.f25212c = i;
    }

    public void setBorderWidth(int i) {
        this.f25213d = i;
    }
}
