package com;

import arm.k7;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: ۖۖۢۢۢۢۢۖۖۢۖۢۢۖۖۢۢۢۢۢۢۖۖۖۖۢۖۢۢۖ */
/* renamed from: com.ng */
/* loaded from: classes6.dex */
public class C8546ng implements k7.b<Long> {

    /* renamed from: a */
    public final ByteBuffer f27590a = ByteBuffer.allocate(8);

    /* renamed from: a */
    public void m42160a(byte[] bArr, Long l, MessageDigest messageDigest) {
        messageDigest.update(bArr);
        synchronized (this.f27590a) {
            this.f27590a.position(0);
            messageDigest.update(this.f27590a.putLong(l.longValue()).array());
        }
    }
}
