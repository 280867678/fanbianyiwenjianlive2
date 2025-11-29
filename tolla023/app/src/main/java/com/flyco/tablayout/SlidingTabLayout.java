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
import com.flyco.tablayout.p320d.AbstractC4285b;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class SlidingTabLayout extends HorizontalScrollView implements ViewPager.AbstractC0835j {

    /* renamed from: A */
    private int f15816A;

    /* renamed from: B */
    private boolean f15817B;

    /* renamed from: C */
    private int f15818C;

    /* renamed from: D */
    private float f15819D;

    /* renamed from: G */
    private int f15820G;

    /* renamed from: H */
    private int f15821H;

    /* renamed from: I */
    private float f15822I;

    /* renamed from: J */
    private float f15823J;

    /* renamed from: K */
    private float f15824K;

    /* renamed from: L */
    private int f15825L;

    /* renamed from: M */
    private int f15826M;

    /* renamed from: N */
    private int f15827N;

    /* renamed from: O */
    private boolean f15828O;

    /* renamed from: P */
    private int f15829P;

    /* renamed from: Q */
    private int f15830Q;

    /* renamed from: R */
    private boolean f15831R;

    /* renamed from: S */
    private float f15832S;

    /* renamed from: T */
    private Paint f15833T;

    /* renamed from: U */
    private SparseArray<Boolean> f15834U;

    /* renamed from: V */
    private AbstractC4285b f15835V;

    /* renamed from: a */
    private Context f15836a;

    /* renamed from: b */
    private ViewPager f15837b;

    /* renamed from: c */
    private ArrayList<String> f15838c;

    /* renamed from: d */
    private LinearLayout f15839d;

    /* renamed from: e */
    private int f15840e;

    /* renamed from: f */
    private float f15841f;

    /* renamed from: g */
    private int f15842g;

    /* renamed from: h */
    private Rect f15843h;

    /* renamed from: i */
    private Rect f15844i;

    /* renamed from: j */
    private GradientDrawable f15845j;

    /* renamed from: k */
    private Paint f15846k;

    /* renamed from: l */
    private Paint f15847l;

    /* renamed from: m */
    private Paint f15848m;

    /* renamed from: n */
    private Path f15849n;

    /* renamed from: o */
    private int f15850o;

    /* renamed from: p */
    private float f15851p;

    /* renamed from: q */
    private boolean f15852q;

    /* renamed from: r */
    private float f15853r;

    /* renamed from: s */
    private int f15854s;

    /* renamed from: t */
    private float f15855t;

    /* renamed from: u */
    private float f15856u;

    /* renamed from: v */
    private float f15857v;

    /* renamed from: w */
    private float f15858w;

    /* renamed from: x */
    private float f15859x;

    /* renamed from: y */
    private float f15860y;

    /* renamed from: z */
    private float f15861z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.SlidingTabLayout$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4280a implements View.OnClickListener {
        View$OnClickListenerC4280a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int indexOfChild = SlidingTabLayout.this.f15839d.indexOfChild(view);
            if (indexOfChild != -1) {
                if (SlidingTabLayout.this.f15837b.getCurrentItem() == indexOfChild) {
                    if (SlidingTabLayout.this.f15835V == null) {
                        return;
                    }
                    SlidingTabLayout.this.f15835V.m13310a(indexOfChild);
                    return;
                }
                if (SlidingTabLayout.this.f15831R) {
                    SlidingTabLayout.this.f15837b.setCurrentItem(indexOfChild, false);
                } else {
                    SlidingTabLayout.this.f15837b.setCurrentItem(indexOfChild);
                }
                if (SlidingTabLayout.this.f15835V == null) {
                    return;
                }
                SlidingTabLayout.this.f15835V.m13309b(indexOfChild);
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
        this.f15843h = new Rect();
        this.f15844i = new Rect();
        this.f15845j = new GradientDrawable();
        this.f15846k = new Paint(1);
        this.f15847l = new Paint(1);
        this.f15848m = new Paint(1);
        this.f15849n = new Path();
        this.f15850o = 0;
        this.f15833T = new Paint(1);
        this.f15834U = new SparseArray<>();
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f15836a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.f15839d = linearLayout;
        addView(linearLayout);
        m13320m(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f15830Q = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: h */
    private void m13325h(int i, String str, View view) {
        TextView textView = (TextView) view.findViewById(C4281a.f15864b);
        if (textView != null && str != null) {
            textView.setText(str);
        }
        view.setOnClickListener(new View$OnClickListenerC4280a());
        LinearLayout.LayoutParams layoutParams = this.f15852q ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        if (this.f15853r > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) this.f15853r, -1);
        }
        this.f15839d.addView(view, i, layoutParams);
    }

    /* renamed from: i */
    private void m13324i() {
        int i;
        View childAt = this.f15839d.getChildAt(this.f15840e);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f15850o == 0 && this.f15817B) {
            this.f15833T.setTextSize(this.f15824K);
            this.f15832S = ((right - left) - this.f15833T.measureText(((TextView) childAt.findViewById(C4281a.f15864b)).getText().toString())) / 2.0f;
        }
        int i2 = this.f15840e;
        if (i2 < this.f15842g - 1) {
            View childAt2 = this.f15839d.getChildAt(i2 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f = this.f15841f;
            left += (left2 - left) * f;
            right += f * (right2 - right);
            if (this.f15850o == 0 && this.f15817B) {
                this.f15833T.setTextSize(this.f15824K);
                float f2 = this.f15832S;
                this.f15832S = f2 + (this.f15841f * ((((right2 - left2) - this.f15833T.measureText(((TextView) childAt2.findViewById(C4281a.f15864b)).getText().toString())) / 2.0f) - f2));
            }
        }
        Rect rect = this.f15843h;
        int i3 = (int) left;
        rect.left = i3;
        int i4 = (int) right;
        rect.right = i4;
        if (this.f15850o == 0 && this.f15817B) {
            float f3 = this.f15832S;
            rect.left = (int) ((left + f3) - 1.0f);
            rect.right = (int) ((right - f3) - 1.0f);
        }
        Rect rect2 = this.f15844i;
        rect2.left = i3;
        rect2.right = i4;
        if (this.f15856u < 0.0f) {
            return;
        }
        float left3 = childAt.getLeft() + ((childAt.getWidth() - this.f15856u) / 2.0f);
        if (this.f15840e < this.f15842g - 1) {
            left3 += this.f15841f * ((childAt.getWidth() / 2) + (this.f15839d.getChildAt(i + 1).getWidth() / 2));
        }
        Rect rect3 = this.f15843h;
        int i5 = (int) left3;
        rect3.left = i5;
        rect3.right = (int) (i5 + this.f15856u);
    }

    /* renamed from: m */
    private void m13320m(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4283c.f15937n0);
        int i = obtainStyledAttributes.getInt(C4283c.f15961z0, 0);
        this.f15850o = i;
        this.f15854s = obtainStyledAttributes.getColor(C4283c.f15945r0, Color.parseColor(i == 2 ? "#4B6A87" : "#ffffff"));
        int i2 = C4283c.f15951u0;
        int i3 = this.f15850o;
        if (i3 == 1) {
            f = 4.0f;
        } else {
            f = i3 == 2 ? -1 : 2;
        }
        this.f15855t = obtainStyledAttributes.getDimension(i2, m13323j(f));
        this.f15856u = obtainStyledAttributes.getDimension(C4283c.f15872A0, m13323j(this.f15850o == 1 ? 10.0f : -1.0f));
        this.f15857v = obtainStyledAttributes.getDimension(C4283c.f15947s0, m13323j(this.f15850o == 2 ? -1.0f : 0.0f));
        this.f15858w = obtainStyledAttributes.getDimension(C4283c.f15955w0, m13323j(0.0f));
        float f2 = 7.0f;
        this.f15859x = obtainStyledAttributes.getDimension(C4283c.f15959y0, m13323j(this.f15850o == 2 ? 7.0f : 0.0f));
        this.f15860y = obtainStyledAttributes.getDimension(C4283c.f15957x0, m13323j(0.0f));
        int i4 = C4283c.f15953v0;
        if (this.f15850o != 2) {
            f2 = 0.0f;
        }
        this.f15861z = obtainStyledAttributes.getDimension(i4, m13323j(f2));
        this.f15816A = obtainStyledAttributes.getInt(C4283c.f15949t0, 80);
        this.f15817B = obtainStyledAttributes.getBoolean(C4283c.f15874B0, false);
        this.f15818C = obtainStyledAttributes.getColor(C4283c.f15892K0, Color.parseColor("#ffffff"));
        this.f15819D = obtainStyledAttributes.getDimension(C4283c.f15896M0, m13323j(0.0f));
        this.f15820G = obtainStyledAttributes.getInt(C4283c.f15894L0, 80);
        this.f15821H = obtainStyledAttributes.getColor(C4283c.f15939o0, Color.parseColor("#ffffff"));
        this.f15822I = obtainStyledAttributes.getDimension(C4283c.f15943q0, m13323j(0.0f));
        this.f15823J = obtainStyledAttributes.getDimension(C4283c.f15941p0, m13323j(12.0f));
        this.f15824K = obtainStyledAttributes.getDimension(C4283c.f15890J0, m13316q(14.0f));
        this.f15825L = obtainStyledAttributes.getColor(C4283c.f15886H0, Color.parseColor("#ffffff"));
        this.f15826M = obtainStyledAttributes.getColor(C4283c.f15888I0, Color.parseColor("#AAffffff"));
        this.f15827N = obtainStyledAttributes.getInt(C4283c.f15884G0, 0);
        this.f15828O = obtainStyledAttributes.getBoolean(C4283c.f15882F0, false);
        this.f15852q = obtainStyledAttributes.getBoolean(C4283c.f15878D0, false);
        float dimension = obtainStyledAttributes.getDimension(C4283c.f15880E0, m13323j(-1.0f));
        this.f15853r = dimension;
        this.f15851p = obtainStyledAttributes.getDimension(C4283c.f15876C0, (this.f15852q || dimension > 0.0f) ? m13323j(0.0f) : m13323j(20.0f));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: n */
    private void m13319n() {
        if (this.f15842g <= 0) {
            return;
        }
        int width = (int) (this.f15841f * this.f15839d.getChildAt(this.f15840e).getWidth());
        int left = this.f15839d.getChildAt(this.f15840e).getLeft() + width;
        if (this.f15840e > 0 || width > 0) {
            int width2 = left - ((getWidth() / 2) - getPaddingLeft());
            m13324i();
            Rect rect = this.f15844i;
            left = width2 + ((rect.right - rect.left) / 2);
        }
        if (left == this.f15829P) {
            return;
        }
        this.f15829P = left;
        scrollTo(left, 0);
    }

    /* renamed from: r */
    private void m13315r(int i) {
        int i2 = 0;
        while (i2 < this.f15842g) {
            View childAt = this.f15839d.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C4281a.f15864b);
            if (textView != null) {
                textView.setTextColor(z ? this.f15825L : this.f15826M);
                if (this.f15827N == 1) {
                    textView.getPaint().setFakeBoldText(z);
                }
            }
            i2++;
        }
    }

    /* renamed from: s */
    private void m13314s() {
        int i = 0;
        while (i < this.f15842g) {
            TextView textView = (TextView) this.f15839d.getChildAt(i).findViewById(C4281a.f15864b);
            if (textView != null) {
                textView.setTextColor(i == this.f15840e ? this.f15825L : this.f15826M);
                textView.setTextSize(0, this.f15824K);
                float f = this.f15851p;
                textView.setPadding((int) f, 0, (int) f, 0);
                if (this.f15828O) {
                    textView.setText(textView.getText().toString().toUpperCase());
                }
                int i2 = this.f15827N;
                if (i2 == 2) {
                    textView.getPaint().setFakeBoldText(true);
                } else if (i2 == 0) {
                    textView.getPaint().setFakeBoldText(false);
                }
            }
            i++;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: b */
    public void mo5002b(int i, float f, int i2) {
        this.f15840e = i;
        this.f15841f = f;
        m13319n();
        invalidate();
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: c */
    public void mo5001c(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: d */
    public void mo5000d(int i) {
        m13315r(i);
    }

    public int getCurrentTab() {
        return this.f15840e;
    }

    public int getDividerColor() {
        return this.f15821H;
    }

    public float getDividerPadding() {
        return this.f15823J;
    }

    public float getDividerWidth() {
        return this.f15822I;
    }

    public int getIndicatorColor() {
        return this.f15854s;
    }

    public float getIndicatorCornerRadius() {
        return this.f15857v;
    }

    public float getIndicatorHeight() {
        return this.f15855t;
    }

    public float getIndicatorMarginBottom() {
        return this.f15861z;
    }

    public float getIndicatorMarginLeft() {
        return this.f15858w;
    }

    public float getIndicatorMarginRight() {
        return this.f15860y;
    }

    public float getIndicatorMarginTop() {
        return this.f15859x;
    }

    public int getIndicatorStyle() {
        return this.f15850o;
    }

    public float getIndicatorWidth() {
        return this.f15856u;
    }

    public int getTabCount() {
        return this.f15842g;
    }

    public float getTabPadding() {
        return this.f15851p;
    }

    public float getTabWidth() {
        return this.f15853r;
    }

    public int getTextBold() {
        return this.f15827N;
    }

    public int getTextSelectColor() {
        return this.f15825L;
    }

    public int getTextUnselectColor() {
        return this.f15826M;
    }

    public float getTextsize() {
        return this.f15824K;
    }

    public int getUnderlineColor() {
        return this.f15818C;
    }

    public float getUnderlineHeight() {
        return this.f15819D;
    }

    /* renamed from: j */
    protected int m13323j(float f) {
        return (int) ((f * this.f15836a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: k */
    public TextView m13322k(int i) {
        return (TextView) this.f15839d.getChildAt(i).findViewById(C4281a.f15864b);
    }

    /* renamed from: l */
    public void m13321l() {
        this.f15839d.removeAllViews();
        ArrayList<String> arrayList = this.f15838c;
        this.f15842g = arrayList == null ? this.f15837b.getAdapter().mo4974e() : arrayList.size();
        for (int i = 0; i < this.f15842g; i++) {
            View inflate = View.inflate(this.f15836a, C4282b.f15865a, null);
            ArrayList<String> arrayList2 = this.f15838c;
            m13325h(i, (arrayList2 == null ? this.f15837b.getAdapter().mo5493g(i) : arrayList2.get(i)).toString(), inflate);
        }
        m13314s();
    }

    /* renamed from: o */
    public void m13318o(int i, boolean z) {
        this.f15840e = i;
        this.f15837b.setCurrentItem(i, z);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Rect rect;
        float f;
        float width;
        float f2;
        super.onDraw(canvas);
        if (isInEditMode() || this.f15842g <= 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        float f3 = this.f15822I;
        if (f3 > 0.0f) {
            this.f15847l.setStrokeWidth(f3);
            this.f15847l.setColor(this.f15821H);
            for (int i = 0; i < this.f15842g - 1; i++) {
                View childAt = this.f15839d.getChildAt(i);
                canvas.drawLine(childAt.getRight() + paddingLeft, this.f15823J, childAt.getRight() + paddingLeft, height - this.f15823J, this.f15847l);
            }
        }
        if (this.f15819D > 0.0f) {
            this.f15846k.setColor(this.f15818C);
            float f4 = paddingLeft;
            if (this.f15820G == 80) {
                f2 = height;
                f = f2 - this.f15819D;
                width = this.f15839d.getWidth() + paddingLeft;
            } else {
                f = 0.0f;
                width = this.f15839d.getWidth() + paddingLeft;
                f2 = this.f15819D;
            }
            canvas.drawRect(f4, f, width, f2, this.f15846k);
        }
        m13324i();
        int i2 = this.f15850o;
        if (i2 == 1) {
            if (this.f15855t <= 0.0f) {
                return;
            }
            this.f15848m.setColor(this.f15854s);
            this.f15849n.reset();
            float f5 = height;
            this.f15849n.moveTo(this.f15843h.left + paddingLeft, f5);
            Path path = this.f15849n;
            Rect rect2 = this.f15843h;
            path.lineTo((rect2.left / 2) + paddingLeft + (rect2.right / 2), f5 - this.f15855t);
            this.f15849n.lineTo(paddingLeft + this.f15843h.right, f5);
            this.f15849n.close();
            canvas.drawPath(this.f15849n, this.f15848m);
            return;
        }
        if (i2 == 2) {
            if (this.f15855t < 0.0f) {
                this.f15855t = (height - this.f15859x) - this.f15861z;
            }
            float f6 = this.f15855t;
            if (f6 <= 0.0f) {
                return;
            }
            float f7 = this.f15857v;
            if (f7 < 0.0f || f7 > f6 / 2.0f) {
                this.f15857v = f6 / 2.0f;
            }
            this.f15845j.setColor(this.f15854s);
            GradientDrawable gradientDrawable = this.f15845j;
            int i3 = ((int) this.f15858w) + paddingLeft + this.f15843h.left;
            float f8 = this.f15859x;
            gradientDrawable.setBounds(i3, (int) f8, (int) ((paddingLeft + rect.right) - this.f15860y), (int) (f8 + this.f15855t));
        } else if (this.f15855t <= 0.0f) {
            return;
        } else {
            this.f15845j.setColor(this.f15854s);
            if (this.f15816A == 80) {
                GradientDrawable gradientDrawable2 = this.f15845j;
                Rect rect3 = this.f15843h;
                float f9 = this.f15861z;
                gradientDrawable2.setBounds(((int) this.f15858w) + paddingLeft + rect3.left, (height - ((int) this.f15855t)) - ((int) f9), (paddingLeft + rect3.right) - ((int) this.f15860y), height - ((int) f9));
            } else {
                GradientDrawable gradientDrawable3 = this.f15845j;
                Rect rect4 = this.f15843h;
                int i4 = ((int) this.f15858w) + paddingLeft + rect4.left;
                float f10 = this.f15859x;
                gradientDrawable3.setBounds(i4, (int) f10, (paddingLeft + rect4.right) - ((int) this.f15860y), ((int) this.f15855t) + ((int) f10));
            }
        }
        this.f15845j.setCornerRadius(this.f15857v);
        this.f15845j.draw(canvas);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f15840e = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f15840e != 0 && this.f15839d.getChildCount() > 0) {
                m13315r(this.f15840e);
                m13319n();
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f15840e);
        return bundle;
    }

    /* renamed from: p */
    public void m13317p(ViewPager viewPager, String[] strArr) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        }
        if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be EMPTY !");
        }
        if (strArr.length != viewPager.getAdapter().mo4974e()) {
            throw new IllegalStateException("Titles length must be the same as the page count !");
        }
        this.f15837b = viewPager;
        ArrayList<String> arrayList = new ArrayList<>();
        this.f15838c = arrayList;
        Collections.addAll(arrayList, strArr);
        this.f15837b.removeOnPageChangeListener(this);
        this.f15837b.addOnPageChangeListener(this);
        m13321l();
    }

    /* renamed from: q */
    protected int m13316q(float f) {
        return (int) ((f * this.f15836a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public void setCurrentTab(int i) {
        this.f15840e = i;
        this.f15837b.setCurrentItem(i);
    }

    public void setDividerColor(int i) {
        this.f15821H = i;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f15823J = m13323j(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f15822I = m13323j(f);
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.f15854s = i;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f15857v = m13323j(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.f15816A = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f15855t = m13323j(f);
        invalidate();
    }

    public void setIndicatorStyle(int i) {
        this.f15850o = i;
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.f15856u = m13323j(f);
        invalidate();
    }

    public void setIndicatorWidthEqualTitle(boolean z) {
        this.f15817B = z;
        invalidate();
    }

    public void setOnTabSelectListener(AbstractC4285b abstractC4285b) {
        this.f15835V = abstractC4285b;
    }

    public void setSnapOnTabClick(boolean z) {
        this.f15831R = z;
    }

    public void setTabPadding(float f) {
        this.f15851p = m13323j(f);
        m13314s();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f15852q = z;
        m13314s();
    }

    public void setTabWidth(float f) {
        this.f15853r = m13323j(f);
        m13314s();
    }

    public void setTextAllCaps(boolean z) {
        this.f15828O = z;
        m13314s();
    }

    public void setTextBold(int i) {
        this.f15827N = i;
        m13314s();
    }

    public void setTextSelectColor(int i) {
        this.f15825L = i;
        m13314s();
    }

    public void setTextUnselectColor(int i) {
        this.f15826M = i;
        m13314s();
    }

    public void setTextsize(float f) {
        this.f15824K = m13316q(f);
        m13314s();
    }

    public void setUnderlineColor(int i) {
        this.f15818C = i;
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.f15820G = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.f15819D = m13323j(f);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        }
        this.f15837b = viewPager;
        viewPager.removeOnPageChangeListener(this);
        this.f15837b.addOnPageChangeListener(this);
        m13321l();
    }
}
