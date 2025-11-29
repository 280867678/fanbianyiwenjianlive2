package org.bouncycastle.crypto.p148ec;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.math.p154ec.ECPoint;

/* renamed from: org.bouncycastle.crypto.ec.ECDecryptor */
/* loaded from: classes3.dex */
public interface ECDecryptor {
    ECPoint decrypt(ECPair eCPair);

    void init(CipherParameters cipherParameters);
}
