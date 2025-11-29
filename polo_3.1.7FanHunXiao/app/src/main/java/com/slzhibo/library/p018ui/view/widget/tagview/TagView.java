package com.slzhibo.library.p018ui.view.widget.tagview;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import p067e.p304t.p305a.p316h.p328f.p352k.p363c0.C5806a;

/* renamed from: com.slzhibo.library.ui.view.widget.tagview.TagView */
/* loaded from: classes2.dex */
public class TagView extends View {

    /* renamed from: A */
    public boolean f9530A;

    /* renamed from: B */
    public boolean f9531B;

    /* renamed from: C */
    public int f9532C;

    /* renamed from: D */
    public int f9533D;

    /* renamed from: E */
    public float f9534E;

    /* renamed from: F */
    public float f9535F;

    /* renamed from: G */
    public float f9536G;

    /* renamed from: H */
    public float f9537H;

    /* renamed from: J */
    public float f9539J;

    /* renamed from: K */
    public int f9540K;

    /* renamed from: L */
    public int f9541L;

    /* renamed from: M */
    public Path f9542M;

    /* renamed from: N */
    public Typeface f9543N;

    /* renamed from: O */
    public ValueAnimator f9544O;

    /* renamed from: P */
    public Bitmap f9545P;

    /* renamed from: Q */
    public boolean f9546Q;

    /* renamed from: R */
    public float f9547R;

    /* renamed from: S */
    public float f9548S;

    /* renamed from: T */
    public int f9549T;

    /* renamed from: U */
    public float f9550U;

    /* renamed from: b */
    public float f9553b;

    /* renamed from: c */
    public float f9554c;

    /* renamed from: d */
    public float f9555d;

    /* renamed from: e */
    public int f9556e;

    /* renamed from: f */
    public int f9557f;

    /* renamed from: g */
    public int f9558g;

    /* renamed from: h */
    public int f9559h;

    /* renamed from: i */
    public int f9560i;

    /* renamed from: j */
    public int f9561j;

    /* renamed from: k */
    public boolean f9562k;

    /* renamed from: l */
    public boolean f9563l;

    /* renamed from: m */
    public int f9564m;

    /* renamed from: n */
    public AbstractC3066c f9565n;

    /* renamed from: s */
    public float f9570s;

    /* renamed from: u */
    public Paint f9572u;

    /* renamed from: v */
    public Paint f9573v;

    /* renamed from: w */
    public RectF f9574w;

    /* renamed from: x */
    public String f9575x;

    /* renamed from: y */
    public String f9576y;

    /* renamed from: z */
    public boolean f9577z;

    /* renamed from: o */
    public int f9566o = 5;

    /* renamed from: p */
    public int f9567p = 4;

    /* renamed from: q */
    public int f9568q = 500;

    /* renamed from: r */
    public int f9569r = 3;

    /* renamed from: t */
    public boolean f9571t = false;

    /* renamed from: I */
    public int f9538I = 1000;

    /* renamed from: V */
    public boolean f9551V = false;

    /* renamed from: W */
    public Runnable f9552W = new RunnableC3064a();

