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
import com.google.android.material.theme.p330a.C5108a;
import p006b.p007a.p008k.p009a.C0881a;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p182y.AbstractC2654p;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2638m;
import p063c.p120j.p121a.p168b.p182y.C2642n;

/* loaded from: classes.dex */
public class ShapeableImageView extends AppCompatImageView implements AbstractC2654p {

    /* renamed from: c */
    private static final int f18935c = C2582k.f11175G;

    /* renamed from: d */
    private final C2642n f18936d;

    /* renamed from: e */
    private final RectF f18937e;

    /* renamed from: f */
    private final RectF f18938f;

    /* renamed from: g */
    private final Paint f18939g;

    /* renamed from: h */
    private final Paint f18940h;

    /* renamed from: i */
    private final Path f18941i;

    /* renamed from: j */
    private ColorStateList f18942j;

    /* renamed from: k */
    private C2630h f18943k;

    /* renamed from: l */
    private C2638m f18944l;

    /* renamed from: m */
    private float f18945m;

    /* renamed from: n */
    private Path f18946n;

    /* renamed from: o */
    private int f18947o;

    /* renamed from: p */
    private int f18948p;

    /* renamed from: q */
    private int f18949q;

    /* renamed from: r */
    private int f18950r;

    /* renamed from: s */
    private int f18951s;

    /* renamed from: t */
    private int f18952t;

    /* renamed from: u */
    private boolean f18953u;

    @TargetApi(21)
    /* renamed from: com.google.android.material.imageview.ShapeableImageView$a */
    /* loaded from: classes.dex */
    class C4916a extends ViewOutlineProvider {

        /* renamed from: a */
        private final Rect f18954a = new Rect();

        C4916a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f18944l == null) {
                return;
            }
            if (ShapeableImageView.this.f18943k == null) {
                ShapeableImageView.this.f18943k = new C2630h(ShapeableImageView.this.f18944l);
            }
            ShapeableImageView.this.f18937e.round(this.f18954a);
            ShapeableImageView.this.f18943k.setBounds(this.f18954a);
            ShapeableImageView.this.f18943k.getOutline(outline);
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
        super(C5108a.m9536c(context, attributeSet, i, r0), attributeSet, i);
        int i2 = f18935c;
        this.f18936d = C2642n.m17470k();
        this.f18941i = new Path();
        this.f18953u = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f18940h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f18937e = new RectF();
        this.f18938f = new RectF();
        this.f18946n = new Path();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C2583l.f11567i6, i, i2);
        this.f18942j = C2611c.m17653a(context2, obtainStyledAttributes, C2583l.f11655q6);
        this.f18945m = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11666r6, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11578j6, 0);
        this.f18947o = dimensionPixelSize;
        this.f18948p = dimensionPixelSize;
        this.f18949q = dimensionPixelSize;
        this.f18950r = dimensionPixelSize;
        this.f18947o = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11611m6, dimensionPixelSize);
        this.f18948p = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11644p6, dimensionPixelSize);
        this.f18949q = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11622n6, dimensionPixelSize);
        this.f18950r = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11589k6, dimensionPixelSize);
        this.f18951s = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11633o6, Integer.MIN_VALUE);
        this.f18952t = obtainStyledAttributes.getDimensionPixelSize(C2583l.f11600l6, Integer.MIN_VALUE);
        obtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f18939g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f18944l = C2638m.m17538e(context2, attributeSet, i, i2).m17495m();
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new C4916a());
        }
    }

    /* renamed from: g */
    private void m10399g(Canvas canvas) {
        if (this.f18942j == null) {
            return;
        }
        this.f18939g.setStrokeWidth(this.f18945m);
        int colorForState = this.f18942j.getColorForState(getDrawableState(), this.f18942j.getDefaultColor());
        if (this.f18945m <= 0.0f || colorForState == 0) {
            return;
        }
        this.f18939g.setColor(colorForState);
        canvas.drawPath(this.f18941i, this.f18939g);
    }

    /* renamed from: h */
    private boolean m10398h() {
        return (this.f18951s == Integer.MIN_VALUE && this.f18952t == Integer.MIN_VALUE) ? false : true;
    }

    /* renamed from: i */
    private boolean m10397i() {
        return Build.VERSION.SDK_INT >= 17 && getLayoutDirection() == 1;
    }

    /* renamed from: j */
    private void m10396j(int i, int i2) {
        this.f18937e.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
        this.f18936d.m17477d(this.f18944l, 1.0f, this.f18937e, this.f18941i);
        this.f18946n.rewind();
        this.f18946n.addPath(this.f18941i);
        this.f18938f.set(0.0f, 0.0f, i, i2);
        this.f18946n.addRect(this.f18938f, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.f18950r;
    }

    public final int getContentPaddingEnd() {
        int i = this.f18952t;
        return i != Integer.MIN_VALUE ? i : m10397i() ? this.f18947o : this.f18949q;
    }

    public int getContentPaddingLeft() {
        int i;
        int i2;
        if (m10398h()) {
            if (m10397i() && (i2 = this.f18952t) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!m10397i() && (i = this.f18951s) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.f18947o;
    }

    public int getContentPaddingRight() {
        int i;
        int i2;
        if (m10398h()) {
            if (m10397i() && (i2 = this.f18951s) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!m10397i() && (i = this.f18952t) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.f18949q;
    }

    public final int getContentPaddingStart() {
        int i = this.f18951s;
        return i != Integer.MIN_VALUE ? i : m10397i() ? this.f18949q : this.f18947o;
    }

    public int getContentPaddingTop() {
        return this.f18948p;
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

    public C2638m getShapeAppearanceModel() {
        return this.f18944l;
    }

    public ColorStateList getStrokeColor() {
        return this.f18942j;
    }

    public float getStrokeWidth() {
        return this.f18945m;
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
        canvas.drawPath(this.f18946n, this.f18940h);
        m10399g(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f18953u) {
            return;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 19 && !isLayoutDirectionResolved()) {
            return;
        }
        this.f18953u = true;
        if (i3 < 21 || (!isPaddingRelative() && !m10398h())) {
            setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
        } else {
            setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m10396j(i, i2);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i + getContentPaddingLeft(), i2 + getContentPaddingTop(), i3 + getContentPaddingRight(), i4 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i + getContentPaddingStart(), i2 + getContentPaddingTop(), i3 + getContentPaddingEnd(), i4 + getContentPaddingBottom());
    }

    @Override // p063c.p120j.p121a.p168b.p182y.AbstractC2654p
    public void setShapeAppearanceModel(C2638m c2638m) {
        this.f18944l = c2638m;
        C2630h c2630h = this.f18943k;
        if (c2630h != null) {
            c2630h.setShapeAppearanceModel(c2638m);
        }
        m10396j(getWidth(), getHeight());
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f18942j = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i) {
        setStrokeColor(C0881a.m23786c(getContext(), i));
    }

    public void setStrokeWidth(float f) {
        if (this.f18945m != f) {
            this.f18945m = f;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i) {
        setStrokeWidth(getResources().getDimensionPixelSize(i));
    }
}
