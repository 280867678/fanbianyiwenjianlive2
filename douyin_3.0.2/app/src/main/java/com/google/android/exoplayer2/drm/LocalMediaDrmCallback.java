package com.google.android.exoplayer2.drm;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.drm.k */
/* loaded from: classes.dex */
public final class LocalMediaDrmCallback implements MediaDrmCallback {

    /* renamed from: a */
    private final byte[] f13815a;

    public LocalMediaDrmCallback(byte[] bArr) {
        this.f13815a = (byte[]) Assertions.m20406a(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* renamed from: a */
    public byte[] mo23272a(UUID uuid, ExoMediaDrm.AbstractC2137h hVar) throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* renamed from: a */
    public byte[] mo23273a(UUID uuid, ExoMediaDrm.AbstractC2133d dVar, @Nullable String str) throws Exception {
        return this.f13815a;
    }
}
