package it.sephiroth.android.library.imagezoom.p473a;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import java.io.InputStream;

/* renamed from: it.sephiroth.android.library.imagezoom.a.a */
/* loaded from: classes.dex */
public class C18633a extends Drawable implements AbstractC18634b {

    /* renamed from: a */
    protected Bitmap f59304a;

    /* renamed from: b */
    protected Paint f59305b;

    /* renamed from: c */
    protected int f59306c;

    /* renamed from: d */
    protected int f59307d;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C18633a(Bitmap bitmap) {
        this.f59304a = bitmap;
        Bitmap bitmap2 = this.f59304a;
        if (bitmap2 != null) {
            this.f59306c = bitmap2.getWidth();
            this.f59307d = this.f59304a.getHeight();
        } else {
            this.f59306c = 0;
            this.f59307d = 0;
        }
        this.f59305b = new Paint();
        this.f59305b.setDither(true);
        this.f59305b.setFilterBitmap(true);
    }

    /* renamed from: a */
    public void m14995a(Bitmap bitmap) {
        this.f59304a = bitmap;
    }

    public C18633a(Resources resources, InputStream inputStream) {
        this(BitmapFactory.decodeStream(inputStream));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f59304a;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(this.f59304a, 0.0f, 0.0f, this.f59305b);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f59305b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f59305b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f59306c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f59307d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f59306c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f59307d;
    }

    /* renamed from: a */
    public void m14994a(boolean z) {
        this.f59305b.setAntiAlias(z);
        invalidateSelf();
    }

    @Override // it.sephiroth.android.library.imagezoom.p473a.AbstractC18634b
    /* renamed from: a */
    public Bitmap mo14992a() {
        return this.f59304a;
    }

    /* renamed from: b */
    public Paint m14993b() {
        return this.f59305b;
    }
}
