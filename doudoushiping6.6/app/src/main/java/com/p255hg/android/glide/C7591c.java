package com.p255hg.android.glide;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0225au;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentActivity;
import android.view.View;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import java.io.File;

/* renamed from: com.hg.android.glide.c */
/* loaded from: classes4.dex */
public final class C7591c {
    private C7591c() {
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static File m44527a(@AbstractC0208af Context context) {
        return Glide.getPhotoCacheDir(context);
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static File m44525a(@AbstractC0208af Context context, @AbstractC0208af String str) {
        return Glide.getPhotoCacheDir(context, str);
    }

    @AbstractC0208af
    /* renamed from: b */
    public static Glide m44520b(@AbstractC0208af Context context) {
        return Glide.get(context);
    }

    @SuppressLint({"VisibleForTests"})
    @AbstractC0225au
    @Deprecated
    /* renamed from: a */
    public static void m44521a(Glide glide) {
        Glide.init(glide);
    }

    @SuppressLint({"VisibleForTests"})
    @AbstractC0225au
    /* renamed from: a */
    public static void m44526a(@AbstractC0208af Context context, @AbstractC0208af GlideBuilder glideBuilder) {
        Glide.init(context, glideBuilder);
    }

    @SuppressLint({"VisibleForTests"})
    @AbstractC0225au
    /* renamed from: a */
    public static void m44530a() {
        Glide.tearDown();
    }

    @AbstractC0208af
    /* renamed from: c */
    public static C7594f m44519c(@AbstractC0208af Context context) {
        return (C7594f) Glide.with(context);
    }

    @AbstractC0208af
    /* renamed from: a */
    public static C7594f m44529a(@AbstractC0208af Activity activity) {
        return (C7594f) Glide.with(activity);
    }

    @AbstractC0208af
    /* renamed from: a */
    public static C7594f m44523a(@AbstractC0208af FragmentActivity fragmentActivity) {
        return (C7594f) Glide.with(fragmentActivity);
    }

    @AbstractC0208af
    /* renamed from: a */
    public static C7594f m44524a(@AbstractC0208af Fragment fragment) {
        return (C7594f) Glide.with(fragment);
    }

    @AbstractC0208af
    @Deprecated
    /* renamed from: a */
    public static C7594f m44528a(@AbstractC0208af android.app.Fragment fragment) {
        return (C7594f) Glide.with(fragment);
    }

    @AbstractC0208af
    /* renamed from: a */
    public static C7594f m44522a(@AbstractC0208af View view) {
        return (C7594f) Glide.with(view);
    }
}
