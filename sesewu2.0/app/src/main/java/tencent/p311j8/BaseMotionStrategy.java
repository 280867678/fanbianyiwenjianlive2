package tencent.p311j8;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.ArrayList;
import java.util.Objects;
import tencent.p682v7.AnimationUtils;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p682v7.MotionSpec;

/* renamed from: tencent.j8.b */
/* loaded from: classes.dex */
public abstract class BaseMotionStrategy implements MotionStrategy {

    /* renamed from: a */
    public final Context f11600a;

    /* renamed from: b */
    public final ExtendedFloatingActionButton f11601b;

    /* renamed from: c */
    public final ArrayList<Animator.AnimatorListener> f11602c = new ArrayList<>();

    /* renamed from: d */
    public final AnimatorTracker f11603d;

    /* renamed from: e */
    public MotionSpec f11604e;

    /* renamed from: f */
    public MotionSpec f11605f;

    /* compiled from: BaseMotionStrategy.java */
    /* renamed from: tencent.j8.b$a */
    /* loaded from: classes.dex */
    public class C2602a extends Property<ExtendedFloatingActionButton, Float> {
        public C2602a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            ExtendedFloatingActionButton extendedFloatingActionButton2 = extendedFloatingActionButton;
            return Float.valueOf(AnimationUtils.m2383a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton2.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton2.f2197O.getColorForState(extendedFloatingActionButton2.getDrawableState(), BaseMotionStrategy.this.f11601b.f2197O.getDefaultColor()))));
        }

        @Override // android.util.Property
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f) {
            ExtendedFloatingActionButton extendedFloatingActionButton2 = extendedFloatingActionButton;
            Float f2 = f;
            int colorForState = extendedFloatingActionButton2.f2197O.getColorForState(extendedFloatingActionButton2.getDrawableState(), BaseMotionStrategy.this.f11601b.f2197O.getDefaultColor());
            ColorStateList valueOf = ColorStateList.valueOf(Color.argb((int) (AnimationUtils.m2383a(0.0f, Color.alpha(colorForState) / 255.0f, f2.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f2.floatValue() == 1.0f) {
                extendedFloatingActionButton2.m11784l(extendedFloatingActionButton2.f2197O);
            } else {
                extendedFloatingActionButton2.m11784l(valueOf);
            }
        }
    }

    public BaseMotionStrategy(ExtendedFloatingActionButton extendedFloatingActionButton, AnimatorTracker aVar) {
        this.f11601b = extendedFloatingActionButton;
        this.f11600a = extendedFloatingActionButton.getContext();
        this.f11603d = aVar;
    }

    @Override // tencent.p311j8.MotionStrategy
    /* renamed from: a */
    public void mo7768a() {
        this.f11603d.f11599a = null;
    }

    @Override // tencent.p311j8.MotionStrategy
    /* renamed from: b */
    public void mo7767b() {
        this.f11603d.f11599a = null;
    }

    @Override // tencent.p311j8.MotionStrategy
    /* renamed from: e */
    public AnimatorSet mo7764e() {
        return m7800h(m7799i());
    }

    /* renamed from: h */
    public AnimatorSet m7800h(MotionSpec hVar) {
        ArrayList arrayList = new ArrayList();
        if (hVar.m2296g("opacity")) {
            arrayList.add(hVar.m2299d("opacity", this.f11601b, View.ALPHA));
        }
        if (hVar.m2296g("scale")) {
            arrayList.add(hVar.m2299d("scale", this.f11601b, View.SCALE_Y));
            arrayList.add(hVar.m2299d("scale", this.f11601b, View.SCALE_X));
        }
        if (hVar.m2296g("width")) {
            arrayList.add(hVar.m2299d("width", this.f11601b, ExtendedFloatingActionButton.f2189P));
        }
        if (hVar.m2296g("height")) {
            arrayList.add(hVar.m2299d("height", this.f11601b, ExtendedFloatingActionButton.f2190Q));
        }
        if (hVar.m2296g("paddingStart")) {
            arrayList.add(hVar.m2299d("paddingStart", this.f11601b, ExtendedFloatingActionButton.f2191R));
        }
        if (hVar.m2296g("paddingEnd")) {
            arrayList.add(hVar.m2299d("paddingEnd", this.f11601b, ExtendedFloatingActionButton.f2192S));
        }
        if (hVar.m2296g("labelOpacity")) {
            arrayList.add(hVar.m2299d("labelOpacity", this.f11601b, new C2602a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m2333k0(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: i */
    public final MotionSpec m7799i() {
        MotionSpec hVar = this.f11605f;
        if (hVar != null) {
            return hVar;
        }
        if (this.f11604e == null) {
            this.f11604e = MotionSpec.m2301b(this.f11600a, mo7766c());
        }
        MotionSpec hVar2 = this.f11604e;
        Objects.requireNonNull(hVar2);
        return hVar2;
    }

    @Override // tencent.p311j8.MotionStrategy
    public void onAnimationStart(Animator animator) {
        AnimatorTracker aVar = this.f11603d;
        Animator animator2 = aVar.f11599a;
        if (animator2 != null) {
            animator2.cancel();
        }
        aVar.f11599a = animator;
    }
}
