package com.google.android.exoplayer2.drm;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.drm.AbstractC6068g;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.drm.k */
/* loaded from: classes4.dex */
public final class C6082k implements AbstractC6083l {

    /* renamed from: a */
    private final byte[] f17959a;

    public C6082k(byte[] bArr) {
        this.f17959a = (byte[]) C6808a.m47828a(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6083l
    /* renamed from: a */
    public byte[] mo50637a(UUID uuid, AbstractC6068g.AbstractC6076h hVar) throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6083l
    /* renamed from: a */
    public byte[] mo50638a(UUID uuid, AbstractC6068g.AbstractC6072d dVar, @AbstractC0209ag String str) throws Exception {
        return this.f17959a;
    }
}
