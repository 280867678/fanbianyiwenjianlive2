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
    public static File m12032a(@NonNull Context context) {
        return Glide.m28655a(context);
    }

    @Nullable
    /* renamed from: a */
    public static File m12030a(@NonNull Context context, @NonNull String str) {
        return Glide.m28651a(context, str);
    }

    @NonNull
    /* renamed from: b */
    public static Glide m12025b(@NonNull Context context) {
        return Glide.m28640b(context);
    }

    @SuppressLint({"VisibleForTests"})
    @VisibleForTesting
    @Deprecated
    /* renamed from: a */
    public static void m12026a(Glide cVar) {
        Glide.m28646a(cVar);
    }

    @SuppressLint({"VisibleForTests"})
    @VisibleForTesting
    /* renamed from: a */
    public static void m12031a(@NonNull Context context, @NonNull GlideBuilder dVar) {
        Glide.m28653a(context, dVar);
    }

    @SuppressLint({"VisibleForTests"})
    @VisibleForTesting
    /* renamed from: a */
    public static void m12035a() {
        Glide.m28659a();
    }

    @NonNull
    /* renamed from: c */
    public static GlideRequests m12024c(@NonNull Context context) {
        return (GlideRequests) Glide.m28636c(context);
    }

    @NonNull
    /* renamed from: a */
    public static GlideRequests m12034a(@NonNull Activity activity) {
        return (GlideRequests) Glide.m28657a(activity);
    }

    @NonNull
    /* renamed from: a */
    public static GlideRequests m12027a(@NonNull FragmentActivity fragmentActivity) {
        return (GlideRequests) Glide.m28648a(fragmentActivity);
    }

    @NonNull
    /* renamed from: a */
    public static GlideRequests m12028a(@NonNull Fragment fragment) {
        return (GlideRequests) Glide.m28649a(fragment);
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public static GlideRequests m12033a(@NonNull android.app.Fragment fragment) {
        return (GlideRequests) Glide.m28656a(fragment);
    }

    @NonNull
    /* renamed from: a */
    public static GlideRequests m12029a(@NonNull View view) {
        return (GlideRequests) Glide.m28650a(view);
    }
}
