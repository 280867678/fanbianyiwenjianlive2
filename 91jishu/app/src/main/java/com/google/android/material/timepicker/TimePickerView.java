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
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2555h;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class TimePickerView extends ConstraintLayout {

    /* renamed from: A */
    private final ClockFaceView f19572A;

    /* renamed from: B */
    private final MaterialButtonToggleGroup f19573B;

    /* renamed from: C */
    private final View.OnClickListener f19574C;

    /* renamed from: D */
    private AbstractC5053f f19575D;

    /* renamed from: G */
    private AbstractC5054g f19576G;

    /* renamed from: H */
    private AbstractC5052e f19577H;

    /* renamed from: x */
    private final Chip f19578x;

    /* renamed from: y */
    private final Chip f19579y;

    /* renamed from: z */
    private final ClockHandView f19580z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5048a implements View.OnClickListener {
        View$OnClickListenerC5048a() {
            TimePickerView.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TimePickerView.this.f19576G != null) {
                TimePickerView.this.f19576G.mo8527e(((Integer) view.getTag(C2553f.f11038W)).intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$b */
    /* loaded from: classes.dex */
    public class C5049b implements MaterialButtonToggleGroup.AbstractC4732e {
        C5049b() {
            TimePickerView.this = r1;
        }

        @Override // com.google.android.material.button.MaterialButtonToggleGroup.AbstractC4732e
        /* renamed from: a */
        public void mo8519a(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
            int i2 = i == C2553f.f11066p ? 1 : 0;
            if (TimePickerView.this.f19575D == null || !z) {
                return;
            }
            TimePickerView.this.f19575D.mo8544d(i2);
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$c */
    /* loaded from: classes.dex */
    public class C5050c extends GestureDetector.SimpleOnGestureListener {
        C5050c() {
            TimePickerView.this = r1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean onDoubleTap = super.onDoubleTap(motionEvent);
            if (TimePickerView.this.f19577H != null) {
                TimePickerView.this.f19577H.mo8565a();
            }
            return onDoubleTap;
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$d */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC5051d implements View.OnTouchListener {

        /* renamed from: a */
        final /* synthetic */ GestureDetector f19584a;

        View$OnTouchListenerC5051d(GestureDetector gestureDetector) {
            TimePickerView.this = r1;
            this.f19584a = gestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f19584a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$e */
    /* loaded from: classes.dex */
    public interface AbstractC5052e {
        /* renamed from: a */
        void mo8565a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$f */
    /* loaded from: classes.dex */
    public interface AbstractC5053f {
        /* renamed from: d */
        void mo8544d(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.timepicker.TimePickerView$g */
    /* loaded from: classes.dex */
    public interface AbstractC5054g {
        /* renamed from: e */
        void mo8527e(int i);
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19574C = new View$OnClickListenerC5048a();
        LayoutInflater.from(context).inflate(C2555h.f11103t, this);
        this.f19572A = (ClockFaceView) findViewById(C2553f.f11063m);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(C2553f.f11067q);
        this.f19573B = materialButtonToggleGroup;
        materialButtonToggleGroup.m10158g(new C5049b());
        this.f19578x = (Chip) findViewById(C2553f.f11072v);
        this.f19579y = (Chip) findViewById(C2553f.f11069s);
        this.f19580z = (ClockHandView) findViewById(C2553f.f11064n);
        m8569P();
        m8571N();
    }

    /* renamed from: N */
    private void m8571N() {
        Chip chip = this.f19578x;
        int i = C2553f.f11038W;
        chip.setTag(i, 12);
        this.f19579y.setTag(i, 10);
        this.f19578x.setOnClickListener(this.f19574C);
        this.f19579y.setOnClickListener(this.f19574C);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: P */
    private void m8569P() {
        View$OnTouchListenerC5051d view$OnTouchListenerC5051d = new View$OnTouchListenerC5051d(new GestureDetector(getContext(), new C5050c()));
        this.f19578x.setOnTouchListener(view$OnTouchListenerC5051d);
        this.f19579y.setOnTouchListener(view$OnTouchListenerC5051d);
    }

    /* renamed from: S */
    private void m8566S() {
        if (this.f19573B.getVisibility() == 0) {
            C0408c c0408c = new C0408c();
            c0408c.m24868j(this);
            int i = 1;
            if (C1150w.m21599B(this) == 0) {
                i = 2;
            }
            c0408c.m24870h(C2553f.f11062l, i);
            c0408c.m24874d(this);
        }
    }

    /* renamed from: D */
    public void m8581D(ClockHandView.AbstractC5043d abstractC5043d) {
        this.f19580z.m8609b(abstractC5043d);
    }

    /* renamed from: E */
    public void m8580E(int i) {
        boolean z = true;
        this.f19578x.setChecked(i == 12);
        Chip chip = this.f19579y;
        if (i != 10) {
            z = false;
        }
        chip.setChecked(z);
    }

    /* renamed from: F */
    public void m8579F(boolean z) {
        this.f19580z.m8601j(z);
    }

    /* renamed from: G */
    public void m8578G(float f, boolean z) {
        this.f19580z.m8598m(f, z);
    }

    /* renamed from: H */
    public void m8577H(C1083a c1083a) {
        C1150w.m21529n0(this.f19578x, c1083a);
    }

    /* renamed from: I */
    public void m8576I(C1083a c1083a) {
        C1150w.m21529n0(this.f19579y, c1083a);
    }

    /* renamed from: J */
    public void m8575J(ClockHandView.AbstractC5042c abstractC5042c) {
        this.f19580z.m8596o(abstractC5042c);
    }

    /* renamed from: K */
    public void m8574K(AbstractC5052e abstractC5052e) {
        this.f19577H = abstractC5052e;
    }

    /* renamed from: L */
    public void m8573L(AbstractC5053f abstractC5053f) {
        this.f19575D = abstractC5053f;
    }

    /* renamed from: M */
    public void m8572M(AbstractC5054g abstractC5054g) {
        this.f19576G = abstractC5054g;
    }

    /* renamed from: O */
    public void m8570O(String[] strArr, int i) {
        this.f19572A.m8612L(strArr, i);
    }

    /* renamed from: Q */
    public void m8568Q() {
        this.f19573B.setVisibility(0);
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: R */
    public void m8567R(int i, int i2, int i3) {
        this.f19573B.m10155j(i == 1 ? C2553f.f11066p : C2553f.f11065o);
        Locale locale = getResources().getConfiguration().locale;
        String format = String.format(locale, "%02d", Integer.valueOf(i3));
        String format2 = String.format(locale, "%02d", Integer.valueOf(i2));
        this.f19578x.setText(format);
        this.f19579y.setText(format2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m8566S();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            m8566S();
        }
    }
}
