package org.bouncycastle.crypto.p148ec;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.math.p154ec.ECPoint;

/* renamed from: org.bouncycastle.crypto.ec.ECEncryptor */
/* loaded from: classes3.dex */
public interface ECEncryptor {
    ECPair encrypt(ECPoint eCPoint);

    void init(CipherParameters cipherParameters);
}
