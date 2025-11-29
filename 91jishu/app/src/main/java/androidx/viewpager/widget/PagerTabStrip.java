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
    private boolean f4028A;

    /* renamed from: B */
    private int f4029B;

    /* renamed from: C */
    private boolean f4030C;

    /* renamed from: D */
    private float f4031D;

    /* renamed from: G */
    private float f4032G;

    /* renamed from: H */
    private int f4033H;

    /* renamed from: q */
    private int f4034q;

    /* renamed from: r */
    private int f4035r;

    /* renamed from: s */
    private int f4036s;

    /* renamed from: t */
    private int f4037t;

    /* renamed from: u */
    private int f4038u;

    /* renamed from: v */
    private int f4039v;

    /* renamed from: w */
    private final Paint f4040w;

    /* renamed from: x */
    private final Rect f4041x;

    /* renamed from: y */
    private int f4042y;

    /* renamed from: z */
    private boolean f4043z;

    /* renamed from: androidx.viewpager.widget.PagerTabStrip$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0815a implements View.OnClickListener {
        View$OnClickListenerC0815a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f4048c;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        }
    }

    /* renamed from: androidx.viewpager.widget.PagerTabStrip$b */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0816b implements View.OnClickListener {
        View$OnClickListenerC0816b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f4048c;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f4040w = paint;
        this.f4041x = new Rect();
        this.f4042y = 255;
        this.f4043z = false;
        this.f4028A = false;
        int i = this.f4061p;
        this.f4034q = i;
        paint.setColor(i);
        float f = context.getResources().getDisplayMetrics().density;
        this.f4035r = (int) ((3.0f * f) + 0.5f);
        this.f4036s = (int) ((6.0f * f) + 0.5f);
        this.f4037t = (int) (64.0f * f);
        this.f4039v = (int) ((16.0f * f) + 0.5f);
        this.f4029B = (int) ((1.0f * f) + 0.5f);
        this.f4038u = (int) ((f * 32.0f) + 0.5f);
        this.f4033H = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f4049d.setFocusable(true);
        this.f4049d.setOnClickListener(new View$OnClickListenerC0815a());
        this.f4051f.setFocusable(true);
        this.f4051f.setOnClickListener(new View$OnClickListenerC0816b());
        if (getBackground() == null) {
            this.f4043z = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    /* renamed from: d */
    public void mo22892d(int i, float f, boolean z) {
        Rect rect = this.f4041x;
        int height = getHeight();
        int left = this.f4050e.getLeft() - this.f4039v;
        int right = this.f4050e.getRight() + this.f4039v;
        int i2 = height - this.f4035r;
        rect.set(left, i2, right, height);
        super.mo22892d(i, f, z);
        this.f4042y = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f4050e.getLeft() - this.f4039v, i2, this.f4050e.getRight() + this.f4039v, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f4043z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f4038u);
    }

    public int getTabIndicatorColor() {
        return this.f4034q;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f4050e.getLeft() - this.f4039v;
        int right = this.f4050e.getRight() + this.f4039v;
        this.f4040w.setColor((this.f4042y << 24) | (this.f4034q & 16777215));
        float f = height;
        canvas.drawRect(left, height - this.f4035r, right, f, this.f4040w);
        if (this.f4043z) {
            this.f4040w.setColor((-16777216) | (this.f4034q & 16777215));
            canvas.drawRect(getPaddingLeft(), height - this.f4029B, getWidth() - getPaddingRight(), f, this.f4040w);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewPager viewPager;
        int currentItem;
        int action = motionEvent.getAction();
        if (action == 0 || !this.f4030C) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (action == 0) {
                this.f4031D = x;
                this.f4032G = y;
                this.f4030C = false;
            } else if (action == 1) {
                if (x < this.f4050e.getLeft() - this.f4039v) {
                    viewPager = this.f4048c;
                    currentItem = viewPager.getCurrentItem() - 1;
                } else if (x > this.f4050e.getRight() + this.f4039v) {
                    viewPager = this.f4048c;
                    currentItem = viewPager.getCurrentItem() + 1;
                }
                viewPager.setCurrentItem(currentItem);
            } else if (action == 2 && (Math.abs(x - this.f4031D) > this.f4033H || Math.abs(y - this.f4032G) > this.f4033H)) {
                this.f4030C = true;
            }
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        if (!this.f4028A) {
            this.f4043z = (i & (-16777216)) == 0;
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (!this.f4028A) {
            this.f4043z = drawable == null;
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        if (!this.f4028A) {
            this.f4043z = i == 0;
        }
    }

    public void setDrawFullUnderline(boolean z) {
        this.f4043z = z;
        this.f4028A = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.f4036s;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    public void setTabIndicatorColor(int i) {
        this.f4034q = i;
        this.f4040w.setColor(i);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i) {
        setTabIndicatorColor(C0464b.m24647b(getContext(), i));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i) {
        int i2 = this.f4037t;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }
}
