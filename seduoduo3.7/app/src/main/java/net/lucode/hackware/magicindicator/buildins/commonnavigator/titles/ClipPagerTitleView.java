package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import net.lucode.hackware.magicindicator.buildins.UIUtil;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView;

/* loaded from: classes3.dex */
public class ClipPagerTitleView extends View implements IMeasurablePagerTitleView {

    /* renamed from: a */
    public String f41227a;

    /* renamed from: b */
    public int f41228b;

    /* renamed from: c */
    public int f41229c;

    /* renamed from: d */
    public boolean f41230d;

    /* renamed from: e */
    public float f41231e;

    /* renamed from: f */
    public Paint f41232f;

    /* renamed from: g */
    public Rect f41233g = new Rect();

    public ClipPagerTitleView(Context context) {
        super(context);
        m3451a(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: a */
    public void mo3443a(int i, int i2) {
    }

    /* renamed from: a */
    public final void m3451a(Context context) {
        int a = UIUtil.m3495a(context, 16.0d);
        this.f41232f = new Paint(1);
        this.f41232f.setTextSize(a);
        int a2 = UIUtil.m3495a(context, 10.0d);
        setPadding(a2, 0, a2, 0);
    }

    /* renamed from: b */
    public final int m3450b(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f41233g.width() + getPaddingLeft() + getPaddingRight();
        }
        return Math.min(this.f41233g.width() + getPaddingLeft() + getPaddingRight(), size);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: b */
    public void mo3441b(int i, int i2) {
    }

    public int getClipColor() {
        return this.f41229c;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f41232f.getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentLeft() {
        return (getLeft() + (getWidth() / 2)) - (this.f41233g.width() / 2);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentRight() {
        return getLeft() + (getWidth() / 2) + (this.f41233g.width() / 2);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f41232f.getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public String getText() {
        return this.f41227a;
    }

    public int getTextColor() {
        return this.f41228b;
    }

    public float getTextSize() {
        return this.f41232f.getTextSize();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint.FontMetrics fontMetrics = this.f41232f.getFontMetrics();
        int height = (int) (((getHeight() - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.f41232f.setColor(this.f41228b);
        float width = (getWidth() - this.f41233g.width()) / 2;
        float f = height;
        canvas.drawText(this.f41227a, width, f, this.f41232f);
        canvas.save();
        if (this.f41230d) {
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.f41231e, getHeight());
        } else {
            canvas.clipRect(getWidth() * (1.0f - this.f41231e), 0.0f, getWidth(), getHeight());
        }
        this.f41232f.setColor(this.f41229c);
        canvas.drawText(this.f41227a, width, f, this.f41232f);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        m3453a();
        setMeasuredDimension(m3450b(i), m3452a(i2));
    }

    public void setClipColor(int i) {
        this.f41229c = i;
        invalidate();
    }

    public void setText(String str) {
        this.f41227a = str;
        requestLayout();
    }

    public void setTextColor(int i) {
        this.f41228b = i;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f41232f.setTextSize(f);
        requestLayout();
    }

    /* renamed from: a */
    public final int m3452a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f41233g.height() + getPaddingTop() + getPaddingBottom();
        }
        return Math.min(this.f41233g.height() + getPaddingTop() + getPaddingBottom(), size);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: b */
    public void mo3440b(int i, int i2, float f, boolean z) {
        this.f41230d = !z;
        this.f41231e = 1.0f - f;
        invalidate();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView
    /* renamed from: a */
    public void mo3442a(int i, int i2, float f, boolean z) {
        this.f41230d = z;
        this.f41231e = f;
        invalidate();
    }

    /* renamed from: a */
    public final void m3453a() {
        Paint paint = this.f41232f;
        String str = this.f41227a;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.f41233g);
    }
}
