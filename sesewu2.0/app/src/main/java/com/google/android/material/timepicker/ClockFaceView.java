package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;

import com.qq.ssw6.R;
import java.util.Arrays;
import tencent.p333k.AppCompatResources;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p776y8.C6975b;
import tencent.p776y8.RadialViewGroup;

/* loaded from: classes.dex */
public class ClockFaceView extends RadialViewGroup implements ClockHandView.AbstractC0448c {

    /* renamed from: B */
    public final int f2563B;

    /* renamed from: C */
    public final int f2564C;

    /* renamed from: D */
    public final int f2565D;

    /* renamed from: O */
    public final int f2566O;

    /* renamed from: P */
    public String[] f2567P;

    /* renamed from: Q */
    public float f2568Q;

    /* renamed from: R */
    public final ColorStateList f2569R;

    /* renamed from: u */
    public final ClockHandView f2570u;

    /* renamed from: x */
    public final SparseArray<TextView> f2573x;

    /* renamed from: y */
    public final AccessibilityDelegateCompat f2574y;

    /* renamed from: z */
    public final int[] f2575z;

    /* renamed from: v */
    public final Rect f2571v = new Rect();

    /* renamed from: w */
    public final RectF f2572w = new RectF();

    /* renamed from: A */
    public final float[] f2562A = {0.0f, 0.9f, 1.0f};

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        SparseArray<TextView> sparseArray = new SparseArray<>();
        this.f2573x = sparseArray;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5582a.f21250l, R.attr.materialClockStyle, 2131755834);
        Resources resources = getResources();
        ColorStateList M = AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 1);
        this.f2569R = M;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f2570u = clockHandView;
        this.f2563B = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = M.getColorForState(new int[]{16842913}, M.getDefaultColor());
        this.f2575z = new int[]{colorForState, colorForState, M.getDefaultColor()};
        clockHandView.f2582f.add(this);
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        int defaultColor = context.getColorStateList(R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList M2 = AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 0);
        setBackgroundColor(M2 != null ? M2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new tencent.p776y8.ClockFaceView(this));
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f2574y = new C6975b(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f2567P = strArr;
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        for (int i = 0; i < Math.max(this.f2567P.length, size); i++) {
            TextView textView = this.f2573x.get(i);
            if (i >= this.f2567P.length) {
                removeView(textView);
                this.f2573x.remove(i);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    this.f2573x.put(i, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.f2567P[i]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i));
                ViewCompat.m6522q(textView, this.f2574y);
                textView.setTextColor(this.f2569R);
            }
        }
        this.f2564C = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f2565D = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f2566O = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.AbstractC0448c
    /* renamed from: a */
    public void mo11654a(float f, boolean z) {
        if (Math.abs(this.f2568Q - f) > 0.001f) {
            this.f2568Q = f;
            m11658t();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) AccessibilityNodeInfoCompat.C4258b.m5036a(1, this.f2567P.length, false, 1).f16872a);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m11658t();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int max = (int) (this.f2566O / Math.max(Math.max(this.f2564C / displayMetrics.heightPixels, this.f2565D / displayMetrics.widthPixels), 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        setMeasuredDimension(max, max);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    /* renamed from: t */
    public final void m11658t() {
        RectF rectF = this.f2570u.f2586j;
        for (int i = 0; i < this.f2573x.size(); i++) {
            TextView textView = this.f2573x.get(i);
            if (textView != null) {
                textView.getDrawingRect(this.f2571v);
                this.f2571v.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, this.f2571v);
                this.f2572w.set(this.f2571v);
                textView.getPaint().setShader(!RectF.intersects(rectF, this.f2572w) ? null : new RadialGradient(rectF.centerX() - this.f2572w.left, rectF.centerY() - this.f2572w.top, 0.5f * rectF.width(), this.f2575z, this.f2562A, Shader.TileMode.CLAMP));
                textView.invalidate();
            }
        }
    }
}
