package com.fanchen.imovie.view;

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
import java.util.Objects;
import tencent.p179f0.ContextCompat;
import tencent.p314jb.C2640a;

/* loaded from: classes.dex */
public class TriangleLabelView extends View {

    /* renamed from: a */
    public C0290c f1427a;

    /* renamed from: b */
    public C0290c f1428b;

    /* renamed from: c */
    public float f1429c;

    /* renamed from: d */
    public float f1430d;

    /* renamed from: e */
    public float f1431e;

    /* renamed from: f */
    public Paint f1432f;

    /* renamed from: g */
    public int f1433g;

    /* renamed from: h */
    public int f1434h;

    /* renamed from: i */
    public int f1435i;

    /* renamed from: j */
    public EnumC0289b f1436j;

    /* renamed from: com.fanchen.imovie.view.TriangleLabelView$b */
    /* loaded from: classes.dex */
    public enum EnumC0289b {
        TOP_LEFT(1),
        TOP_RIGHT(2),
        BOTTOM_LEFT(3),
        BOTTOM_RIGHT(4);
        
        private final int type;

        EnumC0289b(int i) {
            this.type = i;
        }

        /* renamed from: a */
        public static EnumC0289b m12032a(int i) {
            EnumC0289b[] values = values();
            for (int i2 = 0; i2 < 4; i2++) {
                EnumC0289b bVar = values[i2];
                if (bVar.type == i) {
                    return bVar;
                }
            }
            return TOP_LEFT;
        }

        /* renamed from: b */
        public static boolean m12031b(EnumC0289b bVar) {
            Objects.requireNonNull(bVar);
            return bVar == TOP_LEFT || bVar == TOP_RIGHT;
        }
    }

    /* renamed from: com.fanchen.imovie.view.TriangleLabelView$c */
    /* loaded from: classes.dex */
    public static class C0290c {

        /* renamed from: a */
        public String f1442a = "";

        /* renamed from: b */
        public Paint f1443b;

        /* renamed from: c */
        public int f1444c;

        /* renamed from: d */
        public float f1445d;

        /* renamed from: e */
        public float f1446e;

        /* renamed from: f */
        public int f1447f;

        public C0290c(C0288a aVar) {
        }

        /* renamed from: a */
        public void m12030a() {
            Paint paint = new Paint(1);
            this.f1443b = paint;
            paint.setColor(this.f1444c);
            this.f1443b.setTextAlign(Paint.Align.CENTER);
            this.f1443b.setTextSize(this.f1445d);
            int i = this.f1447f;
            if (i == 1) {
                this.f1443b.setTypeface(Typeface.SANS_SERIF);
            } else if (i == 2) {
                this.f1443b.setTypeface(Typeface.DEFAULT_BOLD);
            }
        }

        /* renamed from: b */
        public void m12029b() {
            Rect rect = new Rect();
            Paint paint = this.f1443b;
            String str = this.f1442a;
            paint.getTextBounds(str, 0, str.length(), rect);
            this.f1446e = rect.height();
        }
    }