    /* renamed from: com.slzhibo.library.ui.view.widget.tagview.TagView$a */
    /* loaded from: classes2.dex */
    public class RunnableC3064a implements Runnable {
        public RunnableC3064a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!TagView.this.f9530A && !TagView.this.f9577z && ((TagContainerLayout) TagView.this.getParent()).getTagViewState() == 0) {
                TagView.this.f9531B = true;
                TagView.this.f9565n.mo13226c(((Integer) TagView.this.getTag()).intValue(), TagView.this.getText());
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.tagview.TagView$b */
    /* loaded from: classes2.dex */
    public class C3065b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b */
        public final /* synthetic */ float f9579b;

        public C3065b(float f) {
            this.f9579b = f;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            TagView tagView = TagView.this;
            if (floatValue >= this.f9579b) {
                floatValue = 0.0f;
            }
            tagView.f9539J = floatValue;
            TagView.this.postInvalidate();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.tagview.TagView$c */
    /* loaded from: classes2.dex */
    public interface AbstractC3066c {
        /* renamed from: a */
        void mo13229a(int i);

        /* renamed from: a */
        void mo13228a(int i, String str);

        /* renamed from: b */
        void mo13227b(int i, String str);

        /* renamed from: c */
        void mo13226c(int i, String str);
    }

    public TagView(Context context, String str) {
        super(context);
        m13242a(context, str);
    }

    @TargetApi(11)
    /* renamed from: d */
    public final void m13230d() {
        if (Build.VERSION.SDK_INT >= 11 && this.f9536G > 0.0f && this.f9537H > 0.0f) {
            this.f9573v.setColor(this.f9540K);
            this.f9573v.setAlpha(this.f9541L);
            float max = Math.max(Math.max(Math.max(this.f9536G, this.f9537H), Math.abs(getMeasuredWidth() - this.f9536G)), Math.abs(getMeasuredHeight() - this.f9537H));
            this.f9544O = ValueAnimator.ofFloat(0.0f, max).setDuration(this.f9538I);
            this.f9544O.addUpdateListener(new C3065b(max));
            this.f9544O.start();
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f9562k) {
            int y = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            int action = motionEvent.getAction();
            if (action == 0) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f9533D = y;
                this.f9532C = x;
            } else if (action == 2 && !this.f9563l && (Math.abs(this.f9533D - y) > this.f9567p || Math.abs(this.f9532C - x) > this.f9567p)) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                this.f9530A = true;
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public float getCrossAreaPadding() {
        return this.f9548S;
    }

    public float getCrossAreaWidth() {
        return this.f9547R;
    }

    public int getCrossColor() {
        return this.f9549T;
    }

    public float getCrossLineWidth() {
        return this.f9550U;
    }

    public boolean getIsViewClickable() {
        return this.f9562k;
    }

    public boolean getIsViewSelected() {
        return this.f9563l;
    }

    public int getTagBackgroundColor() {
        return this.f9559h;
    }

    public int getTagSelectedBackgroundColor() {
        return this.f9560i;
    }

    public String getText() {
        return this.f9576y;
    }

    @Override // android.view.View
    public int getTextDirection() {
        return this.f9569r;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f9572u.setStyle(Paint.Style.FILL);
        this.f9572u.setColor(getIsViewSelected() ? this.f9560i : this.f9559h);
        RectF rectF = this.f9574w;
        float f = this.f9554c;
        canvas.drawRoundRect(rectF, f, f, this.f9572u);
        this.f9572u.setStyle(Paint.Style.STROKE);
        this.f9572u.setStrokeWidth(this.f9553b);
        this.f9572u.setColor(this.f9558g);
        RectF rectF2 = this.f9574w;
        float f2 = this.f9554c;
        canvas.drawRoundRect(rectF2, f2, f2, this.f9572u);
        m13232c(canvas);
        this.f9572u.setStyle(Paint.Style.FILL);
        this.f9572u.setColor(this.f9561j);
        int i = 0;
        if (this.f9569r != 4) {
            String str = this.f9575x;
            float width = ((m13243a() ? getWidth() - getHeight() : getWidth()) / 2) - (this.f9535F / 2.0f);
            if (m13236b()) {
                i = getHeight() / 2;
            }
            canvas.drawText(str, width + i, ((getHeight() / 2) + (this.f9534E / 2.0f)) - this.f9570s, this.f9572u);
        } else if (this.f9571t) {
            float width2 = ((m13243a() ? getWidth() + getHeight() : getWidth()) / 2) + (this.f9535F / 2.0f);
            char[] charArray = this.f9575x.toCharArray();
            int length = charArray.length;
            while (i < length) {
                String valueOf = String.valueOf(charArray[i]);
                width2 -= this.f9572u.measureText(valueOf);
                canvas.drawText(valueOf, width2, ((getHeight() / 2) + (this.f9534E / 2.0f)) - this.f9570s, this.f9572u);
                i++;
            }
        } else {
            canvas.drawText(this.f9575x, ((m13243a() ? getWidth() + this.f9535F : getWidth()) / 2.0f) - (this.f9535F / 2.0f), ((getHeight() / 2) + (this.f9534E / 2.0f)) - this.f9570s, this.f9572u);
        }
        m13241a(canvas);
        m13235b(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = (this.f9557f * 2) + ((int) this.f9534E);
        int i4 = 0;
        int i5 = (this.f9556e * 2) + ((int) this.f9535F) + (m13243a() ? i3 : 0);
        if (m13236b()) {
            i4 = i3;
        }
        int i6 = i5 + i4;
        this.f9547R = Math.min(Math.max(this.f9547R, i3), i6);
        setMeasuredDimension(i6, i3);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.f9574w;
        float f = this.f9553b;
        rectF.set(f, f, i - f, i2 - f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC3066c cVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f9539J = 0.0f;
            this.f9536G = motionEvent.getX();
            this.f9537H = motionEvent.getY();
            m13230d();
        }
        if (m13243a() && m13240a(motionEvent) && (cVar = this.f9565n) != null) {
            if (action == 1) {
                cVar.mo13229a(((Integer) getTag()).intValue());
            }
            return true;
        } else if (!this.f9562k || this.f9565n == null) {
            return super.onTouchEvent(motionEvent);
        } else {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0) {
                this.f9533D = y;
                this.f9532C = x;
                this.f9530A = false;
                this.f9577z = false;
                this.f9531B = false;
                postDelayed(this.f9552W, this.f9568q);
            } else if (action == 1) {
                this.f9577z = true;
                if (!this.f9531B && !this.f9530A) {
                    this.f9565n.mo13227b(((Integer) getTag()).intValue(), getText());
                }
            } else if (action == 2 && !this.f9530A && (Math.abs(this.f9532C - x) > this.f9566o || Math.abs(this.f9533D - y) > this.f9566o)) {
                this.f9530A = true;
                if (this.f9563l) {
                    this.f9565n.mo13228a(((Integer) getTag()).intValue(), getText());
                }
            }
            return true;
        }
    }

    public void setBdDistance(float f) {
        this.f9570s = f;
    }

    public void setBorderRadius(float f) {
        this.f9554c = f;
    }

    public void setBorderWidth(float f) {
        this.f9553b = f;
    }

    public void setCrossAreaPadding(float f) {
        this.f9548S = f;
    }

    public void setCrossAreaWidth(float f) {
        this.f9547R = f;
    }

    public void setCrossColor(int i) {
        this.f9549T = i;
    }

    public void setCrossLineWidth(float f) {
        this.f9550U = f;
    }

    public void setEnableCross(boolean z) {
        this.f9546Q = z;
    }

    public void setHorizontalPadding(int i) {
        this.f9556e = i;
    }

    public void setImage(Bitmap bitmap) {
        this.f9545P = bitmap;
        invalidate();
    }

    public void setIsViewClickable(boolean z) {
        this.f9562k = z;
    }

    public void setIsViewSelectable(boolean z) {
    }

    public void setOnTagClickListener(AbstractC3066c cVar) {
        this.f9565n = cVar;
    }

    public void setRippleAlpha(int i) {
        this.f9541L = i;
    }

    public void setRippleColor(int i) {
        this.f9540K = i;
    }

    public void setRippleDuration(int i) {
        this.f9538I = i;
    }

    public void setTagBackgroundColor(int i) {
        this.f9559h = i;
    }

    public void setTagBorderColor(int i) {
        this.f9558g = i;
    }

    public void setTagMaxLength(int i) {
        this.f9564m = i;
        m13233c();
    }

    public void setTagSelectedBackgroundColor(int i) {
        this.f9560i = i;
    }

    public void setTagSupportLettersRTL(boolean z) {
        this.f9571t = z;
    }

    public void setTagTextColor(int i) {
        this.f9561j = i;
    }

    @Override // android.view.View
    public void setTextDirection(int i) {
        this.f9569r = i;
    }

    public void setTextSize(float f) {
        this.f9555d = f;
        m13233c();
    }

    public void setTypeface(Typeface typeface) {
        this.f9543N = typeface;
        m13233c();
    }

    public void setVerticalPadding(int i) {
        this.f9557f = i;
    }

    /* renamed from: b */
    public final void m13235b(Canvas canvas) {
        if (m13236b()) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.f9545P, Math.round(getHeight() - this.f9553b), Math.round(getHeight() - this.f9553b), false);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(createScaledBitmap, tileMode, tileMode));
            float f = this.f9553b;
            RectF rectF = new RectF(f, f, getHeight() - this.f9553b, getHeight() - this.f9553b);
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
        }
    }

