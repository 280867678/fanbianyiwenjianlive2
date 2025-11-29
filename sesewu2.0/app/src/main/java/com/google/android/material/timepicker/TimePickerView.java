package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.qq.ssw6.R;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p020a0.ConstraintSet;
import tencent.p458o0.ViewCompat;
import tencent.p776y8.C6977e;
import tencent.p776y8.View$OnTouchListenerC6978f;

/* loaded from: classes.dex */
public class TimePickerView extends ConstraintLayout {

    /* renamed from: v */
    public static final /* synthetic */ int f2592v = 0;

    /* renamed from: r */
    public final Chip f2593r;

    /* renamed from: s */
    public final Chip f2594s;

    /* renamed from: t */
    public final MaterialButtonToggleGroup f2595t;

    /* renamed from: u */
    public final View.OnClickListener f2596u;

    /* renamed from: com.google.android.material.timepicker.TimePickerView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0449a implements View.OnClickListener {
        public View$OnClickListenerC0449a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView timePickerView = TimePickerView.this;
            int i = TimePickerView.f2592v;
            Objects.requireNonNull(timePickerView);
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        View$OnClickListenerC0449a aVar = new View$OnClickListenerC0449a();
        this.f2596u = aVar;
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        ClockFaceView clockFaceView = (ClockFaceView) findViewById(R.id.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        this.f2595t = materialButtonToggleGroup;
        materialButtonToggleGroup.f2129d.add(new tencent.p776y8.TimePickerView(this));
        Chip chip = (Chip) findViewById(R.id.material_minute_tv);
        this.f2593r = chip;
        Chip chip2 = (Chip) findViewById(R.id.material_hour_tv);
        this.f2594s = chip2;
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        View$OnTouchListenerC6978f fVar = new View$OnTouchListenerC6978f(this, new GestureDetector(getContext(), new C6977e(this)));
        chip.setOnTouchListener(fVar);
        chip2.setOnTouchListener(fVar);
        chip.setTag(R.id.selection_type, 12);
        chip2.setTag(R.id.selection_type, 10);
        chip.setOnClickListener(aVar);
        chip2.setOnClickListener(aVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m11653s();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            m11653s();
        }
    }

    /* renamed from: s */
    public final void m11653s() {
        if (this.f2595t.getVisibility() == 0) {
            ConstraintSet cVar = new ConstraintSet();
            cVar.m9945d(this);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            char c = getLayoutDirection() == 0 ? (char) 2 : (char) 1;
            if (cVar.f5158c.containsKey(Integer.valueOf((int) R.id.material_clock_display))) {
                ConstraintSet.C0814a aVar = cVar.f5158c.get(Integer.valueOf((int) R.id.material_clock_display));
                switch (c) {
                    case 1:
                        ConstraintSet.C0815b bVar = aVar.f5162d;
                        bVar.f5208i = -1;
                        bVar.f5206h = -1;
                        bVar.f5169D = -1;
                        bVar.f5175J = -1;
                        break;
                    case 2:
                        ConstraintSet.C0815b bVar2 = aVar.f5162d;
                        bVar2.f5212k = -1;
                        bVar2.f5210j = -1;
                        bVar2.f5170E = -1;
                        bVar2.f5177L = -1;
                        break;
                    case 3:
                        ConstraintSet.C0815b bVar3 = aVar.f5162d;
                        bVar3.f5214m = -1;
                        bVar3.f5213l = -1;
                        bVar3.f5171F = -1;
                        bVar3.f5176K = -1;
                        break;
                    case 4:
                        ConstraintSet.C0815b bVar4 = aVar.f5162d;
                        bVar4.f5215n = -1;
                        bVar4.f5216o = -1;
                        bVar4.f5172G = -1;
                        bVar4.f5178M = -1;
                        break;
                    case 5:
                        aVar.f5162d.f5217p = -1;
                        break;
                    case 6:
                        ConstraintSet.C0815b bVar5 = aVar.f5162d;
                        bVar5.f5218q = -1;
                        bVar5.f5219r = -1;
                        bVar5.f5174I = -1;
                        bVar5.f5180O = -1;
                        break;
                    case 7:
                        ConstraintSet.C0815b bVar6 = aVar.f5162d;
                        bVar6.f5220s = -1;
                        bVar6.f5221t = -1;
                        bVar6.f5173H = -1;
                        bVar6.f5179N = -1;
                        break;
                    default:
                        throw new IllegalArgumentException("unknown constraint");
                }
            }
            cVar.m9946c(this, true);
            setConstraintSet(null);
            requestLayout();
        }
    }
}
