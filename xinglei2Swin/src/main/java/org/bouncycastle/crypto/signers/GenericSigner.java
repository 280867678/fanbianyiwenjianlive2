package org.bouncycastle.crypto.signers;

import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ParametersWithRandom;

public class GenericSigner implements Signer {
    private final Digest digest;
    private final AsymmetricBlockCipher engine;
    private boolean forSigning;

    public GenericSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest) {
        this.engine = asymmetricBlockCipher;
        this.digest = digest;
    }

    public byte[] generateSignature() throws CryptoException, DataLengthException {
        if (this.forSigning) {
            byte[] bArr = new byte[this.digest.getDigestSize()];
            this.digest.doFinal(bArr, 0);
            return this.engine.processBlock(bArr, 0, bArr.length);
        }
        throw new IllegalStateException("GenericSigner not initialised for signature generation.");
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        this.forSigning = z;
        AsymmetricKeyParameter asymmetricKeyParameter = cipherParameters instanceof ParametersWithRandom ? (AsymmetricKeyParameter) ((ParametersWithRandom) cipherParameters).getParameters() : (AsymmetricKeyParameter) cipherParameters;
        if (z) {
            if (!asymmetricKeyParameter.isPrivate()) {
                throw new IllegalArgumentException("signing requires private key");
            }
        }
        if (!z) {
            if (asymmetricKeyParameter.isPrivate()) {
                throw new IllegalArgumentException("verification requires public key");
            }
        }
        reset();
        this.engine.init(z, cipherParameters);
    }

    public void reset() {
        this.digest.reset();
    }

    public void update(byte b) {
        this.digest.update(b);
    }

    public void update(byte[] bArr, int i, int i2) {
        this.digest.update(bArr, i, i2);
    }

    public boolean verifySignature(byte[] r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r5.forSigning;
        if (r0 != 0) goto L_0x002e;
    L_0x0004:
        r0 = r5.digest;
        r0 = r0.getDigestSize();
        r0 = new byte[r0];
        r1 = r5.digest;
        r2 = 0;
        r1.doFinal(r0, r2);
        r1 = r5.engine;	 Catch:{ Exception -> 0x002d }
        r3 = r6.length;	 Catch:{ Exception -> 0x002d }
        r6 = r1.processBlock(r6, r2, r3);	 Catch:{ Exception -> 0x002d }
        r1 = r6.length;	 Catch:{ Exception -> 0x002d }
        r3 = r0.length;	 Catch:{ Exception -> 0x002d }
        if (r1 >= r3) goto L_0x0028;	 Catch:{ Exception -> 0x002d }
    L_0x001d:
        r1 = r0.length;	 Catch:{ Exception -> 0x002d }
        r1 = new byte[r1];	 Catch:{ Exception -> 0x002d }
        r3 = r1.length;	 Catch:{ Exception -> 0x002d }
        r4 = r6.length;	 Catch:{ Exception -> 0x002d }
        r3 = r3 - r4;	 Catch:{ Exception -> 0x002d }
        r4 = r6.length;	 Catch:{ Exception -> 0x002d }
        java.lang.System.arraycopy(r6, r2, r1, r3, r4);	 Catch:{ Exception -> 0x002d }
        r6 = r1;	 Catch:{ Exception -> 0x002d }
    L_0x0028:
        r6 = org.bouncycastle.util.Arrays.constantTimeAreEqual(r6, r0);	 Catch:{ Exception -> 0x002d }
        return r6;
    L_0x002d:
        return r2;
    L_0x002e:
        r6 = new java.lang.IllegalStateException;
        r0 = "GenericSigner not initialised for verification";
        r6.<init>(r0);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.signers.GenericSigner.verifySignature(byte[]):boolean");
    }
}
