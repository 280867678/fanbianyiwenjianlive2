package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Locale;

/* loaded from: classes.dex */
public class TimePickerView extends ConstraintLayout implements TimePickerControls {

    /* renamed from: A */
    public final ClockHandView f23976A;

    /* renamed from: B */
    public final ClockFaceView f23977B;

    /* renamed from: C */
    public final MaterialButtonToggleGroup f23978C;

    /* renamed from: D */
    public final View.OnClickListener f23979D;

    /* renamed from: E */
    public OnPeriodChangeListener f23980E;

    /* renamed from: F */
    public OnSelectionChange f23981F;

    /* renamed from: G */
    public OnDoubleTapListener f23982G;

    /* renamed from: y */
    public final Chip f23983y;

    /* renamed from: z */
    public final Chip f23984z;

    /* loaded from: classes.dex */
    interface OnDoubleTapListener {
        /* renamed from: a */
        void mo19417a();
    }

    /* loaded from: classes.dex */
    interface OnPeriodChangeListener {
        /* renamed from: b */
        void mo19416b(int i);
    }

    /* loaded from: classes.dex */
    interface OnSelectionChange {
        /* renamed from: a */
        void mo19415a(int i);
    }

    public TimePickerView(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public void m19423d(int i) {
        boolean z = true;
        this.f23983y.setChecked(i == 12);
        Chip chip = this.f23984z;
        if (i != 10) {
            z = false;
        }
        chip.setChecked(z);
    }

    /* renamed from: e */
    public final void m19422e() {
        this.f23983y.setTag(C3162R.C3166id.selection_type, 12);
        this.f23984z.setTag(C3162R.C3166id.selection_type, 10);
        this.f23983y.setOnClickListener(this.f23979D);
        this.f23984z.setOnClickListener(this.f23979D);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: f */
    public final void m19421f() {
        final GestureDetector gestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.google.android.material.timepicker.TimePickerView.3
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                boolean onDoubleTap = super.onDoubleTap(motionEvent);
                if (TimePickerView.this.f23982G != null) {
                    TimePickerView.this.f23982G.mo19417a();
                }
                return onDoubleTap;
            }
        });
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.google.android.material.timepicker.TimePickerView.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (((Checkable) view).isChecked()) {
                    return gestureDetector.onTouchEvent(motionEvent);
                }
                return false;
            }
        };
        this.f23983y.setOnTouchListener(onTouchListener);
        this.f23984z.setOnTouchListener(onTouchListener);
    }

    /* renamed from: g */
    public void m19420g() {
        this.f23978C.setVisibility(0);
    }

    /* renamed from: h */
    public final void m19419h() {
        if (this.f23978C.getVisibility() == 0) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.m40476c(this);
            int i = 1;
            if (ViewCompat.m39591r(this) == 0) {
                i = 2;
            }
            constraintSet.m40498a(C3162R.C3166id.material_clock_display, i);
            constraintSet.m40479b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m19419h();
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            m19419h();
        }
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public void m19436a(AccessibilityDelegateCompat accessibilityDelegateCompat) {
        ViewCompat.m39642a(this.f23983y, accessibilityDelegateCompat);
    }

    /* renamed from: b */
    public void m19426b(AccessibilityDelegateCompat accessibilityDelegateCompat) {
        ViewCompat.m39642a(this.f23984z, accessibilityDelegateCompat);
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23979D = new View.OnClickListener() { // from class: com.google.android.material.timepicker.TimePickerView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TimePickerView.this.f23981F != null) {
                    TimePickerView.this.f23981F.mo19415a(((Integer) view.getTag(C3162R.C3166id.selection_type)).intValue());
                }
            }
        };
        LayoutInflater.from(context).inflate(C3162R.C3168layout.material_timepicker, this);
        this.f23977B = (ClockFaceView) findViewById(C3162R.C3166id.material_clock_face);
        this.f23978C = (MaterialButtonToggleGroup) findViewById(C3162R.C3166id.material_clock_period_toggle);
        this.f23978C.m21367a(new MaterialButtonToggleGroup.OnButtonCheckedListener() { // from class: com.google.android.material.timepicker.TimePickerView.2
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.OnButtonCheckedListener
            /* renamed from: a */
            public void mo19418a(MaterialButtonToggleGroup materialButtonToggleGroup, int i2, boolean z) {
                int i3 = i2 == C3162R.C3166id.material_clock_period_pm_button ? 1 : 0;
                if (TimePickerView.this.f23980E != null && z) {
                    TimePickerView.this.f23980E.mo19416b(i3);
                }
            }
        });
        this.f23983y = (Chip) findViewById(C3162R.C3166id.material_minute_tv);
        this.f23984z = (Chip) findViewById(C3162R.C3166id.material_hour_tv);
        this.f23976A = (ClockHandView) findViewById(C3162R.C3166id.material_clock_hand);
        m19421f();
        m19422e();
    }

    /* renamed from: a */
    public void m19428a(String[] strArr, @StringRes int i) {
        this.f23977B.m19510a(strArr, i);
    }

    /* renamed from: b */
    public void m19427b(float f, boolean z) {
        this.f23976A.m19500a(f, z);
    }

    /* renamed from: a */
    public void m19429a(boolean z) {
        this.f23976A.m19494a(z);
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: a */
    public void m19437a(int i, int i2, int i3) {
        this.f23978C.m21371a(i == 1 ? C3162R.C3166id.material_clock_period_pm_button : C3162R.C3166id.material_clock_period_am_button);
        Locale locale = getResources().getConfiguration().locale;
        String format = String.format(locale, "%02d", Integer.valueOf(i3));
        String format2 = String.format(locale, "%02d", Integer.valueOf(i2));
        this.f23983y.setText(format);
        this.f23984z.setText(format2);
    }

    /* renamed from: a */
    public void m19434a(ClockHandView.OnRotateListener onRotateListener) {
        this.f23976A.m19496a(onRotateListener);
    }

    /* renamed from: a */
    public void m19435a(ClockHandView.OnActionUpListener onActionUpListener) {
        this.f23976A.m19497a(onActionUpListener);
    }

    /* renamed from: a */
    public void m19432a(OnPeriodChangeListener onPeriodChangeListener) {
        this.f23980E = onPeriodChangeListener;
    }

    /* renamed from: a */
    public void m19431a(OnSelectionChange onSelectionChange) {
        this.f23981F = onSelectionChange;
    }

    /* renamed from: a */
    public void m19433a(@Nullable OnDoubleTapListener onDoubleTapListener) {
        this.f23982G = onDoubleTapListener;
    }
}
