package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import com.yalantis.ucrop.view.CropImageView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.a.b;

/* loaded from: classes.dex */
public class ClipPagerTitleView extends View implements b {

    /* renamed from: a  reason: collision with root package name */
    private String f13092a;

    /* renamed from: b  reason: collision with root package name */
    private int f13093b;

    /* renamed from: c  reason: collision with root package name */
    private int f13094c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f13095d;

    /* renamed from: e  reason: collision with root package name */
    private float f13096e;

    /* renamed from: f  reason: collision with root package name */
    private Paint f13097f;

    /* renamed from: g  reason: collision with root package name */
    private Rect f13098g = new Rect();

    public ClipPagerTitleView(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        int a2 = net.lucode.hackware.magicindicator.h.b.a(context, 16.0d);
        this.f13097f = new Paint(1);
        this.f13097f.setTextSize(a2);
        int a3 = net.lucode.hackware.magicindicator.h.b.a(context, 10.0d);
        setPadding(a3, 0, a3, 0);
    }

    private int b(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f13098g.width() + getPaddingLeft() + getPaddingRight();
        }
        return Math.min(this.f13098g.width() + getPaddingLeft() + getPaddingRight(), size);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d
    public void a(int i2, int i3) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d
    public void b(int i2, int i3) {
    }

    public int getClipColor() {
        return this.f13094c;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.b
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f13097f.getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.b
    public int getContentLeft() {
        return (getLeft() + (getWidth() / 2)) - (this.f13098g.width() / 2);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.b
    public int getContentRight() {
        return getLeft() + (getWidth() / 2) + (this.f13098g.width() / 2);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.b
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f13097f.getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public String getText() {
        return this.f13092a;
    }

    public int getTextColor() {
        return this.f13093b;
    }

    public float getTextSize() {
        return this.f13097f.getTextSize();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Paint.FontMetrics fontMetrics = this.f13097f.getFontMetrics();
        int height = (int) (((getHeight() - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.f13097f.setColor(this.f13093b);
        float width = (getWidth() - this.f13098g.width()) / 2;
        float f2 = height;
        canvas.drawText(this.f13092a, width, f2, this.f13097f);
        canvas.save(2);
        if (this.f13095d) {
            canvas.clipRect(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, getWidth() * this.f13096e, getHeight());
        } else {
            canvas.clipRect(getWidth() * (1.0f - this.f13096e), CropImageView.DEFAULT_ASPECT_RATIO, getWidth(), getHeight());
        }
        this.f13097f.setColor(this.f13094c);
        canvas.drawText(this.f13092a, width, f2, this.f13097f);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        a();
        setMeasuredDimension(b(i2), a(i3));
    }

    public void setClipColor(int i2) {
        this.f13094c = i2;
        invalidate();
    }

    public void setText(String str) {
        this.f13092a = str;
        requestLayout();
    }

    public void setTextColor(int i2) {
        this.f13093b = i2;
        invalidate();
    }

    public void setTextSize(float f2) {
        this.f13097f.setTextSize(f2);
        requestLayout();
    }

    private int a(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f13098g.height() + getPaddingTop() + getPaddingBottom();
        }
        return Math.min(this.f13098g.height() + getPaddingTop() + getPaddingBottom(), size);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d
    public void b(int i2, int i3, float f2, boolean z) {
        this.f13095d = !z;
        this.f13096e = 1.0f - f2;
        invalidate();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d
    public void a(int i2, int i3, float f2, boolean z) {
        this.f13095d = z;
        this.f13096e = f2;
        invalidate();
    }

    private void a() {
        Paint paint = this.f13097f;
        String str = this.f13092a;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.f13098g);
    }
}
