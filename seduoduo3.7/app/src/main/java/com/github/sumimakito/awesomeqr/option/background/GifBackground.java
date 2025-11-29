package com.github.sumimakito.awesomeqr.option.background;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.io.File;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* compiled from: GifBackground.kt */
/* loaded from: classes.dex */
public final class GifBackground extends Background {
    @Nullable

    /* renamed from: d */
    public File f13215d;
    @Nullable

    /* renamed from: e */
    public File f13216e;

    @JvmOverloads
    public GifBackground() {
        this(null, null, 0.0f, null, null, 31, null);
    }

    @JvmOverloads
    public GifBackground(@Nullable File file, @Nullable File file2, float f, @Nullable Rect rect, @Nullable Bitmap bitmap) {
        super(f, rect, bitmap);
        this.f13215d = file;
        this.f13216e = file2;
    }

    @Nullable
    /* renamed from: e */
    public final File m31301e() {
        return this.f13216e;
    }

    @Nullable
    /* renamed from: f */
    public final File m31300f() {
        return this.f13215d;
    }

    @JvmOverloads
    public /* synthetic */ GifBackground(File file, File file2, float f, Rect rect, Bitmap bitmap, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : file, (i & 2) != 0 ? null : file2, (i & 4) != 0 ? 0.6f : f, (i & 8) != 0 ? null : rect, (i & 16) != 0 ? null : bitmap);
    }
}
