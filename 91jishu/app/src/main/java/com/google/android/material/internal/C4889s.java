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
import p006b.p028g.p038l.AbstractC1144q;
import p006b.p028g.p038l.C1102e0;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2559l;

/* renamed from: com.google.android.material.internal.s */
/* loaded from: classes.dex */
public class C4889s {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.s$a */
    /* loaded from: classes.dex */
    public static class C4890a implements AbstractC4893d {

        /* renamed from: a */
        final /* synthetic */ boolean f18949a;

        /* renamed from: b */
        final /* synthetic */ boolean f18950b;

        /* renamed from: c */
        final /* synthetic */ boolean f18951c;

        /* renamed from: d */
        final /* synthetic */ AbstractC4893d f18952d;

        C4890a(boolean z, boolean z2, boolean z3, AbstractC4893d abstractC4893d) {
            this.f18949a = z;
            this.f18950b = z2;
            this.f18951c = z3;
            this.f18952d = abstractC4893d;
        }

        @Override // com.google.android.material.internal.C4889s.AbstractC4893d
        /* renamed from: a */
        public C1102e0 mo9284a(View view, C1102e0 c1102e0, C4894e c4894e) {
            if (this.f18949a) {
                c4894e.f18958d += c1102e0.m21792e();
            }
            boolean m9287h = C4889s.m9287h(view);
            if (this.f18950b) {
                if (m9287h) {
                    c4894e.f18957c += c1102e0.m21791f();
                } else {
                    c4894e.f18955a += c1102e0.m21791f();
                }
            }
            if (this.f18951c) {
                if (m9287h) {
                    c4894e.f18955a += c1102e0.m21790g();
                } else {
                    c4894e.f18957c += c1102e0.m21790g();
                }
            }
            c4894e.m9283a(view);
            AbstractC4893d abstractC4893d = this.f18952d;
            return abstractC4893d != null ? abstractC4893d.mo9284a(view, c1102e0, c4894e) : c1102e0;
        }
    }

    /* renamed from: com.google.android.material.internal.s$b */
    /* loaded from: classes.dex */
    public static class C4891b implements AbstractC1144q {

        /* renamed from: a */
        final /* synthetic */ AbstractC4893d f18953a;

        /* renamed from: b */
        final /* synthetic */ C4894e f18954b;

        C4891b(AbstractC4893d abstractC4893d, C4894e c4894e) {
            this.f18953a = abstractC4893d;
            this.f18954b = c4894e;
        }

        @Override // p006b.p028g.p038l.AbstractC1144q
        /* renamed from: a */
        public C1102e0 mo8993a(View view, C1102e0 c1102e0) {
            return this.f18953a.mo9284a(view, c1102e0, new C4894e(this.f18954b));
        }
    }

    /* renamed from: com.google.android.material.internal.s$c */
    /* loaded from: classes.dex */
    public static class View$OnAttachStateChangeListenerC4892c implements View.OnAttachStateChangeListener {
        View$OnAttachStateChangeListenerC4892c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            C1150w.m21535k0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: com.google.android.material.internal.s$d */
    /* loaded from: classes.dex */
    public interface AbstractC4893d {
        /* renamed from: a */
        C1102e0 mo9284a(View view, C1102e0 c1102e0, C4894e c4894e);
    }

    /* renamed from: com.google.android.material.internal.s$e */
    /* loaded from: classes.dex */
    public static class C4894e {

        /* renamed from: a */
        public int f18955a;

        /* renamed from: b */
        public int f18956b;

        /* renamed from: c */
        public int f18957c;

        /* renamed from: d */
        public int f18958d;

        public C4894e(int i, int i2, int i3, int i4) {
            this.f18955a = i;
            this.f18956b = i2;
            this.f18957c = i3;
            this.f18958d = i4;
        }

        public C4894e(C4894e c4894e) {
            this.f18955a = c4894e.f18955a;
            this.f18956b = c4894e.f18956b;
            this.f18957c = c4894e.f18957c;
            this.f18958d = c4894e.f18958d;
        }

        /* renamed from: a */
        public void m9283a(View view) {
            C1150w.m21596C0(view, this.f18955a, this.f18956b, this.f18957c, this.f18958d);
        }
    }

    /* renamed from: a */
    public static void m9294a(View view, AttributeSet attributeSet, int i, int i2, AbstractC4893d abstractC4893d) {
        TypedArray obtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, C2559l.f11547j3, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(C2559l.f11558k3, false);
        boolean z2 = obtainStyledAttributes.getBoolean(C2559l.f11569l3, false);
        boolean z3 = obtainStyledAttributes.getBoolean(C2559l.f11580m3, false);
        obtainStyledAttributes.recycle();
        m9293b(view, new C4890a(z, z2, z3, abstractC4893d));
    }

    /* renamed from: b */
    public static void m9293b(View view, AbstractC4893d abstractC4893d) {
        C1150w.m21598B0(view, new C4891b(abstractC4893d, new C4894e(C1150w.m21589G(view), view.getPaddingTop(), C1150w.m21591F(view), view.getPaddingBottom())));
        m9285j(view);
    }

    /* renamed from: c */
    public static float m9292c(Context context, int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* renamed from: d */
    public static ViewGroup m9291d(View view) {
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
    public static AbstractC4888r m9290e(View view) {
        return m9289f(m9291d(view));
    }

    /* renamed from: f */
    public static AbstractC4888r m9289f(View view) {
        if (view == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 18 ? new C4887q(view) : C4885p.m9302c(view);
    }

    /* renamed from: g */
    public static float m9288g(View view) {
        float f = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f += C1150w.m21512w((View) parent);
        }
        return f;
    }

    /* renamed from: h */
    public static boolean m9287h(View view) {
        return C1150w.m21599B(view) == 1;
    }

    /* renamed from: i */
    public static PorterDuff.Mode m9286i(int i, PorterDuff.Mode mode) {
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
    public static void m9285j(View view) {
        if (C1150w.m21567R(view)) {
            C1150w.m21535k0(view);
        } else {
            view.addOnAttachStateChangeListener(new View$OnAttachStateChangeListenerC4892c());
        }
    }
}
