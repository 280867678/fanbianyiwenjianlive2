package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.C0408c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Locale;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2579h;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class TimePickerView extends ConstraintLayout {

    /* renamed from: A */
    private final ClockFaceView f19745A;

    /* renamed from: B */
    private final MaterialButtonToggleGroup f19746B;

    /* renamed from: C */
    private final View.OnClickListener f19747C;

    /* renamed from: D */
    private AbstractC5126f f19748D;

    /* renamed from: G */
    private AbstractC5127g f19749G;

    /* renamed from: H */
    private AbstractC5125e f19750H;

    /* renamed from: x */
    private final Chip f19751x;

    /* renamed from: y */
    private final Chip f19752y;

    /* renamed from: z */
    private final ClockHandView f19753z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5121a implements View.OnClickListener {
        View$OnClickListenerC5121a() {
            TimePickerView.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TimePickerView.this.f19749G != null) {
                TimePickerView.this.f19749G.mo9437e(((Integer) view.getTag(C2577f.f11066W)).intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$b */
    /* loaded from: classes.dex */
    public class C5122b implements MaterialButtonToggleGroup.AbstractC4805e {
        C5122b() {
            TimePickerView.this = r1;
        }

        @Override // com.google.android.material.button.MaterialButtonToggleGroup.AbstractC4805e
        /* renamed from: a */
        public void mo9429a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
            int i2 = i == C2577f.f11094p ? 1 : 0;
            if (TimePickerView.this.f19748D == null || !z) {
                return;
            }
            TimePickerView.this.f19748D.mo9454d(i2);
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$c */
    /* loaded from: classes.dex */
    public class C5123c extends GestureDetector.SimpleOnGestureListener {
        C5123c() {
            TimePickerView.this = r1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean onDoubleTap = super.onDoubleTap(motionEvent);
            if (TimePickerView.this.f19750H != null) {
                TimePickerView.this.f19750H.mo9475a();
            }
            return onDoubleTap;
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$d */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC5124d implements View.OnTouchListener {

        /* renamed from: a */
        final /* synthetic */ GestureDetector f19757a;

        View$OnTouchListenerC5124d(GestureDetector gestureDetector) {
            TimePickerView.this = r1;
            this.f19757a = gestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f19757a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$e */
    /* loaded from: classes.dex */
    public interface AbstractC5125e {
        /* renamed from: a */
        void mo9475a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$f */
    /* loaded from: classes.dex */
    public interface AbstractC5126f {
        /* renamed from: d */
        void mo9454d(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$g */
    /* loaded from: classes.dex */
    public interface AbstractC5127g {
        /* renamed from: e */
        void mo9437e(int i);
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19747C = new View$OnClickListenerC5121a();
        LayoutInflater.from(context).inflate(C2579h.f11131t, this);
        this.f19745A = (ClockFaceView) findViewById(C2577f.f11091m);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(C2577f.f11095q);
        this.f19746B = materialButtonToggleGroup;
        materialButtonToggleGroup.m11068g(new C5122b());
        this.f19751x = (Chip) findViewById(C2577f.f11100v);
        this.f19752y = (Chip) findViewById(C2577f.f11097s);
        this.f19753z = (ClockHandView) findViewById(C2577f.f11092n);
        m9479P();
        m9481N();
    }

    /* renamed from: N */
    private void m9481N() {
        Chip chip = this.f19751x;
        int i = C2577f.f11066W;
        chip.setTag(i, 12);
        this.f19752y.setTag(i, 10);
        this.f19751x.setOnClickListener(this.f19747C);
        this.f19752y.setOnClickListener(this.f19747C);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: P */
    private void m9479P() {
        View$OnTouchListenerC5124d view$OnTouchListenerC5124d = new View$OnTouchListenerC5124d(new GestureDetector(getContext(), new C5123c()));
        this.f19751x.setOnTouchListener(view$OnTouchListenerC5124d);
        this.f19752y.setOnTouchListener(view$OnTouchListenerC5124d);
    }

    /* renamed from: S */
    private void m9476S() {
        if (this.f19746B.getVisibility() == 0) {
            C0408c c0408c = new C0408c();
            c0408c.m25903j(this);
            int i = 1;
            if (C1158w.m22644B(this) == 0) {
                i = 2;
            }
            c0408c.m25905h(C2577f.f11090l, i);
            c0408c.m25909d(this);
        }
    }

    /* renamed from: D */
    public void m9491D(ClockHandView.AbstractC5116d abstractC5116d) {
        this.f19753z.m9519b(abstractC5116d);
    }

    /* renamed from: E */
    public void m9490E(int i) {
        boolean z = true;
        this.f19751x.setChecked(i == 12);
        Chip chip = this.f19752y;
        if (i != 10) {
            z = false;
        }
        chip.setChecked(z);
    }

    /* renamed from: F */
    public void m9489F(boolean z) {
        this.f19753z.m9511j(z);
    }

    /* renamed from: G */
    public void m9488G(float f, boolean z) {
        this.f19753z.m9508m(f, z);
    }

    /* renamed from: H */
    public void m9487H(C1091a c1091a) {
        C1158w.m22574n0(this.f19751x, c1091a);
    }

    /* renamed from: I */
    public void m9486I(C1091a c1091a) {
        C1158w.m22574n0(this.f19752y, c1091a);
    }

    /* renamed from: J */
    public void m9485J(ClockHandView.AbstractC5115c abstractC5115c) {
        this.f19753z.m9506o(abstractC5115c);
    }

    /* renamed from: K */
    public void m9484K(AbstractC5125e abstractC5125e) {
        this.f19750H = abstractC5125e;
    }

    /* renamed from: L */
    public void m9483L(AbstractC5126f abstractC5126f) {
        this.f19748D = abstractC5126f;
    }

    /* renamed from: M */
    public void m9482M(AbstractC5127g abstractC5127g) {
        this.f19749G = abstractC5127g;
    }

    /* renamed from: O */
    public void m9480O(String[] strArr, int i) {
        this.f19745A.m9522L(strArr, i);
    }

    /* renamed from: Q */
    public void m9478Q() {
        this.f19746B.setVisibility(0);
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: R */
    public void m9477R(int i, int i2, int i3) {
        this.f19746B.m11065j(i == 1 ? C2577f.f11094p : C2577f.f11093o);
        Locale locale = getResources().getConfiguration().locale;
        String format = String.format(locale, "%02d", Integer.valueOf(i3));
        String format2 = String.format(locale, "%02d", Integer.valueOf(i2));
        this.f19751x.setText(format);
        this.f19752y.setText(format2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m9476S();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            m9476S();
        }
    }
}
