package com.bumptech.glide.load.engine.p139a;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;

/* renamed from: com.bumptech.glide.load.engine.a.l */
/* loaded from: classes.dex */
interface LruPoolStrategy {
    @Nullable
    /* renamed from: a */
    Bitmap mo25043a();

    @Nullable
    /* renamed from: a */
    Bitmap mo25041a(int i, int i2, Bitmap.Config config);

    /* renamed from: a */
    void mo25040a(Bitmap bitmap);

    /* renamed from: b */
    String mo25038b(int i, int i2, Bitmap.Config config);

    /* renamed from: b */
    String mo25037b(Bitmap bitmap);

    /* renamed from: c */
    int mo25036c(Bitmap bitmap);
}
