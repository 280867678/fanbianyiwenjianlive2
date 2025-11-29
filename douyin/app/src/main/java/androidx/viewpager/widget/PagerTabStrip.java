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
import androidx.core.content.c;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {
    private static final String W0 = "PagerTabStrip";
    private static final int X0 = 3;
    private static final int Y0 = 6;
    private static final int Z0 = 16;
    private static final int a1 = 32;
    private static final int b1 = 64;
    private static final int c1 = 1;
    private static final int d1 = 32;
    private int G0;
    private int H0;
    private int I0;
    private int J0;
    private int K0;
    private int L0;
    private final Paint M0;
    private final Rect N0;
    private int O0;
    private boolean P0;
    private boolean Q0;
    private int R0;
    private boolean S0;
    private float T0;
    private float U0;
    private int V0;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.o0;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        }
    }

    /* loaded from: classes.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.o0;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void a(int i, float f, boolean z) {
        Rect rect = this.N0;
        int height = getHeight();
        int left = this.q0.getLeft() - this.L0;
        int right = this.q0.getRight() + this.L0;
        int i2 = height - this.H0;
        rect.set(left, i2, right, height);
        super.a(i, f, z);
        this.O0 = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.q0.getLeft() - this.L0, i2, this.q0.getRight() + this.L0, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.P0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.K0);
    }

    @ColorInt
    public int getTabIndicatorColor() {
        return this.G0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.q0.getLeft() - this.L0;
        int right = this.q0.getRight() + this.L0;
        this.M0.setColor((this.O0 << 24) | (this.G0 & ViewCompat.s));
        float f = height;
        canvas.drawRect(left, height - this.H0, right, f, this.M0);
        if (this.P0) {
            this.M0.setColor((-16777216) | (this.G0 & ViewCompat.s));
            canvas.drawRect(getPaddingLeft(), height - this.R0, getWidth() - getPaddingRight(), f, this.M0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.S0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            this.T0 = x;
            this.U0 = y;
            this.S0 = false;
        } else if (action != 1) {
            if (action == 2 && (Math.abs(x - this.T0) > this.V0 || Math.abs(y - this.U0) > this.V0)) {
                this.S0 = true;
            }
        } else if (x < this.q0.getLeft() - this.L0) {
            ViewPager viewPager = this.o0;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        } else if (x > this.q0.getRight() + this.L0) {
            ViewPager viewPager2 = this.o0;
            viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i) {
        super.setBackgroundColor(i);
        if (!this.Q0) {
            this.P0 = (i & ViewCompat.t) == 0;
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (!this.Q0) {
            this.P0 = drawable == null;
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        super.setBackgroundResource(i);
        if (!this.Q0) {
            this.P0 = i == 0;
        }
    }

    public void setDrawFullUnderline(boolean z) {
        this.P0 = z;
        this.Q0 = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.I0;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    public void setTabIndicatorColor(@ColorInt int i) {
        this.G0 = i;
        this.M0.setColor(this.G0);
        invalidate();
    }

    public void setTabIndicatorColorResource(@ColorRes int i) {
        setTabIndicatorColor(c.a(getContext(), i));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i) {
        int i2 = this.J0;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }

    public PagerTabStrip(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.M0 = new Paint();
        this.N0 = new Rect();
        this.O0 = 255;
        this.P0 = false;
        this.Q0 = false;
        this.G0 = this.B0;
        this.M0.setColor(this.G0);
        float f = context.getResources().getDisplayMetrics().density;
        this.H0 = (int) ((3.0f * f) + 0.5f);
        this.I0 = (int) ((6.0f * f) + 0.5f);
        this.J0 = (int) (64.0f * f);
        this.L0 = (int) ((16.0f * f) + 0.5f);
        this.R0 = (int) ((1.0f * f) + 0.5f);
        this.K0 = (int) ((f * 32.0f) + 0.5f);
        this.V0 = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.p0.setFocusable(true);
        this.p0.setOnClickListener(new a());
        this.r0.setFocusable(true);
        this.r0.setOnClickListener(new b());
        if (getBackground() == null) {
            this.P0 = true;
        }
    }
}
