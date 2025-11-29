package com.google.android.material.imageview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.theme.p325a.C5035a;
import p006b.p007a.p008k.p009a.C0873a;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p180y.AbstractC2630p;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2614m;
import p063c.p118i.p119a.p166b.p180y.C2618n;

/* loaded from: classes.dex */
public class ShapeableImageView extends AppCompatImageView implements AbstractC2630p {

    /* renamed from: c */
    private static final int f18762c = C2558k.f11147G;

    /* renamed from: d */
    private final C2618n f18763d;

    /* renamed from: e */
    private final RectF f18764e;

    /* renamed from: f */
    private final RectF f18765f;

    /* renamed from: g */
    private final Paint f18766g;

    /* renamed from: h */
    private final Paint f18767h;

    /* renamed from: i */
    private final Path f18768i;

    /* renamed from: j */
    private ColorStateList f18769j;

    /* renamed from: k */
    private C2606h f18770k;

    /* renamed from: l */
    private C2614m f18771l;

    /* renamed from: m */
    private float f18772m;

    /* renamed from: n */
    private Path f18773n;

    /* renamed from: o */
    private int f18774o;

    /* renamed from: p */
    private int f18775p;

    /* renamed from: q */
    private int f18776q;

    /* renamed from: r */
    private int f18777r;

    /* renamed from: s */
    private int f18778s;

    /* renamed from: t */
    private int f18779t;

    /* renamed from: u */
    private boolean f18780u;

    @TargetApi(21)
    /* renamed from: com.google.android.material.imageview.ShapeableImageView$a */
    /* loaded from: classes.dex */
    class C4843a extends ViewOutlineProvider {

        /* renamed from: a */
        private final Rect f18781a = new Rect();

        C4843a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f18771l == null) {
                return;
            }
            if (ShapeableImageView.this.f18770k == null) {
                ShapeableImageView.this.f18770k = new C2606h(ShapeableImageView.this.f18771l);
            }
            ShapeableImageView.this.f18764e.round(this.f18781a);
            ShapeableImageView.this.f18770k.setBounds(this.f18781a);
            ShapeableImageView.this.f18770k.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ShapeableImageView(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r0), attributeSet, i);
        int i2 = f18762c;
        this.f18763d = C2618n.m16463k();
        this.f18768i = new Path();
        this.f18780u = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f18767h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f18764e = new RectF();
        this.f18765f = new RectF();
        this.f18773n = new Path();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C2559l.f11539i6, i, i2);
        this.f18769j = C2587c.m16646a(context2, obtainStyledAttributes, C2559l.f11627q6);
        this.f18772m = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11638r6, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11550j6, 0);
        this.f18774o = dimensionPixelSize;
        this.f18775p = dimensionPixelSize;
        this.f18776q = dimensionPixelSize;
        this.f18777r = dimensionPixelSize;
        this.f18774o = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11583m6, dimensionPixelSize);
        this.f18775p = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11616p6, dimensionPixelSize);
        this.f18776q = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11594n6, dimensionPixelSize);
        this.f18777r = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11561k6, dimensionPixelSize);
        this.f18778s = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11605o6, Integer.MIN_VALUE);
        this.f18779t = obtainStyledAttributes.getDimensionPixelSize(C2559l.f11572l6, Integer.MIN_VALUE);
        obtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f18766g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f18771l = C2614m.m16531e(context2, attributeSet, i, i2).m16488m();
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new C4843a());
        }
    }

    /* renamed from: g */
    private void m9489g(Canvas canvas) {
        if (this.f18769j == null) {
            return;
        }
        this.f18766g.setStrokeWidth(this.f18772m);
        int colorForState = this.f18769j.getColorForState(getDrawableState(), this.f18769j.getDefaultColor());
        if (this.f18772m <= 0.0f || colorForState == 0) {
            return;
        }
        this.f18766g.setColor(colorForState);
        canvas.drawPath(this.f18768i, this.f18766g);
    }

    /* renamed from: h */
    private boolean m9488h() {
        return (this.f18778s == Integer.MIN_VALUE && this.f18779t == Integer.MIN_VALUE) ? false : true;
    }

    /* renamed from: i */
    private boolean m9487i() {
        return Build.VERSION.SDK_INT >= 17 && getLayoutDirection() == 1;
    }

    /* renamed from: j */
    private void m9486j(int i, int i2) {
        this.f18764e.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
        this.f18763d.m16470d(this.f18771l, 1.0f, this.f18764e, this.f18768i);
        this.f18773n.rewind();
        this.f18773n.addPath(this.f18768i);
        this.f18765f.set(0.0f, 0.0f, i, i2);
        this.f18773n.addRect(this.f18765f, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.f18777r;
    }

    public final int getContentPaddingEnd() {
        int i = this.f18779t;
        return i != Integer.MIN_VALUE ? i : m9487i() ? this.f18774o : this.f18776q;
    }

    public int getContentPaddingLeft() {
        int i;
        int i2;
        if (m9488h()) {
            if (m9487i() && (i2 = this.f18779t) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!m9487i() && (i = this.f18778s) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.f18774o;
    }

    public int getContentPaddingRight() {
        int i;
        int i2;
        if (m9488h()) {
            if (m9487i() && (i2 = this.f18778s) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!m9487i() && (i = this.f18779t) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.f18776q;
    }

    public final int getContentPaddingStart() {
        int i = this.f18778s;
        return i != Integer.MIN_VALUE ? i : m9487i() ? this.f18776q : this.f18774o;
    }

    public int getContentPaddingTop() {
        return this.f18775p;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    public C2614m getShapeAppearanceModel() {
        return this.f18771l;
    }

    public ColorStateList getStrokeColor() {
        return this.f18769j;
    }

    public float getStrokeWidth() {
        return this.f18772m;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setLayerType(2, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        setLayerType(0, null);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f18773n, this.f18767h);
        m9489g(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f18780u) {
            return;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 19 && !isLayoutDirectionResolved()) {
            return;
        }
        this.f18780u = true;
        if (i3 < 21 || (!isPaddingRelative() && !m9488h())) {
            setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
        } else {
            setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m9486j(i, i2);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i + getContentPaddingLeft(), i2 + getContentPaddingTop(), i3 + getContentPaddingRight(), i4 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i + getContentPaddingStart(), i2 + getContentPaddingTop(), i3 + getContentPaddingEnd(), i4 + getContentPaddingBottom());
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2630p
    public void setShapeAppearanceModel(C2614m c2614m) {
        this.f18771l = c2614m;
        C2606h c2606h = this.f18770k;
        if (c2606h != null) {
            c2606h.setShapeAppearanceModel(c2614m);
        }
        m9486j(getWidth(), getHeight());
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f18769j = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i) {
        setStrokeColor(C0873a.m22741c(getContext(), i));
    }

    public void setStrokeWidth(float f) {
        if (this.f18772m != f) {
            this.f18772m = f;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i) {
        setStrokeWidth(getResources().getDimensionPixelSize(i));
    }
}
