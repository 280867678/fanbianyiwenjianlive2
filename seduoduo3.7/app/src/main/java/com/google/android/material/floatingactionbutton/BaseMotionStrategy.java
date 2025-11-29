package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.MotionSpec;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseMotionStrategy implements MotionStrategy {

    /* renamed from: a */
    public final Context f22805a;
    @NonNull

    /* renamed from: b */
    public final ExtendedFloatingActionButton f22806b;

    /* renamed from: c */
    public final ArrayList<Animator.AnimatorListener> f22807c = new ArrayList<>();

    /* renamed from: d */
    public final AnimatorTracker f22808d;
    @Nullable

    /* renamed from: e */
    public MotionSpec f22809e;
    @Nullable

    /* renamed from: f */
    public MotionSpec f22810f;

    public BaseMotionStrategy(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton, AnimatorTracker animatorTracker) {
        this.f22806b = extendedFloatingActionButton;
        this.f22805a = extendedFloatingActionButton.getContext();
        this.f22808d = animatorTracker;
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    @Nullable
    /* renamed from: b */
    public MotionSpec mo20691b() {
        return this.f22810f;
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    @CallSuper
    /* renamed from: d */
    public void mo20689d() {
        this.f22808d.m20851b();
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    @CallSuper
    /* renamed from: f */
    public void mo20687f() {
        this.f22808d.m20851b();
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    /* renamed from: g */
    public AnimatorSet mo20686g() {
        return m20849b(m20848i());
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    @NonNull
    /* renamed from: h */
    public final List<Animator.AnimatorListener> mo20685h() {
        return this.f22807c;
    }

    /* renamed from: i */
    public final MotionSpec m20848i() {
        MotionSpec motionSpec = this.f22810f;
        if (motionSpec != null) {
            return motionSpec;
        }
        if (this.f22809e == null) {
            this.f22809e = MotionSpec.m21817a(this.f22805a, mo20688e());
        }
        MotionSpec motionSpec2 = this.f22809e;
        Preconditions.m39784a(motionSpec2);
        return motionSpec2;
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    @CallSuper
    public void onAnimationStart(Animator animator) {
        this.f22808d.m20852a(animator);
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    /* renamed from: a */
    public final void mo20693a(@Nullable MotionSpec motionSpec) {
        this.f22810f = motionSpec;
    }

    @NonNull
    /* renamed from: b */
    public AnimatorSet m20849b(@NonNull MotionSpec motionSpec) {
        ArrayList arrayList = new ArrayList();
        if (motionSpec.m21807c("opacity")) {
            arrayList.add(motionSpec.m21812a("opacity", (String) this.f22806b, (Property<String, ?>) View.ALPHA));
        }
        if (motionSpec.m21807c("scale")) {
            arrayList.add(motionSpec.m21812a("scale", (String) this.f22806b, (Property<String, ?>) View.SCALE_Y));
            arrayList.add(motionSpec.m21812a("scale", (String) this.f22806b, (Property<String, ?>) View.SCALE_X));
        }
        if (motionSpec.m21807c("width")) {
            arrayList.add(motionSpec.m21812a("width", (String) this.f22806b, (Property<String, ?>) ExtendedFloatingActionButton.f22828t));
        }
        if (motionSpec.m21807c("height")) {
            arrayList.add(motionSpec.m21812a("height", (String) this.f22806b, (Property<String, ?>) ExtendedFloatingActionButton.f22829u));
        }
        if (motionSpec.m21807c("paddingStart")) {
            arrayList.add(motionSpec.m21812a("paddingStart", (String) this.f22806b, (Property<String, ?>) ExtendedFloatingActionButton.f22830v));
        }
        if (motionSpec.m21807c("paddingEnd")) {
            arrayList.add(motionSpec.m21812a("paddingEnd", (String) this.f22806b, (Property<String, ?>) ExtendedFloatingActionButton.f22831w));
        }
        if (motionSpec.m21807c("labelOpacity")) {
            arrayList.add(motionSpec.m21812a("labelOpacity", (String) this.f22806b, (Property<String, ?>) new Property<ExtendedFloatingActionButton, Float>(Float.class, "LABEL_OPACITY_PROPERTY") { // from class: com.google.android.material.floatingactionbutton.BaseMotionStrategy.1
                /* renamed from: a */
                public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
                    return Float.valueOf(AnimationUtils.m21830a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.f22842K.getColorForState(extendedFloatingActionButton.getDrawableState(), BaseMotionStrategy.this.f22806b.f22842K.getDefaultColor()))));
                }

                /* renamed from: a */
                public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f) {
                    int colorForState = extendedFloatingActionButton.f22842K.getColorForState(extendedFloatingActionButton.getDrawableState(), BaseMotionStrategy.this.f22806b.f22842K.getDefaultColor());
                    ColorStateList valueOf = ColorStateList.valueOf(Color.argb((int) (AnimationUtils.m21830a(0.0f, Color.alpha(colorForState) / 255.0f, f.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
                    if (f.floatValue() == 1.0f) {
                        extendedFloatingActionButton.m20839a(extendedFloatingActionButton.f22842K);
                    } else {
                        extendedFloatingActionButton.m20839a(valueOf);
                    }
                }
            }));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m21827a(animatorSet, arrayList);
        return animatorSet;
    }
}
