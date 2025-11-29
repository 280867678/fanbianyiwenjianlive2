package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.v4.internal.view.SupportMenu;
import android.view.View;
import java.util.List;
import net.lucode.hackware.magicindicator.a;

/* loaded from: classes2.dex */
public class TestPagerIndicator extends View implements mw {
    private Paint a;
    private int b;
    private int c;
    private RectF d = new RectF();
    private RectF e = new RectF();
    private List<ow> f;

    public TestPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        this.a = new Paint(1);
        this.a.setStyle(Paint.Style.STROKE);
        this.b = SupportMenu.CATEGORY_MASK;
        this.c = -16711936;
    }

    public int getInnerRectColor() {
        return this.c;
    }

    public int getOutRectColor() {
        return this.b;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.a.setColor(this.b);
        canvas.drawRect(this.d, this.a);
        this.a.setColor(this.c);
        canvas.drawRect(this.e, this.a);
    }

    @Override // defpackage.mw
    public void onPageScrollStateChanged(int i) {
    }

    @Override // defpackage.mw
    public void onPageScrolled(int i, float f, int i2) {
        List<ow> list = this.f;
        if (list != null && !list.isEmpty()) {
            ow a = a.a(this.f, i);
            ow a2 = a.a(this.f, i + 1);
            RectF rectF = this.d;
            int i3 = a.a;
            rectF.left = i3 + ((a2.a - i3) * f);
            int i4 = a.b;
            rectF.top = i4 + ((a2.b - i4) * f);
            int i5 = a.c;
            rectF.right = i5 + ((a2.c - i5) * f);
            int i6 = a.d;
            rectF.bottom = i6 + ((a2.d - i6) * f);
            RectF rectF2 = this.e;
            int i7 = a.e;
            rectF2.left = i7 + ((a2.e - i7) * f);
            int i8 = a.f;
            rectF2.top = i8 + ((a2.f - i8) * f);
            int i9 = a.g;
            rectF2.right = i9 + ((a2.g - i9) * f);
            int i10 = a.h;
            rectF2.bottom = i10 + ((a2.h - i10) * f);
            invalidate();
        }
    }

    @Override // defpackage.mw
    public void onPageSelected(int i) {
    }

    public void setInnerRectColor(int i) {
        this.c = i;
    }

    public void setOutRectColor(int i) {
        this.b = i;
    }

    @Override // defpackage.mw
    public void a(List<ow> list) {
        this.f = list;
    }
}
