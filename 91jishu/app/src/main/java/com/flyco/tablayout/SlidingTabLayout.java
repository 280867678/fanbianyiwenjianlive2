package com.flyco.tablayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.flyco.tablayout.p315d.AbstractC4212b;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class SlidingTabLayout extends HorizontalScrollView implements ViewPager.AbstractC0828j {

    /* renamed from: A */
    private int f15643A;

    /* renamed from: B */
    private boolean f15644B;

    /* renamed from: C */
    private int f15645C;

    /* renamed from: D */
    private float f15646D;

    /* renamed from: G */
    private int f15647G;

    /* renamed from: H */
    private int f15648H;

    /* renamed from: I */
    private float f15649I;

    /* renamed from: J */
    private float f15650J;

    /* renamed from: K */
    private float f15651K;

    /* renamed from: L */
    private int f15652L;

    /* renamed from: M */
    private int f15653M;

    /* renamed from: N */
    private int f15654N;

    /* renamed from: O */
    private boolean f15655O;

    /* renamed from: P */
    private int f15656P;

    /* renamed from: Q */
    private int f15657Q;

    /* renamed from: R */
    private boolean f15658R;

    /* renamed from: S */
    private float f15659S;

    /* renamed from: T */
    private Paint f15660T;

    /* renamed from: U */
    private SparseArray<Boolean> f15661U;

    /* renamed from: V */
    private AbstractC4212b f15662V;

    /* renamed from: a */
    private Context f15663a;

    /* renamed from: b */
    private ViewPager f15664b;

    /* renamed from: c */
    private ArrayList<String> f15665c;

    /* renamed from: d */
    private LinearLayout f15666d;

    /* renamed from: e */
    private int f15667e;

    /* renamed from: f */
    private float f15668f;

    /* renamed from: g */
    private int f15669g;

    /* renamed from: h */
    private Rect f15670h;

    /* renamed from: i */
    private Rect f15671i;

    /* renamed from: j */
    private GradientDrawable f15672j;

    /* renamed from: k */
    private Paint f15673k;

    /* renamed from: l */
    private Paint f15674l;

    /* renamed from: m */
    private Paint f15675m;

    /* renamed from: n */
    private Path f15676n;

    /* renamed from: o */
    private int f15677o;

    /* renamed from: p */
    private float f15678p;

    /* renamed from: q */
    private boolean f15679q;

    /* renamed from: r */
    private float f15680r;

    /* renamed from: s */
    private int f15681s;

    /* renamed from: t */
    private float f15682t;

    /* renamed from: u */
    private float f15683u;

    /* renamed from: v */
    private float f15684v;

    /* renamed from: w */
    private float f15685w;

    /* renamed from: x */
    private float f15686x;

    /* renamed from: y */
    private float f15687y;

    /* renamed from: z */
    private float f15688z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.SlidingTabLayout$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4207a implements View.OnClickListener {
        View$OnClickListenerC4207a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int indexOfChild = SlidingTabLayout.this.f15666d.indexOfChild(view);
            if (indexOfChild != -1) {
                if (SlidingTabLayout.this.f15664b.getCurrentItem() == indexOfChild) {
                    if (SlidingTabLayout.this.f15662V == null) {
                        return;
                    }
                    SlidingTabLayout.this.f15662V.m12400a(indexOfChild);
                    return;
                }
                if (SlidingTabLayout.this.f15658R) {
                    SlidingTabLayout.this.f15664b.mo14580N(indexOfChild, false);
                } else {
                    SlidingTabLayout.this.f15664b.setCurrentItem(indexOfChild);
                }
                if (SlidingTabLayout.this.f15662V == null) {
                    return;
                }
                SlidingTabLayout.this.f15662V.m12399b(indexOfChild);
            }
        }
    }

    public SlidingTabLayout(Context context) {
        this(context, null, 0);
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15670h = new Rect();
        this.f15671i = new Rect();
        this.f15672j = new GradientDrawable();
        this.f15673k = new Paint(1);
        this.f15674l = new Paint(1);
        this.f15675m = new Paint(1);
        this.f15676n = new Path();
        this.f15677o = 0;
        this.f15660T = new Paint(1);
        this.f15661U = new SparseArray<>();
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f15663a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.f15666d = linearLayout;
        addView(linearLayout);
        m12409m(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f15657Q = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: h */
    private void m12414h(int i, String str, View view) {
        TextView textView = (TextView) view.findViewById(C4208a.f15691b);
        if (textView != null && str != null) {
            textView.setText(str);
        }
        view.setOnClickListener(new View$OnClickListenerC4207a());
        LinearLayout.LayoutParams layoutParams = this.f15679q ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        if (this.f15680r > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) this.f15680r, -1);
        }
        this.f15666d.addView(view, i, layoutParams);
    }

    /* renamed from: i */
    private void m12413i() {
        int i;
        View childAt = this.f15666d.getChildAt(this.f15667e);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f15677o == 0 && this.f15644B) {
            this.f15660T.setTextSize(this.f15651K);
            this.f15659S = ((right - left) - this.f15660T.measureText(((TextView) childAt.findViewById(C4208a.f15691b)).getText().toString())) / 2.0f;
        }
        int i2 = this.f15667e;
        if (i2 < this.f15669g - 1) {
            View childAt2 = this.f15666d.getChildAt(i2 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f = this.f15668f;
            left += (left2 - left) * f;
            right += f * (right2 - right);
            if (this.f15677o == 0 && this.f15644B) {
                this.f15660T.setTextSize(this.f15651K);
                float f2 = this.f15659S;
                this.f15659S = f2 + (this.f15668f * ((((right2 - left2) - this.f15660T.measureText(((TextView) childAt2.findViewById(C4208a.f15691b)).getText().toString())) / 2.0f) - f2));
            }
        }
        Rect rect = this.f15670h;
        int i3 = (int) left;
        rect.left = i3;
        int i4 = (int) right;
        rect.right = i4;
        if (this.f15677o == 0 && this.f15644B) {
            float f3 = this.f15659S;
            rect.left = (int) ((left + f3) - 1.0f);
            rect.right = (int) ((right - f3) - 1.0f);
        }
        Rect rect2 = this.f15671i;
        rect2.left = i3;
        rect2.right = i4;
        if (this.f15683u < 0.0f) {
            return;
        }
        float left3 = childAt.getLeft() + ((childAt.getWidth() - this.f15683u) / 2.0f);
        if (this.f15667e < this.f15669g - 1) {
            left3 += this.f15668f * ((childAt.getWidth() / 2) + (this.f15666d.getChildAt(i + 1).getWidth() / 2));
        }
        Rect rect3 = this.f15670h;
        int i5 = (int) left3;
        rect3.left = i5;
        rect3.right = (int) (i5 + this.f15683u);
    }

    /* renamed from: m */
    private void m12409m(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4210c.f15764n0);
        int i = obtainStyledAttributes.getInt(C4210c.f15788z0, 0);
        this.f15677o = i;
        this.f15681s = obtainStyledAttributes.getColor(C4210c.f15772r0, Color.parseColor(i == 2 ? "#4B6A87" : "#ffffff"));
        int i2 = C4210c.f15778u0;
        int i3 = this.f15677o;
        if (i3 == 1) {
            f = 4.0f;
        } else {
            f = i3 == 2 ? -1 : 2;
        }
        this.f15682t = obtainStyledAttributes.getDimension(i2, m12412j(f));
        this.f15683u = obtainStyledAttributes.getDimension(C4210c.f15699A0, m12412j(this.f15677o == 1 ? 10.0f : -1.0f));
        this.f15684v = obtainStyledAttributes.getDimension(C4210c.f15774s0, m12412j(this.f15677o == 2 ? -1.0f : 0.0f));
        this.f15685w = obtainStyledAttributes.getDimension(C4210c.f15782w0, m12412j(0.0f));
        float f2 = 7.0f;
        this.f15686x = obtainStyledAttributes.getDimension(C4210c.f15786y0, m12412j(this.f15677o == 2 ? 7.0f : 0.0f));
        this.f15687y = obtainStyledAttributes.getDimension(C4210c.f15784x0, m12412j(0.0f));
        int i4 = C4210c.f15780v0;
        if (this.f15677o != 2) {
            f2 = 0.0f;
        }
        this.f15688z = obtainStyledAttributes.getDimension(i4, m12412j(f2));
        this.f15643A = obtainStyledAttributes.getInt(C4210c.f15776t0, 80);
        this.f15644B = obtainStyledAttributes.getBoolean(C4210c.f15701B0, false);
        this.f15645C = obtainStyledAttributes.getColor(C4210c.f15719K0, Color.parseColor("#ffffff"));
        this.f15646D = obtainStyledAttributes.getDimension(C4210c.f15723M0, m12412j(0.0f));
        this.f15647G = obtainStyledAttributes.getInt(C4210c.f15721L0, 80);
        this.f15648H = obtainStyledAttributes.getColor(C4210c.f15766o0, Color.parseColor("#ffffff"));
        this.f15649I = obtainStyledAttributes.getDimension(C4210c.f15770q0, m12412j(0.0f));
        this.f15650J = obtainStyledAttributes.getDimension(C4210c.f15768p0, m12412j(12.0f));
        this.f15651K = obtainStyledAttributes.getDimension(C4210c.f15717J0, m12406p(14.0f));
        this.f15652L = obtainStyledAttributes.getColor(C4210c.f15713H0, Color.parseColor("#ffffff"));
        this.f15653M = obtainStyledAttributes.getColor(C4210c.f15715I0, Color.parseColor("#AAffffff"));
        this.f15654N = obtainStyledAttributes.getInt(C4210c.f15711G0, 0);
        this.f15655O = obtainStyledAttributes.getBoolean(C4210c.f15709F0, false);
        this.f15679q = obtainStyledAttributes.getBoolean(C4210c.f15705D0, false);
        float dimension = obtainStyledAttributes.getDimension(C4210c.f15707E0, m12412j(-1.0f));
        this.f15680r = dimension;
        this.f15678p = obtainStyledAttributes.getDimension(C4210c.f15703C0, (this.f15679q || dimension > 0.0f) ? m12412j(0.0f) : m12412j(20.0f));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: n */
    private void m12408n() {
        if (this.f15669g <= 0) {
            return;
        }
        int width = (int) (this.f15668f * this.f15666d.getChildAt(this.f15667e).getWidth());
        int left = this.f15666d.getChildAt(this.f15667e).getLeft() + width;
        if (this.f15667e > 0 || width > 0) {
            int width2 = left - ((getWidth() / 2) - getPaddingLeft());
            m12413i();
            Rect rect = this.f15671i;
            left = width2 + ((rect.right - rect.left) / 2);
        }
        if (left == this.f15656P) {
            return;
        }
        this.f15656P = left;
        scrollTo(left, 0);
    }

    /* renamed from: q */
    private void m12405q(int i) {
        int i2 = 0;
        while (i2 < this.f15669g) {
            View childAt = this.f15666d.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C4208a.f15691b);
            if (textView != null) {
                textView.setTextColor(z ? this.f15652L : this.f15653M);
                if (this.f15654N == 1) {
                    textView.getPaint().setFakeBoldText(z);
                }
            }
            i2++;
        }
    }

    /* renamed from: r */
    private void m12404r() {
        int i = 0;
        while (i < this.f15669g) {
            TextView textView = (TextView) this.f15666d.getChildAt(i).findViewById(C4208a.f15691b);
            if (textView != null) {
                textView.setTextColor(i == this.f15667e ? this.f15652L : this.f15653M);
                textView.setTextSize(0, this.f15651K);
                float f = this.f15678p;
                textView.setPadding((int) f, 0, (int) f, 0);
                if (this.f15655O) {
                    textView.setText(textView.getText().toString().toUpperCase());
                }
                int i2 = this.f15654N;
                if (i2 == 2) {
                    textView.getPaint().setFakeBoldText(true);
                } else if (i2 == 0) {
                    textView.getPaint().setFakeBoldText(false);
                }
            }
            i++;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
    /* renamed from: a */
    public void mo4875a(int i, float f, int i2) {
        this.f15667e = i;
        this.f15668f = f;
        m12408n();
        invalidate();
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
    /* renamed from: c */
    public void mo4874c(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
    /* renamed from: d */
    public void mo4873d(int i) {
        m12405q(i);
    }

    public int getCurrentTab() {
        return this.f15667e;
    }

    public int getDividerColor() {
        return this.f15648H;
    }

    public float getDividerPadding() {
        return this.f15650J;
    }

    public float getDividerWidth() {
        return this.f15649I;
    }

    public int getIndicatorColor() {
        return this.f15681s;
    }

    public float getIndicatorCornerRadius() {
        return this.f15684v;
    }

    public float getIndicatorHeight() {
        return this.f15682t;
    }

    public float getIndicatorMarginBottom() {
        return this.f15688z;
    }

    public float getIndicatorMarginLeft() {
        return this.f15685w;
    }

    public float getIndicatorMarginRight() {
        return this.f15687y;
    }

    public float getIndicatorMarginTop() {
        return this.f15686x;
    }

    public int getIndicatorStyle() {
        return this.f15677o;
    }

    public float getIndicatorWidth() {
        return this.f15683u;
    }

    public int getTabCount() {
        return this.f15669g;
    }

    public float getTabPadding() {
        return this.f15678p;
    }

    public float getTabWidth() {
        return this.f15680r;
    }

    public int getTextBold() {
        return this.f15654N;
    }

    public int getTextSelectColor() {
        return this.f15652L;
    }

    public int getTextUnselectColor() {
        return this.f15653M;
    }

    public float getTextsize() {
        return this.f15651K;
    }

    public int getUnderlineColor() {
        return this.f15645C;
    }

    public float getUnderlineHeight() {
        return this.f15646D;
    }

    /* renamed from: j */
    protected int m12412j(float f) {
        return (int) ((f * this.f15663a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: k */
    public TextView m12411k(int i) {
        return (TextView) this.f15666d.getChildAt(i).findViewById(C4208a.f15691b);
    }

    /* renamed from: l */
    public void m12410l() {
        this.f15666d.removeAllViews();
        ArrayList<String> arrayList = this.f15665c;
        this.f15669g = arrayList == null ? this.f15664b.getAdapter().mo4847e() : arrayList.size();
        for (int i = 0; i < this.f15669g; i++) {
            View inflate = View.inflate(this.f15663a, C4209b.f15692a, null);
            ArrayList<String> arrayList2 = this.f15665c;
            m12414h(i, (arrayList2 == null ? this.f15664b.getAdapter().mo5362g(i) : arrayList2.get(i)).toString(), inflate);
        }
        m12404r();
    }

    /* renamed from: o */
    public void m12407o(int i, boolean z) {
        this.f15667e = i;
        this.f15664b.mo14580N(i, z);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Rect rect;
        float f;
        float width;
        float f2;
        super.onDraw(canvas);
        if (isInEditMode() || this.f15669g <= 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        float f3 = this.f15649I;
        if (f3 > 0.0f) {
            this.f15674l.setStrokeWidth(f3);
            this.f15674l.setColor(this.f15648H);
            for (int i = 0; i < this.f15669g - 1; i++) {
                View childAt = this.f15666d.getChildAt(i);
                canvas.drawLine(childAt.getRight() + paddingLeft, this.f15650J, childAt.getRight() + paddingLeft, height - this.f15650J, this.f15674l);
            }
        }
        if (this.f15646D > 0.0f) {
            this.f15673k.setColor(this.f15645C);
            float f4 = paddingLeft;
            if (this.f15647G == 80) {
                f2 = height;
                f = f2 - this.f15646D;
                width = this.f15666d.getWidth() + paddingLeft;
            } else {
                f = 0.0f;
                width = this.f15666d.getWidth() + paddingLeft;
                f2 = this.f15646D;
            }
            canvas.drawRect(f4, f, width, f2, this.f15673k);
        }
        m12413i();
        int i2 = this.f15677o;
        if (i2 == 1) {
            if (this.f15682t <= 0.0f) {
                return;
            }
            this.f15675m.setColor(this.f15681s);
            this.f15676n.reset();
            float f5 = height;
            this.f15676n.moveTo(this.f15670h.left + paddingLeft, f5);
            Path path = this.f15676n;
            Rect rect2 = this.f15670h;
            path.lineTo((rect2.left / 2) + paddingLeft + (rect2.right / 2), f5 - this.f15682t);
            this.f15676n.lineTo(paddingLeft + this.f15670h.right, f5);
            this.f15676n.close();
            canvas.drawPath(this.f15676n, this.f15675m);
            return;
        }
        if (i2 == 2) {
            if (this.f15682t < 0.0f) {
                this.f15682t = (height - this.f15686x) - this.f15688z;
            }
            float f6 = this.f15682t;
            if (f6 <= 0.0f) {
                return;
            }
            float f7 = this.f15684v;
            if (f7 < 0.0f || f7 > f6 / 2.0f) {
                this.f15684v = f6 / 2.0f;
            }
            this.f15672j.setColor(this.f15681s);
            GradientDrawable gradientDrawable = this.f15672j;
            int i3 = ((int) this.f15685w) + paddingLeft + this.f15670h.left;
            float f8 = this.f15686x;
            gradientDrawable.setBounds(i3, (int) f8, (int) ((paddingLeft + rect.right) - this.f15687y), (int) (f8 + this.f15682t));
        } else if (this.f15682t <= 0.0f) {
            return;
        } else {
            this.f15672j.setColor(this.f15681s);
            if (this.f15643A == 80) {
                GradientDrawable gradientDrawable2 = this.f15672j;
                Rect rect3 = this.f15670h;
                float f9 = this.f15688z;
                gradientDrawable2.setBounds(((int) this.f15685w) + paddingLeft + rect3.left, (height - ((int) this.f15682t)) - ((int) f9), (paddingLeft + rect3.right) - ((int) this.f15687y), height - ((int) f9));
            } else {
                GradientDrawable gradientDrawable3 = this.f15672j;
                Rect rect4 = this.f15670h;
                int i4 = ((int) this.f15685w) + paddingLeft + rect4.left;
                float f10 = this.f15686x;
                gradientDrawable3.setBounds(i4, (int) f10, (paddingLeft + rect4.right) - ((int) this.f15687y), ((int) this.f15682t) + ((int) f10));
            }
        }
        this.f15672j.setCornerRadius(this.f15684v);
        this.f15672j.draw(canvas);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f15667e = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f15667e != 0 && this.f15666d.getChildCount() > 0) {
                m12405q(this.f15667e);
                m12408n();
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f15667e);
        return bundle;
    }

    /* renamed from: p */
    protected int m12406p(float f) {
        return (int) ((f * this.f15663a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public void setCurrentTab(int i) {
        this.f15667e = i;
        this.f15664b.setCurrentItem(i);
    }

    public void setDividerColor(int i) {
        this.f15648H = i;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f15650J = m12412j(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f15649I = m12412j(f);
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.f15681s = i;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f15684v = m12412j(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.f15643A = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f15682t = m12412j(f);
        invalidate();
    }

    public void setIndicatorStyle(int i) {
        this.f15677o = i;
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.f15683u = m12412j(f);
        invalidate();
    }

    public void setIndicatorWidthEqualTitle(boolean z) {
        this.f15644B = z;
        invalidate();
    }

    public void setOnTabSelectListener(AbstractC4212b abstractC4212b) {
        this.f15662V = abstractC4212b;
    }

    public void setSnapOnTabClick(boolean z) {
        this.f15658R = z;
    }

    public void setTabPadding(float f) {
        this.f15678p = m12412j(f);
        m12404r();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f15679q = z;
        m12404r();
    }

    public void setTabWidth(float f) {
        this.f15680r = m12412j(f);
        m12404r();
    }

    public void setTextAllCaps(boolean z) {
        this.f15655O = z;
        m12404r();
    }

    public void setTextBold(int i) {
        this.f15654N = i;
        m12404r();
    }

    public void setTextSelectColor(int i) {
        this.f15652L = i;
        m12404r();
    }

    public void setTextUnselectColor(int i) {
        this.f15653M = i;
        m12404r();
    }

    public void setTextsize(float f) {
        this.f15651K = m12406p(f);
        m12404r();
    }

    public void setUnderlineColor(int i) {
        this.f15645C = i;
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.f15647G = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.f15646D = m12412j(f);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        }
        this.f15664b = viewPager;
        viewPager.m22882J(this);
        this.f15664b.m22871c(this);
        m12410l();
    }
}
