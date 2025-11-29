package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import net.lucode.hackware.magicindicator.buildins.C19951b;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b;

/* loaded from: classes.dex */
public class ClipPagerTitleView extends View implements AbstractC19955b {

    /* renamed from: a */
    private String f61286a;

    /* renamed from: b */
    private int f61287b;

    /* renamed from: c */
    private int f61288c;

    /* renamed from: d */
    private boolean f61289d;

    /* renamed from: e */
    private float f61290e;

    /* renamed from: f */
    private Paint f61291f;

    /* renamed from: g */
    private Rect f61292g = new Rect();

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d
    public void onDeselected(int i, int i2) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d
    public void onSelected(int i, int i2) {
    }

    public ClipPagerTitleView(Context context) {
        super(context);
        m8625a(context);
    }

    /* renamed from: a */
    private void m8625a(Context context) {
        int a = C19951b.m8670a(context, 16.0d);
        this.f61291f = new Paint(1);
        this.f61291f.setTextSize(a);
        int a2 = C19951b.m8670a(context, 10.0d);
        setPadding(a2, 0, a2, 0);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        m8627a();
        setMeasuredDimension(m8626a(i), m8624b(i2));
    }

    /* renamed from: a */
    private int m8626a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f61292g.width() + getPaddingLeft() + getPaddingRight();
        }
        return Math.min(this.f61292g.width() + getPaddingLeft() + getPaddingRight(), size);
    }

    /* renamed from: b */
    private int m8624b(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f61292g.height() + getPaddingTop() + getPaddingBottom();
        }
        return Math.min(this.f61292g.height() + getPaddingTop() + getPaddingBottom(), size);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Paint.FontMetrics fontMetrics = this.f61291f.getFontMetrics();
        int height = (int) (((getHeight() - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.f61291f.setColor(this.f61287b);
        float width = (getWidth() - this.f61292g.width()) / 2;
        float f = height;
        canvas.drawText(this.f61286a, width, f, this.f61291f);
        canvas.save(2);
        if (this.f61289d) {
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.f61290e, getHeight());
        } else {
            canvas.clipRect(getWidth() * (1.0f - this.f61290e), 0.0f, getWidth(), getHeight());
        }
        this.f61291f.setColor(this.f61288c);
        canvas.drawText(this.f61286a, width, f, this.f61291f);
        canvas.restore();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d
    public void onLeave(int i, int i2, float f, boolean z) {
        this.f61289d = !z;
        this.f61290e = 1.0f - f;
        invalidate();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d
    public void onEnter(int i, int i2, float f, boolean z) {
        this.f61289d = z;
        this.f61290e = f;
        invalidate();
    }

    /* renamed from: a */
    private void m8627a() {
        Paint paint = this.f61291f;
        String str = this.f61286a;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.f61292g);
    }

    public String getText() {
        return this.f61286a;
    }

    public void setText(String str) {
        this.f61286a = str;
        requestLayout();
    }

    public float getTextSize() {
        return this.f61291f.getTextSize();
    }

    public void setTextSize(float f) {
        this.f61291f.setTextSize(f);
        requestLayout();
    }

    public int getTextColor() {
        return this.f61287b;
    }

    public void setTextColor(int i) {
        this.f61287b = i;
        invalidate();
    }

    public int getClipColor() {
        return this.f61288c;
    }

    public void setClipColor(int i) {
        this.f61288c = i;
        invalidate();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b
    public int getContentLeft() {
        return (getLeft() + (getWidth() / 2)) - (this.f61292g.width() / 2);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f61291f.getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b
    public int getContentRight() {
        return getLeft() + (getWidth() / 2) + (this.f61292g.width() / 2);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f61291f.getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }
}
