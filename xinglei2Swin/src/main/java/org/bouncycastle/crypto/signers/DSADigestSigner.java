package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.DSAExt;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ParametersWithRandom;

public class DSADigestSigner implements Signer {
    private final Digest digest;
    private final DSA dsa;
    private final DSAEncoding encoding;
    private boolean forSigning;

    public DSADigestSigner(DSA dsa, Digest digest) {
        this.dsa = dsa;
        this.digest = digest;
        this.encoding = StandardDSAEncoding.INSTANCE;
    }

    public DSADigestSigner(DSAExt dSAExt, Digest digest, DSAEncoding dSAEncoding) {
        this.dsa = dSAExt;
        this.digest = digest;
        this.encoding = dSAEncoding;
    }

    public byte[] generateSignature() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r5.forSigning;
        if (r0 == 0) goto L_0x0030;
    L_0x0004:
        r0 = r5.digest;
        r0 = r0.getDigestSize();
        r0 = new byte[r0];
        r1 = r5.digest;
        r2 = 0;
        r1.doFinal(r0, r2);
        r1 = r5.dsa;
        r0 = r1.generateSignature(r0);
        r1 = r5.encoding;	 Catch:{ Exception -> 0x0028 }
        r3 = r5.getOrder();	 Catch:{ Exception -> 0x0028 }
        r2 = r0[r2];	 Catch:{ Exception -> 0x0028 }
        r4 = 1;	 Catch:{ Exception -> 0x0028 }
        r0 = r0[r4];	 Catch:{ Exception -> 0x0028 }
        r0 = r1.encode(r3, r2, r0);	 Catch:{ Exception -> 0x0028 }
        return r0;
    L_0x0028:
        r0 = new java.lang.IllegalStateException;
        r1 = "unable to encode signature";
        r0.<init>(r1);
        throw r0;
    L_0x0030:
        r0 = new java.lang.IllegalStateException;
        r1 = "DSADigestSigner not initialised for signature generation.";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.signers.DSADigestSigner.generateSignature():byte[]");
    }

    protected BigInteger getOrder() {
        DSA dsa = this.dsa;
        return dsa instanceof DSAExt ? ((DSAExt) dsa).getOrder() : null;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        this.forSigning = z;
        AsymmetricKeyParameter asymmetricKeyParameter = cipherParameters instanceof ParametersWithRandom ? (AsymmetricKeyParameter) ((ParametersWithRandom) cipherParameters).getParameters() : (AsymmetricKeyParameter) cipherParameters;
        if (z) {
            if (!asymmetricKeyParameter.isPrivate()) {
                throw new IllegalArgumentException("Signing Requires Private Key.");
            }
        }
        if (!z) {
            if (asymmetricKeyParameter.isPrivate()) {
                throw new IllegalArgumentException("Verification Requires Public Key.");
            }
        }
        reset();
        this.dsa.init(z, cipherParameters);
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
        if (r0 != 0) goto L_0x0029;
    L_0x0004:
        r0 = r5.digest;
        r0 = r0.getDigestSize();
        r0 = new byte[r0];
        r1 = r5.digest;
        r2 = 0;
        r1.doFinal(r0, r2);
        r1 = r5.encoding;	 Catch:{ Exception -> 0x0028 }
        r3 = r5.getOrder();	 Catch:{ Exception -> 0x0028 }
        r6 = r1.decode(r3, r6);	 Catch:{ Exception -> 0x0028 }
        r1 = r5.dsa;	 Catch:{ Exception -> 0x0028 }
        r3 = r6[r2];	 Catch:{ Exception -> 0x0028 }
        r4 = 1;	 Catch:{ Exception -> 0x0028 }
        r6 = r6[r4];	 Catch:{ Exception -> 0x0028 }
        r6 = r1.verifySignature(r0, r3, r6);	 Catch:{ Exception -> 0x0028 }
        return r6;
    L_0x0028:
        return r2;
    L_0x0029:
        r6 = new java.lang.IllegalStateException;
        r0 = "DSADigestSigner not initialised for verification";
        r6.<init>(r0);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.signers.DSADigestSigner.verifySignature(byte[]):boolean");
    }
}
