package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a;
import net.lucode.hackware.magicindicator.h.b;

/* loaded from: classes.dex */
public class TriangularPagerIndicator extends View implements c {

    /* renamed from: a  reason: collision with root package name */
    private List<a> f13071a;

    /* renamed from: b  reason: collision with root package name */
    private Paint f13072b;

    /* renamed from: c  reason: collision with root package name */
    private int f13073c;

    /* renamed from: d  reason: collision with root package name */
    private int f13074d;

    /* renamed from: e  reason: collision with root package name */
    private int f13075e;

    /* renamed from: f  reason: collision with root package name */
    private int f13076f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f13077g;

    /* renamed from: h  reason: collision with root package name */
    private float f13078h;

    /* renamed from: i  reason: collision with root package name */
    private Path f13079i = new Path();

    /* renamed from: j  reason: collision with root package name */
    private Interpolator f13080j = new LinearInterpolator();

    /* renamed from: k  reason: collision with root package name */
    private float f13081k;

    public TriangularPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        this.f13072b = new Paint(1);
        this.f13072b.setStyle(Paint.Style.FILL);
        this.f13073c = b.a(context, 3.0d);
        this.f13076f = b.a(context, 14.0d);
        this.f13075e = b.a(context, 8.0d);
    }

    public int getLineColor() {
        return this.f13074d;
    }

    public int getLineHeight() {
        return this.f13073c;
    }

    public Interpolator getStartInterpolator() {
        return this.f13080j;
    }

    public int getTriangleHeight() {
        return this.f13075e;
    }

    public int getTriangleWidth() {
        return this.f13076f;
    }

    public float getYOffset() {
        return this.f13078h;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f13072b.setColor(this.f13074d);
        if (this.f13077g) {
            canvas.drawRect(CropImageView.DEFAULT_ASPECT_RATIO, (getHeight() - this.f13078h) - this.f13075e, getWidth(), ((getHeight() - this.f13078h) - this.f13075e) + this.f13073c, this.f13072b);
        } else {
            canvas.drawRect(CropImageView.DEFAULT_ASPECT_RATIO, (getHeight() - this.f13073c) - this.f13078h, getWidth(), getHeight() - this.f13078h, this.f13072b);
        }
        this.f13079i.reset();
        if (this.f13077g) {
            this.f13079i.moveTo(this.f13081k - (this.f13076f / 2), (getHeight() - this.f13078h) - this.f13075e);
            this.f13079i.lineTo(this.f13081k, getHeight() - this.f13078h);
            this.f13079i.lineTo(this.f13081k + (this.f13076f / 2), (getHeight() - this.f13078h) - this.f13075e);
        } else {
            this.f13079i.moveTo(this.f13081k - (this.f13076f / 2), getHeight() - this.f13078h);
            this.f13079i.lineTo(this.f13081k, (getHeight() - this.f13075e) - this.f13078h);
            this.f13079i.lineTo(this.f13081k + (this.f13076f / 2), getHeight() - this.f13078h);
        }
        this.f13079i.close();
        canvas.drawPath(this.f13079i, this.f13072b);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list = this.f13071a;
        if (list != null && !list.isEmpty()) {
            a a2 = net.lucode.hackware.magicindicator.b.a(this.f13071a, i2);
            a a3 = net.lucode.hackware.magicindicator.b.a(this.f13071a, i2 + 1);
            int i4 = a2.f13035a;
            float f3 = i4 + ((a2.f13037c - i4) / 2);
            int i5 = a3.f13035a;
            this.f13081k = f3 + (((i5 + ((a3.f13037c - i5) / 2)) - f3) * this.f13080j.getInterpolation(f2));
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageSelected(int i2) {
    }

    public void setLineColor(int i2) {
        this.f13074d = i2;
    }

    public void setLineHeight(int i2) {
        this.f13073c = i2;
    }

    public void setReverse(boolean z) {
        this.f13077g = z;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f13080j = interpolator;
        if (this.f13080j == null) {
            this.f13080j = new LinearInterpolator();
        }
    }

    public void setTriangleHeight(int i2) {
        this.f13075e = i2;
    }

    public void setTriangleWidth(int i2) {
        this.f13076f = i2;
    }

    public void setYOffset(float f2) {
        this.f13078h = f2;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void a(List<a> list) {
        this.f13071a = list;
    }

    public boolean a() {
        return this.f13077g;
    }
}
