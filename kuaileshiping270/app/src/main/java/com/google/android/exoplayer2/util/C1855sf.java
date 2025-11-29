package com.google.android.exoplayer2.util;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.zip.CRC32;

/* renamed from: com.google.android.exoplayer2.util.sf */
/* loaded from: classes6.dex */
public final class C1855sf extends MessageDigest {
    public CRC32 OooO00o = new CRC32();

    public C1855sf() {
        super("CRC");
    }

    public final int OooO00o() {
        return ByteBuffer.wrap(engineDigest()).getInt();
    }

    @Override // java.security.MessageDigestSpi
    public final byte[] engineDigest() {
        long value = this.OooO00o.getValue();
        return new byte[]{(byte) (((-16777216) & value) >> 24), (byte) ((16711680 & value) >> 16), (byte) ((65280 & value) >> 8), (byte) ((value & 255) >> 0)};
    }

    @Override // java.security.MessageDigestSpi
    public final void engineReset() {
        this.OooO00o.reset();
    }

    @Override // java.security.MessageDigestSpi
    public final void engineUpdate(byte b) {
        this.OooO00o.update(b);
    }

    @Override // java.security.MessageDigestSpi
    public final void engineUpdate(byte[] bArr, int i, int i2) {
        this.OooO00o.update(bArr, i, i2);
    }
}
