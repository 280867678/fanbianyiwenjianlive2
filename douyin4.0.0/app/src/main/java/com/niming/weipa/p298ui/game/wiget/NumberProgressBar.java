package com.niming.weipa.p298ui.game.wiget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import com.niming.weipa.C5205R;

/* renamed from: com.niming.weipa.ui.game.wiget.NumberProgressBar */
/* loaded from: classes2.dex */
public class NumberProgressBar extends View {

    /* renamed from: A */
    private static final String f30603A = "suffix";

    /* renamed from: B */
    private static final String f30604B = "prefix";

    /* renamed from: C */
    private static final String f30605C = "text_visibility";

    /* renamed from: D */
    private static final int f30606D = 0;

    /* renamed from: r */
    private static final String f30607r = "saved_instance";

    /* renamed from: s */
    private static final String f30608s = "text_color";

    /* renamed from: t */
    private static final String f30609t = "text_size";

    /* renamed from: u */
    private static final String f30610u = "reached_bar_height";

    /* renamed from: v */
    private static final String f30611v = "reached_bar_color";

    /* renamed from: w */
    private static final String f30612w = "unreached_bar_height";

    /* renamed from: x */
    private static final String f30613x = "unreached_bar_color";

    /* renamed from: y */
    private static final String f30614y = "max";

    /* renamed from: z */
    private static final String f30615z = "progress";

    /* renamed from: E */
    private float f30616E;

    /* renamed from: F */
    private float f30617F;

    /* renamed from: G */
    private float f30618G;

    /* renamed from: H */
    private String f30619H;

    /* renamed from: I */
    private Paint f30620I;

    /* renamed from: J */
    private Paint f30621J;

    /* renamed from: K */
    private Paint f30622K;

    /* renamed from: L */
    private RectF f30623L;

    /* renamed from: M */
    private RectF f30624M;

    /* renamed from: N */
    private float f30625N;

    /* renamed from: O */
    private boolean f30626O;

    /* renamed from: P */
    private boolean f30627P;

    /* renamed from: Q */
    private boolean f30628Q;

    /* renamed from: R */
    private OnProgressBarListener f30629R;

    /* renamed from: a */
    private int f30630a;

    /* renamed from: b */
    private int f30631b;

    /* renamed from: c */
    private int f30632c;

    /* renamed from: d */
    private int f30633d;

    /* renamed from: e */
    private int f30634e;

    /* renamed from: f */
    private float f30635f;

    /* renamed from: g */
    private float f30636g;

    /* renamed from: h */
    private float f30637h;

    /* renamed from: i */
    private String f30638i;

    /* renamed from: j */
    private String f30639j;

    /* renamed from: k */
    private final int f30640k;

    /* renamed from: l */
    private final int f30641l;

    /* renamed from: m */
    private final int f30642m;

    /* renamed from: n */
    private final float f30643n;

    /* renamed from: o */
    private final float f30644o;

    /* renamed from: p */
    private final float f30645p;

    /* renamed from: q */
    private final float f30646q;

    /* renamed from: com.niming.weipa.ui.game.wiget.NumberProgressBar$ProgressTextVisibility */
    /* loaded from: classes2.dex */
    public enum ProgressTextVisibility {
        Visible,
        Invisible
    }

    public NumberProgressBar(Context context) {
        this(context, null);
    }

