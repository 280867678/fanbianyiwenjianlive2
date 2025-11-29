package com;

import arm.k7;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: ۖۖۢۢۖۖۖۢۢۖۖۖۢۖۖۢۖۖۢۢۢۖۢۖۖۢۖۖۢۢ */
/* renamed from: com.nh */
/* loaded from: classes6.dex */
public class C8547nh implements k7.b<Integer> {

    /* renamed from: a */
    public final ByteBuffer f27591a = ByteBuffer.allocate(4);

    /* renamed from: a */
    public void m42158a(byte[] bArr, Integer num, MessageDigest messageDigest) {
        if (num != null) {
            messageDigest.update(bArr);
            synchronized (this.f27591a) {
                this.f27591a.position(0);
                messageDigest.update(this.f27591a.putInt(num.intValue()).array());
            }
        }
    }
}
