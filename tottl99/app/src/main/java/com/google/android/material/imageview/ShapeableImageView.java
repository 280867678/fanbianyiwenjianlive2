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
import com.google.android.material.theme.p326a.C5011a;
import p006b.p007a.p008k.p009a.C0855a;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p180y.AbstractC2612p;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2596m;
import p063c.p118i.p119a.p166b.p180y.C2600n;

/* loaded from: classes.dex */
public class ShapeableImageView extends AppCompatImageView implements AbstractC2612p {

    /* renamed from: c */
    private static final int f18749c = C2540k.f11141G;

    /* renamed from: d */
    private final C2600n f18750d;

    /* renamed from: e */
    private final RectF f18751e;

    /* renamed from: f */
    private final RectF f18752f;

    /* renamed from: g */
    private final Paint f18753g;

    /* renamed from: h */
    private final Paint f18754h;

    /* renamed from: i */
    private final Path f18755i;

    /* renamed from: j */
    private ColorStateList f18756j;

    /* renamed from: k */
    private C2588h f18757k;

    /* renamed from: l */
    private C2596m f18758l;

    /* renamed from: m */
    private float f18759m;

    /* renamed from: n */
    private Path f18760n;

    /* renamed from: o */
    private int f18761o;

    /* renamed from: p */
    private int f18762p;

    /* renamed from: q */
    private int f18763q;

    /* renamed from: r */
    private int f18764r;

    /* renamed from: s */
    private int f18765s;

    /* renamed from: t */
    private int f18766t;

    /* renamed from: u */
    private boolean f18767u;

    @TargetApi(21)
    /* renamed from: com.google.android.material.imageview.ShapeableImageView$a */
    /* loaded from: classes.dex */
    class C4819a extends ViewOutlineProvider {

        /* renamed from: a */
        private final Rect f18768a = new Rect();

        C4819a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f18758l == null) {
                return;
            }
            if (ShapeableImageView.this.f18757k == null) {
                ShapeableImageView.this.f18757k = new C2588h(ShapeableImageView.this.f18758l);
            }
            ShapeableImageView.this.f18751e.round(this.f18768a);
            ShapeableImageView.this.f18757k.setBounds(this.f18768a);
            ShapeableImageView.this.f18757k.getOutline(outline);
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
        super(C5011a.m22460c(context, attributeSet, i, r0), attributeSet, i);
        int i2 = f18749c;
        this.f18750d = C2600n.m12974k();
        this.f18755i = new Path();
        this.f18767u = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f18754h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f18751e = new RectF();
        this.f18752f = new RectF();
        this.f18760n = new Path();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C2541l.f11533i6, i, i2);
        this.f18756j = C2569c.m12773a(context2, obtainStyledAttributes, C2541l.f11621q6);
        this.f18759m = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11632r6, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11544j6, 0);
        this.f18761o = dimensionPixelSize;
        this.f18762p = dimensionPixelSize;
        this.f18763q = dimensionPixelSize;
        this.f18764r = dimensionPixelSize;
        this.f18761o = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11577m6, dimensionPixelSize);
        this.f18762p = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11610p6, dimensionPixelSize);
        this.f18763q = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11588n6, dimensionPixelSize);
        this.f18764r = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11555k6, dimensionPixelSize);
        this.f18765s = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11599o6, Integer.MIN_VALUE);
        this.f18766t = obtainStyledAttributes.getDimensionPixelSize(C2541l.f11566l6, Integer.MIN_VALUE);
        obtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f18753g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f18758l = C2596m.m12908e(context2, attributeSet, i, i2).mo9370m();
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new C4819a());
        }
    }

    /* renamed from: g */
    private void m21526g(Canvas canvas) {
        if (this.f18756j == null) {
            return;
        }
        this.f18753g.setStrokeWidth(this.f18759m);
        int colorForState = this.f18756j.getColorForState(getDrawableState(), this.f18756j.getDefaultColor());
        if (this.f18759m <= 0.0f || colorForState == 0) {
            return;
        }
        this.f18753g.setColor(colorForState);
        canvas.drawPath(this.f18755i, this.f18753g);
    }

    /* renamed from: h */
    private boolean m21527h() {
        return (this.f18765s == Integer.MIN_VALUE && this.f18766t == Integer.MIN_VALUE) ? false : true;
    }

    /* renamed from: i */
    private boolean m21528i() {
        return Build.VERSION.SDK_INT >= 17 && getLayoutDirection() == 1;
    }

    /* renamed from: j */
    private void m21529j(int i, int i2) {
        this.f18751e.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
        this.f18750d.mo9383d(this.f18758l, 1.0f, this.f18751e, this.f18755i);
        this.f18760n.rewind();
        this.f18760n.addPath(this.f18755i);
        this.f18752f.set(0.0f, 0.0f, i, i2);
        this.f18760n.addRect(this.f18752f, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.f18764r;
    }

    public final int getContentPaddingEnd() {
        int i = this.f18766t;
        return i != Integer.MIN_VALUE ? i : m21528i() ? this.f18761o : this.f18763q;
    }

    public int getContentPaddingLeft() {
        int i;
        int i2;
        if (m21527h()) {
            if (m21528i() && (i2 = this.f18766t) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!m21528i() && (i = this.f18765s) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.f18761o;
    }

    public int getContentPaddingRight() {
        int i;
        int i2;
        if (m21527h()) {
            if (m21528i() && (i2 = this.f18765s) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!m21528i() && (i = this.f18766t) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.f18763q;
    }

    public final int getContentPaddingStart() {
        int i = this.f18765s;
        return i != Integer.MIN_VALUE ? i : m21528i() ? this.f18763q : this.f18761o;
    }

    public int getContentPaddingTop() {
        return this.f18762p;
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

    public C2596m getShapeAppearanceModel() {
        return this.f18758l;
    }

    public ColorStateList getStrokeColor() {
        return this.f18756j;
    }

    public float getStrokeWidth() {
        return this.f18759m;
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
        canvas.drawPath(this.f18760n, this.f18754h);
        m21526g(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f18767u) {
            return;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 19 && !isLayoutDirectionResolved()) {
            return;
        }
        this.f18767u = true;
        if (i3 < 21 || (!isPaddingRelative() && !m21527h())) {
            setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
        } else {
            setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m21529j(i, i2);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i + getContentPaddingLeft(), i2 + getContentPaddingTop(), i3 + getContentPaddingRight(), i4 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i + getContentPaddingStart(), i2 + getContentPaddingTop(), i3 + getContentPaddingEnd(), i4 + getContentPaddingBottom());
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2612p
    public void setShapeAppearanceModel(C2596m c2596m) {
        this.f18758l = c2596m;
        C2588h c2588h = this.f18757k;
        if (c2588h != null) {
            c2588h.setShapeAppearanceModel(c2596m);
        }
        m21529j(getWidth(), getHeight());
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f18756j = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i) {
        setStrokeColor(C0855a.m4859c(getContext(), i));
    }

    public void setStrokeWidth(float f) {
        if (this.f18759m != f) {
            this.f18759m = f;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i) {
        setStrokeWidth(getResources().getDimensionPixelSize(i));
    }
}
