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
import androidx.core.content.C0453b;

/* loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {

    /* renamed from: A */
    private boolean f4022A;

    /* renamed from: B */
    private int f4023B;

    /* renamed from: C */
    private boolean f4024C;

    /* renamed from: D */
    private float f4025D;

    /* renamed from: G */
    private float f4026G;

    /* renamed from: H */
    private int f4027H;

    /* renamed from: q */
    private int f4028q;

    /* renamed from: r */
    private int f4029r;

    /* renamed from: s */
    private int f4030s;

    /* renamed from: t */
    private int f4031t;

    /* renamed from: u */
    private int f4032u;

    /* renamed from: v */
    private int f4033v;

    /* renamed from: w */
    private final Paint f4034w;

    /* renamed from: x */
    private final Rect f4035x;

    /* renamed from: y */
    private int f4036y;

    /* renamed from: z */
    private boolean f4037z;

    /* renamed from: androidx.viewpager.widget.PagerTabStrip$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0798a implements View.OnClickListener {
        View$OnClickListenerC0798a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f4042c;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        }
    }

    /* renamed from: androidx.viewpager.widget.PagerTabStrip$b */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0799b implements View.OnClickListener {
        View$OnClickListenerC0799b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f4042c;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f4034w = paint;
        this.f4035x = new Rect();
        this.f4036y = 255;
        this.f4037z = false;
        this.f4022A = false;
        int i = this.f4055p;
        this.f4028q = i;
        paint.setColor(i);
        float f = context.getResources().getDisplayMetrics().density;
        this.f4029r = (int) ((3.0f * f) + 0.5f);
        this.f4030s = (int) ((6.0f * f) + 0.5f);
        this.f4031t = (int) (64.0f * f);
        this.f4033v = (int) ((16.0f * f) + 0.5f);
        this.f4023B = (int) ((1.0f * f) + 0.5f);
        this.f4032u = (int) ((f * 32.0f) + 0.5f);
        this.f4027H = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f4043d.setFocusable(true);
        this.f4043d.setOnClickListener(new View$OnClickListenerC0798a());
        this.f4045f.setFocusable(true);
        this.f4045f.setOnClickListener(new View$OnClickListenerC0799b());
        if (getBackground() == null) {
            this.f4037z = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    /* renamed from: d */
    public void mo4816d(int i, float f, boolean z) {
        Rect rect = this.f4035x;
        int height = getHeight();
        int left = this.f4044e.getLeft() - this.f4033v;
        int right = this.f4044e.getRight() + this.f4033v;
        int i2 = height - this.f4029r;
        rect.set(left, i2, right, height);
        super.mo4816d(i, f, z);
        this.f4036y = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f4044e.getLeft() - this.f4033v, i2, this.f4044e.getRight() + this.f4033v, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f4037z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f4032u);
    }

    public int getTabIndicatorColor() {
        return this.f4028q;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f4044e.getLeft() - this.f4033v;
        int right = this.f4044e.getRight() + this.f4033v;
        this.f4034w.setColor((this.f4036y << 24) | (this.f4028q & 16777215));
        float f = height;
        canvas.drawRect(left, height - this.f4029r, right, f, this.f4034w);
        if (this.f4037z) {
            this.f4034w.setColor((-16777216) | (this.f4028q & 16777215));
            canvas.drawRect(getPaddingLeft(), height - this.f4023B, getWidth() - getPaddingRight(), f, this.f4034w);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewPager viewPager;
        int currentItem;
        int action = motionEvent.getAction();
        if (action == 0 || !this.f4024C) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (action == 0) {
                this.f4025D = x;
                this.f4026G = y;
                this.f4024C = false;
            } else if (action == 1) {
                if (x < this.f4044e.getLeft() - this.f4033v) {
                    viewPager = this.f4042c;
                    currentItem = viewPager.getCurrentItem() - 1;
                } else if (x > this.f4044e.getRight() + this.f4033v) {
                    viewPager = this.f4042c;
                    currentItem = viewPager.getCurrentItem() + 1;
                }
                viewPager.setCurrentItem(currentItem);
            } else if (action == 2 && (Math.abs(x - this.f4025D) > this.f4027H || Math.abs(y - this.f4026G) > this.f4027H)) {
                this.f4024C = true;
            }
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        if (!this.f4022A) {
            this.f4037z = (i & (-16777216)) == 0;
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (!this.f4022A) {
            this.f4037z = drawable == null;
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        if (!this.f4022A) {
            this.f4037z = i == 0;
        }
    }

    public void setDrawFullUnderline(boolean z) {
        this.f4037z = z;
        this.f4022A = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.f4030s;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    public void setTabIndicatorColor(int i) {
        this.f4028q = i;
        this.f4034w.setColor(i);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i) {
        setTabIndicatorColor(C0453b.m2466b(getContext(), i));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i) {
        int i2 = this.f4031t;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }
}
