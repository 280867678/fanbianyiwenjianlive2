package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.util.Preconditions;
import com.google.android.material.C3162R;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shadow.ShadowViewDelegate;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class FloatingActionButtonImplLollipop extends FloatingActionButtonImpl {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class AlwaysStatefulMaterialShapeDrawable extends MaterialShapeDrawable {
        public AlwaysStatefulMaterialShapeDrawable(ShapeAppearanceModel shapeAppearanceModel) {
            super(shapeAppearanceModel);
        }

        @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    public FloatingActionButtonImplLollipop(FloatingActionButton floatingActionButton, ShadowViewDelegate shadowViewDelegate) {
        super(floatingActionButton, shadowViewDelegate);
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    public void mo20704a(ColorStateList colorStateList, @Nullable PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable drawable;
        this.f22899i = mo20708a();
        this.f22899i.setTintList(colorStateList);
        if (mode != null) {
            this.f22899i.setTintMode(mode);
        }
        this.f22899i.m20202a(this.f22891F.getContext());
        if (i > 0) {
            this.f22901k = m20705a(i, colorStateList);
            BorderDrawable borderDrawable = this.f22901k;
            Preconditions.m39784a(borderDrawable);
            MaterialShapeDrawable materialShapeDrawable = this.f22899i;
            Preconditions.m39784a(materialShapeDrawable);
            drawable = new LayerDrawable(new Drawable[]{borderDrawable, materialShapeDrawable});
        } else {
            this.f22901k = null;
            drawable = this.f22899i;
        }
        this.f22900j = new RippleDrawable(RippleUtils.m20228b(colorStateList2), drawable, null);
        this.f22902l = this.f22900j;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: b */
    public void mo20701b(@Nullable ColorStateList colorStateList) {
        Drawable drawable = this.f22900j;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(RippleUtils.m20228b(colorStateList));
        } else {
            super.mo20701b(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: e */
    public float mo20700e() {
        return this.f22891F.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: o */
    public void mo20699o() {
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: q */
    public void mo20698q() {
        m20762B();
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: v */
    public boolean mo20697v() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: w */
    public boolean mo20696w() {
        return this.f22892G.mo20218a() || !m20716y();
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: z */
    public void mo20695z() {
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    public void mo20706a(float f, float f2, float f3) {
        if (Build.VERSION.SDK_INT == 21) {
            this.f22891F.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(FloatingActionButtonImpl.f22880b, m20707a(f, f3));
            stateListAnimator.addState(FloatingActionButtonImpl.f22881c, m20707a(f, f2));
            stateListAnimator.addState(FloatingActionButtonImpl.f22882d, m20707a(f, f2));
            stateListAnimator.addState(FloatingActionButtonImpl.f22883e, m20707a(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.f22891F, "elevation", f).setDuration(0L));
            int i = Build.VERSION.SDK_INT;
            if (i >= 22 && i <= 24) {
                FloatingActionButton floatingActionButton = this.f22891F;
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.f22891F, View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(FloatingActionButtonImpl.f22879a);
            stateListAnimator.addState(FloatingActionButtonImpl.f22884f, animatorSet);
            stateListAnimator.addState(FloatingActionButtonImpl.f22885g, m20707a(0.0f, 0.0f));
            this.f22891F.setStateListAnimator(stateListAnimator);
        }
        if (mo20696w()) {
            m20762B();
        }
    }

    @NonNull
    /* renamed from: a */
    public final Animator m20707a(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f22891F, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f22891F, View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(FloatingActionButtonImpl.f22879a);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    public void mo20702a(int[] iArr) {
        if (Build.VERSION.SDK_INT != 21) {
            return;
        }
        if (this.f22891F.isEnabled()) {
            this.f22891F.setElevation(this.f22905o);
            if (this.f22891F.isPressed()) {
                this.f22891F.setTranslationZ(this.f22907q);
            } else if (this.f22891F.isFocused() || this.f22891F.isHovered()) {
                this.f22891F.setTranslationZ(this.f22906p);
            } else {
                this.f22891F.setTranslationZ(0.0f);
            }
        } else {
            this.f22891F.setElevation(0.0f);
            this.f22891F.setTranslationZ(0.0f);
        }
    }

    @NonNull
    /* renamed from: a */
    public BorderDrawable m20705a(int i, ColorStateList colorStateList) {
        Context context = this.f22891F.getContext();
        ShapeAppearanceModel shapeAppearanceModel = this.f22898h;
        Preconditions.m39784a(shapeAppearanceModel);
        BorderDrawable borderDrawable = new BorderDrawable(shapeAppearanceModel);
        borderDrawable.m20843a(ContextCompat.m40149a(context, C3162R.C3164color.design_fab_stroke_top_outer_color), ContextCompat.m40149a(context, C3162R.C3164color.design_fab_stroke_top_inner_color), ContextCompat.m40149a(context, C3162R.C3164color.design_fab_stroke_end_inner_color), ContextCompat.m40149a(context, C3162R.C3164color.design_fab_stroke_end_outer_color));
        borderDrawable.m20844a(i);
        borderDrawable.m20842a(colorStateList);
        return borderDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    @NonNull
    /* renamed from: a */
    public MaterialShapeDrawable mo20708a() {
        ShapeAppearanceModel shapeAppearanceModel = this.f22898h;
        Preconditions.m39784a(shapeAppearanceModel);
        return new AlwaysStatefulMaterialShapeDrawable(shapeAppearanceModel);
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* renamed from: a */
    public void mo20703a(@NonNull Rect rect) {
        if (this.f22892G.mo20218a()) {
            super.mo20703a(rect);
        } else if (!m20716y()) {
            int sizeDimension = (this.f22908r - this.f22891F.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        } else {
            rect.set(0, 0, 0, 0);
        }
    }
}
