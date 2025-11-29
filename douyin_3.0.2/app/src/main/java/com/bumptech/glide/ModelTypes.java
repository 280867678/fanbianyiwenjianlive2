package com.bumptech.glide;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import java.io.File;
import java.net.URL;

/* renamed from: com.bumptech.glide.g */
/* loaded from: classes.dex */
interface ModelTypes<T> {
    @NonNull
    @CheckResult
    /* renamed from: a */
    T mo9445a(@Nullable Bitmap bitmap);

    @NonNull
    @CheckResult
    /* renamed from: a */
    T mo9444a(@Nullable Drawable drawable);

    @NonNull
    @CheckResult
    /* renamed from: a */
    T mo9443a(@Nullable Uri uri);

    @NonNull
    @CheckResult
    /* renamed from: a */
    T mo9440a(@Nullable File file);

    @NonNull
    @CheckResult
    /* renamed from: a */
    T mo9438a(@Nullable @DrawableRes @RawRes Integer num);

    @NonNull
    @CheckResult
    /* renamed from: a */
    T mo9437a(@Nullable Object obj);

    @NonNull
    @CheckResult
    /* renamed from: a */
    T mo9436a(@Nullable String str);

    @CheckResult
    @Deprecated
    /* renamed from: a */
    T mo9435a(@Nullable URL url);

    @NonNull
    @CheckResult
    /* renamed from: a */
    T mo9434a(@Nullable byte[] bArr);
}
