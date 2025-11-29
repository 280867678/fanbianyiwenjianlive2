package org.bouncycastle.operator.jcajce;

import java.security.PrivateKey;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import org.bouncycastle.jcajce.util.NamedJcaJceHelper;
import org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import org.bouncycastle.operator.AsymmetricKeyUnwrapper;

public class JceAsymmetricKeyUnwrapper extends AsymmetricKeyUnwrapper {
    private Map extraMappings = new HashMap();
    private OperatorHelper helper = new OperatorHelper(new DefaultJcaJceHelper());
    private PrivateKey privKey;
    private boolean unwrappedKeyMustBeEncodable;

    public JceAsymmetricKeyUnwrapper(AlgorithmIdentifier algorithmIdentifier, PrivateKey privateKey) {
        super(algorithmIdentifier);
        this.privKey = privateKey;
    }

    public org.bouncycastle.operator.GenericKey generateUnwrappedKey(org.bouncycastle.asn1.x509.AlgorithmIdentifier r1, byte[] r2) throws org.bouncycastle.operator.OperatorException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.bouncycastle.operator.jcajce.JceAsymmetricKeyUnwrapper.generateUnwrappedKey(org.bouncycastle.asn1.x509.AlgorithmIdentifier, byte[]):org.bouncycastle.operator.GenericKey
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = r5.helper;
        r1 = r5.getAlgorithmIdentifier();
        r1 = r1.getAlgorithm();
        r2 = r5.extraMappings;
        r0 = r0.createAsymmetricWrapper(r1, r2);
        r1 = r5.helper;
        r2 = r5.getAlgorithmIdentifier();
        r1 = r1.createAlgorithmParameters(r2);
        r2 = 4;
        r3 = 0;
        if (r1 == 0) goto L_0x0024;
        r4 = r5.privKey;
        r0.init(r2, r4, r1);
        goto L_0x0029;
        r1 = r5.privKey;
        r0.init(r2, r1);
        r1 = r5.helper;
        r2 = r6.getAlgorithm();
        r1 = r1.getKeyAlgorithmName(r2);
        r2 = 3;
        r1 = r0.unwrap(r7, r1, r2);
        r2 = r5.unwrappedKeyMustBeEncodable;
        if (r2 == 0) goto L_0x0046;
        r2 = r1.getEncoded();
        if (r2 == 0) goto L_0x0049;
        r2 = r2.length;
        if (r2 != 0) goto L_0x0046;
        goto L_0x0049;
        r3 = r1;
        goto L_0x0049;
        if (r3 != 0) goto L_0x0062;
        r1 = 2;
        r2 = r5.privKey;
        r0.init(r1, r2);
        r3 = new javax.crypto.spec.SecretKeySpec;
        r7 = r0.doFinal(r7);
        r0 = r6.getAlgorithm();
        r0 = r0.getId();
        r3.<init>(r7, r0);
        r7 = new org.bouncycastle.operator.jcajce.JceGenericKey;
        r7.<init>(r6, r3);
        return r7;
    L_0x0068:
        r6 = move-exception;
        r7 = new org.bouncycastle.operator.OperatorException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "bad padding: ";
        r0.append(r1);
        r1 = r6.getMessage();
        r0.append(r1);
        r0 = r0.toString();
        r7.<init>(r0, r6);
        throw r7;
    L_0x0084:
        r6 = move-exception;
        r7 = new org.bouncycastle.operator.OperatorException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "illegal blocksize: ";
        r0.append(r1);
        r1 = r6.getMessage();
        r0.append(r1);
        r0 = r0.toString();
        r7.<init>(r0, r6);
        throw r7;
    L_0x00a0:
        r6 = move-exception;
        r7 = new org.bouncycastle.operator.OperatorException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "key invalid: ";
        r0.append(r1);
        r1 = r6.getMessage();
        r0.append(r1);
        r0 = r0.toString();
        r7.<init>(r0, r6);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.operator.jcajce.JceAsymmetricKeyUnwrapper.generateUnwrappedKey(org.bouncycastle.asn1.x509.AlgorithmIdentifier, byte[]):org.bouncycastle.operator.GenericKey");
    }

    public JceAsymmetricKeyUnwrapper setAlgorithmMapping(ASN1ObjectIdentifier aSN1ObjectIdentifier, String str) {
        this.extraMappings.put(aSN1ObjectIdentifier, str);
        return this;
    }

    public JceAsymmetricKeyUnwrapper setMustProduceEncodableUnwrappedKey(boolean z) {
        this.unwrappedKeyMustBeEncodable = z;
        return this;
    }

    public JceAsymmetricKeyUnwrapper setProvider(String str) {
        this.helper = new OperatorHelper(new NamedJcaJceHelper(str));
        return this;
    }

    public JceAsymmetricKeyUnwrapper setProvider(Provider provider) {
        this.helper = new OperatorHelper(new ProviderJcaJceHelper(provider));
        return this;
    }
}
