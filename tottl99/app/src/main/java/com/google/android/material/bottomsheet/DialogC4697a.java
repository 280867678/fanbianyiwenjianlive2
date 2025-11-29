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
import androidx.appcompat.app.DialogC0083f;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.p381uc.crashsdk.export.LogType;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2537h;
import p063c.p118i.p119a.p166b.C2540k;

/* renamed from: com.google.android.material.bottomsheet.a */
/* loaded from: classes.dex */
public class DialogC4697a extends DialogC0083f {

    /* renamed from: c */
    private BottomSheetBehavior<FrameLayout> f18252c;

    /* renamed from: d */
    private FrameLayout f18253d;

    /* renamed from: e */
    boolean f18254e;

    /* renamed from: f */
    boolean f18255f;

    /* renamed from: g */
    private boolean f18256g;

    /* renamed from: h */
    private boolean f18257h;

    /* renamed from: i */
    private BottomSheetBehavior.AbstractC4691f f18258i;

    /* renamed from: com.google.android.material.bottomsheet.a$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4698a implements View.OnClickListener {
        View$OnClickListenerC4698a() {
            DialogC4697a.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogC4697a dialogC4697a = DialogC4697a.this;
            if (!dialogC4697a.f18255f || !dialogC4697a.isShowing() || !DialogC4697a.this.mo16491k()) {
                return;
            }
            DialogC4697a.this.cancel();
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.a$b */
    /* loaded from: classes.dex */
    public class C4699b extends C1065a {
        C4699b() {
            DialogC4697a.this = r1;
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            boolean z;
            super.mo2823g(view, c1098c);
            if (DialogC4697a.this.f18255f) {
                c1098c.mo6013a(LogType.ANR);
                z = true;
            } else {
                z = false;
            }
            c1098c.mo6026h0(z);
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: j */
        public boolean mo2824j(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                DialogC4697a dialogC4697a = DialogC4697a.this;
                if (dialogC4697a.f18255f) {
                    dialogC4697a.cancel();
                    return true;
                }
            }
            return super.mo2824j(view, i, bundle);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.a$c */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC4700c implements View.OnTouchListener {
        View$OnTouchListenerC4700c() {
            DialogC4697a.this = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomsheet.a$d */
    /* loaded from: classes.dex */
    public class C4701d extends BottomSheetBehavior.AbstractC4691f {
        C4701d() {
            DialogC4697a.this = r1;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4691f
        /* renamed from: a */
        public void mo12497a(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4691f
        /* renamed from: b */
        public void mo12498b(View view, int i) {
            if (i == 5) {
                DialogC4697a.this.cancel();
            }
        }
    }

    public DialogC4697a(Context context) {
        this(context, 0);
    }

    public DialogC4697a(Context context, int i) {
        super(context, m20733b(context, i));
        this.f18255f = true;
        this.f18256g = true;
        this.f18258i = new C4701d();
        mo372d(1);
    }

    /* renamed from: b */
    private static int m20733b(Context context, int i) {
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            return context.getTheme().resolveAttribute(C2531b.f10894f, typedValue, true) ? typedValue.resourceId : C2540k.f11152f;
        }
        return i;
    }

    /* renamed from: e */
    private FrameLayout m20734e() {
        if (this.f18253d == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), C2537h.f11079b, null);
            this.f18253d = frameLayout;
            BottomSheetBehavior<FrameLayout> m20665W = BottomSheetBehavior.m20665W((FrameLayout) frameLayout.findViewById(C2535f.f11044e));
            this.f18252c = m20665W;
            m20665W.mo16455M(this.f18258i);
            this.f18252c.mo16468l0(this.f18255f);
        }
        return this.f18253d;
    }

    /* renamed from: l */
    private View m20735l(int i, View view, ViewGroup.LayoutParams layoutParams) {
        m20734e();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f18253d.findViewById(C2535f.f11042d);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        FrameLayout frameLayout = (FrameLayout) this.f18253d.findViewById(C2535f.f11044e);
        frameLayout.removeAllViews();
        if (layoutParams == null) {
            frameLayout.addView(view);
        } else {
            frameLayout.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(C2535f.f11051h0).setOnClickListener(new View$OnClickListenerC4698a());
        C1132w.m6319n0(frameLayout, new C4699b());
        frameLayout.setOnTouchListener(new View$OnTouchListenerC4700c());
        return this.f18253d;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> mo16488f = mo16488f();
        if (!this.f18254e || mo16488f.mo16459Y() == 5) {
            super.cancel();
        } else {
            mo16488f.mo16473q0(5);
        }
    }

    /* renamed from: f */
    public BottomSheetBehavior<FrameLayout> mo16488f() {
        if (this.f18252c == null) {
            m20734e();
        }
        return this.f18252c;
    }

    /* renamed from: g */
    public boolean mo16489g() {
        return this.f18254e;
    }

    /* renamed from: i */
    public void mo16490i() {
        this.f18252c.mo16462c0(this.f18258i);
    }

    /* renamed from: k */
    boolean mo16491k() {
        if (!this.f18257h) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{16843611});
            this.f18256g = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
            this.f18257h = true;
        }
        return this.f18256g;
    }

    @Override // androidx.appcompat.app.DialogC0083f, android.app.Dialog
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
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f18252c;
        if (bottomSheetBehavior == null || bottomSheetBehavior.mo16459Y() != 5) {
            return;
        }
        this.f18252c.mo16473q0(4);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.f18255f != z) {
            this.f18255f = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f18252c;
            if (bottomSheetBehavior == null) {
                return;
            }
            bottomSheetBehavior.mo16468l0(z);
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.f18255f) {
            this.f18255f = true;
        }
        this.f18256g = z;
        this.f18257h = true;
    }

    @Override // androidx.appcompat.app.DialogC0083f, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(m20735l(i, null, null));
    }

    @Override // androidx.appcompat.app.DialogC0083f, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(m20735l(0, view, null));
    }

    @Override // androidx.appcompat.app.DialogC0083f, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m20735l(0, view, layoutParams));
    }
}
