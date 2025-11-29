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
import p006b.p028g.p038l.AbstractC1152q;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2583l;

/* renamed from: com.google.android.material.internal.s */
/* loaded from: classes.dex */
public class C4962s {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.s$a */
    /* loaded from: classes.dex */
    public static class C4963a implements AbstractC4966d {

        /* renamed from: a */
        final /* synthetic */ boolean f19122a;

        /* renamed from: b */
        final /* synthetic */ boolean f19123b;

        /* renamed from: c */
        final /* synthetic */ boolean f19124c;

        /* renamed from: d */
        final /* synthetic */ AbstractC4966d f19125d;

        C4963a(boolean z, boolean z2, boolean z3, AbstractC4966d abstractC4966d) {
            this.f19122a = z;
            this.f19123b = z2;
            this.f19124c = z3;
            this.f19125d = abstractC4966d;
        }

        @Override // com.google.android.material.internal.C4962s.AbstractC4966d
        /* renamed from: a */
        public C1110e0 mo10194a(View view, C1110e0 c1110e0, C4967e c4967e) {
            if (this.f19122a) {
                c4967e.f19131d += c1110e0.m22837e();
            }
            boolean m10197h = C4962s.m10197h(view);
            if (this.f19123b) {
                if (m10197h) {
                    c4967e.f19130c += c1110e0.m22836f();
                } else {
                    c4967e.f19128a += c1110e0.m22836f();
                }
            }
            if (this.f19124c) {
                if (m10197h) {
                    c4967e.f19128a += c1110e0.m22835g();
                } else {
                    c4967e.f19130c += c1110e0.m22835g();
                }
            }
            c4967e.m10193a(view);
            AbstractC4966d abstractC4966d = this.f19125d;
            return abstractC4966d != null ? abstractC4966d.mo10194a(view, c1110e0, c4967e) : c1110e0;
        }
    }

    /* renamed from: com.google.android.material.internal.s$b */
    /* loaded from: classes.dex */
    public static class C4964b implements AbstractC1152q {

        /* renamed from: a */
        final /* synthetic */ AbstractC4966d f19126a;

        /* renamed from: b */
        final /* synthetic */ C4967e f19127b;

        C4964b(AbstractC4966d abstractC4966d, C4967e c4967e) {
            this.f19126a = abstractC4966d;
            this.f19127b = c4967e;
        }

        @Override // p006b.p028g.p038l.AbstractC1152q
        /* renamed from: a */
        public C1110e0 mo9903a(View view, C1110e0 c1110e0) {
            return this.f19126a.mo10194a(view, c1110e0, new C4967e(this.f19127b));
        }
    }

    /* renamed from: com.google.android.material.internal.s$c */
    /* loaded from: classes.dex */
    public static class View$OnAttachStateChangeListenerC4965c implements View.OnAttachStateChangeListener {
        View$OnAttachStateChangeListenerC4965c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            C1158w.m22580k0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: com.google.android.material.internal.s$d */
    /* loaded from: classes.dex */
    public interface AbstractC4966d {
        /* renamed from: a */
        C1110e0 mo10194a(View view, C1110e0 c1110e0, C4967e c4967e);
    }

    /* renamed from: com.google.android.material.internal.s$e */
    /* loaded from: classes.dex */
    public static class C4967e {

        /* renamed from: a */
        public int f19128a;

        /* renamed from: b */
        public int f19129b;

        /* renamed from: c */
        public int f19130c;

        /* renamed from: d */
        public int f19131d;

        public C4967e(int i, int i2, int i3, int i4) {
            this.f19128a = i;
            this.f19129b = i2;
            this.f19130c = i3;
            this.f19131d = i4;
        }

        public C4967e(C4967e c4967e) {
            this.f19128a = c4967e.f19128a;
            this.f19129b = c4967e.f19129b;
            this.f19130c = c4967e.f19130c;
            this.f19131d = c4967e.f19131d;
        }

        /* renamed from: a */
        public void m10193a(View view) {
            C1158w.m22641C0(view, this.f19128a, this.f19129b, this.f19130c, this.f19131d);
        }
    }

    /* renamed from: a */
    public static void m10204a(View view, AttributeSet attributeSet, int i, int i2, AbstractC4966d abstractC4966d) {
        TypedArray obtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, C2583l.f11575j3, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(C2583l.f11586k3, false);
        boolean z2 = obtainStyledAttributes.getBoolean(C2583l.f11597l3, false);
        boolean z3 = obtainStyledAttributes.getBoolean(C2583l.f11608m3, false);
        obtainStyledAttributes.recycle();
        m10203b(view, new C4963a(z, z2, z3, abstractC4966d));
    }

    /* renamed from: b */
    public static void m10203b(View view, AbstractC4966d abstractC4966d) {
        C1158w.m22643B0(view, new C4964b(abstractC4966d, new C4967e(C1158w.m22634G(view), view.getPaddingTop(), C1158w.m22636F(view), view.getPaddingBottom())));
        m10195j(view);
    }

    /* renamed from: c */
    public static float m10202c(Context context, int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* renamed from: d */
    public static ViewGroup m10201d(View view) {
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
    public static AbstractC4961r m10200e(View view) {
        return m10199f(m10201d(view));
    }

    /* renamed from: f */
    public static AbstractC4961r m10199f(View view) {
        if (view == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 18 ? new C4960q(view) : C4958p.m10212c(view);
    }

    /* renamed from: g */
    public static float m10198g(View view) {
        float f = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f += C1158w.m22557w((View) parent);
        }
        return f;
    }

    /* renamed from: h */
    public static boolean m10197h(View view) {
        return C1158w.m22644B(view) == 1;
    }

    /* renamed from: i */
    public static PorterDuff.Mode m10196i(int i, PorterDuff.Mode mode) {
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
    public static void m10195j(View view) {
        if (C1158w.m22612R(view)) {
            C1158w.m22580k0(view);
        } else {
            view.addOnAttachStateChangeListener(new View$OnAttachStateChangeListenerC4965c());
        }
    }
}
