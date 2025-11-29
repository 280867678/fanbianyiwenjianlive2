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
import androidx.core.content.C0464b;

/* loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {

    /* renamed from: A */
    private boolean f4073A;

    /* renamed from: B */
    private int f4074B;

    /* renamed from: C */
    private boolean f4075C;

    /* renamed from: D */
    private float f4076D;

    /* renamed from: G */
    private float f4077G;

    /* renamed from: H */
    private int f4078H;

    /* renamed from: q */
    private int f4079q;

    /* renamed from: r */
    private int f4080r;

    /* renamed from: s */
    private int f4081s;

    /* renamed from: t */
    private int f4082t;

    /* renamed from: u */
    private int f4083u;

    /* renamed from: v */
    private int f4084v;

    /* renamed from: w */
    private final Paint f4085w;

    /* renamed from: x */
    private final Rect f4086x;

    /* renamed from: y */
    private int f4087y;

    /* renamed from: z */
    private boolean f4088z;

    /* renamed from: androidx.viewpager.widget.PagerTabStrip$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0822a implements View.OnClickListener {
        View$OnClickListenerC0822a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f4093c;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        }
    }

    /* renamed from: androidx.viewpager.widget.PagerTabStrip$b */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0823b implements View.OnClickListener {
        View$OnClickListenerC0823b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f4093c;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f4085w = paint;
        this.f4086x = new Rect();
        this.f4087y = 255;
        this.f4088z = false;
        this.f4073A = false;
        int i = this.f4106p;
        this.f4079q = i;
        paint.setColor(i);
        float f = context.getResources().getDisplayMetrics().density;
        this.f4080r = (int) ((3.0f * f) + 0.5f);
        this.f4081s = (int) ((6.0f * f) + 0.5f);
        this.f4082t = (int) (64.0f * f);
        this.f4084v = (int) ((16.0f * f) + 0.5f);
        this.f4074B = (int) ((1.0f * f) + 0.5f);
        this.f4083u = (int) ((f * 32.0f) + 0.5f);
        this.f4078H = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f4094d.setFocusable(true);
        this.f4094d.setOnClickListener(new View$OnClickListenerC0822a());
        this.f4096f.setFocusable(true);
        this.f4096f.setOnClickListener(new View$OnClickListenerC0823b());
        if (getBackground() == null) {
            this.f4088z = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    /* renamed from: d */
    public void mo23895d(int i, float f, boolean z) {
        Rect rect = this.f4086x;
        int height = getHeight();
        int left = this.f4095e.getLeft() - this.f4084v;
        int right = this.f4095e.getRight() + this.f4084v;
        int i2 = height - this.f4080r;
        rect.set(left, i2, right, height);
        super.mo23895d(i, f, z);
        this.f4087y = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f4095e.getLeft() - this.f4084v, i2, this.f4095e.getRight() + this.f4084v, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f4088z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f4083u);
    }

    public int getTabIndicatorColor() {
        return this.f4079q;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f4095e.getLeft() - this.f4084v;
        int right = this.f4095e.getRight() + this.f4084v;
        this.f4085w.setColor((this.f4087y << 24) | (this.f4079q & 16777215));
        float f = height;
        canvas.drawRect(left, height - this.f4080r, right, f, this.f4085w);
        if (this.f4088z) {
            this.f4085w.setColor((-16777216) | (this.f4079q & 16777215));
            canvas.drawRect(getPaddingLeft(), height - this.f4074B, getWidth() - getPaddingRight(), f, this.f4085w);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewPager viewPager;
        int currentItem;
        int action = motionEvent.getAction();
        if (action == 0 || !this.f4075C) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (action == 0) {
                this.f4076D = x;
                this.f4077G = y;
                this.f4075C = false;
            } else if (action == 1) {
                if (x < this.f4095e.getLeft() - this.f4084v) {
                    viewPager = this.f4093c;
                    currentItem = viewPager.getCurrentItem() - 1;
                } else if (x > this.f4095e.getRight() + this.f4084v) {
                    viewPager = this.f4093c;
                    currentItem = viewPager.getCurrentItem() + 1;
                }
                viewPager.setCurrentItem(currentItem);
            } else if (action == 2 && (Math.abs(x - this.f4076D) > this.f4078H || Math.abs(y - this.f4077G) > this.f4078H)) {
                this.f4075C = true;
            }
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        if (!this.f4073A) {
            this.f4088z = (i & (-16777216)) == 0;
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (!this.f4073A) {
            this.f4088z = drawable == null;
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        if (!this.f4073A) {
            this.f4088z = i == 0;
        }
    }

    public void setDrawFullUnderline(boolean z) {
        this.f4088z = z;
        this.f4073A = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.f4081s;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    public void setTabIndicatorColor(int i) {
        this.f4079q = i;
        this.f4085w.setColor(i);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i) {
        setTabIndicatorColor(C0464b.m25682b(getContext(), i));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i) {
        int i2 = this.f4082t;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }
}
