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
import p006b.p028g.p037k.C1081h;
import p063c.p118i.p119a.p166b.p168m.C2560a;
import p063c.p118i.p119a.p166b.p168m.C2561b;
import p063c.p118i.p119a.p166b.p168m.C2567h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.floatingactionbutton.b */
/* loaded from: classes.dex */
public abstract class AbstractC4822b implements AbstractC4842f {

    /* renamed from: a */
    private final Context f18681a;

    /* renamed from: b */
    private final ExtendedFloatingActionButton f18682b;

    /* renamed from: c */
    private final ArrayList<Animator.AnimatorListener> f18683c = new ArrayList<>();

    /* renamed from: d */
    private final C4821a f18684d;

    /* renamed from: e */
    private C2567h f18685e;

    /* renamed from: f */
    private C2567h f18686f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.b$a */
    /* loaded from: classes.dex */
    public class C4823a extends Property<ExtendedFloatingActionButton, Float> {
        C4823a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(C2560a.m16771a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.f18634M.getColorForState(extendedFloatingActionButton.getDrawableState(), AbstractC4822b.this.f18682b.f18634M.getDefaultColor()))));
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f) {
            int colorForState = extendedFloatingActionButton.f18634M.getColorForState(extendedFloatingActionButton.getDrawableState(), AbstractC4822b.this.f18682b.f18634M.getDefaultColor());
            ColorStateList valueOf = ColorStateList.valueOf(Color.argb((int) (C2560a.m16771a(0.0f, Color.alpha(colorForState) / 255.0f, f.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f.floatValue() == 1.0f) {
                extendedFloatingActionButton.m9658D(extendedFloatingActionButton.f18634M);
            } else {
                extendedFloatingActionButton.m9658D(valueOf);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC4822b(ExtendedFloatingActionButton extendedFloatingActionButton, C4821a c4821a) {
        this.f18682b = extendedFloatingActionButton;
        this.f18681a = extendedFloatingActionButton.getContext();
        this.f18684d = c4821a;
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
    /* renamed from: a */
    public void mo9503a() {
        this.f18684d.m9585b();
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
    /* renamed from: d */
    public C2567h mo9500d() {
        return this.f18686f;
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
    /* renamed from: f */
    public void mo9498f() {
        this.f18684d.m9585b();
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
    /* renamed from: g */
    public final void mo9497g(C2567h c2567h) {
        this.f18686f = c2567h;
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
    /* renamed from: h */
    public AnimatorSet mo9496h() {
        return m9582l(m9581m());
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
    /* renamed from: i */
    public final List<Animator.AnimatorListener> mo9495i() {
        return this.f18683c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public AnimatorSet m9582l(C2567h c2567h) {
        ArrayList arrayList = new ArrayList();
        if (c2567h.m16750j("opacity")) {
            arrayList.add(c2567h.m16754f("opacity", this.f18682b, View.ALPHA));
        }
        if (c2567h.m16750j("scale")) {
            arrayList.add(c2567h.m16754f("scale", this.f18682b, View.SCALE_Y));
            arrayList.add(c2567h.m16754f("scale", this.f18682b, View.SCALE_X));
        }
        if (c2567h.m16750j("width")) {
            arrayList.add(c2567h.m16754f("width", this.f18682b, ExtendedFloatingActionButton.f18620t));
        }
        if (c2567h.m16750j("height")) {
            arrayList.add(c2567h.m16754f("height", this.f18682b, ExtendedFloatingActionButton.f18621u));
        }
        if (c2567h.m16750j("paddingStart")) {
            arrayList.add(c2567h.m16754f("paddingStart", this.f18682b, ExtendedFloatingActionButton.f18622v));
        }
        if (c2567h.m16750j("paddingEnd")) {
            arrayList.add(c2567h.m16754f("paddingEnd", this.f18682b, ExtendedFloatingActionButton.f18623w));
        }
        if (c2567h.m16750j("labelOpacity")) {
            arrayList.add(c2567h.m16754f("labelOpacity", this.f18682b, new C4823a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        C2561b.m16768a(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: m */
    public final C2567h m9581m() {
        C2567h c2567h = this.f18686f;
        if (c2567h != null) {
            return c2567h;
        }
        if (this.f18685e == null) {
            this.f18685e = C2567h.m16756d(this.f18681a, mo9502b());
        }
        return (C2567h) C1081h.m21851c(this.f18685e);
    }

    @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
    public void onAnimationStart(Animator animator) {
        this.f18684d.m9584c(animator);
    }
}
