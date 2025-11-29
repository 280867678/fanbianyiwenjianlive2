package com.gen.p172mh.webapps.build.tabbar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.p019v4.internal.view.SupportMenu;
import android.view.View;

/* renamed from: com.gen.mh.webapps.build.tabbar.DotView */
/* loaded from: classes4.dex */
public class DotView extends View {

    /* renamed from: e */
    String f16691e;

    /* renamed from: f */
    String f16692f;

    /* renamed from: g */
    Bitmap f16693g;

    /* renamed from: h */
    int f16694h = 48;

    /* renamed from: i */
    int f16695i = 36;

    /* renamed from: j */
    int f16696j = 25;

    /* renamed from: b */
    Paint f16688b = new Paint();

    /* renamed from: a */
    Paint f16687a = new Paint();

    /* renamed from: c */
    Paint f16689c = new Paint();

    /* renamed from: d */
    Paint f16690d = new Paint();

    public DotView(Context context) {
        super(context);
        this.f16688b.setAntiAlias(true);
        this.f16688b.setColor(-16776961);
        this.f16688b.setTextSize(this.f16694h);
        this.f16688b.setTextAlign(Paint.Align.CENTER);
        this.f16687a.setAntiAlias(true);
        this.f16688b.setAntiAlias(true);
        this.f16689c.setColor(SupportMenu.CATEGORY_MASK);
        this.f16689c.setTextAlign(Paint.Align.CENTER);
        this.f16690d.setAntiAlias(true);
        this.f16690d.setColor(-1);
        this.f16690d.setTypeface(Typeface.DEFAULT_BOLD);
        this.f16690d.setTextSize(this.f16695i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setImageDrawable(Drawable drawable) {
        this.f16693g = ((BitmapDrawable) drawable).getBitmap();
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = ((getHeight() - this.f16694h) - 20) / 2;
        if (this.f16693g != null) {
            height = (((getHeight() - this.f16693g.getHeight()) - this.f16694h) - 20) / 2;
            Bitmap bitmap = this.f16693g;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, (width / 2) - (bitmap.getWidth() / 2), height, this.f16687a);
            }
            String str = this.f16691e;
            if (str != null) {
                canvas.drawText(str, width / 2, this.f16693g.getHeight() + height + this.f16694h, this.f16688b);
            }
        }
        int i = (width / 2) + (this.f16696j * 2);
        if ("".equals(this.f16692f)) {
            this.f16689c.setColor(-1);
            float f = i;
            float f2 = height;
            canvas.drawCircle(f, f2, this.f16696j + 5, this.f16689c);
            this.f16689c.setColor(SupportMenu.CATEGORY_MASK);
            canvas.drawCircle(f, f2, this.f16696j - 5, this.f16689c);
            return;
        }
        String str2 = this.f16692f;
        if (str2 != null) {
            int i2 = this.f16696j + 5;
            float measureText = this.f16690d.measureText(str2) - 18.0f;
            this.f16689c.setColor(-1);
            Path path = new Path();
            float f3 = i - i2;
            float f4 = height - i2;
            float f5 = i + i2;
            float f6 = height + i2;
            path.addArc(new RectF(f3, f4, f5, f6), 90.0f, 180.0f);
            path.addArc(new RectF(f3 + measureText, f4, f5 + measureText, f6), 270.0f, 180.0f);
            canvas.drawPath(path, this.f16689c);
            float f7 = i;
            float f8 = measureText + f7;
            canvas.drawRect(new RectF(f7, f4, f8, f6), this.f16689c);
            this.f16689c.setColor(SupportMenu.CATEGORY_MASK);
            Path path2 = new Path();
            int i3 = this.f16696j;
            path2.addArc(new RectF(i - i3, height - i3, i + i3, i3 + height), 90.0f, 180.0f);
            int i4 = this.f16696j;
            path2.addArc(new RectF((i - i4) + measureText, height - i4, i + i4 + measureText, i4 + height), 270.0f, 180.0f);
            canvas.drawPath(path2, this.f16689c);
            int i5 = this.f16696j;
            canvas.drawRect(new RectF(f7, height - i5, f8, i5 + height), this.f16689c);
            canvas.drawText(this.f16692f, i - 9, height + (((i2 * 2) - this.f16695i) / 2), this.f16690d);
        }
    }

    public void setTextColor(int i) {
        Paint paint = this.f16688b;
        if (paint != null) {
            paint.setColor(i);
        }
        invalidate();
    }

    public void setText(String str) {
        this.f16691e = str;
        invalidate();
    }

    public void setBadgeText(String str) {
        this.f16692f = str;
        invalidate();
    }
}
