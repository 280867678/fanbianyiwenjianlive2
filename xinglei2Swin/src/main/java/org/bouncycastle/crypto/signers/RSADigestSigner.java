package org.bouncycastle.crypto.signers;

import java.io.IOException;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.DigestInfo;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.encodings.PKCS1Encoding;
import org.bouncycastle.crypto.engines.RSABlindedEngine;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.pqc.crypto.sphincs.SPHINCSKeyParameters;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

public class RSADigestSigner implements Signer {
    private static final Hashtable oidMap = new Hashtable();
    private final AlgorithmIdentifier algId;
    private final Digest digest;
    private boolean forSigning;
    private final AsymmetricBlockCipher rsaEngine;

    static {
        oidMap.put("RIPEMD128", TeleTrusTObjectIdentifiers.ripemd128);
        oidMap.put("RIPEMD160", TeleTrusTObjectIdentifiers.ripemd160);
        oidMap.put("RIPEMD256", TeleTrusTObjectIdentifiers.ripemd256);
        oidMap.put(McElieceCCA2KeyGenParameterSpec.SHA1, X509ObjectIdentifiers.id_SHA1);
        oidMap.put(McElieceCCA2KeyGenParameterSpec.SHA224, NISTObjectIdentifiers.id_sha224);
        oidMap.put("SHA-256", NISTObjectIdentifiers.id_sha256);
        oidMap.put(McElieceCCA2KeyGenParameterSpec.SHA384, NISTObjectIdentifiers.id_sha384);
        oidMap.put("SHA-512", NISTObjectIdentifiers.id_sha512);
        oidMap.put("SHA-512/224", NISTObjectIdentifiers.id_sha512_224);
        oidMap.put(SPHINCSKeyParameters.SHA512_256, NISTObjectIdentifiers.id_sha512_256);
        oidMap.put("SHA3-224", NISTObjectIdentifiers.id_sha3_224);
        oidMap.put("SHA3-256", NISTObjectIdentifiers.id_sha3_256);
        oidMap.put("SHA3-384", NISTObjectIdentifiers.id_sha3_384);
        oidMap.put("SHA3-512", NISTObjectIdentifiers.id_sha3_512);
        oidMap.put("MD2", PKCSObjectIdentifiers.md2);
        oidMap.put("MD4", PKCSObjectIdentifiers.md4);
        oidMap.put("MD5", PKCSObjectIdentifiers.md5);
    }

    public RSADigestSigner(Digest digest) {
        this(digest, (ASN1ObjectIdentifier) oidMap.get(digest.getAlgorithmName()));
    }

    public RSADigestSigner(Digest digest, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        this.rsaEngine = new PKCS1Encoding(new RSABlindedEngine());
        this.digest = digest;
        this.algId = aSN1ObjectIdentifier != null ? new AlgorithmIdentifier(aSN1ObjectIdentifier, DERNull.INSTANCE) : null;
    }

    private byte[] derEncode(byte[] bArr) throws IOException {
        AlgorithmIdentifier algorithmIdentifier = this.algId;
        if (algorithmIdentifier != null) {
            return new DigestInfo(algorithmIdentifier, bArr).getEncoded(ASN1Encoding.DER);
        }
        try {
            DigestInfo.getInstance(bArr);
            return bArr;
        } catch (IllegalArgumentException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("malformed DigestInfo for NONEwithRSA hash: ");
            stringBuilder.append(e.getMessage());
            throw new IOException(stringBuilder.toString());
        }
    }

    public byte[] generateSignature() throws CryptoException, DataLengthException {
        if (this.forSigning) {
            byte[] bArr = new byte[this.digest.getDigestSize()];
            this.digest.doFinal(bArr, 0);
            try {
                bArr = derEncode(bArr);
                return this.rsaEngine.processBlock(bArr, 0, bArr.length);
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("unable to encode signature: ");
                stringBuilder.append(e.getMessage());
                throw new CryptoException(stringBuilder.toString(), e);
            }
        }
        throw new IllegalStateException("RSADigestSigner not initialised for signature generation.");
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.digest.getAlgorithmName());
        stringBuilder.append("withRSA");
        return stringBuilder.toString();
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
        this.rsaEngine.init(z, cipherParameters);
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

    public boolean verifySignature(byte[] r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r0 = r10.forSigning;
        if (r0 != 0) goto L_0x006c;
    L_0x0004:
        r0 = r10.digest;
        r0 = r0.getDigestSize();
        r0 = new byte[r0];
        r1 = r10.digest;
        r2 = 0;
        r1.doFinal(r0, r2);
        r1 = r10.rsaEngine;	 Catch:{ Exception -> 0x006b }
        r3 = r11.length;	 Catch:{ Exception -> 0x006b }
        r11 = r1.processBlock(r11, r2, r3);	 Catch:{ Exception -> 0x006b }
        r1 = r10.derEncode(r0);	 Catch:{ Exception -> 0x006b }
        r3 = r11.length;
        r4 = r1.length;
        if (r3 != r4) goto L_0x0026;
    L_0x0021:
        r11 = org.bouncycastle.util.Arrays.constantTimeAreEqual(r11, r1);
        return r11;
    L_0x0026:
        r3 = r11.length;
        r4 = r1.length;
        r4 = r4 + -2;
        if (r3 != r4) goto L_0x0068;
    L_0x002c:
        r3 = r11.length;
        r4 = r0.length;
        r3 = r3 - r4;
        r3 = r3 + -2;
        r4 = r1.length;
        r5 = r0.length;
        r4 = r4 - r5;
        r4 = r4 + -2;
        r5 = 1;
        r6 = r1[r5];
        r6 = r6 + -2;
        r6 = (byte) r6;
        r1[r5] = r6;
        r6 = 3;
        r7 = r1[r6];
        r7 = r7 + -2;
        r7 = (byte) r7;
        r1[r6] = r7;
        r6 = 0;
        r7 = 0;
    L_0x0048:
        r8 = r0.length;
        if (r6 >= r8) goto L_0x0058;
    L_0x004b:
        r8 = r3 + r6;
        r8 = r11[r8];
        r9 = r4 + r6;
        r9 = r1[r9];
        r8 = r8 ^ r9;
        r7 = r7 | r8;
        r6 = r6 + 1;
        goto L_0x0048;
    L_0x0058:
        r0 = 0;
    L_0x0059:
        if (r0 >= r3) goto L_0x0064;
    L_0x005b:
        r4 = r11[r0];
        r6 = r1[r0];
        r4 = r4 ^ r6;
        r7 = r7 | r4;
        r0 = r0 + 1;
        goto L_0x0059;
    L_0x0064:
        if (r7 != 0) goto L_0x0067;
    L_0x0066:
        r2 = 1;
    L_0x0067:
        return r2;
    L_0x0068:
        org.bouncycastle.util.Arrays.constantTimeAreEqual(r1, r1);
    L_0x006b:
        return r2;
    L_0x006c:
        r11 = new java.lang.IllegalStateException;
        r0 = "RSADigestSigner not initialised for verification";
        r11.<init>(r0);
        goto L_0x0075;
    L_0x0074:
        throw r11;
    L_0x0075:
        goto L_0x0074;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.signers.RSADigestSigner.verifySignature(byte[]):boolean");
    }
}
