package com.fanchen.imovie.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import us.ljj.vip01.C5413R;

/* loaded from: classes.dex */
public class TriangleLabelView extends View {

    /* renamed from: a */
    public PaintHolder f12951a;

    /* renamed from: b */
    public PaintHolder f12952b;

    /* renamed from: c */
    public float f12953c;

    /* renamed from: d */
    public float f12954d;

    /* renamed from: e */
    public float f12955e;

    /* renamed from: f */
    public Paint f12956f;

    /* renamed from: g */
    public int f12957g;

    /* renamed from: h */
    public int f12958h;

    /* renamed from: i */
    public int f12959i;

    /* renamed from: j */
    public Corner f12960j;

    /* loaded from: classes.dex */
    public enum Corner {
        TOP_LEFT(1),
        TOP_RIGHT(2),
        BOTTOM_LEFT(3),
        BOTTOM_RIGHT(4);
        

        /* renamed from: f */
        public final int f12966f;

        Corner(int i) {
            this.f12966f = i;
        }

        /* renamed from: c */
        public final boolean m31472c() {
            return this == TOP_LEFT || this == BOTTOM_LEFT;
        }

        /* renamed from: d */
        public final boolean m31471d() {
            return this == TOP_LEFT || this == TOP_RIGHT;
        }

        /* renamed from: b */
        public static Corner m31474b(int i) {
            Corner[] values;
            for (Corner corner : values()) {
                if (corner.f12966f == i) {
                    return corner;
                }
            }
            return TOP_LEFT;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class PaintHolder {

        /* renamed from: a */
        public String f12967a;

        /* renamed from: b */
        public Paint f12968b;

        /* renamed from: c */
        public int f12969c;

        /* renamed from: d */
        public float f12970d;

        /* renamed from: e */
        public float f12971e;

        /* renamed from: f */
        public int f12972f;

        public PaintHolder() {
            this.f12967a = "";
        }

        /* renamed from: a */
        public void m31470a() {
            this.f12968b = new Paint(1);
            this.f12968b.setColor(this.f12969c);
            this.f12968b.setTextAlign(Paint.Align.CENTER);
            this.f12968b.setTextSize(this.f12970d);
            int i = this.f12972f;
            if (i == 1) {
                this.f12968b.setTypeface(Typeface.SANS_SERIF);
            } else if (i == 2) {
                this.f12968b.setTypeface(Typeface.DEFAULT_BOLD);
            }
        }

        /* renamed from: b */
        public void m31469b() {
            Rect rect = new Rect();
            Paint paint = this.f12968b;
            String str = this.f12967a;
            paint.getTextBounds(str, 0, str.length(), rect);
            this.f12971e = rect.height();
        }
    }

    public TriangleLabelView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m31478a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5413R.styleable.TriangleLabelView);
        this.f12953c = obtainStyledAttributes.getDimension(4, m31479a(7.0f));
        this.f12955e = obtainStyledAttributes.getDimension(3, m31479a(3.0f));
        this.f12954d = obtainStyledAttributes.getDimension(2, m31479a(3.0f));
        this.f12957g = obtainStyledAttributes.getColor(0, Color.parseColor("#66000000"));
        this.f12951a.f12969c = obtainStyledAttributes.getColor(6, -1);
        this.f12952b.f12969c = obtainStyledAttributes.getColor(10, -1);
        this.f12951a.f12970d = obtainStyledAttributes.getDimension(7, m31477b(11.0f));
        this.f12952b.f12970d = obtainStyledAttributes.getDimension(11, m31477b(8.0f));
        String string = obtainStyledAttributes.getString(5);
        if (string != null) {
            this.f12951a.f12967a = string;
        }
        String string2 = obtainStyledAttributes.getString(9);
        if (string2 != null) {
            this.f12952b.f12967a = string2;
        }
        this.f12951a.f12972f = obtainStyledAttributes.getInt(8, 2);
        this.f12952b.f12972f = obtainStyledAttributes.getInt(12, 0);
        this.f12960j = Corner.m31474b(obtainStyledAttributes.getInt(1, 1));
        obtainStyledAttributes.recycle();
        this.f12951a.m31470a();
        this.f12952b.m31470a();
        this.f12956f = new Paint(1);
        this.f12956f.setColor(this.f12957g);
        this.f12951a.m31469b();
        this.f12952b.m31469b();
    }

    /* renamed from: b */
    public float m31477b(float f) {
        return f * getContext().getResources().getDisplayMetrics().scaledDensity;
    }

    public Corner getCorner() {
        return this.f12960j;
    }

    public float getLabelBottomPadding() {
        return this.f12954d;
    }

    public float getLabelCenterPadding() {
        return this.f12955e;
    }

    public float getLabelTopPadding() {
        return this.f12953c;
    }

    public String getPrimaryText() {
        return this.f12951a.f12967a;
    }

    public float getPrimaryTextSize() {
        return this.f12951a.f12970d;
    }

    public String getSecondaryText() {
        return this.f12952b.f12967a;
    }

    public float getSecondaryTextSize() {
        return this.f12952b.f12970d;
    }

