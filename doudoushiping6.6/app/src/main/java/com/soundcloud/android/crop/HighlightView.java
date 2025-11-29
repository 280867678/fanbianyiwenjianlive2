package com.soundcloud.android.crop;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class HighlightView {

    /* renamed from: a */
    public static final int f39994a = 1;

    /* renamed from: b */
    public static final int f39995b = 2;

    /* renamed from: c */
    public static final int f39996c = 4;

    /* renamed from: d */
    public static final int f39997d = 8;

    /* renamed from: e */
    public static final int f39998e = 16;

    /* renamed from: f */
    public static final int f39999f = 32;

    /* renamed from: j */
    private static final int f40000j = -13388315;

    /* renamed from: k */
    private static final float f40001k = 12.0f;

    /* renamed from: l */
    private static final float f40002l = 2.0f;

    /* renamed from: A */
    private boolean f40003A;

    /* renamed from: g */
    RectF f40004g;

    /* renamed from: h */
    Rect f40005h;

    /* renamed from: i */
    Matrix f40006i;

    /* renamed from: m */
    private RectF f40007m;

    /* renamed from: q */
    private View f40011q;

    /* renamed from: r */
    private boolean f40012r;

    /* renamed from: s */
    private boolean f40013s;

    /* renamed from: t */
    private int f40014t;

    /* renamed from: w */
    private boolean f40017w;

    /* renamed from: x */
    private float f40018x;

    /* renamed from: y */
    private float f40019y;

    /* renamed from: z */
    private float f40020z;

    /* renamed from: n */
    private final Paint f40008n = new Paint();

    /* renamed from: o */
    private final Paint f40009o = new Paint();

    /* renamed from: p */
    private final Paint f40010p = new Paint();

    /* renamed from: u */
    private ModifyMode f40015u = ModifyMode.None;

    /* renamed from: v */
    private HandleMode f40016v = HandleMode.Changing;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public enum HandleMode {
        Changing,
        Always,
        Never
    }

    /* loaded from: classes5.dex */
    enum ModifyMode {
        None,
        Move,
        Grow
    }

    public HighlightView(View view) {
        this.f40011q = view;
        m32852a(view.getContext());
    }

    /* renamed from: a */
    private void m32852a(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C11789R.attr.cropImageStyle, typedValue, true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(typedValue.resourceId, C11789R.styleable.CropImageView);
        try {
            this.f40012r = obtainStyledAttributes.getBoolean(C11789R.styleable.CropImageView_showThirds, false);
            this.f40013s = obtainStyledAttributes.getBoolean(C11789R.styleable.CropImageView_showCircle, false);
            this.f40014t = obtainStyledAttributes.getColor(C11789R.styleable.CropImageView_highlightColor, f40000j);
            this.f40016v = HandleMode.values()[obtainStyledAttributes.getInt(C11789R.styleable.CropImageView_showHandles, 0)];
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    public void m32850a(Matrix matrix, Rect rect, RectF rectF, boolean z) {
        this.f40006i = new Matrix(matrix);
        this.f40004g = rectF;
        this.f40007m = new RectF(rect);
        this.f40017w = z;
        this.f40018x = this.f40004g.width() / this.f40004g.height();
        this.f40005h = m32843c();
        this.f40008n.setARGB(125, 50, 50, 50);
        this.f40009o.setStyle(Paint.Style.STROKE);
        this.f40009o.setAntiAlias(true);
        this.f40020z = m32846b(f40002l);
        this.f40010p.setColor(this.f40014t);
        this.f40010p.setStyle(Paint.Style.FILL);
        this.f40010p.setAntiAlias(true);
        this.f40019y = m32846b(12.0f);
        this.f40015u = ModifyMode.None;
    }

    /* renamed from: b */
    private float m32846b(float f) {
        return f * this.f40011q.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m32851a(Canvas canvas) {
        canvas.save();
        Path path = new Path();
        this.f40009o.setStrokeWidth(this.f40020z);
        if (!m32847b()) {
            this.f40009o.setColor(-16777216);
            canvas.drawRect(this.f40005h, this.f40009o);
            return;
        }
        Rect rect = new Rect();
        this.f40011q.getDrawingRect(rect);
        path.addRect(new RectF(this.f40005h), Path.Direction.CW);
        this.f40009o.setColor(this.f40014t);
        if (m32841c(canvas)) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawRect(rect, this.f40008n);
        } else {
            m32844b(canvas);
        }
        canvas.restore();
        canvas.drawPath(path, this.f40009o);
        if (this.f40012r) {
            m32839e(canvas);
        }
        if (this.f40013s) {
            m32838f(canvas);
        }
        if (this.f40016v == HandleMode.Always || (this.f40016v == HandleMode.Changing && this.f40015u == ModifyMode.Grow)) {
            m32840d(canvas);
        }
    }

    /* renamed from: b */
    private void m32844b(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), this.f40005h.top, this.f40008n);
        canvas.drawRect(0.0f, this.f40005h.bottom, canvas.getWidth(), canvas.getHeight(), this.f40008n);
        canvas.drawRect(0.0f, this.f40005h.top, this.f40005h.left, this.f40005h.bottom, this.f40008n);
        canvas.drawRect(this.f40005h.right, this.f40005h.top, canvas.getWidth(), this.f40005h.bottom, this.f40008n);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: c */
    private boolean m32841c(Canvas canvas) {
        if (Build.VERSION.SDK_INT == 17) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 14 || Build.VERSION.SDK_INT > 15) {
            return true;
        }
        return !canvas.isHardwareAccelerated();
    }

    /* renamed from: d */
    private void m32840d(Canvas canvas) {
        int i = this.f40005h.left + ((this.f40005h.right - this.f40005h.left) / 2);
        float f = this.f40005h.top + ((this.f40005h.bottom - this.f40005h.top) / 2);
        canvas.drawCircle(this.f40005h.left, f, this.f40019y, this.f40010p);
        float f2 = i;
        canvas.drawCircle(f2, this.f40005h.top, this.f40019y, this.f40010p);
        canvas.drawCircle(this.f40005h.right, f, this.f40019y, this.f40010p);
        canvas.drawCircle(f2, this.f40005h.bottom, this.f40019y, this.f40010p);
    }

    /* renamed from: e */
    private void m32839e(Canvas canvas) {
        this.f40009o.setStrokeWidth(1.0f);
        float f = (this.f40005h.right - this.f40005h.left) / 3;
        float f2 = (this.f40005h.bottom - this.f40005h.top) / 3;
        canvas.drawLine(this.f40005h.left + f, this.f40005h.top, this.f40005h.left + f, this.f40005h.bottom, this.f40009o);
        float f3 = f * f40002l;
        canvas.drawLine(this.f40005h.left + f3, this.f40005h.top, this.f40005h.left + f3, this.f40005h.bottom, this.f40009o);
        canvas.drawLine(this.f40005h.left, this.f40005h.top + f2, this.f40005h.right, this.f40005h.top + f2, this.f40009o);
        float f4 = f2 * f40002l;
        canvas.drawLine(this.f40005h.left, this.f40005h.top + f4, this.f40005h.right, this.f40005h.top + f4, this.f40009o);
    }

    /* renamed from: f */
    private void m32838f(Canvas canvas) {
        this.f40009o.setStrokeWidth(1.0f);
        canvas.drawOval(new RectF(this.f40005h), this.f40009o);
    }

    /* renamed from: a */
    public void m32849a(ModifyMode modifyMode) {
        if (modifyMode != this.f40015u) {
            this.f40015u = modifyMode;
            this.f40011q.invalidate();
        }
    }

    /* renamed from: a */
    public int m32854a(float f, float f2) {
        Rect c = m32843c();
        boolean z = false;
        boolean z2 = f2 >= ((float) c.top) - 20.0f && f2 < ((float) c.bottom) + 20.0f;
        if (f >= c.left - 20.0f && f < c.right + 20.0f) {
            z = true;
        }
        int i = (Math.abs(((float) c.left) - f) >= 20.0f || !z2) ? 1 : 3;
        if (Math.abs(c.right - f) < 20.0f && z2) {
            i |= 4;
        }
        if (Math.abs(c.top - f2) < 20.0f && z) {
            i |= 8;
        }
        if (Math.abs(c.bottom - f2) < 20.0f && z) {
            i |= 16;
        }
        if (i != 1 || !c.contains((int) f, (int) f2)) {
            return i;
        }
        return 32;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32853a(int i, float f, float f2) {
        Rect c = m32843c();
        if (i == 32) {
            m32845b(f * (this.f40004g.width() / c.width()), f2 * (this.f40004g.height() / c.height()));
            return;
        }
        if ((i & 6) == 0) {
            f = 0.0f;
        }
        if ((i & 24) == 0) {
            f2 = 0.0f;
        }
        float width = f * (this.f40004g.width() / c.width());
        float height = f2 * (this.f40004g.height() / c.height());
        int i2 = -1;
        float f3 = ((i & 2) != 0 ? -1 : 1) * width;
        if ((i & 8) == 0) {
            i2 = 1;
        }
        m32842c(f3, i2 * height);
    }

    /* renamed from: b */
    void m32845b(float f, float f2) {
        Rect rect = new Rect(this.f40005h);
        this.f40004g.offset(f, f2);
        this.f40004g.offset(Math.max(0.0f, this.f40007m.left - this.f40004g.left), Math.max(0.0f, this.f40007m.top - this.f40004g.top));
        this.f40004g.offset(Math.min(0.0f, this.f40007m.right - this.f40004g.right), Math.min(0.0f, this.f40007m.bottom - this.f40004g.bottom));
        this.f40005h = m32843c();
        rect.union(this.f40005h);
        float f3 = this.f40019y;
        rect.inset(-((int) f3), -((int) f3));
        this.f40011q.invalidate(rect);
    }

    /* renamed from: c */
    void m32842c(float f, float f2) {
        if (this.f40017w) {
            if (f != 0.0f) {
                f2 = f / this.f40018x;
            } else if (f2 != 0.0f) {
                f = this.f40018x * f2;
            }
        }
        RectF rectF = new RectF(this.f40004g);
        if (f > 0.0f && rectF.width() + (f * f40002l) > this.f40007m.width()) {
            f = (this.f40007m.width() - rectF.width()) / f40002l;
            if (this.f40017w) {
                f2 = f / this.f40018x;
            }
        }
        if (f2 > 0.0f && rectF.height() + (f2 * f40002l) > this.f40007m.height()) {
            f2 = (this.f40007m.height() - rectF.height()) / f40002l;
            if (this.f40017w) {
                f = this.f40018x * f2;
            }
        }
        rectF.inset(-f, -f2);
        float f3 = 25.0f;
        if (rectF.width() < 25.0f) {
            rectF.inset((-(25.0f - rectF.width())) / f40002l, 0.0f);
        }
        if (this.f40017w) {
            f3 = 25.0f / this.f40018x;
        }
        if (rectF.height() < f3) {
            rectF.inset(0.0f, (-(f3 - rectF.height())) / f40002l);
        }
        if (rectF.left < this.f40007m.left) {
            rectF.offset(this.f40007m.left - rectF.left, 0.0f);
        } else if (rectF.right > this.f40007m.right) {
            rectF.offset(-(rectF.right - this.f40007m.right), 0.0f);
        }
        if (rectF.top < this.f40007m.top) {
            rectF.offset(0.0f, this.f40007m.top - rectF.top);
        } else if (rectF.bottom > this.f40007m.bottom) {
            rectF.offset(0.0f, -(rectF.bottom - this.f40007m.bottom));
        }
        this.f40004g.set(rectF);
        this.f40005h = m32843c();
        this.f40011q.invalidate();
    }

    /* renamed from: a */
    public Rect m32855a(float f) {
        return new Rect((int) (this.f40004g.left * f), (int) (this.f40004g.top * f), (int) (this.f40004g.right * f), (int) (this.f40004g.bottom * f));
    }

    /* renamed from: c */
    private Rect m32843c() {
        RectF rectF = new RectF(this.f40004g.left, this.f40004g.top, this.f40004g.right, this.f40004g.bottom);
        this.f40006i.mapRect(rectF);
        return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }

    /* renamed from: a */
    public void m32856a() {
        this.f40005h = m32843c();
    }

    /* renamed from: b */
    public boolean m32847b() {
        return this.f40003A;
    }

    /* renamed from: a */
    public void m32848a(boolean z) {
        this.f40003A = z;
    }
}
