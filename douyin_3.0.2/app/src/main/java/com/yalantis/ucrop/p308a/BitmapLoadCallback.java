package com.yalantis.ucrop.p308a;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yalantis.ucrop.model.ExifInfo;

/* renamed from: com.yalantis.ucrop.a.b */
/* loaded from: classes2.dex */
public interface BitmapLoadCallback {
    /* renamed from: a */
    void mo4119a(@NonNull Bitmap bitmap, @NonNull ExifInfo bVar, @NonNull String str, @Nullable String str2);

    /* renamed from: a */
    void mo4118a(@NonNull Exception exc);
}
