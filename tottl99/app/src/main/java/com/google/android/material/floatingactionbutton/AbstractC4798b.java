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
import p006b.p028g.p037k.C1063h;
import p063c.p118i.p119a.p166b.p168m.C2542a;
import p063c.p118i.p119a.p166b.p168m.C2543b;
import p063c.p118i.p119a.p166b.p168m.C2549h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.floatingactionbutton.b */
/* loaded from: classes.dex */
public abstract class AbstractC4798b implements AbstractC4818f {

    /* renamed from: a */
    private final Context f18668a;

    /* renamed from: b */
    private final ExtendedFloatingActionButton f18669b;

    /* renamed from: c */
    private final ArrayList<Animator.AnimatorListener> f18670c = new ArrayList<>();

    /* renamed from: d */
    private final C4797a f18671d;

    /* renamed from: e */
    private C2549h f18672e;

    /* renamed from: f */
    private C2549h f18673f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.b$a */
    /* loaded from: classes.dex */
    public class C4799a extends Property<ExtendedFloatingActionButton, Float> {
        C4799a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(C2542a.m12641a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.f18621M.getColorForState(extendedFloatingActionButton.getDrawableState(), AbstractC4798b.this.f18669b.f18621M.getDefaultColor()))));
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f) {
            int colorForState = extendedFloatingActionButton.f18621M.getColorForState(extendedFloatingActionButton.getDrawableState(), AbstractC4798b.this.f18669b.f18621M.getDefaultColor());
            ColorStateList valueOf = ColorStateList.valueOf(Color.argb((int) (C2542a.m12641a(0.0f, Color.alpha(colorForState) / 255.0f, f.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f.floatValue() == 1.0f) {
                extendedFloatingActionButton.mo17163D(extendedFloatingActionButton.f18621M);
            } else {
                extendedFloatingActionButton.mo17163D(valueOf);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC4798b(ExtendedFloatingActionButton extendedFloatingActionButton, C4797a c4797a) {
        this.f18669b = extendedFloatingActionButton;
        this.f18668a = extendedFloatingActionButton.getContext();
        this.f18671d = c4797a;
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
    /* renamed from: a */
    public void mo17220a() {
        this.f18671d.mo17298b();
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
    /* renamed from: d */
    public C2549h mo17300d() {
        return this.f18673f;
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
    /* renamed from: f */
    public void mo17216f() {
        this.f18671d.mo17298b();
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
    /* renamed from: g */
    public final void mo17301g(C2549h c2549h) {
        this.f18673f = c2549h;
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
    /* renamed from: h */
    public AnimatorSet mo17217h() {
        return mo17303l(mo17304m());
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
    /* renamed from: i */
    public final List<Animator.AnimatorListener> mo17302i() {
        return this.f18670c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public AnimatorSet mo17303l(C2549h c2549h) {
        ArrayList arrayList = new ArrayList();
        if (c2549h.mo9187j("opacity")) {
            arrayList.add(c2549h.mo9182f("opacity", this.f18669b, View.ALPHA));
        }
        if (c2549h.mo9187j("scale")) {
            arrayList.add(c2549h.mo9182f("scale", this.f18669b, View.SCALE_Y));
            arrayList.add(c2549h.mo9182f("scale", this.f18669b, View.SCALE_X));
        }
        if (c2549h.mo9187j("width")) {
            arrayList.add(c2549h.mo9182f("width", this.f18669b, ExtendedFloatingActionButton.f18607t));
        }
        if (c2549h.mo9187j("height")) {
            arrayList.add(c2549h.mo9182f("height", this.f18669b, ExtendedFloatingActionButton.f18608u));
        }
        if (c2549h.mo9187j("paddingStart")) {
            arrayList.add(c2549h.mo9182f("paddingStart", this.f18669b, ExtendedFloatingActionButton.f18609v));
        }
        if (c2549h.mo9187j("paddingEnd")) {
            arrayList.add(c2549h.mo9182f("paddingEnd", this.f18669b, ExtendedFloatingActionButton.f18610w));
        }
        if (c2549h.mo9187j("labelOpacity")) {
            arrayList.add(c2549h.mo9182f("labelOpacity", this.f18669b, new C4799a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        C2543b.m12644a(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: m */
    public final C2549h mo17304m() {
        C2549h c2549h = this.f18673f;
        if (c2549h != null) {
            return c2549h;
        }
        if (this.f18672e == null) {
            this.f18672e = C2549h.m12657d(this.f18668a, mo17213b());
        }
        return (C2549h) C1063h.m5965c(this.f18672e);
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
    public void onAnimationStart(Animator animator) {
        this.f18671d.mo17299c(animator);
    }
}
