package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import android.media.MediaCrypto;
import com.google.android.exoplayer2.util.C6808a;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.drm.h */
/* loaded from: classes4.dex */
public final class C6077h implements AbstractC6067f {

    /* renamed from: a */
    private final MediaCrypto f17945a;

    /* renamed from: b */
    private final boolean f17946b;

    public C6077h(MediaCrypto mediaCrypto) {
        this(mediaCrypto, false);
    }

    public C6077h(MediaCrypto mediaCrypto, boolean z) {
        this.f17945a = (MediaCrypto) C6808a.m47828a(mediaCrypto);
        this.f17946b = z;
    }

    /* renamed from: a */
    public MediaCrypto m50662a() {
        return this.f17945a;
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6067f
    /* renamed from: a */
    public boolean mo50661a(String str) {
        return !this.f17946b && this.f17945a.requiresSecureDecoderComponent(str);
    }
}
