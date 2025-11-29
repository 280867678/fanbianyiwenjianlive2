package com.gen.p172mh.webapp_extensions.utils;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.TranslateAnimation;

/* renamed from: com.gen.mh.webapp_extensions.utils.a */
/* loaded from: classes4.dex */
public class C5448a {

    /* renamed from: a */
    private static final String f15867a = "a";

    /* renamed from: a */
    public static TranslateAnimation m52118a(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(i);
        return translateAnimation;
    }

    /* renamed from: b */
    public static TranslateAnimation m52116b(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(i);
        return translateAnimation;
    }

    /* renamed from: c */
    public static TranslateAnimation m52115c(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, -1.0f, 1, 0.0f);
        translateAnimation.setDuration(i);
        return translateAnimation;
    }

    /* renamed from: d */
    public static TranslateAnimation m52114d(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
        translateAnimation.setDuration(i);
        return translateAnimation;
    }

    /* renamed from: e */
    public static TranslateAnimation m52113e(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(i);
        return translateAnimation;
    }

    /* renamed from: f */
    public static TranslateAnimation m52112f(int i) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(i);
        return translateAnimation;
    }

    /* renamed from: a */
    public static void m52117a(View view, String str, float f, float f2, int i) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, str, f, f2);
        ofFloat.setDuration(i);
        ofFloat.start();
    }
}
