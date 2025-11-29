package com.robinhood.ticker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import com.robinhood.ticker.C3765b;

/* loaded from: classes.dex */
public class TickerView extends View {

    /* renamed from: b */
    private static final Interpolator f17490b = new AccelerateDecelerateInterpolator();

    /* renamed from: a */
    protected final Paint f17491a = new TextPaint(1);

    /* renamed from: c */
    private final TickerDrawMetrics f17492c = new TickerDrawMetrics(this.f17491a);

    /* renamed from: d */
    private final TickerColumnManager f17493d = new TickerColumnManager(this.f17492c);

    /* renamed from: e */
    private final ValueAnimator f17494e = ValueAnimator.ofFloat(1.0f);

    /* renamed from: f */
    private final Rect f17495f = new Rect();

    /* renamed from: g */
    private String f17496g;

    /* renamed from: h */
    private int f17497h;

    /* renamed from: i */
    private int f17498i;

    /* renamed from: j */
    private int f17499j;

    /* renamed from: k */
    private int f17500k;

    /* renamed from: l */
    private float f17501l;

    /* renamed from: m */
    private int f17502m;

    /* renamed from: n */
    private long f17503n;

    /* renamed from: o */
    private long f17504o;

    /* renamed from: p */
    private Interpolator f17505p;

    /* renamed from: q */
    private boolean f17506q;

    /* renamed from: r */
    private String f17507r;

    /* renamed from: com.robinhood.ticker.TickerView$a */
    /* loaded from: classes.dex */
    public enum EnumC3763a {
        ANY,
        UP,
        DOWN
    }

