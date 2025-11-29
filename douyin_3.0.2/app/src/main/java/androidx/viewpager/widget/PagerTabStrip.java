package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {

    /* renamed from: g */
    private static final String f7777g = "PagerTabStrip";

    /* renamed from: h */
    private static final int f7778h = 3;

    /* renamed from: i */
    private static final int f7779i = 6;

    /* renamed from: j */
    private static final int f7780j = 16;

    /* renamed from: k */
    private static final int f7781k = 32;

    /* renamed from: l */
    private static final int f7782l = 64;

    /* renamed from: m */
    private static final int f7783m = 1;

    /* renamed from: n */
    private static final int f7784n = 32;

    /* renamed from: A */
    private boolean f7785A;

    /* renamed from: B */
    private float f7786B;

    /* renamed from: C */
    private float f7787C;

    /* renamed from: D */
    private int f7788D;

    /* renamed from: o */
    private int f7789o;

    /* renamed from: p */
    private int f7790p;

    /* renamed from: q */
    private int f7791q;

    /* renamed from: r */
    private int f7792r;

    /* renamed from: s */
    private int f7793s;

    /* renamed from: t */
    private int f7794t;

    /* renamed from: u */
    private final Paint f7795u;

    /* renamed from: v */
    private final Rect f7796v;

    /* renamed from: w */
    private int f7797w;

    /* renamed from: x */
    private boolean f7798x;

    /* renamed from: y */
    private boolean f7799y;

    /* renamed from: z */
    private int f7800z;

    public PagerTabStrip(@NonNull Context context) {
        this(context, null);
    }

    public PagerTabStrip(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7795u = new Paint();
        this.f7796v = new Rect();
        this.f7797w = 255;
        this.f7798x = false;
        this.f7799y = false;
        this.f7789o = this.f7812f;
        this.f7795u.setColor(this.f7789o);
        float f = context.getResources().getDisplayMetrics().density;
        this.f7790p = (int) ((3.0f * f) + 0.5f);
        this.f7791q = (int) ((6.0f * f) + 0.5f);
        this.f7792r = (int) (64.0f * f);
        this.f7794t = (int) ((16.0f * f) + 0.5f);
        this.f7800z = (int) ((1.0f * f) + 0.5f);
        this.f7793s = (int) ((f * 32.0f) + 0.5f);
        this.f7788D = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f7808b.setFocusable(true);
        this.f7808b.setOnClickListener(new View.OnClickListener() { // from class: androidx.viewpager.widget.PagerTabStrip.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PagerTabStrip.this.f7807a.setCurrentItem(PagerTabStrip.this.f7807a.getCurrentItem() - 1);
            }
        });
        this.f7810d.setFocusable(true);
        this.f7810d.setOnClickListener(new View.OnClickListener() { // from class: androidx.viewpager.widget.PagerTabStrip.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PagerTabStrip.this.f7807a.setCurrentItem(PagerTabStrip.this.f7807a.getCurrentItem() + 1);
            }
        });
        if (getBackground() == null) {
            this.f7798x = true;
        }
    }

    public void setTabIndicatorColor(@ColorInt int i) {
        this.f7789o = i;
        this.f7795u.setColor(this.f7789o);
        invalidate();
    }

    public void setTabIndicatorColorResource(@ColorRes int i) {
        setTabIndicatorColor(ContextCompat.m35928c(getContext(), i));
    }

    @ColorInt
    public int getTabIndicatorColor() {
        return this.f7789o;
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.f7791q;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i) {
        int i2 = this.f7792r;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (!this.f7799y) {
            this.f7798x = drawable == null;
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i) {
        super.setBackgroundColor(i);
        if (!this.f7799y) {
            this.f7798x = (i & ViewCompat.f3799s) == 0;
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        super.setBackgroundResource(i);
        if (!this.f7799y) {
            this.f7798x = i == 0;
        }
    }

    public void setDrawFullUnderline(boolean z) {
        this.f7798x = z;
        this.f7799y = true;
        invalidate();
    }

    public boolean getDrawFullUnderline() {
        return this.f7798x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f7793s);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.f7785A) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        switch (action) {
            case 0:
                this.f7786B = x;
                this.f7787C = y;
                this.f7785A = false;
                break;
            case 1:
                if (x >= this.f7809c.getLeft() - this.f7794t) {
                    if (x > this.f7809c.getRight() + this.f7794t) {
                        this.f7807a.setCurrentItem(this.f7807a.getCurrentItem() + 1);
                        break;
                    }
                } else {
                    this.f7807a.setCurrentItem(this.f7807a.getCurrentItem() - 1);
                    break;
                }
                break;
            case 2:
                if (Math.abs(x - this.f7786B) > this.f7788D || Math.abs(y - this.f7787C) > this.f7788D) {
                    this.f7785A = true;
                    break;
                }
                break;
        }
        return true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f7809c.getLeft() - this.f7794t;
        int right = this.f7809c.getRight() + this.f7794t;
        this.f7795u.setColor((this.f7797w << 24) | (this.f7789o & ViewCompat.f3798r));
        float f = height;
        canvas.drawRect(left, height - this.f7790p, right, f, this.f7795u);
        if (this.f7798x) {
            this.f7795u.setColor((-16777216) | (this.f7789o & ViewCompat.f3798r));
            canvas.drawRect(getPaddingLeft(), height - this.f7800z, getWidth() - getPaddingRight(), f, this.f7795u);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    /* renamed from: a */
    public void mo31165a(int i, float f, boolean z) {
        Rect rect = this.f7796v;
        int height = getHeight();
        int left = this.f7809c.getLeft() - this.f7794t;
        int right = this.f7809c.getRight() + this.f7794t;
        int i2 = height - this.f7790p;
        rect.set(left, i2, right, height);
        super.mo31165a(i, f, z);
        this.f7797w = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f7809c.getLeft() - this.f7794t, i2, this.f7809c.getRight() + this.f7794t, height);
        invalidate(rect);
    }
}