    /* renamed from: c */
    public final void m13233c() {
        if (!TextUtils.isEmpty(this.f9576y)) {
            this.f9575x = this.f9576y.length() <= this.f9564m ? this.f9576y : this.f9576y.substring(0, this.f9564m - 3) + "...";
        } else {
            this.f9575x = "";
        }
        this.f9572u.setTypeface(this.f9543N);
        this.f9572u.setTextSize(this.f9555d);
        Paint.FontMetrics fontMetrics = this.f9572u.getFontMetrics();
        this.f9534E = fontMetrics.descent - fontMetrics.ascent;
        if (this.f9569r == 4) {
            this.f9535F = 0.0f;
            for (char c : this.f9575x.toCharArray()) {
                this.f9535F += this.f9572u.measureText(String.valueOf(c));
            }
            return;
        }
        this.f9535F = this.f9572u.measureText(this.f9575x);
    }

    /* renamed from: a */
    public final void m13242a(Context context, String str) {
        this.f9572u = new Paint(1);
        this.f9573v = new Paint(1);
        this.f9573v.setStyle(Paint.Style.FILL);
        this.f9574w = new RectF();
        this.f9542M = new Path();
        if (str == null) {
            str = "";
        }
        this.f9576y = str;
        this.f9566o = (int) C5806a.m2729a(context, this.f9566o);
        this.f9567p = (int) C5806a.m2729a(context, this.f9567p);
    }

