package com.bumptech.glide.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;

/* compiled from: RequestOptions.java */
/* loaded from: classes.dex */
public class g extends a<g> {
    @Nullable
    private static g j1;
    @Nullable
    private static g k1;
    @Nullable
    private static g l1;
    @Nullable
    private static g m1;
    @Nullable
    private static g n1;
    @Nullable
    private static g o1;
    @Nullable
    private static g p1;
    @Nullable
    private static g q1;

    @NonNull
    @CheckResult
    public static g Y() {
        if (n1 == null) {
            n1 = new g().d().c();
        }
        return n1;
    }

    @NonNull
    @CheckResult
    public static g Z() {
        if (m1 == null) {
            m1 = new g().e().c();
        }
        return m1;
    }

    @NonNull
    @CheckResult
    public static g a0() {
        if (o1 == null) {
            o1 = new g().f().c();
        }
        return o1;
    }

    @NonNull
    @CheckResult
    public static g b(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        return new g().a(f);
    }

    @NonNull
    @CheckResult
    public static g b0() {
        if (l1 == null) {
            l1 = new g().j().c();
        }
        return l1;
    }

    @NonNull
    @CheckResult
    public static g c(@NonNull i<Bitmap> iVar) {
        return new g().b(iVar);
    }

    @NonNull
    @CheckResult
    public static g c0() {
        if (q1 == null) {
            q1 = new g().h().c();
        }
        return q1;
    }

    @NonNull
    @CheckResult
    public static g d0() {
        if (p1 == null) {
            p1 = new g().i().c();
        }
        return p1;
    }

    @NonNull
    @CheckResult
    public static g e(@Nullable Drawable drawable) {
        return new g().a(drawable);
    }

    @NonNull
    @CheckResult
    public static g f(@Nullable Drawable drawable) {
        return new g().c(drawable);
    }

    @NonNull
    @CheckResult
    public static g g(@IntRange(from = 0, to = 100) int i) {
        return new g().a(i);
    }

    @NonNull
    @CheckResult
    public static g h(@DrawableRes int i) {
        return new g().b(i);
    }

    @NonNull
    @CheckResult
    public static g i(int i) {
        return b(i, i);
    }

    @NonNull
    @CheckResult
    public static g j(@DrawableRes int i) {
        return new g().e(i);
    }

    @NonNull
    @CheckResult
    public static g k(@IntRange(from = 0) int i) {
        return new g().f(i);
    }

    @NonNull
    @CheckResult
    public static g b(@NonNull j jVar) {
        return new g().a(jVar);
    }

    @NonNull
    @CheckResult
    public static g e(boolean z) {
        if (z) {
            if (j1 == null) {
                j1 = new g().b(true).c();
            }
            return j1;
        }
        if (k1 == null) {
            k1 = new g().b(false).c();
        }
        return k1;
    }

    @NonNull
    @CheckResult
    public static g b(@NonNull Priority priority) {
        return new g().a(priority);
    }

    @NonNull
    @CheckResult
    public static g b(int i, int i2) {
        return new g().a(i, i2);
    }

    @NonNull
    @CheckResult
    public static g b(@NonNull c cVar) {
        return new g().a(cVar);
    }

    @NonNull
    @CheckResult
    public static <T> g b(@NonNull e<T> eVar, @NonNull T t) {
        return new g().a((e<e<T>>) eVar, (e<T>) t);
    }

    @NonNull
    @CheckResult
    public static g b(@NonNull Class<?> cls) {
        return new g().a(cls);
    }

    @NonNull
    @CheckResult
    public static g b(@NonNull DecodeFormat decodeFormat) {
        return new g().a(decodeFormat);
    }

    @NonNull
    @CheckResult
    public static g b(@IntRange(from = 0) long j) {
        return new g().a(j);
    }

    @NonNull
    @CheckResult
    public static g b(@NonNull DownsampleStrategy downsampleStrategy) {
        return new g().a(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    public static g b(@NonNull Bitmap.CompressFormat compressFormat) {
        return new g().a(compressFormat);
    }
}
