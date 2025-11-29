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
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p179f0.ContextCompat;

/* loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {

    /* renamed from: A */
    public boolean f1194A;

    /* renamed from: B */
    public int f1195B;

    /* renamed from: C */
    public boolean f1196C;

    /* renamed from: D */
    public float f1197D;

    /* renamed from: O */
    public float f1198O;

    /* renamed from: P */
    public int f1199P;

    /* renamed from: q */
    public int f1200q;

    /* renamed from: r */
    public int f1201r;

    /* renamed from: s */
    public int f1202s;

    /* renamed from: t */
    public int f1203t;

    /* renamed from: u */
    public int f1204u;

    /* renamed from: v */
    public int f1205v;

    /* renamed from: w */
    public final Paint f1206w;

    /* renamed from: x */
    public final Rect f1207x;

    /* renamed from: y */
    public int f1208y;

    /* renamed from: z */
    public boolean f1209z;

    /* renamed from: androidx.viewpager.widget.PagerTabStrip$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0217a implements View.OnClickListener {
        public View$OnClickListenerC0217a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f1212a;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        }
    }

    /* renamed from: androidx.viewpager.widget.PagerTabStrip$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0218b implements View.OnClickListener {
        public View$OnClickListenerC0218b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f1212a;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    /* renamed from: c */
    public void mo12119c(int i, float f, boolean z) {
        Rect rect = this.f1207x;
        int height = getHeight();
        int left = this.f1214c.getLeft() - this.f1205v;
        int right = this.f1214c.getRight() + this.f1205v;
        int i2 = height - this.f1201r;
        rect.set(left, i2, right, height);
        super.mo12119c(i, f, z);
        this.f1208y = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f1214c.getLeft() - this.f1205v, i2, this.f1214c.getRight() + this.f1205v, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f1209z;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f1204u);
    }

    public int getTabIndicatorColor() {
        return this.f1200q;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f1214c.getLeft() - this.f1205v;
        int right = this.f1214c.getRight() + this.f1205v;
        this.f1206w.setColor((this.f1208y << 24) | (this.f1200q & 16777215));
        float f = height;
        canvas.drawRect(left, height - this.f1201r, right, f, this.f1206w);
        if (this.f1209z) {
            this.f1206w.setColor((-16777216) | (this.f1200q & 16777215));
            canvas.drawRect(getPaddingLeft(), height - this.f1195B, getWidth() - getPaddingRight(), f, this.f1206w);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.f1196C) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            this.f1197D = x;
            this.f1198O = y;
            this.f1196C = false;
        } else if (action != 1) {
            if (action == 2 && (Math.abs(x - this.f1197D) > this.f1199P || Math.abs(y - this.f1198O) > this.f1199P)) {
                this.f1196C = true;
            }
        } else if (x < this.f1214c.getLeft() - this.f1205v) {
            ViewPager viewPager = this.f1212a;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        } else if (x > this.f1214c.getRight() + this.f1205v) {
            ViewPager viewPager2 = this.f1212a;
            viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        if (!this.f1194A) {
            this.f1209z = (i & (-16777216)) == 0;
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (!this.f1194A) {
            this.f1209z = drawable == null;
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        if (!this.f1194A) {
            this.f1209z = i == 0;
        }
    }

    public void setDrawFullUnderline(boolean z) {
        this.f1209z = z;
        this.f1194A = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.f1202s;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    public void setTabIndicatorColor(int i) {
        this.f1200q = i;
        this.f1206w.setColor(i);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i) {
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        setTabIndicatorColor(context.getColor(i));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i) {
        int i2 = this.f1203t;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f1206w = paint;
        this.f1207x = new Rect();
        this.f1208y = NeuQuant.maxnetpos;
        this.f1209z = false;
        this.f1194A = false;
        int i = this.f1225n;
        this.f1200q = i;
        paint.setColor(i);
        float f = context.getResources().getDisplayMetrics().density;
        this.f1201r = (int) ((3.0f * f) + 0.5f);
        this.f1202s = (int) ((6.0f * f) + 0.5f);
        this.f1203t = (int) (64.0f * f);
        this.f1205v = (int) ((16.0f * f) + 0.5f);
        this.f1195B = (int) ((1.0f * f) + 0.5f);
        this.f1204u = (int) ((f * 32.0f) + 0.5f);
        this.f1199P = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f1213b.setFocusable(true);
        this.f1213b.setOnClickListener(new View$OnClickListenerC0217a());
        this.f1215d.setFocusable(true);
        this.f1215d.setOnClickListener(new View$OnClickListenerC0218b());
        if (getBackground() == null) {
            this.f1209z = true;
        }
    }
}
