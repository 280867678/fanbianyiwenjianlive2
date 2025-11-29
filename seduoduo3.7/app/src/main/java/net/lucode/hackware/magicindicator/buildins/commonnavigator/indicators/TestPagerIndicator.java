package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.List;
import net.lucode.hackware.magicindicator.FragmentContainerHelper;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.model.PositionData;

/* loaded from: classes3.dex */
public class TestPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: a */
    public Paint f41192a;

    /* renamed from: b */
    public int f41193b;

    /* renamed from: c */
    public int f41194c;

    /* renamed from: d */
    public RectF f41195d = new RectF();

    /* renamed from: e */
    public RectF f41196e = new RectF();

    /* renamed from: f */
    public List<PositionData> f41197f;

    public TestPagerIndicator(Context context) {
        super(context);
        m3462a(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3460a(int i) {
    }

    /* renamed from: a */
    public final void m3462a(Context context) {
        this.f41192a = new Paint(1);
        this.f41192a.setStyle(Paint.Style.STROKE);
        this.f41193b = -65536;
        this.f41194c = -16711936;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: b */
    public void mo3456b(int i) {
    }

    public int getInnerRectColor() {
        return this.f41194c;
    }

    public int getOutRectColor() {
        return this.f41193b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f41192a.setColor(this.f41193b);
        canvas.drawRect(this.f41195d, this.f41192a);
        this.f41192a.setColor(this.f41194c);
        canvas.drawRect(this.f41196e, this.f41192a);
    }

    public void setInnerRectColor(int i) {
        this.f41194c = i;
    }

    public void setOutRectColor(int i) {
        this.f41193b = i;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3459a(int i, float f, int i2) {
        List<PositionData> list = this.f41197f;
        if (list != null && !list.isEmpty()) {
            PositionData a = FragmentContainerHelper.m3519a(this.f41197f, i);
            PositionData a2 = FragmentContainerHelper.m3519a(this.f41197f, i + 1);
            RectF rectF = this.f41195d;
            int i3 = a.f41219a;
            rectF.left = i3 + ((a2.f41219a - i3) * f);
            int i4 = a.f41220b;
            rectF.top = i4 + ((a2.f41220b - i4) * f);
            int i5 = a.f41221c;
            rectF.right = i5 + ((a2.f41221c - i5) * f);
            int i6 = a.f41222d;
            rectF.bottom = i6 + ((a2.f41222d - i6) * f);
            RectF rectF2 = this.f41196e;
            int i7 = a.f41223e;
            rectF2.left = i7 + ((a2.f41223e - i7) * f);
            int i8 = a.f41224f;
            rectF2.top = i8 + ((a2.f41224f - i8) * f);
            int i9 = a.f41225g;
            rectF2.right = i9 + ((a2.f41225g - i9) * f);
            int i10 = a.f41226h;
            rectF2.bottom = i10 + ((a2.f41226h - i10) * f);
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3457a(List<PositionData> list) {
        this.f41197f = list;
    }
}
