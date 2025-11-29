package com.toad.jcchat.widgets.androidtagview;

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
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.tomatolive.library.utils.ConstantUtils;

/* loaded from: classes5.dex */
public class TagView extends View {

    /* renamed from: A */
    private String f48427A;

    /* renamed from: B */
    private boolean f48428B;

    /* renamed from: C */
    private boolean f48429C;

    /* renamed from: D */
    private boolean f48430D;

    /* renamed from: E */
    private int f48431E;

    /* renamed from: F */
    private int f48432F;

    /* renamed from: G */
    private float f48433G;

    /* renamed from: H */
    private float f48434H;

    /* renamed from: I */
    private float f48435I;

    /* renamed from: J */
    private float f48436J;

    /* renamed from: L */
    private float f48438L;

    /* renamed from: M */
    private int f48439M;

    /* renamed from: N */
    private int f48440N;

    /* renamed from: O */
    private Path f48441O;

    /* renamed from: P */
    private Typeface f48442P;

    /* renamed from: Q */
    private ValueAnimator f48443Q;

    /* renamed from: R */
    private Bitmap f48444R;

    /* renamed from: S */
    private boolean f48445S;

    /* renamed from: T */
    private float f48446T;

    /* renamed from: U */
    private float f48447U;

    /* renamed from: V */
    private int f48448V;

    /* renamed from: W */
    private float f48449W;

    /* renamed from: a */
    private float f48450a;

    /* renamed from: ab */
    private int f48452ab;

    /* renamed from: b */
    private float f48454b;

    /* renamed from: c */
    private float f48455c;

    /* renamed from: d */
    private int f48456d;

    /* renamed from: e */
    private int f48457e;

    /* renamed from: f */
    private int f48458f;

    /* renamed from: g */
    private int f48459g;

    /* renamed from: h */
    private int f48460h;

    /* renamed from: k */
    private int f48463k;

    /* renamed from: l */
    private boolean f48464l;

    /* renamed from: m */
    private boolean f48465m;

    /* renamed from: n */
    private boolean f48466n;

    /* renamed from: o */
    private int f48467o;

    /* renamed from: p */
    private AbstractC13983a f48468p;

    /* renamed from: u */
    private float f48473u;

    /* renamed from: w */
    private Paint f48475w;

    /* renamed from: x */
    private Paint f48476x;

    /* renamed from: y */
    private RectF f48477y;

    /* renamed from: z */
    private String f48478z;

    /* renamed from: i */
    private int f48461i = 1;

    /* renamed from: j */
    private int f48462j = 1;

    /* renamed from: q */
    private int f48469q = 5;

    /* renamed from: r */
    private int f48470r = 4;

    /* renamed from: s */
    private int f48471s = 500;

    /* renamed from: t */
    private int f48472t = 3;

    /* renamed from: v */
    private boolean f48474v = false;

    /* renamed from: K */
    private int f48437K = 1000;

    /* renamed from: aa */
    private boolean f48451aa = false;

    /* renamed from: ac */
    private Runnable f48453ac = new Runnable() { // from class: com.toad.jcchat.widgets.androidtagview.TagView.1
        @Override // java.lang.Runnable
        public void run() {
            if (!TagView.this.f48429C && !TagView.this.f48428B && ((TagContainerLayout) TagView.this.getParent()).getTagViewState() == 0) {
                TagView.this.f48430D = true;
                TagView.this.f48468p.m25474b(((Integer) TagView.this.getTag()).intValue(), TagView.this.getText());
            }
        }
    };

    /* renamed from: com.toad.jcchat.widgets.androidtagview.TagView$a */
    /* loaded from: classes5.dex */
    public interface AbstractC13983a {
        /* renamed from: a */
        void m25476a(int i);

        /* renamed from: a */
        void m25475a(int i, String str);

        /* renamed from: b */
        void m25474b(int i, String str);

        /* renamed from: c */
        void m25473c(int i, String str);
    }

    public TagView(Context context, String str) {
        super(context);
        m25492a(context, str);
    }

    public TagView(Context context, String str, int i) {
        super(context);
        m25492a(context, str);
        this.f48444R = BitmapFactory.decodeResource(getResources(), i);
    }

    /* renamed from: a */
    private void m25492a(Context context, String str) {
        this.f48475w = new Paint(1);
        Paint paint = new Paint(1);
        this.f48476x = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f48477y = new RectF();
        this.f48441O = new Path();
        if (str == null) {
            str = "";
        }
        this.f48427A = str;
        this.f48469q = (int) C13984a.m25471a(context, this.f48469q);
        this.f48470r = (int) C13984a.m25471a(context, this.f48470r);
    }

