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
import com.tencent.smtt.sdk.WebView;

/* loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {

    /* renamed from: A */
    public boolean f6328A;

    /* renamed from: B */
    public int f6329B;

    /* renamed from: C */
    public boolean f6330C;

    /* renamed from: D */
    public float f6331D;

    /* renamed from: E */
    public float f6332E;

    /* renamed from: F */
    public int f6333F;

    /* renamed from: q */
    public int f6334q;

    /* renamed from: r */
    public int f6335r;

    /* renamed from: s */
    public int f6336s;

    /* renamed from: t */
    public int f6337t;

    /* renamed from: u */
    public int f6338u;

    /* renamed from: v */
    public int f6339v;

    /* renamed from: w */
    public final Paint f6340w;

    /* renamed from: x */
    public final Rect f6341x;

    /* renamed from: y */
    public int f6342y;

    /* renamed from: z */
    public boolean f6343z;

    public PagerTabStrip(@NonNull Context context) {
        this(context, null);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    /* renamed from: a */
    public void mo36269a(int i, float f, boolean z) {
        Rect rect = this.f6341x;
        int height = getHeight();
        int left = this.f6348e.getLeft() - this.f6339v;
        int right = this.f6348e.getRight() + this.f6339v;
        int i2 = height - this.f6335r;
        rect.set(left, i2, right, height);
        super.mo36269a(i, f, z);
        this.f6342y = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f6348e.getLeft() - this.f6339v, i2, this.f6348e.getRight() + this.f6339v, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f6343z;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f6338u);
    }

    @ColorInt
    public int getTabIndicatorColor() {
        return this.f6334q;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f6348e.getLeft() - this.f6339v;
        int right = this.f6348e.getRight() + this.f6339v;
        this.f6340w.setColor((this.f6342y << 24) | (this.f6334q & 16777215));
        float f = height;
        canvas.drawRect(left, height - this.f6335r, right, f, this.f6340w);
        if (this.f6343z) {
            this.f6340w.setColor((-16777216) | (this.f6334q & 16777215));
            canvas.drawRect(getPaddingLeft(), height - this.f6329B, getWidth() - getPaddingRight(), f, this.f6340w);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.f6330C) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            this.f6331D = x;
            this.f6332E = y;
            this.f6330C = false;
        } else if (action != 1) {
            if (action == 2 && (Math.abs(x - this.f6331D) > this.f6333F || Math.abs(y - this.f6332E) > this.f6333F)) {
                this.f6330C = true;
            }
        } else if (x < this.f6348e.getLeft() - this.f6339v) {
            ViewPager viewPager = this.f6346c;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        } else if (x > this.f6348e.getRight() + this.f6339v) {
            ViewPager viewPager2 = this.f6346c;
            viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i) {
        super.setBackgroundColor(i);
        if (!this.f6328A) {
            this.f6343z = (i & WebView.NIGHT_MODE_COLOR) == 0;
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (!this.f6328A) {
            this.f6343z = drawable == null;
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        super.setBackgroundResource(i);
        if (!this.f6328A) {
            this.f6343z = i == 0;
        }
    }

    public void setDrawFullUnderline(boolean z) {
        this.f6343z = z;
        this.f6328A = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.f6336s;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    public void setTabIndicatorColor(@ColorInt int i) {
        this.f6334q = i;
        this.f6340w.setColor(this.f6334q);
        invalidate();
    }

    public void setTabIndicatorColorResource(@ColorRes int i) {
        setTabIndicatorColor(ContextCompat.m40149a(getContext(), i));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i) {
        int i2 = this.f6337t;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }

    public PagerTabStrip(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6340w = new Paint();
        this.f6341x = new Rect();
        this.f6342y = 255;
        this.f6343z = false;
        this.f6328A = false;
        this.f6334q = this.f6359p;
        this.f6340w.setColor(this.f6334q);
        float f = context.getResources().getDisplayMetrics().density;
        this.f6335r = (int) ((3.0f * f) + 0.5f);
        this.f6336s = (int) ((6.0f * f) + 0.5f);
        this.f6337t = (int) (64.0f * f);
        this.f6339v = (int) ((16.0f * f) + 0.5f);
        this.f6329B = (int) ((1.0f * f) + 0.5f);
        this.f6338u = (int) ((f * 32.0f) + 0.5f);
        this.f6333F = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f6347d.setFocusable(true);
        this.f6347d.setOnClickListener(new View.OnClickListener() { // from class: androidx.viewpager.widget.PagerTabStrip.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewPager viewPager = PagerTabStrip.this.f6346c;
                viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
            }
        });
        this.f6349f.setFocusable(true);
        this.f6349f.setOnClickListener(new View.OnClickListener() { // from class: androidx.viewpager.widget.PagerTabStrip.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewPager viewPager = PagerTabStrip.this.f6346c;
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
            }
        });
        if (getBackground() == null) {
            this.f6343z = true;
        }
    }
}
