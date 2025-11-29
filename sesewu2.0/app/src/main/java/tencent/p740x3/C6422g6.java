package tencent.p740x3;

import java.security.MessageDigest;
import java.util.zip.CRC32;

/* renamed from: tencent.x3.g6 */
/* loaded from: classes.dex */
public final class C6422g6 extends MessageDigest {

    /* renamed from: a */
    public CRC32 f24246a = new CRC32();

    public C6422g6() {
        super("CRC");
    }

    @Override // java.security.MessageDigestSpi
    public final byte[] engineDigest() {
        long value = this.f24246a.getValue();
        return new byte[]{(byte) (((-16777216) & value) >> 24), (byte) ((16711680 & value) >> 16), (byte) ((65280 & value) >> 8), (byte) ((value & 255) >> 0)};
    }

    @Override // java.security.MessageDigestSpi
    public final void engineReset() {
        this.f24246a.reset();
    }

    @Override // java.security.MessageDigestSpi
    public final void engineUpdate(byte b) {
        this.f24246a.update(b);
    }

    @Override // java.security.MessageDigestSpi
    public final void engineUpdate(byte[] bArr, int i, int i2) {
        this.f24246a.update(bArr, i, i2);
    }
}
