package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import android.media.MediaCrypto;
import com.google.android.exoplayer2.util.a;

/* compiled from: FrameworkMediaCrypto.java */
@TargetApi(16)
/* loaded from: classes.dex */
public final class h implements f {

    /* renamed from: a  reason: collision with root package name */
    private final MediaCrypto f4595a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f4596b;

    public h(MediaCrypto mediaCrypto) {
        this(mediaCrypto, false);
    }

    public MediaCrypto a() {
        return this.f4595a;
    }

    public h(MediaCrypto mediaCrypto, boolean z) {
        this.f4595a = (MediaCrypto) a.a(mediaCrypto);
        this.f4596b = z;
    }

    @Override // com.google.android.exoplayer2.drm.f
    public boolean a(String str) {
        return !this.f4596b && this.f4595a.requiresSecureDecoderComponent(str);
    }
}
