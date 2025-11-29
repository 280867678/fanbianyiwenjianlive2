package com.p271e.p272a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.widget.ImageView;
import com.p271e.p272a.Picasso;
import com.tencent.imsdk.TIMImageElem;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.e.a.u */
/* loaded from: classes.dex */
public final class PicassoDrawable extends BitmapDrawable {

    /* renamed from: e */
    private static final Paint f14755e = new Paint();

    /* renamed from: a */
    Drawable f14756a;

    /* renamed from: b */
    long f14757b;

    /* renamed from: c */
    boolean f14758c;

    /* renamed from: d */
    int f14759d = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;

    /* renamed from: f */
    private final boolean f14760f;

    /* renamed from: g */
    private final float f14761g;

    /* renamed from: h */
    private final Picasso.EnumC2994d f14762h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m10082a(ImageView imageView, Context context, Bitmap bitmap, Picasso.EnumC2994d dVar, boolean z, boolean z2) {
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).stop();
        }
        imageView.setImageDrawable(new PicassoDrawable(context, bitmap, drawable, dVar, z, z2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m10081a(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
        if (imageView.getDrawable() instanceof AnimationDrawable) {
            ((AnimationDrawable) imageView.getDrawable()).start();
        }
    }

    PicassoDrawable(Context context, Bitmap bitmap, Drawable drawable, Picasso.EnumC2994d dVar, boolean z, boolean z2) {
        super(context.getResources(), bitmap);
        this.f14760f = z2;
        this.f14761g = context.getResources().getDisplayMetrics().density;
        this.f14762h = dVar;
        if (dVar != Picasso.EnumC2994d.MEMORY && !z) {
            this.f14756a = drawable;
            this.f14758c = true;
            this.f14757b = SystemClock.uptimeMillis();
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!this.f14758c) {
            super.draw(canvas);
        } else {
            float uptimeMillis = ((float) (SystemClock.uptimeMillis() - this.f14757b)) / 200.0f;
            if (uptimeMillis >= 1.0f) {
                this.f14758c = false;
                this.f14756a = null;
                super.draw(canvas);
            } else {
                Drawable drawable = this.f14756a;
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                super.setAlpha((int) (this.f14759d * uptimeMillis));
                super.draw(canvas);
                super.setAlpha(this.f14759d);
                if (Build.VERSION.SDK_INT <= 10) {
                    invalidateSelf();
                }
            }
        }
        if (this.f14760f) {
            m10084a(canvas);
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f14759d = i;
        Drawable drawable = this.f14756a;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
        super.setAlpha(i);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f14756a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        super.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f14756a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        super.onBoundsChange(rect);
    }

    /* renamed from: a */
    private void m10084a(Canvas canvas) {
        f14755e.setColor(-1);
        canvas.drawPath(m10083a(new Point(0, 0), (int) (this.f14761g * 16.0f)), f14755e);
        f14755e.setColor(this.f14762h.f14749d);
        canvas.drawPath(m10083a(new Point(0, 0), (int) (this.f14761g * 15.0f)), f14755e);
    }

    /* renamed from: a */
    private static Path m10083a(Point point, int i) {
        Point point2 = new Point(point.x + i, point.y);
        Point point3 = new Point(point.x, point.y + i);
        Path path = new Path();
        path.moveTo(point.x, point.y);
        path.lineTo(point2.x, point2.y);
        path.lineTo(point3.x, point3.y);
        return path;
    }
}
