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
import com.bumptech.glide.c;
import com.bumptech.glide.d;
import java.io.File;

/* compiled from: GlideApp.java */
/* loaded from: classes2.dex */
public final class a {
    private a() {
    }

    @Nullable
    public static File a(@NonNull Context context, @NonNull String str) {
        return c.a(context, str);
    }

    @Nullable
    public static File b(@NonNull Context context) {
        return c.c(context);
    }

    @NonNull
    public static d c(@NonNull Context context) {
        return (d) c.e(context);
    }

    @NonNull
    public static c a(@NonNull Context context) {
        return c.a(context);
    }

    @SuppressLint({"VisibleForTests"})
    @VisibleForTesting
    @Deprecated
    public static void a(c cVar) {
        c.a(cVar);
    }

    @SuppressLint({"VisibleForTests"})
    @VisibleForTesting
    public static void a(@NonNull Context context, @NonNull d dVar) {
        c.a(context, dVar);
    }

    @SuppressLint({"VisibleForTests"})
    @VisibleForTesting
    public static void a() {
        c.j();
    }

    @NonNull
    public static d a(@NonNull Activity activity) {
        return (d) c.a(activity);
    }

    @NonNull
    public static d a(@NonNull FragmentActivity fragmentActivity) {
        return (d) c.a(fragmentActivity);
    }

    @NonNull
    public static d a(@NonNull Fragment fragment) {
        return (d) c.a(fragment);
    }

    @NonNull
    @Deprecated
    public static d a(@NonNull android.app.Fragment fragment) {
        return (d) c.a(fragment);
    }

    @NonNull
    public static d a(@NonNull View view) {
        return (d) c.a(view);
    }
}
