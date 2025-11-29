package com.bumptech.glide;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.net.URL;

/* loaded from: classes7.dex */
interface ModelTypes<T> {
    /* renamed from: load */
    T mo204load(Bitmap bitmap);

    /* renamed from: load */
    T mo205load(Drawable drawable);

    /* renamed from: load */
    T mo206load(Uri uri);

    /* renamed from: load */
    T mo207load(File file);

    /* renamed from: load */
    T mo208load(Integer num);

    /* renamed from: load */
    T mo209load(Object obj);

    /* renamed from: load */
    T mo210load(String str);

    @Deprecated
    /* renamed from: load */
    T mo211load(URL url);

    /* renamed from: load */
    T mo212load(byte[] bArr);
}