    /* renamed from: b */
    public boolean m13236b() {
        return (this.f9545P == null || this.f9569r == 4) ? false : true;
    }

    public TagView(Context context, String str, int i) {
        super(context);
        m13242a(context, str);
        this.f9545P = BitmapFactory.decodeResource(getResources(), i);
    }

    /* renamed from: a */
    public final boolean m13240a(MotionEvent motionEvent) {
        return this.f9569r == 4 ? motionEvent.getX() <= this.f9547R : motionEvent.getX() >= ((float) getWidth()) - this.f9547R;
    }

    /* renamed from: a */
    public final void m13241a(Canvas canvas) {
        if (m13243a()) {
            this.f9548S = this.f9548S > ((float) (getHeight() / 2)) ? getHeight() / 2 : this.f9548S;
            int width = (int) (this.f9569r == 4 ? this.f9548S : (getWidth() - getHeight()) + this.f9548S);
            int i = this.f9569r;
            int i2 = (int) this.f9548S;
            int width2 = (int) (this.f9569r == 4 ? this.f9548S : (getWidth() - getHeight()) + this.f9548S);
            int i3 = this.f9569r;
            int height = (int) (getHeight() - this.f9548S);
            int height2 = (int) ((this.f9569r == 4 ? getHeight() : getWidth()) - this.f9548S);
            int i4 = this.f9569r;
            int i5 = (int) this.f9548S;
            int height3 = this.f9569r == 4 ? getHeight() : getWidth();
            int i6 = this.f9569r;
            this.f9572u.setStyle(Paint.Style.STROKE);
            this.f9572u.setColor(this.f9549T);
            this.f9572u.setStrokeWidth(this.f9550U);
            canvas.drawLine(width, i2, (int) (height3 - this.f9548S), (int) (getHeight() - this.f9548S), this.f9572u);
            canvas.drawLine(width2, height, height2, i5, this.f9572u);
        }
    }

    @TargetApi(11)
    /* renamed from: c */
    public final void m13232c(Canvas canvas) {
        int i;
        if (this.f9562k && (i = Build.VERSION.SDK_INT) >= 11 && canvas != null && !this.f9551V) {
            if (i < 18) {
                setLayerType(1, null);
            }
            try {
                canvas.save();
                this.f9542M.reset();
                canvas.clipPath(this.f9542M);
                this.f9542M.addRoundRect(this.f9574w, this.f9554c, this.f9554c, Path.Direction.CCW);
                if (Build.VERSION.SDK_INT >= 26) {
                    canvas.clipPath(this.f9542M);
                } else {
                    canvas.clipPath(this.f9542M, Region.Op.REPLACE);
                }
                canvas.drawCircle(this.f9536G, this.f9537H, this.f9539J, this.f9573v);
                canvas.restore();
            } catch (UnsupportedOperationException unused) {
                this.f9551V = true;
            }
        }
    }

    /* renamed from: a */
    public boolean m13243a() {
        return this.f9546Q;
    }
}
