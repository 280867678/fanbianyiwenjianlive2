package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.DialogC0093f;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.p385uc.crashsdk.export.LogType;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2579h;
import p063c.p120j.p121a.p168b.C2582k;

/* renamed from: com.google.android.material.bottomsheet.a */
/* loaded from: classes.dex */
public class DialogC4792a extends DialogC0093f {

    /* renamed from: c */
    private BottomSheetBehavior<FrameLayout> f18438c;

    /* renamed from: d */
    private FrameLayout f18439d;

    /* renamed from: e */
    boolean f18440e;

    /* renamed from: f */
    boolean f18441f;

    /* renamed from: g */
    private boolean f18442g;

    /* renamed from: h */
    private boolean f18443h;

    /* renamed from: i */
    private BottomSheetBehavior.AbstractC4786f f18444i;

    /* renamed from: com.google.android.material.bottomsheet.a$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4793a implements View.OnClickListener {
        View$OnClickListenerC4793a() {
            DialogC4792a.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogC4792a dialogC4792a = DialogC4792a.this;
            if (!dialogC4792a.f18441f || !dialogC4792a.isShowing() || !DialogC4792a.this.m11095j()) {
                return;
            }
            DialogC4792a.this.cancel();
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.a$b */
    /* loaded from: classes.dex */
    public class C4794b extends C1091a {
        C4794b() {
            DialogC4792a.this = r1;
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            boolean z;
            super.mo9474g(view, c1124c);
            if (DialogC4792a.this.f18441f) {
                c1124c.m22765a(LogType.ANR);
                z = true;
            } else {
                z = false;
            }
            c1124c.m22750h0(z);
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: j */
        public boolean mo9902j(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                DialogC4792a dialogC4792a = DialogC4792a.this;
                if (dialogC4792a.f18441f) {
                    dialogC4792a.cancel();
                    return true;
                }
            }
            return super.mo9902j(view, i, bundle);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.a$c */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC4795c implements View.OnTouchListener {
        View$OnTouchListenerC4795c() {
            DialogC4792a.this = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomsheet.a$d */
    /* loaded from: classes.dex */
    public class C4796d extends BottomSheetBehavior.AbstractC4786f {
        C4796d() {
            DialogC4792a.this = r1;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4786f
        /* renamed from: a */
        public void mo11093a(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4786f
        /* renamed from: b */
        public void mo11092b(View view, int i) {
            if (i == 5) {
                DialogC4792a.this.cancel();
            }
        }
    }

    public DialogC4792a(Context context) {
        this(context, 0);
    }

    public DialogC4792a(Context context, int i) {
        super(context, m11100b(context, i));
        this.f18441f = true;
        this.f18442g = true;
        this.f18444i = new C4796d();
        m27342d(1);
    }

    /* renamed from: b */
    private static int m11100b(Context context, int i) {
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            return context.getTheme().resolveAttribute(C2573b.f10928f, typedValue, true) ? typedValue.resourceId : C2582k.f11186f;
        }
        return i;
    }

    /* renamed from: e */
    private FrameLayout m11099e() {
        if (this.f18439d == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), C2579h.f11113b, null);
            this.f18439d = frameLayout;
            BottomSheetBehavior<FrameLayout> m11154W = BottomSheetBehavior.m11154W((FrameLayout) frameLayout.findViewById(C2577f.f11078e));
            this.f18438c = m11154W;
            m11154W.m11164M(this.f18444i);
            this.f18438c.m11138l0(this.f18441f);
        }
        return this.f18439d;
    }

    /* renamed from: l */
    private View m11094l(int i, View view, ViewGroup.LayoutParams layoutParams) {
        m11099e();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f18439d.findViewById(C2577f.f11076d);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        FrameLayout frameLayout = (FrameLayout) this.f18439d.findViewById(C2577f.f11078e);
        frameLayout.removeAllViews();
        if (layoutParams == null) {
            frameLayout.addView(view);
        } else {
            frameLayout.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(C2577f.f11085h0).setOnClickListener(new View$OnClickListenerC4793a());
        C1158w.m22574n0(frameLayout, new C4794b());
        frameLayout.setOnTouchListener(new View$OnTouchListenerC4795c());
        return this.f18439d;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> m11098f = m11098f();
        if (!this.f18440e || m11098f.m11152Y() == 5) {
            super.cancel();
        } else {
            m11098f.m11131q0(5);
        }
    }

    /* renamed from: f */
    public BottomSheetBehavior<FrameLayout> m11098f() {
        if (this.f18438c == null) {
            m11099e();
        }
        return this.f18438c;
    }

    /* renamed from: g */
    public boolean m11097g() {
        return this.f18440e;
    }

    /* renamed from: h */
    public void m11096h() {
        this.f18438c.m11148c0(this.f18444i);
    }

    /* renamed from: j */
    boolean m11095j() {
        if (!this.f18443h) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{16843611});
            this.f18442g = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
            this.f18443h = true;
        }
        return this.f18442g;
    }

    @Override // androidx.appcompat.app.DialogC0093f, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
            }
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f18438c;
        if (bottomSheetBehavior == null || bottomSheetBehavior.m11152Y() != 5) {
            return;
        }
        this.f18438c.m11131q0(4);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.f18441f != z) {
            this.f18441f = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f18438c;
            if (bottomSheetBehavior == null) {
                return;
            }
            bottomSheetBehavior.m11138l0(z);
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.f18441f) {
            this.f18441f = true;
        }
        this.f18442g = z;
        this.f18443h = true;
    }

    @Override // androidx.appcompat.app.DialogC0093f, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(m11094l(i, null, null));
    }

    @Override // androidx.appcompat.app.DialogC0093f, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(m11094l(0, view, null));
    }

    @Override // androidx.appcompat.app.DialogC0093f, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m11094l(0, view, layoutParams));
    }
}
