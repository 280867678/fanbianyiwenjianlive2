package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.util.Util;
import java.util.UUID;

/* loaded from: classes.dex */
public final class FrameworkMediaCrypto implements ExoMediaCrypto {

    /* renamed from: a */
    public static final boolean f14980a;

    /* renamed from: b */
    public final UUID f14981b;

    /* renamed from: c */
    public final byte[] f14982c;

    /* renamed from: d */
    public final boolean f14983d;

    static {
        f14980a = "Amazon".equals(Util.f19579c) && ("AFTM".equals(Util.f19580d) || "AFTB".equals(Util.f19580d));
    }

    public FrameworkMediaCrypto(UUID uuid, byte[] bArr, boolean z) {
        this.f14981b = uuid;
        this.f14982c = bArr;
        this.f14983d = z;
    }
}
