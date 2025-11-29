package com.bumptech.glide.load.p245b.p249d;

import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.load.p245b.p247b.MemoryCache;

/* renamed from: com.bumptech.glide.load.b.d.a */
/* loaded from: classes.dex */
public final class BitmapPreFiller {

    /* renamed from: a */
    private final MemoryCache f13877a;

    /* renamed from: b */
    private final BitmapPool f13878b;

    /* renamed from: c */
    private final DecodeFormat f13879c;

    /* renamed from: d */
    private final Handler f13880d = new Handler(Looper.getMainLooper());

    public BitmapPreFiller(MemoryCache hVar, BitmapPool eVar, DecodeFormat bVar) {
        this.f13877a = hVar;
        this.f13878b = eVar;
        this.f13879c = bVar;
    }
}
