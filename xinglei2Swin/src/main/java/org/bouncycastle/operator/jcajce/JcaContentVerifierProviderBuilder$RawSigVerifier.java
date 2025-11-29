package org.bouncycastle.operator.jcajce;

import java.security.Signature;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.RawContentVerifier;
import org.bouncycastle.operator.jcajce.JcaContentVerifierProviderBuilder.SigVerifier;

class JcaContentVerifierProviderBuilder$RawSigVerifier extends SigVerifier implements RawContentVerifier {
    private Signature rawSignature;
    final /* synthetic */ JcaContentVerifierProviderBuilder this$0;

    JcaContentVerifierProviderBuilder$RawSigVerifier(JcaContentVerifierProviderBuilder jcaContentVerifierProviderBuilder, AlgorithmIdentifier algorithmIdentifier, Signature signature, Signature signature2) {
        this.this$0 = jcaContentVerifierProviderBuilder;
        super(jcaContentVerifierProviderBuilder, algorithmIdentifier, signature);
        this.rawSignature = signature2;
    }

    public boolean verify(byte[] r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = super.verify(r3);	 Catch:{ all -> 0x000a }
        r1 = r2.rawSignature;	 Catch:{ Exception -> 0x0009 }
        r1.verify(r3);	 Catch:{ Exception -> 0x0009 }
    L_0x0009:
        return r0;
    L_0x000a:
        r0 = move-exception;
        r1 = r2.rawSignature;	 Catch:{ Exception -> 0x0010 }
        r1.verify(r3);	 Catch:{ Exception -> 0x0010 }
    L_0x0010:
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.operator.jcajce.JcaContentVerifierProviderBuilder$RawSigVerifier.verify(byte[]):boolean");
    }

    public boolean verify(byte[] r4, byte[] r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.rawSignature;	 Catch:{ SignatureException -> 0x0013 }
        r0.update(r4);	 Catch:{ SignatureException -> 0x0013 }
        r4 = r3.rawSignature;	 Catch:{ SignatureException -> 0x0013 }
        r4 = r4.verify(r5);	 Catch:{ SignatureException -> 0x0013 }
        r0 = r3.rawSignature;	 Catch:{ Exception -> 0x0010 }
        r0.verify(r5);	 Catch:{ Exception -> 0x0010 }
    L_0x0010:
        return r4;
    L_0x0011:
        r4 = move-exception;
        goto L_0x002f;
    L_0x0013:
        r4 = move-exception;
        r0 = new org.bouncycastle.operator.RuntimeOperatorException;	 Catch:{ all -> 0x0011 }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0011 }
        r1.<init>();	 Catch:{ all -> 0x0011 }
        r2 = "exception obtaining raw signature: ";	 Catch:{ all -> 0x0011 }
        r1.append(r2);	 Catch:{ all -> 0x0011 }
        r2 = r4.getMessage();	 Catch:{ all -> 0x0011 }
        r1.append(r2);	 Catch:{ all -> 0x0011 }
        r1 = r1.toString();	 Catch:{ all -> 0x0011 }
        r0.<init>(r1, r4);	 Catch:{ all -> 0x0011 }
        throw r0;	 Catch:{ all -> 0x0011 }
    L_0x002f:
        r0 = r3.rawSignature;	 Catch:{ Exception -> 0x0034 }
        r0.verify(r5);	 Catch:{ Exception -> 0x0034 }
    L_0x0034:
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.operator.jcajce.JcaContentVerifierProviderBuilder$RawSigVerifier.verify(byte[], byte[]):boolean");
    }
}
