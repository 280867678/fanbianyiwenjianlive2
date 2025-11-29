package tencent.p056b5;

import java.util.UUID;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.b5.d0 */
/* loaded from: classes.dex */
public final class FrameworkMediaCrypto implements ExoMediaCrypto {

    /* renamed from: d */
    public static final boolean f5746d;

    /* renamed from: a */
    public final UUID f5747a;

    /* renamed from: b */
    public final byte[] f5748b;

    /* renamed from: c */
    public final boolean f5749c;

    static {
        boolean z;
        if ("Amazon".equals(C6958m0.f26347c)) {
            String str = C6958m0.f26348d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z = true;
                f5746d = z;
            }
        }
        z = false;
        f5746d = z;
    }

    public FrameworkMediaCrypto(UUID uuid, byte[] bArr, boolean z) {
        this.f5747a = uuid;
        this.f5748b = bArr;
        this.f5749c = z;
    }
}
