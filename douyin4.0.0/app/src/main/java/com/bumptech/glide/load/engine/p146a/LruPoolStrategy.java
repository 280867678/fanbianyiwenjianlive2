package com.bumptech.glide.load.engine.p146a;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;

/* renamed from: com.bumptech.glide.load.engine.a.l */
/* loaded from: classes.dex */
interface LruPoolStrategy {
    @Nullable
    /* renamed from: a */
    Bitmap mo28176a();

    @Nullable
    /* renamed from: a */
    Bitmap mo28174a(int i, int i2, Bitmap.Config config);

    /* renamed from: a */
    void mo28173a(Bitmap bitmap);

    /* renamed from: b */
    String mo28171b(int i, int i2, Bitmap.Config config);

    /* renamed from: b */
    String mo28170b(Bitmap bitmap);

    /* renamed from: c */
    int mo28169c(Bitmap bitmap);
}
