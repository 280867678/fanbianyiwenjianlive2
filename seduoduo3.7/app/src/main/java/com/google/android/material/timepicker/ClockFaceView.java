package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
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
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.C3162R;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.timepicker.ClockHandView;
import com.lody.virtual.remote.InstalledAppInfo;
import java.util.Arrays;

/* loaded from: classes.dex */
public class ClockFaceView extends RadialViewGroup implements ClockHandView.OnRotateListener {

    /* renamed from: B */
    public final ClockHandView f23892B;

    /* renamed from: C */
    public final Rect f23893C;

    /* renamed from: D */
    public final RectF f23894D;

    /* renamed from: E */
    public final SparseArray<TextView> f23895E;

    /* renamed from: F */
    public final AccessibilityDelegateCompat f23896F;

    /* renamed from: G */
    public final int[] f23897G;

    /* renamed from: H */
    public final float[] f23898H;

    /* renamed from: I */
    public final int f23899I;

    /* renamed from: J */
    public final int f23900J;

    /* renamed from: K */
    public final int f23901K;

    /* renamed from: L */
    public final int f23902L;

    /* renamed from: M */
    public String[] f23903M;

    /* renamed from: N */
    public float f23904N;

    /* renamed from: O */
    public final ColorStateList f23905O;

    public ClockFaceView(@NonNull Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    /* renamed from: d */
    public void mo19475d(int i) {
        if (i != m19473f()) {
            super.mo19475d(i);
            this.f23892B.m19499a(m19473f());
        }
    }

    /* renamed from: e */
    public final void m19507e(@StringRes int i) {
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = this.f23895E.size();
        for (int i2 = 0; i2 < Math.max(this.f23903M.length, size); i2++) {
            TextView textView = this.f23895E.get(i2);
            if (i2 >= this.f23903M.length) {
                removeView(textView);
                this.f23895E.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(C3162R.C3168layout.material_clockface_textview, (ViewGroup) this, false);
                    this.f23895E.put(i2, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.f23903M[i2]);
                textView.setTag(C3162R.C3166id.material_value_index, Integer.valueOf(i2));
                ViewCompat.m39642a(textView, this.f23896F);
                textView.setTextColor(this.f23905O);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.f23903M[i2]));
                }
            }
        }
    }

    /* renamed from: i */
    public final void m19506i() {
        RectF a = this.f23892B.m19504a();
        for (int i = 0; i < this.f23895E.size(); i++) {
            TextView textView = this.f23895E.get(i);
            if (textView != null) {
                textView.getDrawingRect(this.f23893C);
                this.f23893C.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, this.f23893C);
                this.f23894D.set(this.f23893C);
                textView.getPaint().setShader(m19512a(a, this.f23894D));
                textView.invalidate();
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.m39424a(accessibilityNodeInfo).m39418a(AccessibilityNodeInfoCompat.CollectionInfoCompat.m39343a(1, this.f23903M.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m19506i();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int a = (int) (this.f23902L / m19513a(this.f23900J / displayMetrics.heightPixels, this.f23901K / displayMetrics.widthPixels, 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(a, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
        setMeasuredDimension(a, a);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.materialClockStyle);
    }

    /* renamed from: a */
    public void m19510a(String[] strArr, @StringRes int i) {
        this.f23903M = strArr;
        m19507e(i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23893C = new Rect();
        this.f23894D = new RectF();
        this.f23895E = new SparseArray<>();
        this.f23898H = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3162R.styleable.ClockFaceView, i, C3162R.C3169style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        this.f23905O = MaterialResources.m20256a(context, obtainStyledAttributes, C3162R.styleable.ClockFaceView_clockNumberTextColor);
        LayoutInflater.from(context).inflate(C3162R.C3168layout.material_clockface_view, (ViewGroup) this, true);
        this.f23892B = (ClockHandView) findViewById(C3162R.C3166id.material_clock_hand);
        this.f23899I = resources.getDimensionPixelSize(C3162R.dimen.material_clock_hand_padding);
        ColorStateList colorStateList = this.f23905O;
        int colorForState = colorStateList.getColorForState(new int[]{16842913}, colorStateList.getDefaultColor());
        this.f23897G = new int[]{colorForState, colorForState, this.f23905O.getDefaultColor()};
        this.f23892B.m19496a(this);
        int defaultColor = AppCompatResources.m42476b(context, C3162R.C3164color.material_timepicker_clockface).getDefaultColor();
        ColorStateList a = MaterialResources.m20256a(context, obtainStyledAttributes, C3162R.styleable.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(a != null ? a.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.google.android.material.timepicker.ClockFaceView.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (!ClockFaceView.this.isShown()) {
                    return true;
                }
                ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
                ClockFaceView.this.mo19475d(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f23892B.m19490c()) - ClockFaceView.this.f23899I);
                return true;
            }
        });
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f23896F = new AccessibilityDelegateCompat() { // from class: com.google.android.material.timepicker.ClockFaceView.2
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* renamed from: a */
            public void mo19505a(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo19505a(view, accessibilityNodeInfoCompat);
                int intValue = ((Integer) view.getTag(C3162R.C3166id.material_value_index)).intValue();
                if (intValue > 0) {
                    accessibilityNodeInfoCompat.m39379h((View) ClockFaceView.this.f23895E.get(intValue - 1));
                }
                accessibilityNodeInfoCompat.m39408b(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m39342a(0, 1, intValue, 1, false, view.isSelected()));
            }
        };
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        m19510a(strArr, 0);
        this.f23900J = resources.getDimensionPixelSize(C3162R.dimen.material_time_picker_minimum_screen_height);
        this.f23901K = resources.getDimensionPixelSize(C3162R.dimen.material_time_picker_minimum_screen_width);
        this.f23902L = resources.getDimensionPixelSize(C3162R.dimen.material_clock_size);
    }

    /* renamed from: a */
    public final RadialGradient m19512a(RectF rectF, RectF rectF2) {
        if (!RectF.intersects(rectF, rectF2)) {
            return null;
        }
        return new RadialGradient(rectF.centerX() - this.f23894D.left, rectF.centerY() - this.f23894D.top, rectF.width() * 0.5f, this.f23897G, this.f23898H, Shader.TileMode.CLAMP);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.OnRotateListener
    /* renamed from: a */
    public void mo19460a(float f, boolean z) {
        if (Math.abs(this.f23904N - f) > 0.001f) {
            this.f23904N = f;
            m19506i();
        }
    }

    /* renamed from: a */
    public static float m19513a(float f, float f2, float f3) {
        return Math.max(Math.max(f, f2), f3);
    }
}
