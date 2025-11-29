package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

/* loaded from: classes2.dex */
public class ClipPagerTitleView extends View implements lw {
    private String a;
    private int b;
    private int c;
    private boolean d;
    private float e;
    private Paint f;
    private Rect g = new Rect();

    public ClipPagerTitleView(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        int a = jw.a(context, 16.0d);
        this.f = new Paint(1);
        this.f.setTextSize(a);
        int a2 = jw.a(context, 10.0d);
        setPadding(a2, 0, a2, 0);
    }

    private int b(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.g.width() + getPaddingLeft() + getPaddingRight();
        }
        return Math.min(this.g.width() + getPaddingLeft() + getPaddingRight(), size);
    }

    public int getClipColor() {
        return this.c;
    }

    @Override // defpackage.lw
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f.getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // defpackage.lw
    public int getContentLeft() {
        return (getLeft() + (getWidth() / 2)) - (this.g.width() / 2);
    }

    @Override // defpackage.lw
    public int getContentRight() {
        return getLeft() + (getWidth() / 2) + (this.g.width() / 2);
    }

    @Override // defpackage.lw
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f.getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public String getText() {
        return this.a;
    }

    public int getTextColor() {
        return this.b;
    }

    public float getTextSize() {
        return this.f.getTextSize();
    }

    @Override // defpackage.nw
    public void onDeselected(int i, int i2) {
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Paint.FontMetrics fontMetrics = this.f.getFontMetrics();
        int height = (int) (((getHeight() - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.f.setColor(this.b);
        float width = (getWidth() - this.g.width()) / 2;
        float f = height;
        canvas.drawText(this.a, width, f, this.f);
        canvas.save(2);
        if (this.d) {
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.e, getHeight());
        } else {
            canvas.clipRect(getWidth() * (1.0f - this.e), 0.0f, getWidth(), getHeight());
        }
        this.f.setColor(this.c);
        canvas.drawText(this.a, width, f, this.f);
        canvas.restore();
    }

    @Override // defpackage.nw
    public void onEnter(int i, int i2, float f, boolean z) {
        this.d = z;
        this.e = f;
        invalidate();
    }

    @Override // defpackage.nw
    public void onLeave(int i, int i2, float f, boolean z) {
        this.d = !z;
        this.e = 1.0f - f;
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        a();
        setMeasuredDimension(b(i), a(i2));
    }

    @Override // defpackage.nw
    public void onSelected(int i, int i2) {
    }

    public void setClipColor(int i) {
        this.c = i;
        invalidate();
    }

    public void setText(String str) {
        this.a = str;
        requestLayout();
    }

    public void setTextColor(int i) {
        this.b = i;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f.setTextSize(f);
        requestLayout();
    }

    private int a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.g.height() + getPaddingTop() + getPaddingBottom();
        }
        return Math.min(this.g.height() + getPaddingTop() + getPaddingBottom(), size);
    }

    private void a() {
        Paint paint = this.f;
        String str = this.a;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.g);
    }
}