    public TickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m6627a(context, attributeSet, 0, 0);
    }

    /* renamed from: a */
    protected void m6627a(Context context, AttributeSet attributeSet, int i, int i2) {
        C3764b bVar = new C3764b(context.getResources());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3765b.C3766a.TickerView, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(C3765b.C3766a.TickerView_android_textAppearance, -1);
        if (resourceId != -1) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, C3765b.C3766a.TickerView);
            bVar.m6617a(obtainStyledAttributes2);
            obtainStyledAttributes2.recycle();
        }
        bVar.m6617a(obtainStyledAttributes);
        this.f17505p = f17490b;
        this.f17504o = obtainStyledAttributes.getInt(C3765b.C3766a.TickerView_ticker_animationDuration, 350);
        this.f17506q = obtainStyledAttributes.getBoolean(C3765b.C3766a.TickerView_ticker_animateMeasurementChange, false);
        this.f17499j = bVar.f17514a;
        if (bVar.f17515b != 0) {
            this.f17491a.setShadowLayer(bVar.f17518e, bVar.f17516c, bVar.f17517d, bVar.f17515b);
        }
        if (bVar.f17522i != 0) {
            this.f17502m = bVar.f17522i;
            setTypeface(this.f17491a.getTypeface());
        }
        setTextColor(bVar.f17520g);
        setTextSize(bVar.f17521h);
        switch (obtainStyledAttributes.getInt(C3765b.C3766a.TickerView_ticker_defaultCharacterList, 0)) {
            case 1:
                setCharacterLists(TickerUtils.m6582a());
                break;
            case 2:
                setCharacterLists(TickerUtils.m6581b());
                break;
            default:
                if (isInEditMode()) {
                    setCharacterLists(TickerUtils.m6582a());
                    break;
                }
                break;
        }
        int i3 = obtainStyledAttributes.getInt(C3765b.C3766a.TickerView_ticker_defaultPreferredScrollingDirection, 0);
        switch (i3) {
            case 0:
                this.f17492c.m6586a(EnumC3763a.ANY);
                break;
            case 1:
                this.f17492c.m6586a(EnumC3763a.UP);
                break;
            case 2:
                this.f17492c.m6586a(EnumC3763a.DOWN);
                break;
            default:
                throw new IllegalArgumentException("Unsupported ticker_defaultPreferredScrollingDirection: " + i3);
        }
        if (m6628a()) {
            m6623a(bVar.f17519f, false);
        } else {
            this.f17507r = bVar.f17519f;
        }
        obtainStyledAttributes.recycle();
        this.f17494e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.robinhood.ticker.TickerView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                TickerView.this.f17493d.m6596a(valueAnimator.getAnimatedFraction());
                TickerView.this.m6622b();
                TickerView.this.invalidate();
            }
        });
        this.f17494e.addListener(new AnimatorListenerAdapter() { // from class: com.robinhood.ticker.TickerView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TickerView.this.f17493d.m6592b();
                TickerView.this.m6622b();
                TickerView.this.invalidate();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.robinhood.ticker.TickerView$b */
    /* loaded from: classes.dex */
    public class C3764b {

        /* renamed from: b */
        int f17515b;

        /* renamed from: c */
        float f17516c;

        /* renamed from: d */
        float f17517d;

        /* renamed from: e */
        float f17518e;

        /* renamed from: f */
        String f17519f;

        /* renamed from: h */
        float f17521h;

        /* renamed from: i */
        int f17522i;

        /* renamed from: g */
        int f17520g = -16777216;

        /* renamed from: a */
        int f17514a = 8388611;

        C3764b(Resources resources) {
            this.f17521h = TypedValue.applyDimension(2, 12.0f, resources.getDisplayMetrics());
        }

        /* renamed from: a */
        void m6617a(TypedArray typedArray) {
            this.f17514a = typedArray.getInt(C3765b.C3766a.TickerView_android_gravity, this.f17514a);
            this.f17515b = typedArray.getColor(C3765b.C3766a.TickerView_android_shadowColor, this.f17515b);
            this.f17516c = typedArray.getFloat(C3765b.C3766a.TickerView_android_shadowDx, this.f17516c);
            this.f17517d = typedArray.getFloat(C3765b.C3766a.TickerView_android_shadowDy, this.f17517d);
            this.f17518e = typedArray.getFloat(C3765b.C3766a.TickerView_android_shadowRadius, this.f17518e);
            this.f17519f = typedArray.getString(C3765b.C3766a.TickerView_android_text);
            this.f17520g = typedArray.getColor(C3765b.C3766a.TickerView_android_textColor, this.f17520g);
            this.f17521h = typedArray.getDimension(C3765b.C3766a.TickerView_android_textSize, this.f17521h);
            this.f17522i = typedArray.getInt(C3765b.C3766a.TickerView_android_textStyle, this.f17522i);
        }
    }

    public void setCharacterLists(String... strArr) {
        this.f17493d.m6593a(strArr);
        String str = this.f17507r;
        if (str != null) {
            m6623a(str, false);
            this.f17507r = null;
        }
    }

    /* renamed from: a */
    public boolean m6628a() {
        return this.f17493d.m6597a() != null;
    }

    public void setText(String str) {
        m6623a(str, !TextUtils.isEmpty(this.f17496g));
    }

    /* renamed from: a */
    public void m6623a(String str, boolean z) {
        if (!TextUtils.equals(str, this.f17496g)) {
            this.f17496g = str;
            this.f17493d.m6594a(str == null ? new char[0] : str.toCharArray());
            setContentDescription(str);
            if (z) {
                if (this.f17494e.isRunning()) {
                    this.f17494e.cancel();
                }
                this.f17494e.setStartDelay(this.f17503n);
                this.f17494e.setDuration(this.f17504o);
                this.f17494e.setInterpolator(this.f17505p);
                this.f17494e.start();
                return;
            }
            this.f17493d.m6596a(1.0f);
            this.f17493d.m6592b();
            m6622b();
            invalidate();
        }
    }

    public String getText() {
        return this.f17496g;
    }

    public int getTextColor() {
        return this.f17500k;
    }

    public void setTextColor(int i) {
        if (this.f17500k != i) {
            this.f17500k = i;
            this.f17491a.setColor(this.f17500k);
            invalidate();
        }
    }

    public float getTextSize() {
        return this.f17501l;
    }

    public void setTextSize(float f) {
        if (this.f17501l != f) {
            this.f17501l = f;
            this.f17491a.setTextSize(f);
            m6618e();
        }
    }

    public Typeface getTypeface() {
        return this.f17491a.getTypeface();
    }

    public void setTypeface(Typeface typeface) {
        int i = this.f17502m;
        if (i == 3) {
            typeface = Typeface.create(typeface, 3);
        } else if (i == 1) {
            typeface = Typeface.create(typeface, 1);
        } else if (i == 2) {
            typeface = Typeface.create(typeface, 2);
        }
        this.f17491a.setTypeface(typeface);
        m6618e();
    }

    public long getAnimationDelay() {
        return this.f17503n;
    }

    public void setAnimationDelay(long j) {
        this.f17503n = j;
    }

    public long getAnimationDuration() {
        return this.f17504o;
    }

    public void setAnimationDuration(long j) {
        this.f17504o = j;
    }

    public Interpolator getAnimationInterpolator() {
        return this.f17505p;
    }

    public void setAnimationInterpolator(Interpolator interpolator) {
        this.f17505p = interpolator;
    }

    public void setPreferredScrollingDirection(EnumC3763a aVar) {
        this.f17492c.m6586a(aVar);
    }

    public int getGravity() {
        return this.f17499j;
    }

    public void setGravity(int i) {
        if (this.f17499j != i) {
            this.f17499j = i;
            invalidate();
        }
    }

    public void setAnimateMeasurementChange(boolean z) {
        this.f17506q = z;
    }

    public boolean getAnimateMeasurementChange() {
        return this.f17506q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m6622b() {
        boolean z = true;
        boolean z2 = this.f17497h != m6620c();
        if (this.f17498i == m6619d()) {
            z = false;
        }
        if (z2 || z) {
            requestLayout();
        }
    }

    /* renamed from: c */
    private int m6620c() {
        return ((int) (this.f17506q ? this.f17493d.m6590d() : this.f17493d.m6591c())) + getPaddingLeft() + getPaddingRight();
    }

    /* renamed from: d */
    private int m6619d() {
        return ((int) this.f17492c.m6585b()) + getPaddingTop() + getPaddingBottom();
    }

    /* renamed from: e */
    private void m6618e() {
        this.f17492c.m6588a();
        m6622b();
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.f17497h = m6620c();
        this.f17498i = m6619d();
        setMeasuredDimension(resolveSize(this.f17497h, i), resolveSize(this.f17498i, i2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f17495f.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        m6626a(canvas);
        canvas.translate(0.0f, this.f17492c.m6584c());
        this.f17493d.m6595a(canvas, this.f17491a);
        canvas.restore();
    }

    /* renamed from: a */
    private void m6626a(Canvas canvas) {
        m6625a(canvas, this.f17499j, this.f17495f, this.f17493d.m6590d(), this.f17492c.m6585b());
    }

    /* renamed from: a */
    static void m6625a(Canvas canvas, int i, Rect rect, float f, float f2) {
        int width = rect.width();
        int height = rect.height();
        float f3 = (i & 16) == 16 ? rect.top + ((height - f2) / 2.0f) : 0.0f;
        float f4 = (i & 1) == 1 ? rect.left + ((width - f) / 2.0f) : 0.0f;
        if ((i & 48) == 48) {
            f3 = 0.0f;
        }
        if ((i & 80) == 80) {
            f3 = rect.top + (height - f2);
        }
        if ((i & 8388611) == 8388611) {
            f4 = 0.0f;
        }
        if ((i & 8388613) == 8388613) {
            f4 = rect.left + (width - f);
        }
        canvas.translate(f4, f3);
        canvas.clipRect(0.0f, 0.0f, f, f2);
    }
}
