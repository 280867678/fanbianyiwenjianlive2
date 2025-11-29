package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import android.media.MediaCrypto;
import com.google.android.exoplayer2.util.Assertions;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.drm.h */
/* loaded from: classes.dex */
public final class FrameworkMediaCrypto implements ExoMediaCrypto {

    /* renamed from: a */
    private final MediaCrypto f13801a;

    /* renamed from: b */
    private final boolean f13802b;

    public FrameworkMediaCrypto(MediaCrypto mediaCrypto) {
        this(mediaCrypto, false);
    }

    public FrameworkMediaCrypto(MediaCrypto mediaCrypto, boolean z) {
        this.f13801a = (MediaCrypto) Assertions.m20406a(mediaCrypto);
        this.f13802b = z;
    }

    /* renamed from: a */
    public MediaCrypto m23299a() {
        return this.f13801a;
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaCrypto
    /* renamed from: a */
    public boolean mo23298a(String str) {
        return !this.f13802b && this.f13801a.requiresSecureDecoderComponent(str);
    }
}
