package com.gen.mh.webapp_extensions.views.camera;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.support.v4.view.ViewCompat;
import android.view.View;

/* loaded from: classes.dex */
public class b extends View {
    Paint a = new Paint();
    Paint b = new Paint();

    public b(Context context) {
        super(context);
        this.a.setColor(0);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.a.setStyle(Paint.Style.FILL);
        this.b.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.b.setStrokeWidth(getContext().getResources().getDisplayMetrics().density * 1.0f);
        this.b.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (getContext() != null) {
            canvas.drawColor(Color.argb(85, 0, 0, 0));
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            Rect rect = new Rect();
            float f = getContext().getResources().getDisplayMetrics().density * 240.0f;
            float f2 = width;
            rect.left = (int) ((f2 - f) / 2.0f);
            float f3 = height;
            rect.top = (int) ((f3 - f) / 2.0f);
            rect.right = (int) ((f2 + f) / 2.0f);
            rect.bottom = (int) ((f3 + f) / 2.0f);
            canvas.drawRect(rect, this.a);
            canvas.drawRect(rect, this.b);
        }
    }
}
