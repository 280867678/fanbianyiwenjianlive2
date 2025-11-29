package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.umeng.commonsdk.proguard.TBinaryProtocol;
import java.util.List;
import tencent.p239gt.IPagerIndicator;
import tencent.p270ht.PositionData;
import tencent.p331js.RxJavaPlugins;

/* loaded from: classes.dex */
public class TestPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: a */
    public Paint f5061a;

    /* renamed from: b */
    public int f5062b;

    /* renamed from: c */
    public int f5063c;

    /* renamed from: d */
    public RectF f5064d = new RectF();

    /* renamed from: e */
    public RectF f5065e = new RectF();

    /* renamed from: f */
    public List<PositionData> f5066f;

    public TestPagerIndicator(Context context) {
        super(context);
        m9975b();
    }

    @Override // tencent.p239gt.IPagerIndicator
    /* renamed from: a */
    public void mo8390a(List<PositionData> list) {
        this.f5066f = list;
    }

    /* renamed from: b */
    public final void m9975b() {
        Paint paint = new Paint(1);
        this.f5061a = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f5062b = TBinaryProtocol.f4197a;
        this.f5063c = -16711936;
    }

    public int getInnerRectColor() {
        return this.f5063c;
    }

    public int getOutRectColor() {
        return this.f5062b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f5061a.setColor(this.f5062b);
        canvas.drawRect(this.f5064d, this.f5061a);
        this.f5061a.setColor(this.f5063c);
        canvas.drawRect(this.f5065e, this.f5061a);
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<PositionData> list = this.f5066f;
        if (list != null && !list.isEmpty()) {
            PositionData e = RxJavaPlugins.m7686e(this.f5066f, i);
            PositionData e2 = RxJavaPlugins.m7686e(this.f5066f, i + 1);
            RectF rectF = this.f5064d;
            int i3 = e.f10430a;
            rectF.left = ((e2.f10430a - i3) * f) + i3;
            int i4 = e.f10431b;
            rectF.top = ((e2.f10431b - i4) * f) + i4;
            int i5 = e.f10432c;
            rectF.right = ((e2.f10432c - i5) * f) + i5;
            int i6 = e.f10433d;
            rectF.bottom = ((e2.f10433d - i6) * f) + i6;
            RectF rectF2 = this.f5065e;
            int i7 = e.f10434e;
            rectF2.left = ((e2.f10434e - i7) * f) + i7;
            int i8 = e.f10435f;
            rectF2.top = ((e2.f10435f - i8) * f) + i8;
            int i9 = e.f10436g;
            rectF2.right = ((e2.f10436g - i9) * f) + i9;
            int i10 = e.f10437h;
            rectF2.bottom = ((e2.f10437h - i10) * f) + i10;
            invalidate();
        }
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setInnerRectColor(int i) {
        this.f5063c = i;
    }

    public void setOutRectColor(int i) {
        this.f5062b = i;
    }
}
