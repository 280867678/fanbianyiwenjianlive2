package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import tencent.p176et.C1795b;
import tencent.p239gt.IMeasurablePagerTitleView;

/* loaded from: classes.dex */
public class ClipPagerTitleView extends View implements IMeasurablePagerTitleView {

    /* renamed from: a */
    public String f5088a;

    /* renamed from: b */
    public int f5089b;

    /* renamed from: c */
    public int f5090c;

    /* renamed from: d */
    public boolean f5091d;

    /* renamed from: e */
    public float f5092e;

    /* renamed from: f */
    public Paint f5093f;

    /* renamed from: g */
    public Rect f5094g = new Rect();

    public ClipPagerTitleView(Context context) {
        super(context);
        int c = C1795b.m8855c(context, 16.0d);
        Paint paint = new Paint(1);
        this.f5093f = paint;
        paint.setTextSize(c);
        int c2 = C1795b.m8855c(context, 10.0d);
        setPadding(c2, 0, c2, 0);
    }

    @Override // tencent.p239gt.IPagerTitleView
    /* renamed from: a */
    public void mo8389a(int i, int i2) {
    }

    @Override // tencent.p239gt.IPagerTitleView
    /* renamed from: b */
    public void mo8388b(int i, int i2, float f, boolean z) {
        this.f5091d = z;
        this.f5092e = f;
        invalidate();
    }

    @Override // tencent.p239gt.IPagerTitleView
    /* renamed from: c */
    public void mo8387c(int i, int i2) {
    }

    @Override // tencent.p239gt.IPagerTitleView
    /* renamed from: d */
    public void mo8386d(int i, int i2, float f, boolean z) {
        this.f5091d = !z;
        this.f5092e = 1.0f - f;
        invalidate();
    }

    public int getClipColor() {
        return this.f5090c;
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f5093f.getFontMetrics();
        return (int) (((fontMetrics.bottom - fontMetrics.top) / 2.0f) + (getHeight() / 2));
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentLeft() {
        int width = this.f5094g.width();
        return ((getWidth() / 2) + getLeft()) - (width / 2);
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentRight() {
        int width = this.f5094g.width();
        return (width / 2) + (getWidth() / 2) + getLeft();
    }

    @Override // tencent.p239gt.IMeasurablePagerTitleView
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f5093f.getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public String getText() {
        return this.f5088a;
    }

    public int getTextColor() {
        return this.f5089b;
    }

    public float getTextSize() {
        return this.f5093f.getTextSize();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint.FontMetrics fontMetrics = this.f5093f.getFontMetrics();
        int height = (int) (((getHeight() - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.f5093f.setColor(this.f5089b);
        float width = (getWidth() - this.f5094g.width()) / 2;
        float f = height;
        canvas.drawText(this.f5088a, width, f, this.f5093f);
        canvas.save();
        if (this.f5091d) {
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.f5092e, getHeight());
        } else {
            canvas.clipRect((1.0f - this.f5092e) * getWidth(), 0.0f, getWidth(), getHeight());
        }
        this.f5093f.setColor(this.f5090c);
        canvas.drawText(this.f5088a, width, f, this.f5093f);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        Paint paint = this.f5093f;
        String str = this.f5088a;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.f5094g);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(getPaddingRight() + getPaddingLeft() + this.f5094g.width(), size);
        } else if (mode == 0) {
            size = getPaddingRight() + getPaddingLeft() + this.f5094g.width();
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPaddingBottom() + getPaddingTop() + this.f5094g.height(), size2);
        } else if (mode2 == 0) {
            size2 = getPaddingBottom() + getPaddingTop() + this.f5094g.height();
        }
        setMeasuredDimension(size, size2);
    }

    public void setClipColor(int i) {
        this.f5090c = i;
        invalidate();
    }

    public void setText(String str) {
        this.f5088a = str;
        requestLayout();
    }

    public void setTextColor(int i) {
        this.f5089b = i;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f5093f.setTextSize(f);
        requestLayout();
    }
}
