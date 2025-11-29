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
    private static final String f9163g = "PagerTabStrip";

    /* renamed from: h */
    private static final int f9164h = 3;

    /* renamed from: i */
    private static final int f9165i = 6;

    /* renamed from: j */
    private static final int f9166j = 16;

    /* renamed from: k */
    private static final int f9167k = 32;

    /* renamed from: l */
    private static final int f9168l = 64;

    /* renamed from: m */
    private static final int f9169m = 1;

    /* renamed from: n */
    private static final int f9170n = 32;

    /* renamed from: A */
    private boolean f9171A;

    /* renamed from: B */
    private float f9172B;

    /* renamed from: C */
    private float f9173C;

    /* renamed from: D */
    private int f9174D;

    /* renamed from: o */
    private int f9175o;

    /* renamed from: p */
    private int f9176p;

    /* renamed from: q */
    private int f9177q;

    /* renamed from: r */
    private int f9178r;

    /* renamed from: s */
    private int f9179s;

    /* renamed from: t */
    private int f9180t;

    /* renamed from: u */
    private final Paint f9181u;

    /* renamed from: v */
    private final Rect f9182v;

    /* renamed from: w */
    private int f9183w;

    /* renamed from: x */
    private boolean f9184x;

    /* renamed from: y */
    private boolean f9185y;

    /* renamed from: z */
    private int f9186z;

    public PagerTabStrip(@NonNull Context context) {
        this(context, null);
    }

    public PagerTabStrip(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9181u = new Paint();
        this.f9182v = new Rect();
        this.f9183w = 255;
        this.f9184x = false;
        this.f9185y = false;
        this.f9175o = this.f9198f;
        this.f9181u.setColor(this.f9175o);
        float f = context.getResources().getDisplayMetrics().density;
        this.f9176p = (int) ((3.0f * f) + 0.5f);
        this.f9177q = (int) ((6.0f * f) + 0.5f);
        this.f9178r = (int) (64.0f * f);
        this.f9180t = (int) ((16.0f * f) + 0.5f);
        this.f9186z = (int) ((1.0f * f) + 0.5f);
        this.f9179s = (int) ((f * 32.0f) + 0.5f);
        this.f9174D = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f9194b.setFocusable(true);
        this.f9194b.setOnClickListener(new View.OnClickListener() { // from class: androidx.viewpager.widget.PagerTabStrip.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PagerTabStrip.this.f9193a.setCurrentItem(PagerTabStrip.this.f9193a.getCurrentItem() - 1);
            }
        });
        this.f9196d.setFocusable(true);
        this.f9196d.setOnClickListener(new View.OnClickListener() { // from class: androidx.viewpager.widget.PagerTabStrip.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PagerTabStrip.this.f9193a.setCurrentItem(PagerTabStrip.this.f9193a.getCurrentItem() + 1);
            }
        });
        if (getBackground() == null) {
            this.f9184x = true;
        }
    }

    public void setTabIndicatorColor(@ColorInt int i) {
        this.f9175o = i;
        this.f9181u.setColor(this.f9175o);
        invalidate();
    }

    public void setTabIndicatorColorResource(@ColorRes int i) {
        setTabIndicatorColor(ContextCompat.m39724c(getContext(), i));
    }

    @ColorInt
    public int getTabIndicatorColor() {
        return this.f9175o;
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.f9177q;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i) {
        int i2 = this.f9178r;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (!this.f9185y) {
            this.f9184x = drawable == null;
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i) {
        super.setBackgroundColor(i);
        if (!this.f9185y) {
            this.f9184x = (i & ViewCompat.f5179s) == 0;
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        super.setBackgroundResource(i);
        if (!this.f9185y) {
            this.f9184x = i == 0;
        }
    }

    public void setDrawFullUnderline(boolean z) {
        this.f9184x = z;
        this.f9185y = true;
        invalidate();
    }

    public boolean getDrawFullUnderline() {
        return this.f9184x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f9179s);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.f9171A) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        switch (action) {
            case 0:
                this.f9172B = x;
                this.f9173C = y;
                this.f9171A = false;
                break;
            case 1:
                if (x >= this.f9195c.getLeft() - this.f9180t) {
                    if (x > this.f9195c.getRight() + this.f9180t) {
                        this.f9193a.setCurrentItem(this.f9193a.getCurrentItem() + 1);
                        break;
                    }
                } else {
                    this.f9193a.setCurrentItem(this.f9193a.getCurrentItem() - 1);
                    break;
                }
                break;
            case 2:
                if (Math.abs(x - this.f9172B) > this.f9174D || Math.abs(y - this.f9173C) > this.f9174D) {
                    this.f9171A = true;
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
        int left = this.f9195c.getLeft() - this.f9180t;
        int right = this.f9195c.getRight() + this.f9180t;
        this.f9181u.setColor((this.f9183w << 24) | (this.f9175o & ViewCompat.f5178r));
        float f = height;
        canvas.drawRect(left, height - this.f9176p, right, f, this.f9181u);
        if (this.f9184x) {
            this.f9181u.setColor((-16777216) | (this.f9175o & ViewCompat.f5178r));
            canvas.drawRect(getPaddingLeft(), height - this.f9186z, getWidth() - getPaddingRight(), f, this.f9181u);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    /* renamed from: a */
    public void mo35151a(int i, float f, boolean z) {
        Rect rect = this.f9182v;
        int height = getHeight();
        int left = this.f9195c.getLeft() - this.f9180t;
        int right = this.f9195c.getRight() + this.f9180t;
        int i2 = height - this.f9176p;
        rect.set(left, i2, right, height);
        super.mo35151a(i, f, z);
        this.f9183w = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f9195c.getLeft() - this.f9180t, i2, this.f9195c.getRight() + this.f9180t, height);
        invalidate(rect);
    }
}