    public NumberProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NumberProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f30630a = 100;
        this.f30631b = 0;
        this.f30638i = "%";
        this.f30639j = "";
        this.f30640k = Color.rgb(66, 145, 241);
        this.f30641l = Color.rgb(66, 145, 241);
        this.f30642m = Color.rgb(204, 204, 204);
        this.f30623L = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f30624M = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f30626O = true;
        this.f30627P = true;
        this.f30628Q = true;
        this.f30645p = m9194a(1.5f);
        this.f30646q = m9194a(1.0f);
        this.f30644o = m9190b(10.0f);
        this.f30643n = m9194a(3.0f);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C5205R.styleable.NumberProgressBar, i, 0);
        this.f30632c = obtainStyledAttributes.getColor(3, this.f30641l);
        this.f30633d = obtainStyledAttributes.getColor(9, this.f30642m);
        this.f30634e = obtainStyledAttributes.getColor(4, this.f30640k);
        this.f30635f = obtainStyledAttributes.getDimension(6, this.f30644o);
        this.f30636g = obtainStyledAttributes.getDimension(2, this.f30645p);
        this.f30637h = obtainStyledAttributes.getDimension(8, this.f30646q);
        this.f30625N = obtainStyledAttributes.getDimension(5, this.f30643n);
        if (obtainStyledAttributes.getInt(7, 0) != 0) {
            this.f30628Q = false;
        }
        setProgress(obtainStyledAttributes.getInt(0, 0));
        setMax(obtainStyledAttributes.getInt(1, 100));
        obtainStyledAttributes.recycle();
        m9195a();
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return (int) this.f30635f;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max((int) this.f30635f, Math.max((int) this.f30636g, (int) this.f30637h));
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(m9192a(i, true), m9192a(i2, false));
    }

    /* renamed from: a */
    private int m9192a(int i, boolean z) {
        int i2;
        int i3;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (z) {
            i3 = getPaddingLeft();
            i2 = getPaddingRight();
        } else {
            i3 = getPaddingTop();
            i2 = getPaddingBottom();
        }
        int i4 = i3 + i2;
        if (mode == 1073741824) {
            return size;
        }
        int suggestedMinimumWidth = i4 + (z ? getSuggestedMinimumWidth() : getSuggestedMinimumHeight());
        if (mode != Integer.MIN_VALUE) {
            return suggestedMinimumWidth;
        }
        if (z) {
            return Math.max(suggestedMinimumWidth, size);
        }
        return Math.min(suggestedMinimumWidth, size);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f30628Q) {
            m9189c();
        } else {
            m9191b();
        }
        if (this.f30627P) {
            RectF rectF = this.f30624M;
            float f = this.f30636g;
            canvas.drawRoundRect(rectF, f, f, this.f30620I);
        }
        if (this.f30626O) {
            RectF rectF2 = this.f30623L;
            float f2 = this.f30637h;
            canvas.drawRoundRect(rectF2, f2, f2, this.f30621J);
        }
        if (this.f30628Q) {
            canvas.drawText(this.f30619H, this.f30617F, this.f30618G, this.f30622K);
        }
    }

    /* renamed from: a */
    private void m9195a() {
        this.f30620I = new Paint(1);
        this.f30620I.setColor(this.f30632c);
        this.f30621J = new Paint(1);
        this.f30621J.setColor(this.f30633d);
        this.f30622K = new Paint(1);
        this.f30622K.setColor(this.f30634e);
        this.f30622K.setTextSize(this.f30635f);
    }

    /* renamed from: b */
    private void m9191b() {
        this.f30624M.left = getPaddingLeft();
        this.f30624M.top = (getHeight() / 2.0f) - (this.f30636g / 2.0f);
        this.f30624M.right = ((((getWidth() - getPaddingLeft()) - getPaddingRight()) / (getMax() * 1.0f)) * getProgress()) + getPaddingLeft();
        this.f30624M.bottom = (getHeight() / 2.0f) + (this.f30636g / 2.0f);
        this.f30623L.left = this.f30624M.right;
        this.f30623L.right = getWidth() - getPaddingRight();
        this.f30623L.top = (getHeight() / 2.0f) + ((-this.f30637h) / 2.0f);
        this.f30623L.bottom = (getHeight() / 2.0f) + (this.f30637h / 2.0f);
    }

    /* renamed from: c */
    private void m9189c() {
        this.f30619H = String.format("%d", Integer.valueOf((getProgress() * 100) / getMax()));
        this.f30619H = this.f30639j + this.f30619H + this.f30638i;
        this.f30616E = this.f30622K.measureText(this.f30619H);
        if (getProgress() == 0) {
            this.f30627P = false;
            this.f30617F = getPaddingLeft();
        } else {
            this.f30627P = true;
            this.f30624M.left = getPaddingLeft();
            this.f30624M.top = (getHeight() / 2.0f) - (this.f30636g / 2.0f);
            this.f30624M.right = (((((getWidth() - getPaddingLeft()) - getPaddingRight()) / (getMax() * 1.0f)) * getProgress()) - this.f30625N) + getPaddingLeft();
            this.f30624M.bottom = (getHeight() / 2.0f) + (this.f30636g / 2.0f);
            this.f30617F = this.f30624M.right + this.f30625N;
        }
        this.f30618G = (int) ((getHeight() / 2.0f) - ((this.f30622K.descent() + this.f30622K.ascent()) / 2.0f));
        if (this.f30617F + this.f30616E >= getWidth() - getPaddingRight()) {
            this.f30617F = (getWidth() - getPaddingRight()) - this.f30616E;
            this.f30624M.right = this.f30617F - this.f30625N;
        }
        float f = this.f30617F + this.f30616E + this.f30625N;
        if (f >= getWidth() - getPaddingRight()) {
            this.f30626O = false;
            return;
        }
        this.f30626O = true;
        RectF rectF = this.f30623L;
        rectF.left = f;
        rectF.right = getWidth() - getPaddingRight();
        this.f30623L.top = (getHeight() / 2.0f) + ((-this.f30637h) / 2.0f);
        this.f30623L.bottom = (getHeight() / 2.0f) + (this.f30637h / 2.0f);
    }

    public int getTextColor() {
        return this.f30634e;
    }

    public float getProgressTextSize() {
        return this.f30635f;
    }

    public int getUnreachedBarColor() {
        return this.f30633d;
    }

    public int getReachedBarColor() {
        return this.f30632c;
    }

    public int getProgress() {
        return this.f30631b;
    }

    public int getMax() {
        return this.f30630a;
    }

    public float getReachedBarHeight() {
        return this.f30636g;
    }

    public float getUnreachedBarHeight() {
        return this.f30637h;
    }

    public void setProgressTextSize(float f) {
        this.f30635f = f;
        this.f30622K.setTextSize(this.f30635f);
        invalidate();
    }

    public void setProgressTextColor(int i) {
        this.f30634e = i;
        this.f30622K.setColor(this.f30634e);
        invalidate();
    }

    public void setUnreachedBarColor(int i) {
        this.f30633d = i;
        this.f30621J.setColor(this.f30633d);
        invalidate();
    }

    public void setReachedBarColor(int i) {
        this.f30632c = i;
        this.f30620I.setColor(this.f30632c);
        invalidate();
    }

    public void setReachedBarHeight(float f) {
        this.f30636g = f;
    }

    public void setUnreachedBarHeight(float f) {
        this.f30637h = f;
    }

    public void setMax(int i) {
        if (i > 0) {
            this.f30630a = i;
            invalidate();
        }
    }

    public void setSuffix(String str) {
        if (str == null) {
            this.f30638i = "";
        } else {
            this.f30638i = str;
        }
    }

    public String getSuffix() {
        return this.f30638i;
    }

    public void setPrefix(String str) {
        if (str == null) {
            this.f30639j = "";
        } else {
            this.f30639j = str;
        }
    }

    public String getPrefix() {
        return this.f30639j;
    }

    /* renamed from: a */
    public void m9193a(int i) {
        if (i > 0) {
            setProgress(getProgress() + i);
        }
        OnProgressBarListener aVar = this.f30629R;
        if (aVar != null) {
            aVar.m9188a(getProgress(), getMax());
        }
    }

    public void setProgress(int i) {
        if (i <= getMax() && i >= 0) {
            this.f30631b = i;
            invalidate();
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(f30607r, super.onSaveInstanceState());
        bundle.putInt(f30608s, getTextColor());
        bundle.putFloat(f30609t, getProgressTextSize());
        bundle.putFloat(f30610u, getReachedBarHeight());
        bundle.putFloat(f30612w, getUnreachedBarHeight());
        bundle.putInt(f30611v, getReachedBarColor());
        bundle.putInt(f30613x, getUnreachedBarColor());
        bundle.putInt(f30614y, getMax());
        bundle.putInt("progress", getProgress());
        bundle.putString(f30603A, getSuffix());
        bundle.putString(f30604B, getPrefix());
        bundle.putBoolean(f30605C, getProgressTextVisibility());
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f30634e = bundle.getInt(f30608s);
            this.f30635f = bundle.getFloat(f30609t);
            this.f30636g = bundle.getFloat(f30610u);
            this.f30637h = bundle.getFloat(f30612w);
            this.f30632c = bundle.getInt(f30611v);
            this.f30633d = bundle.getInt(f30613x);
            m9195a();
            setMax(bundle.getInt(f30614y));
            setProgress(bundle.getInt("progress"));
            setPrefix(bundle.getString(f30604B));
            setSuffix(bundle.getString(f30603A));
            setProgressTextVisibility(bundle.getBoolean(f30605C) ? ProgressTextVisibility.Visible : ProgressTextVisibility.Invisible);
            super.onRestoreInstanceState(bundle.getParcelable(f30607r));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* renamed from: a */
    public float m9194a(float f) {
        return (f * getResources().getDisplayMetrics().density) + 0.5f;
    }

    /* renamed from: b */
    public float m9190b(float f) {
        return f * getResources().getDisplayMetrics().scaledDensity;
    }

    public void setProgressTextVisibility(ProgressTextVisibility progressTextVisibility) {
        this.f30628Q = progressTextVisibility == ProgressTextVisibility.Visible;
        invalidate();
    }

    public boolean getProgressTextVisibility() {
        return this.f30628Q;
    }

    public void setOnProgressBarListener(OnProgressBarListener aVar) {
        this.f30629R = aVar;
    }
}
