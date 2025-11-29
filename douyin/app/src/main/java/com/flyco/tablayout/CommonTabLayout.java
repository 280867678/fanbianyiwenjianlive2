package com.flyco.tablayout;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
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
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.g;
import com.flyco.tablayout.widget.MsgView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class CommonTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {
    private static final int q1 = 0;
    private static final int r1 = 1;
    private static final int s1 = 2;
    private static final int t1 = 0;
    private static final int u1 = 1;
    private static final int v1 = 2;
    private int A0;
    private float B0;
    private boolean C0;
    private float D0;
    private int E0;
    private float F0;
    private float G0;
    private float H0;
    private float I0;
    private float J0;
    private float K0;
    private float L0;
    private long M0;
    private boolean N0;
    private boolean O0;
    private int P0;
    private int Q0;
    private float R0;
    private int S0;
    private int T0;
    private float U0;
    private float V0;
    private float W0;
    private int X0;
    private int Y0;
    private int Z0;
    private boolean a1;
    private boolean b1;
    private int c1;
    private float d1;
    private float e1;
    private float f1;
    private int g1;
    private ValueAnimator h1;
    private OvershootInterpolator i1;
    private com.flyco.tablayout.c.a j1;
    private boolean k1;
    private Paint l1;
    private SparseArray<Boolean> m1;
    private com.flyco.tablayout.b.b n1;
    private Context o0;
    private b o1;
    private ArrayList<com.flyco.tablayout.b.a> p0;
    private b p1;
    private LinearLayout q0;
    private int r0;
    private int s0;
    private int t0;
    private Rect u0;
    private GradientDrawable v0;
    private Paint w0;
    private Paint x0;
    private Paint y0;
    private Path z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (CommonTabLayout.this.r0 != intValue) {
                if (CommonTabLayout.this.n1 != null) {
                    CommonTabLayout.this.n1.b(intValue);
                }
                CommonTabLayout.this.setCurrentTab(intValue);
            } else if (CommonTabLayout.this.n1 != null) {
                CommonTabLayout.this.n1.a(intValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public float f4389a;

        /* renamed from: b  reason: collision with root package name */
        public float f4390b;

        b() {
        }
    }

    /* loaded from: classes.dex */
    class c implements TypeEvaluator<b> {
        c() {
        }

        /* renamed from: a */
        public b evaluate(float f, b bVar, b bVar2) {
            float f2 = bVar.f4389a;
            float f3 = bVar.f4390b;
            float f4 = f3 + (f * (bVar2.f4390b - f3));
            b bVar3 = new b();
            bVar3.f4389a = f2 + ((bVar2.f4389a - f2) * f);
            bVar3.f4390b = f4;
            return bVar3;
        }
    }

    public CommonTabLayout(Context context) {
        this(context, null, 0);
    }

    private void g() {
        View childAt = this.q0.getChildAt(this.r0);
        Rect rect = this.u0;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (this.G0 >= 0.0f) {
            float f = this.G0;
            float left = childAt.getLeft() + ((childAt.getWidth() - f) / 2.0f);
            Rect rect2 = this.u0;
            rect2.left = (int) left;
            rect2.right = (int) (rect2.left + f);
        }
    }

    private void h(int i) {
        int i2 = 0;
        while (i2 < this.t0) {
            View childAt = this.q0.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(R.id.tv_tab_title);
            textView.setTextColor(z ? this.X0 : this.Y0);
            ImageView imageView = (ImageView) childAt.findViewById(R.id.iv_tab_icon);
            com.flyco.tablayout.b.a aVar = this.p0.get(i2);
            imageView.setImageResource(z ? aVar.getTabSelectedIcon() : aVar.getTabUnselectedIcon());
            if (this.Z0 == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    private void i() {
        int i = 0;
        while (i < this.t0) {
            View childAt = this.q0.getChildAt(i);
            float f = this.B0;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(R.id.tv_tab_title);
            textView.setTextColor(i == this.r0 ? this.X0 : this.Y0);
            textView.setTextSize(0, this.W0);
            if (this.a1) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.Z0;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            ImageView imageView = (ImageView) childAt.findViewById(R.id.iv_tab_icon);
            if (this.b1) {
                imageView.setVisibility(0);
                com.flyco.tablayout.b.a aVar = this.p0.get(i);
                imageView.setImageResource(i == this.r0 ? aVar.getTabSelectedIcon() : aVar.getTabUnselectedIcon());
                float f2 = this.d1;
                int i3 = -2;
                int i4 = f2 <= 0.0f ? -2 : (int) f2;
                float f3 = this.e1;
                if (f3 > 0.0f) {
                    i3 = (int) f3;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, i3);
                int i5 = this.c1;
                if (i5 == 3) {
                    layoutParams.rightMargin = (int) this.f1;
                } else if (i5 == 5) {
                    layoutParams.leftMargin = (int) this.f1;
                } else if (i5 == 80) {
                    layoutParams.topMargin = (int) this.f1;
                } else {
                    layoutParams.bottomMargin = (int) this.f1;
                }
                imageView.setLayoutParams(layoutParams);
            } else {
                imageView.setVisibility(8);
            }
            i++;
        }
    }

    public boolean c() {
        return this.O0;
    }

    public boolean d() {
        return this.C0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean e() {
        return this.a1;
    }

    public void f() {
        View view;
        this.q0.removeAllViews();
        this.t0 = this.p0.size();
        for (int i = 0; i < this.t0; i++) {
            int i2 = this.c1;
            if (i2 == 3) {
                view = View.inflate(this.o0, R.layout.layout_tab_left, null);
            } else if (i2 == 5) {
                view = View.inflate(this.o0, R.layout.layout_tab_right, null);
            } else if (i2 == 80) {
                view = View.inflate(this.o0, R.layout.layout_tab_bottom, null);
            } else {
                view = View.inflate(this.o0, R.layout.layout_tab_top, null);
            }
            view.setTag(Integer.valueOf(i));
            a(i, view);
        }
        i();
    }

    public int getCurrentTab() {
        return this.r0;
    }

    public int getDividerColor() {
        return this.T0;
    }

    public float getDividerPadding() {
        return this.V0;
    }

    public float getDividerWidth() {
        return this.U0;
    }

    public int getIconGravity() {
        return this.c1;
    }

    public float getIconHeight() {
        return this.e1;
    }

    public float getIconMargin() {
        return this.f1;
    }

    public float getIconWidth() {
        return this.d1;
    }

    public long getIndicatorAnimDuration() {
        return this.M0;
    }

    public int getIndicatorColor() {
        return this.E0;
    }

    public float getIndicatorCornerRadius() {
        return this.H0;
    }

    public float getIndicatorHeight() {
        return this.F0;
    }

    public float getIndicatorMarginBottom() {
        return this.L0;
    }

    public float getIndicatorMarginLeft() {
        return this.I0;
    }

    public float getIndicatorMarginRight() {
        return this.K0;
    }

    public float getIndicatorMarginTop() {
        return this.J0;
    }

    public int getIndicatorStyle() {
        return this.A0;
    }

    public float getIndicatorWidth() {
        return this.G0;
    }

    public int getTabCount() {
        return this.t0;
    }

    public float getTabPadding() {
        return this.B0;
    }

    public float getTabWidth() {
        return this.D0;
    }

    public int getTextBold() {
        return this.Z0;
    }

    public int getTextSelectColor() {
        return this.X0;
    }

    public int getTextUnselectColor() {
        return this.Y0;
    }

    public float getTextsize() {
        return this.W0;
    }

    public int getUnderlineColor() {
        return this.Q0;
    }

    public float getUnderlineHeight() {
        return this.R0;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        View childAt = this.q0.getChildAt(this.r0);
        b bVar = (b) valueAnimator.getAnimatedValue();
        Rect rect = this.u0;
        float f = bVar.f4389a;
        rect.left = (int) f;
        rect.right = (int) bVar.f4390b;
        if (this.G0 >= 0.0f) {
            float f2 = this.G0;
            float width = f + ((childAt.getWidth() - f2) / 2.0f);
            Rect rect2 = this.u0;
            rect2.left = (int) width;
            rect2.right = (int) (rect2.left + f2);
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Rect rect;
        super.onDraw(canvas);
        if (!isInEditMode() && this.t0 > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            float f = this.U0;
            if (f > 0.0f) {
                this.x0.setStrokeWidth(f);
                this.x0.setColor(this.T0);
                for (int i = 0; i < this.t0 - 1; i++) {
                    View childAt = this.q0.getChildAt(i);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.V0, childAt.getRight() + paddingLeft, height - this.V0, this.x0);
                }
            }
            if (this.R0 > 0.0f) {
                this.w0.setColor(this.Q0);
                if (this.S0 == 80) {
                    float f2 = height;
                    canvas.drawRect(paddingLeft, f2 - this.R0, this.q0.getWidth() + paddingLeft, f2, this.w0);
                } else {
                    canvas.drawRect(paddingLeft, 0.0f, this.q0.getWidth() + paddingLeft, this.R0, this.w0);
                }
            }
            if (!this.N0) {
                g();
            } else if (this.k1) {
                this.k1 = false;
                g();
            }
            int i2 = this.A0;
            if (i2 == 1) {
                if (this.F0 > 0.0f) {
                    this.y0.setColor(this.E0);
                    this.z0.reset();
                    float f3 = height;
                    this.z0.moveTo(this.u0.left + paddingLeft, f3);
                    Path path = this.z0;
                    Rect rect2 = this.u0;
                    path.lineTo((rect2.left / 2) + paddingLeft + (rect2.right / 2), f3 - this.F0);
                    this.z0.lineTo(paddingLeft + this.u0.right, f3);
                    this.z0.close();
                    canvas.drawPath(this.z0, this.y0);
                }
            } else if (i2 == 2) {
                if (this.F0 < 0.0f) {
                    this.F0 = (height - this.J0) - this.L0;
                }
                float f4 = this.F0;
                if (f4 > 0.0f) {
                    float f5 = this.H0;
                    if (f5 < 0.0f || f5 > f4 / 2.0f) {
                        this.H0 = this.F0 / 2.0f;
                    }
                    this.v0.setColor(this.E0);
                    GradientDrawable gradientDrawable = this.v0;
                    int i3 = ((int) this.I0) + paddingLeft + this.u0.left;
                    float f6 = this.J0;
                    gradientDrawable.setBounds(i3, (int) f6, (int) ((paddingLeft + rect.right) - this.K0), (int) (f6 + this.F0));
                    this.v0.setCornerRadius(this.H0);
                    this.v0.draw(canvas);
                }
            } else if (this.F0 > 0.0f) {
                this.v0.setColor(this.E0);
                if (this.P0 == 80) {
                    GradientDrawable gradientDrawable2 = this.v0;
                    Rect rect3 = this.u0;
                    float f7 = this.L0;
                    gradientDrawable2.setBounds(((int) this.I0) + paddingLeft + rect3.left, (height - ((int) this.F0)) - ((int) f7), (paddingLeft + rect3.right) - ((int) this.K0), height - ((int) f7));
                } else {
                    GradientDrawable gradientDrawable3 = this.v0;
                    Rect rect4 = this.u0;
                    int i4 = ((int) this.I0) + paddingLeft + rect4.left;
                    float f8 = this.J0;
                    gradientDrawable3.setBounds(i4, (int) f8, (paddingLeft + rect4.right) - ((int) this.K0), ((int) this.F0) + ((int) f8));
                }
                this.v0.setCornerRadius(this.H0);
                this.v0.draw(canvas);
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.r0 = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.r0 != 0 && this.q0.getChildCount() > 0) {
                h(this.r0);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.r0);
        return bundle;
    }

    public void setCurrentTab(int i) {
        this.s0 = this.r0;
        this.r0 = i;
        h(i);
        com.flyco.tablayout.c.a aVar = this.j1;
        if (aVar != null) {
            aVar.a(i);
        }
        if (this.N0) {
            h();
        } else {
            invalidate();
        }
    }

    public void setDividerColor(int i) {
        this.T0 = i;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.V0 = a(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.U0 = a(f);
        invalidate();
    }

    public void setIconGravity(int i) {
        this.c1 = i;
        f();
    }

    public void setIconHeight(float f) {
        this.e1 = a(f);
        i();
    }

    public void setIconMargin(float f) {
        this.f1 = a(f);
        i();
    }

    public void setIconVisible(boolean z) {
        this.b1 = z;
        i();
    }

    public void setIconWidth(float f) {
        this.d1 = a(f);
        i();
    }

    public void setIndicatorAnimDuration(long j) {
        this.M0 = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.N0 = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.O0 = z;
    }

    public void setIndicatorColor(int i) {
        this.E0 = i;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.H0 = a(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.P0 = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.F0 = a(f);
        invalidate();
    }

    public void setIndicatorStyle(int i) {
        this.A0 = i;
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.G0 = a(f);
        invalidate();
    }

    public void setOnTabSelectListener(com.flyco.tablayout.b.b bVar) {
        this.n1 = bVar;
    }

    public void setTabData(ArrayList<com.flyco.tablayout.b.a> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            throw new IllegalStateException("TabEntitys can not be NULL or EMPTY !");
        }
        this.p0.clear();
        this.p0.addAll(arrayList);
        f();
    }

    public void setTabPadding(float f) {
        this.B0 = a(f);
        i();
    }

    public void setTabSpaceEqual(boolean z) {
        this.C0 = z;
        i();
    }

    public void setTabWidth(float f) {
        this.D0 = a(f);
        i();
    }

    public void setTextAllCaps(boolean z) {
        this.a1 = z;
        i();
    }

    public void setTextBold(int i) {
        this.Z0 = i;
        i();
    }

    public void setTextSelectColor(int i) {
        this.X0 = i;
        i();
    }

    public void setTextUnselectColor(int i) {
        this.Y0 = i;
        i();
    }

    public void setTextsize(float f) {
        this.W0 = b(f);
        i();
    }

    public void setUnderlineColor(int i) {
        this.Q0 = i;
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.S0 = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.R0 = a(f);
        invalidate();
    }

    public CommonTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CommonTabLayout);
        this.A0 = obtainStyledAttributes.getInt(R.styleable.CommonTabLayout_tl_indicator_style, 0);
        this.E0 = obtainStyledAttributes.getColor(R.styleable.CommonTabLayout_tl_indicator_color, Color.parseColor(this.A0 == 2 ? "#4B6A87" : "#ffffff"));
        int i = R.styleable.CommonTabLayout_tl_indicator_height;
        int i2 = this.A0;
        if (i2 == 1) {
            f = 4.0f;
        } else {
            f = i2 == 2 ? -1 : 2;
        }
        this.F0 = obtainStyledAttributes.getDimension(i, a(f));
        this.G0 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_indicator_width, a(this.A0 == 1 ? 10.0f : -1.0f));
        this.H0 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_indicator_corner_radius, a(this.A0 == 2 ? -1.0f : 0.0f));
        this.I0 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_indicator_margin_left, a(0.0f));
        float f2 = 7.0f;
        this.J0 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_indicator_margin_top, a(this.A0 == 2 ? 7.0f : 0.0f));
        this.K0 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_indicator_margin_right, a(0.0f));
        int i3 = R.styleable.CommonTabLayout_tl_indicator_margin_bottom;
        if (this.A0 != 2) {
            f2 = 0.0f;
        }
        this.L0 = obtainStyledAttributes.getDimension(i3, a(f2));
        this.N0 = obtainStyledAttributes.getBoolean(R.styleable.CommonTabLayout_tl_indicator_anim_enable, false);
        this.O0 = obtainStyledAttributes.getBoolean(R.styleable.CommonTabLayout_tl_indicator_bounce_enable, true);
        this.M0 = obtainStyledAttributes.getInt(R.styleable.CommonTabLayout_tl_indicator_anim_duration, -1);
        this.P0 = obtainStyledAttributes.getInt(R.styleable.CommonTabLayout_tl_indicator_gravity, 80);
        this.Q0 = obtainStyledAttributes.getColor(R.styleable.CommonTabLayout_tl_underline_color, Color.parseColor("#ffffff"));
        this.R0 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_underline_height, a(0.0f));
        this.S0 = obtainStyledAttributes.getInt(R.styleable.CommonTabLayout_tl_underline_gravity, 80);
        this.T0 = obtainStyledAttributes.getColor(R.styleable.CommonTabLayout_tl_divider_color, Color.parseColor("#ffffff"));
        this.U0 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_divider_width, a(0.0f));
        this.V0 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_divider_padding, a(12.0f));
        this.W0 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_textsize, b(13.0f));
        this.X0 = obtainStyledAttributes.getColor(R.styleable.CommonTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
        this.Y0 = obtainStyledAttributes.getColor(R.styleable.CommonTabLayout_tl_textUnselectColor, Color.parseColor("#AAffffff"));
        this.Z0 = obtainStyledAttributes.getInt(R.styleable.CommonTabLayout_tl_textBold, 0);
        this.a1 = obtainStyledAttributes.getBoolean(R.styleable.CommonTabLayout_tl_textAllCaps, false);
        this.b1 = obtainStyledAttributes.getBoolean(R.styleable.CommonTabLayout_tl_iconVisible, true);
        this.c1 = obtainStyledAttributes.getInt(R.styleable.CommonTabLayout_tl_iconGravity, 48);
        this.d1 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_iconWidth, a(0.0f));
        this.e1 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_iconHeight, a(0.0f));
        this.f1 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_iconMargin, a(2.5f));
        this.C0 = obtainStyledAttributes.getBoolean(R.styleable.CommonTabLayout_tl_tab_space_equal, true);
        this.D0 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_tab_width, a(-1.0f));
        this.B0 = obtainStyledAttributes.getDimension(R.styleable.CommonTabLayout_tl_tab_padding, (this.C0 || this.D0 > 0.0f) ? a(0.0f) : a(10.0f));
        obtainStyledAttributes.recycle();
    }

    public boolean b() {
        return this.N0;
    }

    public View c(int i) {
        int i2 = this.t0;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (ImageView) this.q0.getChildAt(i).findViewById(R.id.iv_tab_icon);
    }

    public View d(int i) {
        int i2 = this.t0;
        if (i >= i2) {
            i = i2 - 1;
        }
        return this.q0.getChildAt(i);
    }

    public TextView e(int i) {
        return (TextView) this.q0.getChildAt(i).findViewById(R.id.tv_tab_title);
    }

    public CommonTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p0 = new ArrayList<>();
        this.u0 = new Rect();
        this.v0 = new GradientDrawable();
        this.w0 = new Paint(1);
        this.x0 = new Paint(1);
        this.y0 = new Paint(1);
        this.z0 = new Path();
        this.A0 = 0;
        this.i1 = new OvershootInterpolator(1.5f);
        this.k1 = true;
        this.l1 = new Paint(1);
        this.m1 = new SparseArray<>();
        this.o1 = new b();
        this.p1 = new b();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.o0 = context;
        this.q0 = new LinearLayout(context);
        addView(this.q0);
        a(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.g1 = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        this.h1 = ValueAnimator.ofObject(new c(), this.p1, this.o1);
        this.h1.addUpdateListener(this);
    }

    public MsgView b(int i) {
        int i2 = this.t0;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (MsgView) this.q0.getChildAt(i).findViewById(R.id.rtv_msg_tip);
    }

    protected int b(float f) {
        return (int) ((f * this.o0.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    private void h() {
        View childAt = this.q0.getChildAt(this.r0);
        this.o1.f4389a = childAt.getLeft();
        this.o1.f4390b = childAt.getRight();
        View childAt2 = this.q0.getChildAt(this.s0);
        this.p1.f4389a = childAt2.getLeft();
        this.p1.f4390b = childAt2.getRight();
        b bVar = this.p1;
        float f = bVar.f4389a;
        b bVar2 = this.o1;
        if (f == bVar2.f4389a && bVar.f4390b == bVar2.f4390b) {
            invalidate();
            return;
        }
        this.h1.setObjectValues(this.p1, this.o1);
        if (this.O0) {
            this.h1.setInterpolator(this.i1);
        }
        if (this.M0 < 0) {
            this.M0 = this.O0 ? 500L : 250L;
        }
        this.h1.setDuration(this.M0);
        this.h1.start();
    }

    public void g(int i) {
        int i2 = this.t0;
        if (i >= i2) {
            i = i2 - 1;
        }
        a(i, 0);
    }

    public void f(int i) {
        int i2 = this.t0;
        if (i >= i2) {
            i = i2 - 1;
        }
        MsgView msgView = (MsgView) this.q0.getChildAt(i).findViewById(R.id.rtv_msg_tip);
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    public void a(ArrayList<com.flyco.tablayout.b.a> arrayList, FragmentActivity fragmentActivity, int i, ArrayList<Fragment> arrayList2) {
        this.j1 = new com.flyco.tablayout.c.a(fragmentActivity.getSupportFragmentManager(), i, arrayList2);
        setTabData(arrayList);
    }

    public void a(ArrayList<com.flyco.tablayout.b.a> arrayList, g gVar, int i, ArrayList<Fragment> arrayList2) {
        this.j1 = new com.flyco.tablayout.c.a(gVar, i, arrayList2);
        setTabData(arrayList);
    }

    private void a(int i, View view) {
        ((TextView) view.findViewById(R.id.tv_tab_title)).setText(this.p0.get(i).getTabTitle());
        ((ImageView) view.findViewById(R.id.iv_tab_icon)).setImageResource(this.p0.get(i).getTabUnselectedIcon());
        view.setOnClickListener(new a());
        LinearLayout.LayoutParams layoutParams = this.C0 ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.D0;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.q0.addView(view, i, layoutParams);
    }

    public void a(float f, float f2, float f3, float f4) {
        this.I0 = a(f);
        this.J0 = a(f2);
        this.K0 = a(f3);
        this.L0 = a(f4);
        invalidate();
    }

    public boolean a() {
        return this.b1;
    }

    public ImageView a(int i) {
        return (ImageView) this.q0.getChildAt(i).findViewById(R.id.iv_tab_icon);
    }

    public void a(int i, int i2) {
        int i3 = this.t0;
        if (i >= i3) {
            i = i3 - 1;
        }
        MsgView msgView = (MsgView) this.q0.getChildAt(i).findViewById(R.id.rtv_msg_tip);
        if (msgView != null) {
            com.flyco.tablayout.c.b.b(msgView, i2);
            if (this.m1.get(i) == null || !this.m1.get(i).booleanValue()) {
                if (!this.b1) {
                    a(i, 2.0f, 2.0f);
                } else {
                    int i4 = this.c1;
                    a(i, 0.0f, (i4 == 3 || i4 == 5) ? 4.0f : 0.0f);
                }
                this.m1.put(i, true);
            }
        }
    }

    public void a(int i, float f, float f2) {
        int i2 = this.t0;
        if (i >= i2) {
            i = i2 - 1;
        }
        View childAt = this.q0.getChildAt(i);
        MsgView msgView = (MsgView) childAt.findViewById(R.id.rtv_msg_tip);
        if (msgView != null) {
            this.l1.setTextSize(this.W0);
            this.l1.measureText(((TextView) childAt.findViewById(R.id.tv_tab_title)).getText().toString());
            float descent = this.l1.descent() - this.l1.ascent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) msgView.getLayoutParams();
            float f3 = this.e1;
            float f4 = 0.0f;
            if (this.b1) {
                if (f3 <= 0.0f) {
                    f3 = this.o0.getResources().getDrawable(this.p0.get(i).getTabSelectedIcon()).getIntrinsicHeight();
                }
                f4 = this.f1;
            }
            int i3 = this.c1;
            if (i3 == 48 || i3 == 80) {
                marginLayoutParams.leftMargin = a(f);
                int i4 = this.g1;
                marginLayoutParams.topMargin = i4 > 0 ? (((int) (((i4 - descent) - f3) - f4)) / 2) - a(f2) : a(f2);
            } else {
                marginLayoutParams.leftMargin = a(f);
                int i5 = this.g1;
                marginLayoutParams.topMargin = i5 > 0 ? (((int) (i5 - Math.max(descent, f3))) / 2) - a(f2) : a(f2);
            }
            msgView.setLayoutParams(marginLayoutParams);
        }
    }

    protected int a(float f) {
        return (int) ((f * this.o0.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
