package com.slzhibo.library.p018ui.view.widget.heard;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.support.p004v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.slzhibo.library.R$drawable;

/* renamed from: com.slzhibo.library.ui.view.widget.heard.RxHeartView */
/* loaded from: classes2.dex */
public class RxHeartView extends AppCompatImageView {

    /* renamed from: d */
    public static final Paint f8680d = new Paint(3);

    /* renamed from: e */
    public static final Canvas f8681e = new Canvas();

    /* renamed from: f */
    public static Bitmap f8682f;

    /* renamed from: g */
    public static Bitmap f8683g;

    /* renamed from: b */
    public int f8684b = R$drawable.anim_heart;

    /* renamed from: c */
    public int f8685c = R$drawable.anim_heart_border;

    public RxHeartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
    public static Bitmap m13897a(int i, int i2) {
        try {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
            return null;
        }
    }

    public void setColor(int i) {
        setImageDrawable(new BitmapDrawable(getResources(), m13898a(i)));
    }

    public void setColorAndDrawables(int i, int i2, int i3) {
        if (i2 != this.f8684b) {
            f8682f = null;
        }
        if (i3 != this.f8685c) {
            f8683g = null;
        }
        this.f8684b = i2;
        this.f8685c = i3;
        setColor(i);
    }

    /* renamed from: a */
    public final Bitmap m13898a(int i) {
        if (f8682f == null) {
            f8682f = BitmapFactory.decodeResource(getResources(), this.f8684b);
        }
        if (f8683g == null) {
            f8683g = BitmapFactory.decodeResource(getResources(), this.f8685c);
        }
        Bitmap bitmap = f8682f;
        Bitmap bitmap2 = f8683g;
        Bitmap a = m13897a(bitmap2.getWidth(), bitmap2.getHeight());
        if (a == null) {
            return null;
        }
        Canvas canvas = f8681e;
        canvas.setBitmap(a);
        Paint paint = f8680d;
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint);
        paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_ATOP));
        canvas.drawBitmap(bitmap, (bitmap2.getWidth() - bitmap.getWidth()) / 2.0f, (bitmap2.getHeight() - bitmap.getHeight()) / 2.0f, paint);
        paint.setColorFilter(null);
        canvas.setBitmap(null);
        return a;
    }

    public RxHeartView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public RxHeartView(Context context) {
        super(context);
    }
}
