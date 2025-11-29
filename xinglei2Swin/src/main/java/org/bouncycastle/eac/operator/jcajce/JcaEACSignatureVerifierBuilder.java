package org.bouncycastle.eac.operator.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.eac.operator.EACSignatureVerifier;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.OperatorStreamException;

public class JcaEACSignatureVerifierBuilder {
    private EACHelper helper = new DefaultEACHelper();

    private class SignatureOutputStream extends OutputStream {
        private Signature sig;

        SignatureOutputStream(Signature signature) {
            this.sig = signature;
        }

        boolean verify(byte[] bArr) throws SignatureException {
            return this.sig.verify(bArr);
        }

        public void write(int i) throws IOException {
            try {
                this.sig.update((byte) i);
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("exception in content signer: ");
                stringBuilder.append(e.getMessage());
                throw new OperatorStreamException(stringBuilder.toString(), e);
            }
        }

        public void write(byte[] bArr) throws IOException {
            try {
                this.sig.update(bArr);
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("exception in content signer: ");
                stringBuilder.append(e.getMessage());
                throw new OperatorStreamException(stringBuilder.toString(), e);
            }
        }

        public void write(byte[] bArr, int i, int i2) throws IOException {
            try {
                this.sig.update(bArr, i, i2);
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("exception in content signer: ");
                stringBuilder.append(e.getMessage());
                throw new OperatorStreamException(stringBuilder.toString(), e);
            }
        }
    }

    private static byte[] derEncode(byte[] bArr) throws IOException {
        int length = bArr.length / 2;
        Object obj = new byte[length];
        Object obj2 = new byte[length];
        System.arraycopy(bArr, 0, obj, 0, length);
        System.arraycopy(bArr, length, obj2, 0, length);
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(new BigInteger(1, obj)));
        aSN1EncodableVector.add(new ASN1Integer(new BigInteger(1, obj2)));
        return new DERSequence(aSN1EncodableVector).getEncoded();
    }

    public EACSignatureVerifier build(final ASN1ObjectIdentifier aSN1ObjectIdentifier, PublicKey publicKey) throws OperatorCreationException {
        StringBuilder stringBuilder;
        try {
            Signature signature = this.helper.getSignature(aSN1ObjectIdentifier);
            signature.initVerify(publicKey);
            final SignatureOutputStream signatureOutputStream = new SignatureOutputStream(signature);
            return new EACSignatureVerifier() {
                public OutputStream getOutputStream() {
                    return signatureOutputStream;
                }

                public ASN1ObjectIdentifier getUsageIdentifier() {
                    return aSN1ObjectIdentifier;
                }

                public boolean verify(byte[] r4) {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                    /*
                    r3 = this;
                    r0 = r3;	 Catch:{ SignatureException -> 0x001e }
                    r1 = org.bouncycastle.asn1.eac.EACObjectIdentifiers.id_TA_ECDSA;	 Catch:{ SignatureException -> 0x001e }
                    r0 = r0.on(r1);	 Catch:{ SignatureException -> 0x001e }
                    if (r0 == 0) goto L_0x0017;
                L_0x000a:
                    r4 = org.bouncycastle.eac.operator.jcajce.JcaEACSignatureVerifierBuilder.derEncode(r4);	 Catch:{ Exception -> 0x0015 }
                    r0 = r4;	 Catch:{ Exception -> 0x0015 }
                    r4 = r0.verify(r4);	 Catch:{ Exception -> 0x0015 }
                    return r4;
                L_0x0015:
                    r4 = 0;
                    return r4;
                L_0x0017:
                    r0 = r4;	 Catch:{ SignatureException -> 0x001e }
                    r4 = r0.verify(r4);	 Catch:{ SignatureException -> 0x001e }
                    return r4;
                L_0x001e:
                    r4 = move-exception;
                    r0 = new org.bouncycastle.operator.RuntimeOperatorException;
                    r1 = new java.lang.StringBuilder;
                    r1.<init>();
                    r2 = "exception obtaining signature: ";
                    r1.append(r2);
                    r2 = r4.getMessage();
                    r1.append(r2);
                    r1 = r1.toString();
                    r0.<init>(r1, r4);
                    throw r0;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.eac.operator.jcajce.JcaEACSignatureVerifierBuilder.1.verify(byte[]):boolean");
                }
            };
        } catch (Throwable e) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("unable to find algorithm: ");
            stringBuilder.append(e.getMessage());
            throw new OperatorCreationException(stringBuilder.toString(), e);
        } catch (Throwable e2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("unable to find provider: ");
            stringBuilder.append(e2.getMessage());
            throw new OperatorCreationException(stringBuilder.toString(), e2);
        } catch (Throwable e22) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("invalid key: ");
            stringBuilder.append(e22.getMessage());
            throw new OperatorCreationException(stringBuilder.toString(), e22);
        }
    }

    public JcaEACSignatureVerifierBuilder setProvider(String str) {
        this.helper = new NamedEACHelper(str);
        return this;
    }

    public JcaEACSignatureVerifierBuilder setProvider(Provider provider) {
        this.helper = new ProviderEACHelper(provider);
        return this;
    }
}
