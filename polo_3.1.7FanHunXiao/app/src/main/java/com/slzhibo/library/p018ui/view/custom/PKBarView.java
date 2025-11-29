package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.ConstantUtils;
import p067e.p099b.p100a.p102b.ConvertUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.PKBarView */
/* loaded from: classes2.dex */
public class PKBarView extends View {

    /* renamed from: j */
    public float f6322j;

    /* renamed from: b */
    public float f6314b = 0.5f;

    /* renamed from: c */
    public final Drawable f6315c = getResources().getDrawable(R$drawable.fq_pk_bar_red);

    /* renamed from: d */
    public final Drawable f6316d = getResources().getDrawable(R$drawable.fq_pk_bar_blue);

    /* renamed from: e */
    public Bitmap f6317e = BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_pk_progress_bar_cursor);

    /* renamed from: f */
    public Rect f6318f = new Rect();

    /* renamed from: g */
    public Paint f6319g = new Paint();

    /* renamed from: h */
    public int f6320h = ConvertUtils.m10356a(8.0f);

    /* renamed from: i */
    public int f6321i = ConvertUtils.m10356a(6.0f);

    /* renamed from: l */
    public long f6324l = 0;

    /* renamed from: m */
    public long f6325m = 0;

    /* renamed from: k */
    public final Paint.FontMetrics f6323k = this.f6319g.getFontMetrics();

    /* renamed from: n */
    public StringBuilder f6326n = new StringBuilder();

    public PKBarView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6319g.setColor(-1);
        this.f6319g.setTextSize(ConvertUtils.m10356a(14.0f));
        this.f6319g.setAntiAlias(true);
        Paint.FontMetrics fontMetrics = this.f6323k;
        this.f6322j = (fontMetrics.bottom - fontMetrics.top) / 2.0f;
    }

    /* renamed from: a */
    public void m16161a(long j, long j2) {
        this.f6324l = j;
        this.f6325m = j2;
        if (j == 0 && j2 == 0) {
            this.f6314b = 0.5f;
        } else if (j == 0) {
            this.f6314b = 0.0f;
        } else if (j2 == 0) {
            this.f6314b = 1.0f;
        } else {
            this.f6314b = (((float) j) * 1.0f) / ((float) (j + j2));
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int width = (getWidth() - paddingStart) - getPaddingEnd();
        int i = (int) (width * this.f6314b);
        int i2 = this.f6320h;
        if (i < i2) {
            i = i2;
        } else if (i > width - i2) {
            i = width - i2;
        }
        int i3 = i + paddingStart;
        this.f6318f.set(i3 - (this.f6317e.getWidth() / 2), paddingTop, (this.f6317e.getWidth() / 2) + i3, this.f6317e.getHeight() + paddingTop);
        int height = paddingTop + (this.f6318f.height() / 4);
        int height2 = (this.f6317e.getHeight() / 2) + height;
        this.f6315c.setBounds(paddingStart, height, i3, height2);
        this.f6315c.draw(canvas);
        this.f6316d.setBounds(i3, height, getWidth() - getPaddingEnd(), height2);
        this.f6316d.draw(canvas);
        canvas.drawBitmap(this.f6317e, (Rect) null, this.f6318f, (Paint) null);
        float f = (((height + height2) / 2) + this.f6322j) - this.f6323k.bottom;
        StringBuilder sb = this.f6326n;
        sb.delete(0, sb.length());
        StringBuilder sb2 = this.f6326n;
        sb2.append(getContext().getString(R$string.fq_pk_our_side));
        sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb2.append(this.f6324l);
        canvas.drawText(sb2.toString(), paddingStart + this.f6321i, f, this.f6319g);
        StringBuilder sb3 = this.f6326n;
        sb3.delete(0, sb3.length());
        StringBuilder sb4 = this.f6326n;
        sb4.append(this.f6325m);
        sb4.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb4.append(getContext().getString(R$string.fq_pk_other_side));
        canvas.drawText(sb4.toString(), ((getWidth() - getPaddingEnd()) - this.f6319g.measureText(this.f6326n.toString())) - this.f6321i, f, this.f6319g);
    }
}
