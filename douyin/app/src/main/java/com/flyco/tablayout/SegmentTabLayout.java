package com.flyco.tablayout;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.flyco.tablayout.widget.MsgView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class SegmentTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {
    private static final int h1 = 0;
    private static final int i1 = 1;
    private static final int j1 = 2;
    private float A0;
    private int B0;
    private float C0;
    private float D0;
    private float E0;
    private float F0;
    private float G0;
    private float H0;
    private long I0;
    private boolean J0;
    private boolean K0;
    private int L0;
    private float M0;
    private float N0;
    private float O0;
    private int P0;
    private int Q0;
    private int R0;
    private boolean S0;
    private int T0;
    private int U0;
    private float V0;
    private int W0;
    private ValueAnimator X0;
    private OvershootInterpolator Y0;
    private com.flyco.tablayout.c.a Z0;
    private float[] a1;
    private boolean b1;
    private Paint c1;
    private SparseArray<Boolean> d1;
    private com.flyco.tablayout.b.b e1;
    private b f1;
    private b g1;
    private Context o0;
    private String[] p0;
    private LinearLayout q0;
    private int r0;
    private int s0;
    private int t0;
    private Rect u0;
    private GradientDrawable v0;
    private GradientDrawable w0;
    private Paint x0;
    private float y0;
    private boolean z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (SegmentTabLayout.this.r0 != intValue) {
                SegmentTabLayout.this.setCurrentTab(intValue);
                if (SegmentTabLayout.this.e1 != null) {
                    SegmentTabLayout.this.e1.b(intValue);
                }
            } else if (SegmentTabLayout.this.e1 != null) {
                SegmentTabLayout.this.e1.a(intValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public float f4394a;

        /* renamed from: b  reason: collision with root package name */
        public float f4395b;

        b() {
        }
    }

    /* loaded from: classes.dex */
    class c implements TypeEvaluator<b> {
        c() {
        }

        /* renamed from: a */
        public b evaluate(float f, b bVar, b bVar2) {
            float f2 = bVar.f4394a;
            float f3 = bVar.f4395b;
            float f4 = f3 + (f * (bVar2.f4395b - f3));
            b bVar3 = new b();
            bVar3.f4394a = f2 + ((bVar2.f4394a - f2) * f);
            bVar3.f4395b = f4;
            return bVar3;
        }
    }

    public SegmentTabLayout(Context context) {
        this(context, null, 0);
    }

    private void f() {
        View childAt = this.q0.getChildAt(this.r0);
        Rect rect = this.u0;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (!this.J0) {
            int i = this.r0;
            if (i == 0) {
                float[] fArr = this.a1;
                float f = this.D0;
                fArr[0] = f;
                fArr[1] = f;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = f;
                fArr[7] = f;
            } else if (i == this.t0 - 1) {
                float[] fArr2 = this.a1;
                fArr2[0] = 0.0f;
                fArr2[1] = 0.0f;
                float f2 = this.D0;
                fArr2[2] = f2;
                fArr2[3] = f2;
                fArr2[4] = f2;
                fArr2[5] = f2;
                fArr2[6] = 0.0f;
                fArr2[7] = 0.0f;
            } else {
                float[] fArr3 = this.a1;
                fArr3[0] = 0.0f;
                fArr3[1] = 0.0f;
                fArr3[2] = 0.0f;
                fArr3[3] = 0.0f;
                fArr3[4] = 0.0f;
                fArr3[5] = 0.0f;
                fArr3[6] = 0.0f;
                fArr3[7] = 0.0f;
            }
        } else {
            float[] fArr4 = this.a1;
            float f3 = this.D0;
            fArr4[0] = f3;
            fArr4[1] = f3;
            fArr4[2] = f3;
            fArr4[3] = f3;
            fArr4[4] = f3;
            fArr4[5] = f3;
            fArr4[6] = f3;
            fArr4[7] = f3;
        }
    }

    private void g() {
        View childAt = this.q0.getChildAt(this.r0);
        this.f1.f4394a = childAt.getLeft();
        this.f1.f4395b = childAt.getRight();
        View childAt2 = this.q0.getChildAt(this.s0);
        this.g1.f4394a = childAt2.getLeft();
        this.g1.f4395b = childAt2.getRight();
        b bVar = this.g1;
        float f = bVar.f4394a;
        b bVar2 = this.f1;
        if (f == bVar2.f4394a && bVar.f4395b == bVar2.f4395b) {
            invalidate();
            return;
        }
        this.X0.setObjectValues(this.g1, this.f1);
        if (this.K0) {
            this.X0.setInterpolator(this.Y0);
        }
        if (this.I0 < 0) {
            this.I0 = this.K0 ? 500L : 250L;
        }
        this.X0.setDuration(this.I0);
        this.X0.start();
    }

    private void h() {
        int i = 0;
        while (i < this.t0) {
            View childAt = this.q0.getChildAt(i);
            float f = this.y0;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(R.id.tv_tab_title);
            textView.setTextColor(i == this.r0 ? this.P0 : this.Q0);
            textView.setTextSize(0, this.O0);
            if (this.S0) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.R0;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            i++;
        }
    }

    public boolean c() {
        return this.z0;
    }

    public boolean d() {
        return this.S0;
    }

    public void e() {
        this.q0.removeAllViews();
        this.t0 = this.p0.length;
        for (int i = 0; i < this.t0; i++) {
            View inflate = View.inflate(this.o0, R.layout.layout_tab_segment, null);
            inflate.setTag(Integer.valueOf(i));
            a(i, inflate);
        }
        h();
    }

    public int getCurrentTab() {
        return this.r0;
    }

    public int getDividerColor() {
        return this.L0;
    }

    public float getDividerPadding() {
        return this.N0;
    }

    public float getDividerWidth() {
        return this.M0;
    }

    public long getIndicatorAnimDuration() {
        return this.I0;
    }

    public int getIndicatorColor() {
        return this.B0;
    }

    public float getIndicatorCornerRadius() {
        return this.D0;
    }

    public float getIndicatorHeight() {
        return this.C0;
    }

    public float getIndicatorMarginBottom() {
        return this.H0;
    }

    public float getIndicatorMarginLeft() {
        return this.E0;
    }

    public float getIndicatorMarginRight() {
        return this.G0;
    }

    public float getIndicatorMarginTop() {
        return this.F0;
    }

    public int getTabCount() {
        return this.t0;
    }

    public float getTabPadding() {
        return this.y0;
    }

    public float getTabWidth() {
        return this.A0;
    }

    public int getTextBold() {
        return this.R0;
    }

    public int getTextSelectColor() {
        return this.P0;
    }

    public int getTextUnselectColor() {
        return this.Q0;
    }

    public float getTextsize() {
        return this.O0;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        b bVar = (b) valueAnimator.getAnimatedValue();
        Rect rect = this.u0;
        rect.left = (int) bVar.f4394a;
        rect.right = (int) bVar.f4395b;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.t0 > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            if (this.C0 < 0.0f) {
                this.C0 = (height - this.F0) - this.H0;
            }
            float f = this.D0;
            if (f < 0.0f || f > this.C0 / 2.0f) {
                this.D0 = this.C0 / 2.0f;
            }
            this.w0.setColor(this.T0);
            this.w0.setStroke((int) this.V0, this.U0);
            this.w0.setCornerRadius(this.D0);
            this.w0.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.w0.draw(canvas);
            if (!this.J0) {
                float f2 = this.M0;
                if (f2 > 0.0f) {
                    this.x0.setStrokeWidth(f2);
                    this.x0.setColor(this.L0);
                    for (int i = 0; i < this.t0 - 1; i++) {
                        View childAt = this.q0.getChildAt(i);
                        canvas.drawLine(childAt.getRight() + paddingLeft, this.N0, childAt.getRight() + paddingLeft, height - this.N0, this.x0);
                    }
                }
            }
            if (!this.J0) {
                f();
            } else if (this.b1) {
                this.b1 = false;
                f();
            }
            this.v0.setColor(this.B0);
            GradientDrawable gradientDrawable = this.v0;
            Rect rect = this.u0;
            int i2 = ((int) this.E0) + paddingLeft + rect.left;
            float f3 = this.F0;
            gradientDrawable.setBounds(i2, (int) f3, (int) ((paddingLeft + rect.right) - this.G0), (int) (f3 + this.C0));
            this.v0.setCornerRadii(this.a1);
            this.v0.draw(canvas);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.r0 = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.r0 != 0 && this.q0.getChildCount() > 0) {
                e(this.r0);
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
        e(i);
        com.flyco.tablayout.c.a aVar = this.Z0;
        if (aVar != null) {
            aVar.a(i);
        }
        if (this.J0) {
            g();
        } else {
            invalidate();
        }
    }

    public void setDividerColor(int i) {
        this.L0 = i;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.N0 = a(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.M0 = a(f);
        invalidate();
    }

    public void setIndicatorAnimDuration(long j) {
        this.I0 = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.J0 = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.K0 = z;
    }

    public void setIndicatorColor(int i) {
        this.B0 = i;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.D0 = a(f);
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.C0 = a(f);
        invalidate();
    }

    public void setOnTabSelectListener(com.flyco.tablayout.b.b bVar) {
        this.e1 = bVar;
    }

    public void setTabData(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be NULL or EMPTY !");
        }
        this.p0 = strArr;
        e();
    }

    public void setTabPadding(float f) {
        this.y0 = a(f);
        h();
    }

    public void setTabSpaceEqual(boolean z) {
        this.z0 = z;
        h();
    }

    public void setTabWidth(float f) {
        this.A0 = a(f);
        h();
    }

    public void setTextAllCaps(boolean z) {
        this.S0 = z;
        h();
    }

    public void setTextBold(int i) {
        this.R0 = i;
        h();
    }

    public void setTextSelectColor(int i) {
        this.P0 = i;
        h();
    }

    public void setTextUnselectColor(int i) {
        this.Q0 = i;
        h();
    }

    public void setTextsize(float f) {
        this.O0 = b(f);
        h();
    }

    public SegmentTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SegmentTabLayout);
        this.B0 = obtainStyledAttributes.getColor(R.styleable.SegmentTabLayout_tl_indicator_color, Color.parseColor("#222831"));
        this.C0 = obtainStyledAttributes.getDimension(R.styleable.SegmentTabLayout_tl_indicator_height, -1.0f);
        this.D0 = obtainStyledAttributes.getDimension(R.styleable.SegmentTabLayout_tl_indicator_corner_radius, -1.0f);
        this.E0 = obtainStyledAttributes.getDimension(R.styleable.SegmentTabLayout_tl_indicator_margin_left, a(0.0f));
        this.F0 = obtainStyledAttributes.getDimension(R.styleable.SegmentTabLayout_tl_indicator_margin_top, 0.0f);
        this.G0 = obtainStyledAttributes.getDimension(R.styleable.SegmentTabLayout_tl_indicator_margin_right, a(0.0f));
        this.H0 = obtainStyledAttributes.getDimension(R.styleable.SegmentTabLayout_tl_indicator_margin_bottom, 0.0f);
        this.J0 = obtainStyledAttributes.getBoolean(R.styleable.SegmentTabLayout_tl_indicator_anim_enable, false);
        this.K0 = obtainStyledAttributes.getBoolean(R.styleable.SegmentTabLayout_tl_indicator_bounce_enable, true);
        this.I0 = obtainStyledAttributes.getInt(R.styleable.SegmentTabLayout_tl_indicator_anim_duration, -1);
        this.L0 = obtainStyledAttributes.getColor(R.styleable.SegmentTabLayout_tl_divider_color, this.B0);
        this.M0 = obtainStyledAttributes.getDimension(R.styleable.SegmentTabLayout_tl_divider_width, a(1.0f));
        this.N0 = obtainStyledAttributes.getDimension(R.styleable.SegmentTabLayout_tl_divider_padding, 0.0f);
        this.O0 = obtainStyledAttributes.getDimension(R.styleable.SegmentTabLayout_tl_textsize, b(13.0f));
        this.P0 = obtainStyledAttributes.getColor(R.styleable.SegmentTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
        this.Q0 = obtainStyledAttributes.getColor(R.styleable.SegmentTabLayout_tl_textUnselectColor, this.B0);
        this.R0 = obtainStyledAttributes.getInt(R.styleable.SegmentTabLayout_tl_textBold, 0);
        this.S0 = obtainStyledAttributes.getBoolean(R.styleable.SegmentTabLayout_tl_textAllCaps, false);
        this.z0 = obtainStyledAttributes.getBoolean(R.styleable.SegmentTabLayout_tl_tab_space_equal, true);
        this.A0 = obtainStyledAttributes.getDimension(R.styleable.SegmentTabLayout_tl_tab_width, a(-1.0f));
        this.y0 = obtainStyledAttributes.getDimension(R.styleable.SegmentTabLayout_tl_tab_padding, (this.z0 || this.A0 > 0.0f) ? a(0.0f) : a(10.0f));
        this.T0 = obtainStyledAttributes.getColor(R.styleable.SegmentTabLayout_tl_bar_color, 0);
        this.U0 = obtainStyledAttributes.getColor(R.styleable.SegmentTabLayout_tl_bar_stroke_color, this.B0);
        this.V0 = obtainStyledAttributes.getDimension(R.styleable.SegmentTabLayout_tl_bar_stroke_width, a(1.0f));
        obtainStyledAttributes.recycle();
    }

    public boolean b() {
        return this.K0;
    }

    public void c(int i) {
        int i2 = this.t0;
        if (i >= i2) {
            i = i2 - 1;
        }
        MsgView msgView = (MsgView) this.q0.getChildAt(i).findViewById(R.id.rtv_msg_tip);
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    public void d(int i) {
        int i2 = this.t0;
        if (i >= i2) {
            i = i2 - 1;
        }
        a(i, 0);
    }

    public SegmentTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.u0 = new Rect();
        this.v0 = new GradientDrawable();
        this.w0 = new GradientDrawable();
        this.x0 = new Paint(1);
        this.Y0 = new OvershootInterpolator(0.8f);
        this.a1 = new float[8];
        this.b1 = true;
        this.c1 = new Paint(1);
        this.d1 = new SparseArray<>();
        this.f1 = new b();
        this.g1 = new b();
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
            this.W0 = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        this.X0 = ValueAnimator.ofObject(new c(), this.g1, this.f1);
        this.X0.addUpdateListener(this);
    }

    public TextView b(int i) {
        return (TextView) this.q0.getChildAt(i).findViewById(R.id.tv_tab_title);
    }

    protected int b(float f) {
        return (int) ((f * this.o0.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    private void e(int i) {
        int i2 = 0;
        while (i2 < this.t0) {
            View childAt = this.q0.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(R.id.tv_tab_title);
            textView.setTextColor(z ? this.P0 : this.Q0);
            if (this.R0 == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    public void a(String[] strArr, FragmentActivity fragmentActivity, int i, ArrayList<Fragment> arrayList) {
        this.Z0 = new com.flyco.tablayout.c.a(fragmentActivity.getSupportFragmentManager(), i, arrayList);
        setTabData(strArr);
    }

    private void a(int i, View view) {
        ((TextView) view.findViewById(R.id.tv_tab_title)).setText(this.p0[i]);
        view.setOnClickListener(new a());
        LinearLayout.LayoutParams layoutParams = this.z0 ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.A0;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.q0.addView(view, i, layoutParams);
    }

    public void a(float f, float f2, float f3, float f4) {
        this.E0 = a(f);
        this.F0 = a(f2);
        this.G0 = a(f3);
        this.H0 = a(f4);
        invalidate();
    }

    public boolean a() {
        return this.J0;
    }

    public void a(int i, int i2) {
        int i3 = this.t0;
        if (i >= i3) {
            i = i3 - 1;
        }
        MsgView msgView = (MsgView) this.q0.getChildAt(i).findViewById(R.id.rtv_msg_tip);
        if (msgView != null) {
            com.flyco.tablayout.c.b.b(msgView, i2);
            if (this.d1.get(i) == null || !this.d1.get(i).booleanValue()) {
                a(i, 2.0f, 2.0f);
                this.d1.put(i, true);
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
            this.c1.setTextSize(this.O0);
            this.c1.measureText(((TextView) childAt.findViewById(R.id.tv_tab_title)).getText().toString());
            float descent = this.c1.descent() - this.c1.ascent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) msgView.getLayoutParams();
            marginLayoutParams.leftMargin = a(f);
            int i3 = this.W0;
            marginLayoutParams.topMargin = i3 > 0 ? (((int) (i3 - descent)) / 2) - a(f2) : a(f2);
            msgView.setLayoutParams(marginLayoutParams);
        }
    }

    public MsgView a(int i) {
        int i2 = this.t0;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (MsgView) this.q0.getChildAt(i).findViewById(R.id.rtv_msg_tip);
    }

    protected int a(float f) {
        return (int) ((f * this.o0.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
