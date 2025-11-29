package com.github.sumimakito.awesomeqr;

import android.graphics.Bitmap;
import java.io.File;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RenderResult.kt */
/* loaded from: classes.dex */
public final class RenderResult {
    @Nullable

    /* renamed from: a */
    public final Bitmap f13194a;
    @Nullable

    /* renamed from: b */
    public final File f13195b;
    @NotNull

    /* renamed from: c */
    public final OutputType f13196c;

    /* compiled from: RenderResult.kt */
    /* loaded from: classes.dex */
    public enum OutputType {
        Still,
        GIF,
        Blend
    }

    @JvmOverloads
    public RenderResult(@Nullable Bitmap bitmap, @Nullable File file, @NotNull OutputType type) {
        Intrinsics.m3921d(type, "type");
        this.f13194a = bitmap;
        this.f13195b = file;
        this.f13196c = type;
    }

    @Nullable
    /* renamed from: a */
    public final Bitmap m31322a() {
        return this.f13194a;
    }
}
