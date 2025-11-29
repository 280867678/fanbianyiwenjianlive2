package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.List;
import net.lucode.hackware.magicindicator.b;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a;

/* loaded from: classes.dex */
public class TestPagerIndicator extends View implements c {

    /* renamed from: a  reason: collision with root package name */
    private Paint f13065a;

    /* renamed from: b  reason: collision with root package name */
    private int f13066b;

    /* renamed from: c  reason: collision with root package name */
    private int f13067c;

    /* renamed from: d  reason: collision with root package name */
    private RectF f13068d = new RectF();

    /* renamed from: e  reason: collision with root package name */
    private RectF f13069e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    private List<a> f13070f;

    public TestPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        this.f13065a = new Paint(1);
        this.f13065a.setStyle(Paint.Style.STROKE);
        this.f13066b = a.b.v.f.a.a.CATEGORY_MASK;
        this.f13067c = -16711936;
    }

    public int getInnerRectColor() {
        return this.f13067c;
    }

    public int getOutRectColor() {
        return this.f13066b;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f13065a.setColor(this.f13066b);
        canvas.drawRect(this.f13068d, this.f13065a);
        this.f13065a.setColor(this.f13067c);
        canvas.drawRect(this.f13069e, this.f13065a);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list = this.f13070f;
        if (list != null && !list.isEmpty()) {
            a a2 = b.a(this.f13070f, i2);
            a a3 = b.a(this.f13070f, i2 + 1);
            RectF rectF = this.f13068d;
            int i4 = a2.f13035a;
            rectF.left = i4 + ((a3.f13035a - i4) * f2);
            int i5 = a2.f13036b;
            rectF.top = i5 + ((a3.f13036b - i5) * f2);
            int i6 = a2.f13037c;
            rectF.right = i6 + ((a3.f13037c - i6) * f2);
            int i7 = a2.f13038d;
            rectF.bottom = i7 + ((a3.f13038d - i7) * f2);
            RectF rectF2 = this.f13069e;
            int i8 = a2.f13039e;
            rectF2.left = i8 + ((a3.f13039e - i8) * f2);
            int i9 = a2.f13040f;
            rectF2.top = i9 + ((a3.f13040f - i9) * f2);
            int i10 = a2.f13041g;
            rectF2.right = i10 + ((a3.f13041g - i10) * f2);
            int i11 = a2.f13042h;
            rectF2.bottom = i11 + ((a3.f13042h - i11) * f2);
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageSelected(int i2) {
    }

    public void setInnerRectColor(int i2) {
        this.f13067c = i2;
    }

    public void setOutRectColor(int i2) {
        this.f13066b = i2;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void a(List<a> list) {
        this.f13070f = list;
    }
}
