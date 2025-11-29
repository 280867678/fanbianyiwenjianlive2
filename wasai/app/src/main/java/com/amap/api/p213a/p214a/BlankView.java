package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import com.tencent.imsdk.TIMImageElem;

/* renamed from: com.amap.api.a.a.ew */
/* loaded from: classes.dex */
public class BlankView extends View {

    /* renamed from: a */
    public static final int f9496a = Color.argb((int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN, 235, 235, 235);

    /* renamed from: b */
    public static final int f9497b = Color.argb((int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN, 21, 21, 21);

    /* renamed from: c */
    private Paint f9498c = new Paint();

    public BlankView(Context context) {
        super(context);
        this.f9498c.setAntiAlias(true);
        this.f9498c.setColor(f9496a);
    }

    /* renamed from: a */
    public void m15292a(int i) {
        Paint paint = this.f9498c;
        if (paint != null) {
            paint.setColor(i);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f9498c);
    }

    /* renamed from: a */
    public void m15291a(boolean z) {
        if (z) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }
}