    /* renamed from: a */
    private void m25491a(Canvas canvas) {
        if (m25483c()) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.f48444R, Math.round(getHeight() - this.f48450a), Math.round(getHeight() - this.f48450a), false);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(createScaledBitmap, tileMode, tileMode));
            float f = this.f48450a;
            RectF rectF = new RectF(f, f, getHeight() - this.f48450a, getHeight() - this.f48450a);
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
        }
    }

    /* renamed from: a */
    private boolean m25490a(MotionEvent motionEvent) {
        return this.f48472t == 4 ? motionEvent.getX() <= this.f48446T : motionEvent.getX() >= ((float) getWidth()) - this.f48446T;
    }

    /* renamed from: b */
    private void m25485b(Canvas canvas) {
        if (m25480d()) {
            float height = this.f48447U > ((float) (getHeight() / 2)) ? getHeight() / 2 : this.f48447U;
            this.f48447U = height;
            if (this.f48472t != 4) {
                height = (getWidth() - getHeight()) + this.f48447U;
            }
            int i = (int) height;
            int i2 = this.f48472t;
            float f = this.f48447U;
            int i3 = (int) f;
            int width = i2 == 4 ? (int) f : (int) ((getWidth() - getHeight()) + this.f48447U);
            int i4 = this.f48472t;
            int height2 = (int) (getHeight() - this.f48447U);
            int height3 = (int) ((this.f48472t == 4 ? getHeight() : getWidth()) - this.f48447U);
            int i5 = this.f48472t;
            int i6 = (int) this.f48447U;
            int height4 = i5 == 4 ? getHeight() : getWidth();
            int i7 = this.f48472t;
            this.f48475w.setStyle(Paint.Style.STROKE);
            this.f48475w.setColor(this.f48448V);
            this.f48475w.setStrokeWidth(this.f48449W);
            canvas.drawLine(i, i3, (int) (height4 - this.f48447U), (int) (getHeight() - this.f48447U), this.f48475w);
            canvas.drawLine(width, height2, height3, i6, this.f48475w);
        }
    }

    @TargetApi(11)
    /* renamed from: c */
    private void m25482c(Canvas canvas) {
        int i;
        if (this.f48464l && (i = Build.VERSION.SDK_INT) >= 11 && canvas != null && !this.f48451aa) {
            if (i < 18) {
                setLayerType(1, null);
            }
            try {
                canvas.save();
                this.f48441O.reset();
                canvas.clipPath(this.f48441O);
                this.f48441O.addRoundRect(this.f48477y, this.f48454b, this.f48454b, Path.Direction.CCW);
                if (Build.VERSION.SDK_INT >= 26) {
                    canvas.clipPath(this.f48441O);
                } else {
                    canvas.clipPath(this.f48441O, Region.Op.REPLACE);
                }
                canvas.drawCircle(this.f48435I, this.f48436J, this.f48438L, this.f48476x);
                canvas.restore();
            } catch (UnsupportedOperationException unused) {
                this.f48451aa = true;
            }
        }
    }

    /* renamed from: f */
    private void m25478f() {
        String str;
        if (TextUtils.isEmpty(this.f48427A)) {
            str = "";
        } else if (this.f48427A.length() <= this.f48467o) {
            str = this.f48427A;
        } else {
            str = this.f48427A.substring(0, this.f48467o - 3) + "...";
        }
        this.f48478z = str;
        this.f48475w.setTypeface(this.f48442P);
        this.f48475w.setTextSize(this.f48455c);
        Paint.FontMetrics fontMetrics = this.f48475w.getFontMetrics();
        this.f48433G = fontMetrics.descent - fontMetrics.ascent;
        if (this.f48472t == 4) {
            this.f48434H = 0.0f;
            for (char c : this.f48478z.toCharArray()) {
                this.f48434H += this.f48475w.measureText(String.valueOf(c));
            }
            return;
        }
        this.f48434H = this.f48475w.measureText(this.f48478z);
    }

    @TargetApi(11)
    /* renamed from: g */
    private void m25477g() {
        if (Build.VERSION.SDK_INT >= 11 && this.f48435I > 0.0f && this.f48436J > 0.0f) {
            this.f48476x.setColor(this.f48439M);
            this.f48476x.setAlpha(this.f48440N);
            final float max = Math.max(Math.max(Math.max(this.f48435I, this.f48436J), Math.abs(getMeasuredWidth() - this.f48435I)), Math.abs(getMeasuredHeight() - this.f48436J));
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, max).setDuration(this.f48437K);
            this.f48443Q = duration;
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.toad.jcchat.widgets.androidtagview.TagView.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    TagView tagView = TagView.this;
                    if (floatValue >= max) {
                        floatValue = 0.0f;
                    }
                    tagView.f48438L = floatValue;
                    TagView.this.postInvalidate();
                }
            });
            this.f48443Q.start();
        }
    }

    /* renamed from: a */
    public void m25493a() {
        if (this.f48465m && !getIsViewSelected()) {
            this.f48466n = true;
            postInvalidate();
        }
    }

    /* renamed from: b */
    public void m25486b() {
        if (this.f48465m && getIsViewSelected()) {
            this.f48466n = false;
            postInvalidate();
        }
    }

    /* renamed from: c */
    public boolean m25483c() {
        return (this.f48444R == null || this.f48472t == 4) ? false : true;
    }

    /* renamed from: d */
    public boolean m25480d() {
        return this.f48445S;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f48464l) {
            int y = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            int action = motionEvent.getAction();
            if (action == 0) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f48432F = y;
                this.f48431E = x;
            } else if (action == 2 && !this.f48466n && (Math.abs(this.f48432F - y) > this.f48470r || Math.abs(this.f48431E - x) > this.f48470r)) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                this.f48429C = true;
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e */
    public boolean m25479e() {
        return this.f48474v;
    }

    public float getCrossAreaPadding() {
        return this.f48447U;
    }

    public float getCrossAreaWidth() {
        return this.f48446T;
    }

    public int getCrossColor() {
        return this.f48448V;
    }

    public float getCrossLineWidth() {
        return this.f48449W;
    }

    public boolean getIsViewClickable() {
        return this.f48464l;
    }

    public boolean getIsViewSelected() {
        return this.f48466n;
    }

    public int getTagBackgroundColor() {
        return this.f48459g;
    }

    public int getTagSelectedBackgroundColor() {
        return this.f48460h;
    }

    public String getText() {
        return this.f48427A;
    }

    @Override // android.view.View
    public int getTextDirection() {
        return this.f48472t;
    }

    public int getWidth3() {
        return this.f48452ab;
    }

    public int getmSelectedBorderColor() {
        return this.f48461i;
    }

    public int getmSelectedTextColor() {
        return this.f48462j;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        String str;
        float f;
        this.f48475w.setStyle(Paint.Style.FILL);
        this.f48475w.setColor(getIsViewSelected() ? this.f48460h : this.f48459g);
        RectF rectF = this.f48477y;
        float f2 = this.f48454b;
        canvas.drawRoundRect(rectF, f2, f2, this.f48475w);
        this.f48475w.setStyle(Paint.Style.STROKE);
        this.f48475w.setStrokeWidth(this.f48450a);
        this.f48475w.setColor(getIsViewSelected() ? this.f48461i : this.f48458f);
        RectF rectF2 = this.f48477y;
        float f3 = this.f48454b;
        canvas.drawRoundRect(rectF2, f3, f3, this.f48475w);
        m25482c(canvas);
        this.f48475w.setStyle(Paint.Style.FILL);
        this.f48475w.setColor(getIsViewSelected() ? this.f48462j : this.f48463k);
        int i = 0;
        if (this.f48472t != 4) {
            str = this.f48478z;
            float width = ((m25480d() ? getWidth() - getHeight() : getWidth()) / 2) - (this.f48434H / 2.0f);
            if (m25483c()) {
                i = getHeight() / 2;
            }
            f = width + i;
        } else if (this.f48474v) {
            float width2 = ((m25480d() ? getWidth() + getHeight() : getWidth()) / 2) + (this.f48434H / 2.0f);
            char[] charArray = this.f48478z.toCharArray();
            int length = charArray.length;
            while (i < length) {
                String valueOf = String.valueOf(charArray[i]);
                width2 -= this.f48475w.measureText(valueOf);
                canvas.drawText(valueOf, width2, ((getHeight() / 2) + (this.f48433G / 2.0f)) - this.f48473u, this.f48475w);
                i++;
            }
            m25485b(canvas);
            m25491a(canvas);
        } else {
            str = this.f48478z;
            f = ((m25480d() ? getWidth() + this.f48434H : getWidth()) / 2.0f) - (this.f48434H / 2.0f);
        }
        canvas.drawText(str, f, ((getHeight() / 2) + (this.f48433G / 2.0f)) - this.f48473u, this.f48475w);
        m25485b(canvas);
        m25491a(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = (this.f48457e * 2) + ((int) this.f48433G);
        int i4 = 0;
        int i5 = (this.f48456d * 2) + ((int) this.f48434H) + (m25480d() ? i3 : 0);
        if (m25483c()) {
            i4 = i3;
        }
        int i6 = i5 + i4;
        int i7 = this.f48452ab;
        if (i7 <= 0) {
            i7 = i6;
        }
        this.f48446T = Math.min(Math.max(this.f48446T, i3), i7);
        Log.e("onMeasure", "" + i3 + ConstantUtils.PLACEHOLDER_STR_TWO + i7 + ConstantUtils.PLACEHOLDER_STR_TWO + this.f48433G + ConstantUtils.PLACEHOLDER_STR_TWO + this.f48434H + ConstantUtils.PLACEHOLDER_STR_ONE + i6 + ConstantUtils.PLACEHOLDER_STR_ONE + i + ConstantUtils.PLACEHOLDER_STR_TWO + i2);
        setMeasuredDimension(i7, i3);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.f48477y;
        float f = this.f48450a;
        rectF.set(f, f, i - f, i2 - f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC13983a aVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f48438L = 0.0f;
            this.f48435I = motionEvent.getX();
            this.f48436J = motionEvent.getY();
            m25477g();
        }
        if (m25480d() && m25490a(motionEvent) && (aVar = this.f48468p) != null) {
            if (action == 1) {
                aVar.m25476a(((Integer) getTag()).intValue());
            }
            return true;
        } else if (!this.f48464l || this.f48468p == null) {
            return super.onTouchEvent(motionEvent);
        } else {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0) {
                this.f48432F = y;
                this.f48431E = x;
                this.f48429C = false;
                this.f48428B = false;
                this.f48430D = false;
                postDelayed(this.f48453ac, this.f48471s);
            } else if (action == 1) {
                this.f48428B = true;
                if (!this.f48430D && !this.f48429C) {
                    this.f48468p.m25475a(((Integer) getTag()).intValue(), getText());
                }
            } else if (action == 2 && !this.f48429C && (Math.abs(this.f48431E - x) > this.f48469q || Math.abs(this.f48432F - y) > this.f48469q)) {
                this.f48429C = true;
                if (this.f48466n) {
                    this.f48468p.m25473c(((Integer) getTag()).intValue(), getText());
                }
            }
            return true;
        }
    }

    public void setBdDistance(float f) {
        this.f48473u = f;
    }

    public void setBorderRadius(float f) {
        this.f48454b = f;
    }

    public void setBorderWidth(float f) {
        this.f48450a = f;
    }

    public void setCrossAreaPadding(float f) {
        this.f48447U = f;
    }

    public void setCrossAreaWidth(float f) {
        this.f48446T = f;
    }

    public void setCrossColor(int i) {
        this.f48448V = i;
    }

    public void setCrossLineWidth(float f) {
        this.f48449W = f;
    }

    public void setEnableCross(boolean z) {
        this.f48445S = z;
    }

    public void setHorizontalPadding(int i) {
        this.f48456d = i;
    }

    public void setImage(Bitmap bitmap) {
        this.f48444R = bitmap;
        invalidate();
    }

    public void setIsViewClickable(boolean z) {
        this.f48464l = z;
    }

    public void setIsViewSelectable(boolean z) {
        this.f48465m = z;
    }

    public void setOnTagClickListener(AbstractC13983a aVar) {
        this.f48468p = aVar;
    }

    public void setRippleAlpha(int i) {
        this.f48440N = i;
    }

    public void setRippleColor(int i) {
        this.f48439M = i;
    }

    public void setRippleDuration(int i) {
        this.f48437K = i;
    }

    public void setTagBackgroundColor(int i) {
        this.f48459g = i;
    }

    public void setTagBorderColor(int i) {
        this.f48458f = i;
    }

    public void setTagMaxLength(int i) {
        this.f48467o = i;
        m25478f();
    }

    public void setTagSelectedBackgroundColor(int i) {
        this.f48460h = i;
    }

    public void setTagSupportLettersRTL(boolean z) {
        this.f48474v = z;
    }

    public void setTagTextColor(int i) {
        this.f48463k = i;
    }

    @Override // android.view.View
    public void setTextDirection(int i) {
        this.f48472t = i;
    }

    public void setTextSize(float f) {
        this.f48455c = f;
        m25478f();
    }

    public void setTypeface(Typeface typeface) {
        this.f48442P = typeface;
        m25478f();
    }

    public void setVerticalPadding(int i) {
        this.f48457e = i;
    }

    public void setWidth3(int i) {
        this.f48452ab = (i - getPaddingLeft()) + getPaddingRight();
    }

    public void setmSelectedBorderColor(int i) {
        this.f48461i = i;
    }

    public void setmSelectedTextColor(int i) {
        this.f48462j = i;
    }
}
