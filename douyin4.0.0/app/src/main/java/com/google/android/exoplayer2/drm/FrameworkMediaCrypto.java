package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import android.media.MediaCrypto;
import com.google.android.exoplayer2.util.Assertions;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.drm.h */
/* loaded from: classes.dex */
public final class FrameworkMediaCrypto implements ExoMediaCrypto {

    /* renamed from: a */
    private final MediaCrypto f15827a;

    /* renamed from: b */
    private final boolean f15828b;

    public FrameworkMediaCrypto(MediaCrypto mediaCrypto) {
        this(mediaCrypto, false);
    }

    public FrameworkMediaCrypto(MediaCrypto mediaCrypto, boolean z) {
        this.f15827a = (MediaCrypto) Assertions.m22991a(mediaCrypto);
        this.f15828b = z;
    }

    /* renamed from: a */
    public MediaCrypto m25884a() {
        return this.f15827a;
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaCrypto
    /* renamed from: a */
    public boolean mo25883a(String str) {
        return !this.f15828b && this.f15827a.requiresSecureDecoderComponent(str);
    }
}
