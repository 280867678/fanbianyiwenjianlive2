package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.math.MathUtils;

/* loaded from: classes.dex */
public interface CircularRevealWidget extends CircularRevealHelper.Delegate {

    /* loaded from: classes.dex */
    public static class CircularRevealEvaluator implements TypeEvaluator<RevealInfo> {

        /* renamed from: a */
        public static final TypeEvaluator<RevealInfo> f22639a = new CircularRevealEvaluator();

        /* renamed from: b */
        public final RevealInfo f22640b = new RevealInfo();

        @NonNull
        /* renamed from: a */
        public RevealInfo evaluate(float f, @NonNull RevealInfo revealInfo, @NonNull RevealInfo revealInfo2) {
            this.f22640b.m21067a(MathUtils.m20466b(revealInfo.f22643a, revealInfo2.f22643a, f), MathUtils.m20466b(revealInfo.f22644b, revealInfo2.f22644b, f), MathUtils.m20466b(revealInfo.f22645c, revealInfo2.f22645c, f));
            return this.f22640b;
        }
    }

    /* loaded from: classes.dex */
    public static class CircularRevealProperty extends Property<CircularRevealWidget, RevealInfo> {

        /* renamed from: a */
        public static final Property<CircularRevealWidget, RevealInfo> f22641a = new CircularRevealProperty("circularReveal");

        public CircularRevealProperty(String str) {
            super(RevealInfo.class, str);
        }

        @Nullable
        /* renamed from: a */
        public RevealInfo get(@NonNull CircularRevealWidget circularRevealWidget) {
            return circularRevealWidget.getRevealInfo();
        }

        /* renamed from: a */
        public void set(@NonNull CircularRevealWidget circularRevealWidget, @Nullable RevealInfo revealInfo) {
            circularRevealWidget.setRevealInfo(revealInfo);
        }
    }

    /* loaded from: classes.dex */
    public static class CircularRevealScrimColorProperty extends Property<CircularRevealWidget, Integer> {

        /* renamed from: a */
        public static final Property<CircularRevealWidget, Integer> f22642a = new CircularRevealScrimColorProperty("circularRevealScrimColor");

        public CircularRevealScrimColorProperty(String str) {
            super(Integer.class, str);
        }

        @NonNull
        /* renamed from: a */
        public Integer get(@NonNull CircularRevealWidget circularRevealWidget) {
            return Integer.valueOf(circularRevealWidget.getCircularRevealScrimColor());
        }

        /* renamed from: a */
        public void set(@NonNull CircularRevealWidget circularRevealWidget, @NonNull Integer num) {
            circularRevealWidget.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* loaded from: classes.dex */
    public static class RevealInfo {

        /* renamed from: a */
        public float f22643a;

        /* renamed from: b */
        public float f22644b;

        /* renamed from: c */
        public float f22645c;

        /* renamed from: a */
        public void m21067a(float f, float f2, float f3) {
            this.f22643a = f;
            this.f22644b = f2;
            this.f22645c = f3;
        }

        public RevealInfo() {
        }

        public RevealInfo(float f, float f2, float f3) {
            this.f22643a = f;
            this.f22644b = f2;
            this.f22645c = f3;
        }

        /* renamed from: a */
        public void m21066a(@NonNull RevealInfo revealInfo) {
            m21067a(revealInfo.f22643a, revealInfo.f22644b, revealInfo.f22645c);
        }

        /* renamed from: a */
        public boolean m21068a() {
            return this.f22645c == Float.MAX_VALUE;
        }

        public RevealInfo(@NonNull RevealInfo revealInfo) {
            this(revealInfo.f22643a, revealInfo.f22644b, revealInfo.f22645c);
        }
    }

    /* renamed from: a */
    void mo21065a();

    /* renamed from: b */
    void mo21063b();

    @ColorInt
    int getCircularRevealScrimColor();

    @Nullable
    RevealInfo getRevealInfo();

    void setCircularRevealOverlayDrawable(@Nullable Drawable drawable);

    void setCircularRevealScrimColor(@ColorInt int i);

    void setRevealInfo(@Nullable RevealInfo revealInfo);
}
