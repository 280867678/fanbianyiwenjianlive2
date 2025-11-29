package com.limit.cache.p343ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.C0453b;
import com.p486fq.p000x2d5a7ca1.R;

/* renamed from: com.limit.cache.ui.widget.BorderImageView */
/* loaded from: classes.dex */
public class BorderImageView extends AppCompatImageView {

    /* renamed from: c */
    private int f22314c;

    /* renamed from: d */
    private int f22315d = 2;

    public BorderImageView(Context context) {
        super(context);
    }

    public BorderImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22314c = C0453b.m2466b(context, R.color.color_eeeeee);
        m26611c();
    }

    /* renamed from: c */
    private void m26611c() {
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = new Paint();
        int width = getWidth();
        int height = getHeight();
        paint.setAntiAlias(true);
        paint.setColor(this.f22314c);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f22315d);
        canvas.drawRoundRect(2.5f, 2.5f, width - 2.5f, height - 2.5f, 20.0f, 20.0f, paint);
    }

    public void setBorderColor(int i) {
        this.f22314c = i;
    }

    public void setBorderWidth(int i) {
        this.f22315d = i;
    }
}
