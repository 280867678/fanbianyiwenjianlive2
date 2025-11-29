package com.niming.framework.image;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import java.io.File;

/* renamed from: com.niming.framework.image.a */
/* loaded from: classes2.dex */
public final class GlideApp {
    private GlideApp() {
    }

    @Nullable
    /* renamed from: a */
    public static File m9652a(@NonNull Context context) {
        return Glide.m25522a(context);
    }

    @Nullable
    /* renamed from: a */
    public static File m9650a(@NonNull Context context, @NonNull String str) {
        return Glide.m25518a(context, str);
    }

    @NonNull
    /* renamed from: b */
    public static Glide m9645b(@NonNull Context context) {
        return Glide.m25507b(context);
    }

    @SuppressLint({"VisibleForTests"})
    @VisibleForTesting
    @Deprecated
    /* renamed from: a */
    public static void m9646a(Glide cVar) {
        Glide.m25513a(cVar);
    }

    @SuppressLint({"VisibleForTests"})
    @VisibleForTesting
    /* renamed from: a */
    public static void m9651a(@NonNull Context context, @NonNull GlideBuilder dVar) {
        Glide.m25520a(context, dVar);
    }

    @SuppressLint({"VisibleForTests"})
    @VisibleForTesting
    /* renamed from: a */
    public static void m9655a() {
        Glide.m25526a();
    }

    @NonNull
    /* renamed from: c */
    public static GlideRequests m9644c(@NonNull Context context) {
        return (GlideRequests) Glide.m25503c(context);
    }

    @NonNull
    /* renamed from: a */
    public static GlideRequests m9654a(@NonNull Activity activity) {
        return (GlideRequests) Glide.m25524a(activity);
    }

    @NonNull
    /* renamed from: a */
    public static GlideRequests m9647a(@NonNull FragmentActivity fragmentActivity) {
        return (GlideRequests) Glide.m25515a(fragmentActivity);
    }

    @NonNull
    /* renamed from: a */
    public static GlideRequests m9648a(@NonNull Fragment fragment) {
        return (GlideRequests) Glide.m25516a(fragment);
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public static GlideRequests m9653a(@NonNull android.app.Fragment fragment) {
        return (GlideRequests) Glide.m25523a(fragment);
    }

    @NonNull
    /* renamed from: a */
    public static GlideRequests m9649a(@NonNull View view) {
        return (GlideRequests) Glide.m25517a(view);
    }
}
