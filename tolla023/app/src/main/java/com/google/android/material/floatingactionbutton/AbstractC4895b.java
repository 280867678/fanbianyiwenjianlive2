package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p037k.C1089h;
import p063c.p120j.p121a.p168b.p170m.C2584a;
import p063c.p120j.p121a.p168b.p170m.C2585b;
import p063c.p120j.p121a.p168b.p170m.C2591h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.floatingactionbutton.b */
/* loaded from: classes.dex */
public abstract class AbstractC4895b implements AbstractC4915f {

    /* renamed from: a */
    private final Context f18854a;

    /* renamed from: b */
    private final ExtendedFloatingActionButton f18855b;

    /* renamed from: c */
    private final ArrayList<Animator.AnimatorListener> f18856c = new ArrayList<>();

    /* renamed from: d */
    private final C4894a f18857d;

    /* renamed from: e */
    private C2591h f18858e;

    /* renamed from: f */
    private C2591h f18859f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.b$a */
    /* loaded from: classes.dex */
    public class C4896a extends Property<ExtendedFloatingActionButton, Float> {
        C4896a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(C2584a.m17778a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.f18807M.getColorForState(extendedFloatingActionButton.getDrawableState(), AbstractC4895b.this.f18855b.f18807M.getDefaultColor()))));
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f) {
            int colorForState = extendedFloatingActionButton.f18807M.getColorForState(extendedFloatingActionButton.getDrawableState(), AbstractC4895b.this.f18855b.f18807M.getDefaultColor());
            ColorStateList valueOf = ColorStateList.valueOf(Color.argb((int) (C2584a.m17778a(0.0f, Color.alpha(colorForState) / 255.0f, f.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f.floatValue() == 1.0f) {
                extendedFloatingActionButton.m10568D(extendedFloatingActionButton.f18807M);
            } else {
                extendedFloatingActionButton.m10568D(valueOf);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC4895b(ExtendedFloatingActionButton extendedFloatingActionButton, C4894a c4894a) {
        this.f18855b = extendedFloatingActionButton;
        this.f18854a = extendedFloatingActionButton.getContext();
        this.f18857d = c4894a;
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
    /* renamed from: a */
    public void mo10413a() {
        this.f18857d.m10495b();
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
    /* renamed from: d */
    public C2591h mo10410d() {
        return this.f18859f;
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
    /* renamed from: f */
    public void mo10408f() {
        this.f18857d.m10495b();
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
    /* renamed from: g */
    public final void mo10407g(C2591h c2591h) {
        this.f18859f = c2591h;
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
    /* renamed from: h */
    public AnimatorSet mo10406h() {
        return m10492l(m10491m());
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
    /* renamed from: i */
    public final List<Animator.AnimatorListener> mo10405i() {
        return this.f18856c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public AnimatorSet m10492l(C2591h c2591h) {
        ArrayList arrayList = new ArrayList();
        if (c2591h.m17757j("opacity")) {
            arrayList.add(c2591h.m17761f("opacity", this.f18855b, View.ALPHA));
        }
        if (c2591h.m17757j("scale")) {
            arrayList.add(c2591h.m17761f("scale", this.f18855b, View.SCALE_Y));
            arrayList.add(c2591h.m17761f("scale", this.f18855b, View.SCALE_X));
        }
        if (c2591h.m17757j("width")) {
            arrayList.add(c2591h.m17761f("width", this.f18855b, ExtendedFloatingActionButton.f18793t));
        }
        if (c2591h.m17757j("height")) {
            arrayList.add(c2591h.m17761f("height", this.f18855b, ExtendedFloatingActionButton.f18794u));
        }
        if (c2591h.m17757j("paddingStart")) {
            arrayList.add(c2591h.m17761f("paddingStart", this.f18855b, ExtendedFloatingActionButton.f18795v));
        }
        if (c2591h.m17757j("paddingEnd")) {
            arrayList.add(c2591h.m17761f("paddingEnd", this.f18855b, ExtendedFloatingActionButton.f18796w));
        }
        if (c2591h.m17757j("labelOpacity")) {
            arrayList.add(c2591h.m17761f("labelOpacity", this.f18855b, new C4896a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        C2585b.m17775a(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: m */
    public final C2591h m10491m() {
        C2591h c2591h = this.f18859f;
        if (c2591h != null) {
            return c2591h;
        }
        if (this.f18858e == null) {
            this.f18858e = C2591h.m17763d(this.f18854a, mo10412b());
        }
        return (C2591h) C1089h.m22896c(this.f18858e);
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
    public void onAnimationStart(Animator animator) {
        this.f18857d.m10494c(animator);
    }
}
