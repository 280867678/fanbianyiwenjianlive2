package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.C0397c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Locale;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2537h;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class TimePickerView extends ConstraintLayout {

    /* renamed from: A */
    private final ClockFaceView f19559A;

    /* renamed from: B */
    private final MaterialButtonToggleGroup f19560B;

    /* renamed from: C */
    private final View.OnClickListener f19561C;

    /* renamed from: D */
    private AbstractC5029f f19562D;

    /* renamed from: G */
    private AbstractC5030g f19563G;

    /* renamed from: H */
    private AbstractC5028e f19564H;

    /* renamed from: x */
    private final Chip f19565x;

    /* renamed from: y */
    private final Chip f19566y;

    /* renamed from: z */
    private final ClockHandView f19567z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5024a implements View.OnClickListener {
        View$OnClickListenerC5024a() {
            TimePickerView.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TimePickerView.this.f19563G != null) {
                TimePickerView.this.f19563G.mo18353e(((Integer) view.getTag(C2535f.f11032W)).intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$b */
    /* loaded from: classes.dex */
    public class C5025b implements MaterialButtonToggleGroup.AbstractC4710e {
        C5025b() {
            TimePickerView.this = r1;
        }

        @Override // com.google.android.material.button.MaterialButtonToggleGroup.AbstractC4710e
        /* renamed from: a */
        public void mo16580a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
            int i2 = i == C2535f.f11060p ? 1 : 0;
            if (TimePickerView.this.f19562D == null || !z) {
                return;
            }
            TimePickerView.this.f19562D.mo18352d(i2);
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$c */
    /* loaded from: classes.dex */
    public class C5026c extends GestureDetector.SimpleOnGestureListener {
        C5026c() {
            TimePickerView.this = r1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean onDoubleTap = super.onDoubleTap(motionEvent);
            if (TimePickerView.this.f19564H != null) {
                TimePickerView.this.f19564H.mo18330a();
            }
            return onDoubleTap;
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$d */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC5027d implements View.OnTouchListener {

        /* renamed from: a */
        final /* synthetic */ GestureDetector f19571a;

        View$OnTouchListenerC5027d(GestureDetector gestureDetector) {
            TimePickerView.this = r1;
            this.f19571a = gestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f19571a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$e */
    /* loaded from: classes.dex */
    public interface AbstractC5028e {
        /* renamed from: a */
        void mo18330a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$f */
    /* loaded from: classes.dex */
    public interface AbstractC5029f {
        /* renamed from: d */
        void mo18352d(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$g */
    /* loaded from: classes.dex */
    public interface AbstractC5030g {
        /* renamed from: e */
        void mo18353e(int i);
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19561C = new View$OnClickListenerC5024a();
        LayoutInflater.from(context).inflate(C2537h.f11097t, this);
        this.f19559A = (ClockFaceView) findViewById(C2535f.f11057m);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(C2535f.f11061q);
        this.f19560B = materialButtonToggleGroup;
        materialButtonToggleGroup.mo16562g(new C5025b());
        this.f19565x = (Chip) findViewById(C2535f.f11066v);
        this.f19566y = (Chip) findViewById(C2535f.f11063s);
        this.f19567z = (ClockHandView) findViewById(C2535f.f11058n);
        m22512P();
        m22511N();
    }

    /* renamed from: N */
    private void m22511N() {
        Chip chip = this.f19565x;
        int i = C2535f.f11032W;
        chip.setTag(i, 12);
        this.f19566y.setTag(i, 10);
        this.f19565x.setOnClickListener(this.f19561C);
        this.f19566y.setOnClickListener(this.f19561C);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: P */
    private void m22512P() {
        View$OnTouchListenerC5027d view$OnTouchListenerC5027d = new View$OnTouchListenerC5027d(new GestureDetector(getContext(), new C5026c()));
        this.f19565x.setOnTouchListener(view$OnTouchListenerC5027d);
        this.f19566y.setOnTouchListener(view$OnTouchListenerC5027d);
    }

    /* renamed from: S */
    private void m22513S() {
        if (this.f19560B.getVisibility() == 0) {
            C0397c c0397c = new C0397c();
            c0397c.mo2462j(this);
            int i = 1;
            if (C1132w.m6249B(this) == 0) {
                i = 2;
            }
            c0397c.mo2460h(C2535f.f11056l, i);
            c0397c.mo2456d(this);
        }
    }

    /* renamed from: D */
    public void mo18334D(ClockHandView.AbstractC5019d abstractC5019d) {
        this.f19567z.mo18315b(abstractC5019d);
    }

    /* renamed from: E */
    public void mo18335E(int i) {
        boolean z = true;
        this.f19565x.setChecked(i == 12);
        Chip chip = this.f19566y;
        if (i != 10) {
            z = false;
        }
        chip.setChecked(z);
    }

    /* renamed from: F */
    public void mo18336F(boolean z) {
        this.f19567z.mo18319j(z);
    }

    /* renamed from: G */
    public void mo18337G(float f, boolean z) {
        this.f19567z.mo18322m(f, z);
    }

    /* renamed from: H */
    public void mo18338H(C1065a c1065a) {
        C1132w.m6319n0(this.f19565x, c1065a);
    }

    /* renamed from: I */
    public void mo18339I(C1065a c1065a) {
        C1132w.m6319n0(this.f19566y, c1065a);
    }

    /* renamed from: J */
    public void mo18340J(ClockHandView.AbstractC5018c abstractC5018c) {
        this.f19567z.mo18323o(abstractC5018c);
    }

    /* renamed from: K */
    public void mo18341K(AbstractC5028e abstractC5028e) {
        this.f19564H = abstractC5028e;
    }

    /* renamed from: L */
    public void mo18342L(AbstractC5029f abstractC5029f) {
        this.f19562D = abstractC5029f;
    }

    /* renamed from: M */
    public void mo18343M(AbstractC5030g abstractC5030g) {
        this.f19563G = abstractC5030g;
    }

    /* renamed from: O */
    public void mo18344O(String[] strArr, int i) {
        this.f19559A.mo18311L(strArr, i);
    }

    /* renamed from: Q */
    public void mo18345Q() {
        this.f19560B.setVisibility(0);
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: R */
    public void mo18346R(int i, int i2, int i3) {
        this.f19560B.mo16567j(i == 1 ? C2535f.f11060p : C2535f.f11059o);
        Locale locale = getResources().getConfiguration().locale;
        String format = String.format(locale, "%02d", Integer.valueOf(i3));
        String format2 = String.format(locale, "%02d", Integer.valueOf(i2));
        this.f19565x.setText(format);
        this.f19566y.setText(format2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m22513S();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            m22513S();
        }
    }
}
