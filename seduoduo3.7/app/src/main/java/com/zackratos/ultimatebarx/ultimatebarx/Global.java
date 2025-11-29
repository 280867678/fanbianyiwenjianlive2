package com.zackratos.ultimatebarx.ultimatebarx;

import android.annotation.SuppressLint;
import android.os.Build;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.zackratos.ultimatebarx.ultimatebarx.GlobalKt */
/* loaded from: classes2.dex */
public final class Global {
    @SuppressLint({"AnnotateVersionCheck"})

    /* renamed from: a */
    public static final boolean f35020a;

    static {
        f35020a = Build.VERSION.SDK_INT >= 19;
    }

    @NotNull
    /* renamed from: a */
    public static final UltimateBarXManager m6278a() {
        return UltimateBarXManager.f35041a.m6226a();
    }

    /* renamed from: b */
    public static final boolean m6277b() {
        return f35020a;
    }
}
