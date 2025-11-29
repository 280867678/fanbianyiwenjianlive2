package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import p006b.p028g.p038l.AbstractC1126q;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2541l;

/* renamed from: com.google.android.material.internal.s */
/* loaded from: classes.dex */
public class C4865s {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.s$a */
    /* loaded from: classes.dex */
    public static class C4866a implements AbstractC4869d {

        /* renamed from: a */
        final /* synthetic */ boolean f18936a;

        /* renamed from: b */
        final /* synthetic */ boolean f18937b;

        /* renamed from: c */
        final /* synthetic */ boolean f18938c;

        /* renamed from: d */
        final /* synthetic */ AbstractC4869d f18939d;

        C4866a(boolean z, boolean z2, boolean z3, AbstractC4869d abstractC4869d) {
            this.f18936a = z;
            this.f18937b = z2;
            this.f18938c = z3;
            this.f18939d = abstractC4869d;
        }

        @Override // com.google.android.material.internal.C4865s.AbstractC4869d
        /* renamed from: a */
        public C1084e0 mo16325a(View view, C1084e0 c1084e0, C4870e c4870e) {
            if (this.f18936a) {
                c4870e.f18945d += c1084e0.mo5955e();
            }
            boolean m21738h = C4865s.m21738h(view);
            if (this.f18937b) {
                if (m21738h) {
                    c4870e.f18944c += c1084e0.mo5957f();
                } else {
                    c4870e.f18942a += c1084e0.mo5957f();
                }
            }
            if (this.f18938c) {
                if (m21738h) {
                    c4870e.f18942a += c1084e0.mo5958g();
                } else {
                    c4870e.f18944c += c1084e0.mo5958g();
                }
            }
            c4870e.mo17594a(view);
            AbstractC4869d abstractC4869d = this.f18939d;
            return abstractC4869d != null ? abstractC4869d.mo16325a(view, c1084e0, c4870e) : c1084e0;
        }
    }

    /* renamed from: com.google.android.material.internal.s$b */
    /* loaded from: classes.dex */
    public static class C4867b implements AbstractC1126q {

        /* renamed from: a */
        final /* synthetic */ AbstractC4869d f18940a;

        /* renamed from: b */
        final /* synthetic */ C4870e f18941b;

        C4867b(AbstractC4869d abstractC4869d, C4870e c4870e) {
            this.f18940a = abstractC4869d;
            this.f18941b = c4870e;
        }

        @Override // p006b.p028g.p038l.AbstractC1126q
        /* renamed from: a */
        public C1084e0 mo332a(View view, C1084e0 c1084e0) {
            return this.f18940a.mo16325a(view, c1084e0, new C4870e(this.f18941b));
        }
    }

    /* renamed from: com.google.android.material.internal.s$c */
    /* loaded from: classes.dex */
    public static class View$OnAttachStateChangeListenerC4868c implements View.OnAttachStateChangeListener {
        View$OnAttachStateChangeListenerC4868c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            C1132w.m6313k0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: com.google.android.material.internal.s$d */
    /* loaded from: classes.dex */
    public interface AbstractC4869d {
        /* renamed from: a */
        C1084e0 mo16325a(View view, C1084e0 c1084e0, C4870e c4870e);
    }

    /* renamed from: com.google.android.material.internal.s$e */
    /* loaded from: classes.dex */
    public static class C4870e {

        /* renamed from: a */
        public int f18942a;

        /* renamed from: b */
        public int f18943b;

        /* renamed from: c */
        public int f18944c;

        /* renamed from: d */
        public int f18945d;

        public C4870e(int i, int i2, int i3, int i4) {
            this.f18942a = i;
            this.f18943b = i2;
            this.f18944c = i3;
            this.f18945d = i4;
        }

        public C4870e(C4870e c4870e) {
            this.f18942a = c4870e.f18942a;
            this.f18943b = c4870e.f18943b;
            this.f18944c = c4870e.f18944c;
            this.f18945d = c4870e.f18945d;
        }

        /* renamed from: a */
        public void mo17594a(View view) {
            C1132w.m6252C0(view, this.f18942a, this.f18943b, this.f18944c, this.f18945d);
        }
    }

    /* renamed from: a */
    public static void m21731a(View view, AttributeSet attributeSet, int i, int i2, AbstractC4869d abstractC4869d) {
        TypedArray obtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, C2541l.f11541j3, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(C2541l.f11552k3, false);
        boolean z2 = obtainStyledAttributes.getBoolean(C2541l.f11563l3, false);
        boolean z3 = obtainStyledAttributes.getBoolean(C2541l.f11574m3, false);
        obtainStyledAttributes.recycle();
        m21732b(view, new C4866a(z, z2, z3, abstractC4869d));
    }

    /* renamed from: b */
    public static void m21732b(View view, AbstractC4869d abstractC4869d) {
        C1132w.m6250B0(view, new C4867b(abstractC4869d, new C4870e(C1132w.m6259G(view), view.getPaddingTop(), C1132w.m6257F(view), view.getPaddingBottom())));
        m21740j(view);
    }

    /* renamed from: c */
    public static float m21733c(Context context, int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* renamed from: d */
    public static ViewGroup m21734d(View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(16908290);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView != view && (rootView instanceof ViewGroup)) {
            return (ViewGroup) rootView;
        }
        return null;
    }

    /* renamed from: e */
    public static AbstractC4864r m21735e(View view) {
        return m21736f(m21734d(view));
    }

    /* renamed from: f */
    public static AbstractC4864r m21736f(View view) {
        if (view == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 18 ? new C4863q(view) : C4861p.m21719c(view);
    }

    /* renamed from: g */
    public static float m21737g(View view) {
        float f = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f += C1132w.m6336w((View) parent);
        }
        return f;
    }

    /* renamed from: h */
    public static boolean m21738h(View view) {
        return C1132w.m6249B(view) == 1;
    }

    /* renamed from: i */
    public static PorterDuff.Mode m21739i(int i, PorterDuff.Mode mode) {
        if (i != 3) {
            if (i == 5) {
                return PorterDuff.Mode.SRC_IN;
            }
            if (i == 9) {
                return PorterDuff.Mode.SRC_ATOP;
            }
            switch (i) {
                case 14:
                    return PorterDuff.Mode.MULTIPLY;
                case 15:
                    return PorterDuff.Mode.SCREEN;
                case 16:
                    return PorterDuff.Mode.ADD;
                default:
                    return mode;
            }
        }
        return PorterDuff.Mode.SRC_OVER;
    }

    /* renamed from: j */
    public static void m21740j(View view) {
        if (C1132w.m6281R(view)) {
            C1132w.m6313k0(view);
        } else {
            view.addOnAttachStateChangeListener(new View$OnAttachStateChangeListenerC4868c());
        }
    }
}