    public TriangleLabelView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public int m12034a(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public float m12033b(float f) {
        return f * getContext().getResources().getDisplayMetrics().scaledDensity;
    }

    public EnumC0289b getCorner() {
        return this.f1436j;
    }

    public float getLabelBottomPadding() {
        return this.f1430d;
    }

    public float getLabelCenterPadding() {
        return this.f1431e;
    }

    public float getLabelTopPadding() {
        return this.f1429c;
    }

    public String getPrimaryText() {
        return this.f1427a.f1442a;
    }

    public float getPrimaryTextSize() {
        return this.f1427a.f1445d;
    }

    public String getSecondaryText() {
        return this.f1428b.f1442a;
    }

    public float getSecondaryTextSize() {
        return this.f1428b.f1445d;
    }

    public int getTriangleBackGroundColor() {
        return this.f1433g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        EnumC0289b bVar = EnumC0289b.BOTTOM_LEFT;
        EnumC0289b bVar2 = EnumC0289b.TOP_LEFT;
        super.onDraw(canvas);
        canvas.save();
        if (EnumC0289b.m12031b(this.f1436j)) {
            canvas.translate(0.0f, (float) ((Math.sqrt(2.0d) * this.f1435i) - this.f1435i));
        }
        boolean z = false;
        if (EnumC0289b.m12031b(this.f1436j)) {
            EnumC0289b bVar3 = this.f1436j;
            Objects.requireNonNull(bVar3);
            if (bVar3 == bVar2 || bVar3 == bVar) {
                z = true;
            }
            if (z) {
                canvas.rotate(-45.0f, 0.0f, this.f1435i);
            } else {
                canvas.rotate(45.0f, this.f1434h, this.f1435i);
            }
        } else {
            EnumC0289b bVar4 = this.f1436j;
            Objects.requireNonNull(bVar4);
            if (bVar4 == bVar2 || bVar4 == bVar) {
                z = true;
            }
            if (z) {
                canvas.rotate(45.0f, 0.0f, 0.0f);
            } else {
                canvas.rotate(-45.0f, this.f1434h, 0.0f);
            }
        }
        Path path = new Path();
        if (EnumC0289b.m12031b(this.f1436j)) {
            path.moveTo(0.0f, this.f1435i);
            path.lineTo(this.f1434h / 2, 0.0f);
            path.lineTo(this.f1434h, this.f1435i);
        } else {
            path.moveTo(0.0f, 0.0f);
            path.lineTo(this.f1434h / 2, this.f1435i);
            path.lineTo(this.f1434h, 0.0f);
        }
        path.close();
        canvas.drawPath(path, this.f1432f);
        if (EnumC0289b.m12031b(this.f1436j)) {
            C0290c cVar = this.f1428b;
            canvas.drawText(cVar.f1442a, this.f1434h / 2, this.f1429c + cVar.f1446e, cVar.f1443b);
            C0290c cVar2 = this.f1427a;
            canvas.drawText(cVar2.f1442a, this.f1434h / 2, this.f1429c + this.f1428b.f1446e + this.f1431e + cVar2.f1446e, cVar2.f1443b);
        } else {
            C0290c cVar3 = this.f1428b;
            canvas.drawText(cVar3.f1442a, this.f1434h / 2, this.f1430d + cVar3.f1446e + this.f1431e + this.f1427a.f1446e, cVar3.f1443b);
            C0290c cVar4 = this.f1427a;
            canvas.drawText(cVar4.f1442a, this.f1434h / 2, this.f1430d + cVar4.f1446e, cVar4.f1443b);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = (int) (this.f1429c + this.f1431e + this.f1430d + this.f1428b.f1446e + this.f1427a.f1446e);
        this.f1435i = i3;
        this.f1434h = i3 * 2;
        double sqrt = Math.sqrt(2.0d);
        setMeasuredDimension(this.f1434h, (int) (sqrt * i3));
    }

    public void setCorner(EnumC0289b bVar) {
        this.f1436j = bVar;
        invalidate();
        requestLayout();
    }

    public void setLabelBottomPadding(float f) {
        this.f1430d = m12034a(f);
        invalidate();
        requestLayout();
    }

    public void setLabelCenterPadding(float f) {
        this.f1431e = m12034a(f);
        invalidate();
        requestLayout();
    }

    public void setLabelTopPadding(float f) {
        this.f1429c = m12034a(f);
    }

    public void setPrimaryText(String str) {
        if (!TextUtils.isEmpty(str)) {
            C0290c cVar = this.f1427a;
            cVar.f1442a = str;
            cVar.m12029b();
            invalidate();
            requestLayout();
        }
    }

    public void setPrimaryTextColor(int i) {
        C0290c cVar = this.f1427a;
        cVar.f1444c = i;
        cVar.m12030a();
        this.f1427a.m12029b();
        invalidate();
        requestLayout();
    }

    public void setPrimaryTextColorResource(int i) {
        C0290c cVar = this.f1427a;
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        cVar.f1444c = context.getColor(i);
        this.f1427a.m12030a();
        this.f1427a.m12029b();
        invalidate();
        requestLayout();
    }

    public void setPrimaryTextSize(float f) {
        this.f1427a.f1445d = m12033b(f);
        invalidate();
        requestLayout();
    }

    public void setSecondaryText(String str) {
        if (!TextUtils.isEmpty(str)) {
            C0290c cVar = this.f1428b;
            cVar.f1442a = str;
            cVar.m12029b();
            invalidate();
            requestLayout();
        }
    }

    public void setSecondaryTextColor(int i) {
        C0290c cVar = this.f1428b;
        cVar.f1444c = i;
        cVar.m12030a();
        this.f1428b.m12029b();
        invalidate();
        requestLayout();
    }

    public void setSecondaryTextColorResource(int i) {
        C0290c cVar = this.f1428b;
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        cVar.f1444c = context.getColor(i);
        this.f1428b.m12030a();
        this.f1428b.m12029b();
        invalidate();
        requestLayout();
    }

    public void setSecondaryTextSize(float f) {
        this.f1428b.f1445d = m12033b(f);
        invalidate();
        requestLayout();
    }

    public void setTriangleBackgroundColor(int i) {
        this.f1433g = i;
        this.f1432f.setColor(i);
        invalidate();
        requestLayout();
    }

    public void setTriangleBackgroundColorResource(int i) {
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        int color = context.getColor(i);
        this.f1433g = color;
        this.f1432f.setColor(color);
        invalidate();
        requestLayout();
    }

    public TriangleLabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TriangleLabelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1427a = new C0290c(null);
        this.f1428b = new C0290c(null);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2640a.f11764e);
        this.f1429c = obtainStyledAttributes.getDimension(4, m12034a(7.0f));
        this.f1431e = obtainStyledAttributes.getDimension(3, m12034a(3.0f));
        this.f1430d = obtainStyledAttributes.getDimension(2, m12034a(3.0f));
        this.f1433g = obtainStyledAttributes.getColor(0, Color.parseColor("#66000000"));
        this.f1427a.f1444c = obtainStyledAttributes.getColor(6, -1);
        this.f1428b.f1444c = obtainStyledAttributes.getColor(10, -1);
        this.f1427a.f1445d = obtainStyledAttributes.getDimension(7, m12033b(11.0f));
        this.f1428b.f1445d = obtainStyledAttributes.getDimension(11, m12033b(8.0f));
        String string = obtainStyledAttributes.getString(5);
        if (string != null) {
            this.f1427a.f1442a = string;
        }
        String string2 = obtainStyledAttributes.getString(9);
        if (string2 != null) {
            this.f1428b.f1442a = string2;
        }
        this.f1427a.f1447f = obtainStyledAttributes.getInt(8, 2);
        this.f1428b.f1447f = obtainStyledAttributes.getInt(12, 0);
        this.f1436j = EnumC0289b.m12032a(obtainStyledAttributes.getInt(1, 1));
        obtainStyledAttributes.recycle();
        this.f1427a.m12030a();
        this.f1428b.m12030a();
        Paint paint = new Paint(1);
        this.f1432f = paint;
        paint.setColor(this.f1433g);
        this.f1427a.m12029b();
        this.f1428b.m12029b();
    }

    public void setPrimaryText(int i) {
        this.f1427a.f1442a = getContext().getString(i);
        this.f1427a.m12029b();
        invalidate();
        requestLayout();
    }

    public void setSecondaryText(int i) {
        this.f1428b.f1442a = getContext().getString(i);
        this.f1428b.m12029b();
        invalidate();
        requestLayout();
    }
}