    public int getTriangleBackGroundColor() {
        return this.f12957g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        if (this.f12960j.m31471d()) {
            canvas.translate(0.0f, (float) ((this.f12959i * Math.sqrt(2.0d)) - this.f12959i));
        }
        if (this.f12960j.m31471d()) {
            if (this.f12960j.m31472c()) {
                canvas.rotate(-45.0f, 0.0f, this.f12959i);
            } else {
                canvas.rotate(45.0f, this.f12958h, this.f12959i);
            }
        } else if (this.f12960j.m31472c()) {
            canvas.rotate(45.0f, 0.0f, 0.0f);
        } else {
            canvas.rotate(-45.0f, this.f12958h, 0.0f);
        }
        Path path = new Path();
        if (this.f12960j.m31471d()) {
            path.moveTo(0.0f, this.f12959i);
            path.lineTo(this.f12958h / 2, 0.0f);
            path.lineTo(this.f12958h, this.f12959i);
        } else {
            path.moveTo(0.0f, 0.0f);
            path.lineTo(this.f12958h / 2, this.f12959i);
            path.lineTo(this.f12958h, 0.0f);
        }
        path.close();
        canvas.drawPath(path, this.f12956f);
        if (this.f12960j.m31471d()) {
            PaintHolder paintHolder = this.f12952b;
            canvas.drawText(paintHolder.f12967a, this.f12958h / 2, this.f12953c + paintHolder.f12971e, paintHolder.f12968b);
            PaintHolder paintHolder2 = this.f12951a;
            canvas.drawText(paintHolder2.f12967a, this.f12958h / 2, this.f12953c + this.f12952b.f12971e + this.f12955e + paintHolder2.f12971e, paintHolder2.f12968b);
        } else {
            PaintHolder paintHolder3 = this.f12952b;
            canvas.drawText(paintHolder3.f12967a, this.f12958h / 2, this.f12954d + paintHolder3.f12971e + this.f12955e + this.f12951a.f12971e, paintHolder3.f12968b);
            PaintHolder paintHolder4 = this.f12951a;
            canvas.drawText(paintHolder4.f12967a, this.f12958h / 2, this.f12954d + paintHolder4.f12971e, paintHolder4.f12968b);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f12959i = (int) (this.f12953c + this.f12955e + this.f12954d + this.f12952b.f12971e + this.f12951a.f12971e);
        int i3 = this.f12959i;
        this.f12958h = i3 * 2;
        setMeasuredDimension(this.f12958h, (int) (i3 * Math.sqrt(2.0d)));
    }

    public void setCorner(Corner corner) {
        this.f12960j = corner;
        m31480a();
    }

    public void setLabelBottomPadding(float f) {
        this.f12954d = m31479a(f);
        m31480a();
    }

    public void setLabelCenterPadding(float f) {
        this.f12955e = m31479a(f);
        m31480a();
    }

    public void setLabelTopPadding(float f) {
        this.f12953c = m31479a(f);
    }

    public void setPrimaryText(String str) {
        if (!TextUtils.isEmpty(str)) {
            PaintHolder paintHolder = this.f12951a;
            paintHolder.f12967a = str;
            paintHolder.m31469b();
            m31480a();
        }
    }

    public void setPrimaryTextColor(@ColorInt int i) {
        PaintHolder paintHolder = this.f12951a;
        paintHolder.f12969c = i;
        paintHolder.m31470a();
        this.f12951a.m31469b();
        m31480a();
    }

    public void setPrimaryTextColorResource(@ColorRes int i) {
        this.f12951a.f12969c = ContextCompat.m40149a(getContext(), i);
        this.f12951a.m31470a();
        this.f12951a.m31469b();
        m31480a();
    }

    public void setPrimaryTextSize(float f) {
        this.f12951a.f12970d = m31477b(f);
        m31480a();
    }

    public void setSecondaryText(String str) {
        if (!TextUtils.isEmpty(str)) {
            PaintHolder paintHolder = this.f12952b;
            paintHolder.f12967a = str;
            paintHolder.m31469b();
            m31480a();
        }
    }

    public void setSecondaryTextColor(@ColorInt int i) {
        PaintHolder paintHolder = this.f12952b;
        paintHolder.f12969c = i;
        paintHolder.m31470a();
        this.f12952b.m31469b();
        m31480a();
    }

    public void setSecondaryTextColorResource(@ColorRes int i) {
        this.f12952b.f12969c = ContextCompat.m40149a(getContext(), i);
        this.f12952b.m31470a();
        this.f12952b.m31469b();
        m31480a();
    }

    public void setSecondaryTextSize(float f) {
        this.f12952b.f12970d = m31477b(f);
        m31480a();
    }

    public void setTriangleBackgroundColor(@ColorInt int i) {
        this.f12957g = i;
        this.f12956f.setColor(this.f12957g);
        m31480a();
    }

    public void setTriangleBackgroundColorResource(@ColorRes int i) {
        this.f12957g = ContextCompat.m40149a(getContext(), i);
        this.f12956f.setColor(this.f12957g);
        m31480a();
    }

    public TriangleLabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TriangleLabelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f12951a = new PaintHolder();
        this.f12952b = new PaintHolder();
        m31478a(context, attributeSet);
    }

    public void setPrimaryText(@StringRes int i) {
        this.f12951a.f12967a = getContext().getString(i);
        this.f12951a.m31469b();
        m31480a();
    }

    public void setSecondaryText(@StringRes int i) {
        this.f12952b.f12967a = getContext().getString(i);
        this.f12952b.m31469b();
        m31480a();
    }

    @TargetApi(21)
    public TriangleLabelView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f12951a = new PaintHolder();
        this.f12952b = new PaintHolder();
        m31478a(context, attributeSet);
    }

    /* renamed from: a */
    public int m31479a(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public final void m31480a() {
        invalidate();
        requestLayout();
    }
}
