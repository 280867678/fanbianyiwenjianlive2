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
import com.p380uc.crashsdk.export.LogType;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2555h;
import p063c.p118i.p119a.p166b.C2558k;

/* renamed from: com.google.android.material.bottomsheet.a */
/* loaded from: classes.dex */
public class DialogC4719a extends DialogC0093f {

    /* renamed from: c */
    private BottomSheetBehavior<FrameLayout> f18265c;

    /* renamed from: d */
    private FrameLayout f18266d;

    /* renamed from: e */
    boolean f18267e;

    /* renamed from: f */
    boolean f18268f;

    /* renamed from: g */
    private boolean f18269g;

    /* renamed from: h */
    private boolean f18270h;

    /* renamed from: i */
    private BottomSheetBehavior.AbstractC4713f f18271i;

    /* renamed from: com.google.android.material.bottomsheet.a$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4720a implements View.OnClickListener {
        View$OnClickListenerC4720a() {
            DialogC4719a.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogC4719a dialogC4719a = DialogC4719a.this;
            if (!dialogC4719a.f18268f || !dialogC4719a.isShowing() || !DialogC4719a.this.m10185k()) {
                return;
            }
            DialogC4719a.this.cancel();
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.a$b */
    /* loaded from: classes.dex */
    public class C4721b extends C1083a {
        C4721b() {
            DialogC4719a.this = r1;
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            boolean z;
            super.mo8564g(view, c1116c);
            if (DialogC4719a.this.f18268f) {
                c1116c.m21720a(LogType.ANR);
                z = true;
            } else {
                z = false;
            }
            c1116c.m21705h0(z);
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: j */
        public boolean mo8992j(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                DialogC4719a dialogC4719a = DialogC4719a.this;
                if (dialogC4719a.f18268f) {
                    dialogC4719a.cancel();
                    return true;
                }
            }
            return super.mo8992j(view, i, bundle);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.a$c */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC4722c implements View.OnTouchListener {
        View$OnTouchListenerC4722c() {
            DialogC4719a.this = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomsheet.a$d */
    /* loaded from: classes.dex */
    public class C4723d extends BottomSheetBehavior.AbstractC4713f {
        C4723d() {
            DialogC4719a.this = r1;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4713f
        /* renamed from: a */
        public void mo10183a(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC4713f
        /* renamed from: b */
        public void mo10182b(View view, int i) {
            if (i == 5) {
                DialogC4719a.this.cancel();
            }
        }
    }

    public DialogC4719a(Context context) {
        this(context, 0);
    }

    public DialogC4719a(Context context, int i) {
        super(context, m10190b(context, i));
        this.f18268f = true;
        this.f18269g = true;
        this.f18271i = new C4723d();
        m26308d(1);
    }

    /* renamed from: b */
    private static int m10190b(Context context, int i) {
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            return context.getTheme().resolveAttribute(C2549b.f10900f, typedValue, true) ? typedValue.resourceId : C2558k.f11158f;
        }
        return i;
    }

    /* renamed from: e */
    private FrameLayout m10189e() {
        if (this.f18266d == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), C2555h.f11085b, null);
            this.f18266d = frameLayout;
            BottomSheetBehavior<FrameLayout> m10244W = BottomSheetBehavior.m10244W((FrameLayout) frameLayout.findViewById(C2553f.f11050e));
            this.f18265c = m10244W;
            m10244W.m10254M(this.f18271i);
            this.f18265c.m10228l0(this.f18268f);
        }
        return this.f18266d;
    }

    /* renamed from: l */
    private View m10184l(int i, View view, ViewGroup.LayoutParams layoutParams) {
        m10189e();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f18266d.findViewById(C2553f.f11048d);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        FrameLayout frameLayout = (FrameLayout) this.f18266d.findViewById(C2553f.f11050e);
        frameLayout.removeAllViews();
        if (layoutParams == null) {
            frameLayout.addView(view);
        } else {
            frameLayout.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(C2553f.f11057h0).setOnClickListener(new View$OnClickListenerC4720a());
        C1150w.m21529n0(frameLayout, new C4721b());
        frameLayout.setOnTouchListener(new View$OnTouchListenerC4722c());
        return this.f18266d;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> m10188f = m10188f();
        if (!this.f18267e || m10188f.m10242Y() == 5) {
            super.cancel();
        } else {
            m10188f.m10221q0(5);
        }
    }

    /* renamed from: f */
    public BottomSheetBehavior<FrameLayout> m10188f() {
        if (this.f18265c == null) {
            m10189e();
        }
        return this.f18265c;
    }

    /* renamed from: g */
    public boolean m10187g() {
        return this.f18267e;
    }

    /* renamed from: i */
    public void m10186i() {
        this.f18265c.m10238c0(this.f18271i);
    }

    /* renamed from: k */
    boolean m10185k() {
        if (!this.f18270h) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{16843611});
            this.f18269g = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
            this.f18270h = true;
        }
        return this.f18269g;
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
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f18265c;
        if (bottomSheetBehavior == null || bottomSheetBehavior.m10242Y() != 5) {
            return;
        }
        this.f18265c.m10221q0(4);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.f18268f != z) {
            this.f18268f = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f18265c;
            if (bottomSheetBehavior == null) {
                return;
            }
            bottomSheetBehavior.m10228l0(z);
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.f18268f) {
            this.f18268f = true;
        }
        this.f18269g = z;
        this.f18270h = true;
    }

    @Override // androidx.appcompat.app.DialogC0093f, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(m10184l(i, null, null));
    }

    @Override // androidx.appcompat.app.DialogC0093f, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(m10184l(0, view, null));
    }

    @Override // androidx.appcompat.app.DialogC0093f, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m10184l(0, view, layoutParams));
    }
}
