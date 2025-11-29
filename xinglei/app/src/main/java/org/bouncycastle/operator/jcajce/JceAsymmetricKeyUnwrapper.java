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

/* loaded from: classes4.dex */
public class JceAsymmetricKeyUnwrapper extends AsymmetricKeyUnwrapper {
    private PrivateKey privKey;
    private boolean unwrappedKeyMustBeEncodable;
    private OperatorHelper helper = new OperatorHelper(new DefaultJcaJceHelper());
    private Map extraMappings = new HashMap();

    public JceAsymmetricKeyUnwrapper(AlgorithmIdentifier algorithmIdentifier, PrivateKey privateKey) {
        super(algorithmIdentifier);
        this.privKey = privateKey;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
        if (r2.length == 0) goto L_0x0049;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    @Override // org.bouncycastle.operator.KeyUnwrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.bouncycastle.operator.GenericKey generateUnwrappedKey(org.bouncycastle.asn1.x509.AlgorithmIdentifier r6, byte[] r7) throws org.bouncycastle.operator.OperatorException {
        /*
            r5 = this;
            org.bouncycastle.operator.jcajce.OperatorHelper r0 = r5.helper     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r1 = r5.getAlgorithmIdentifier()     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            org.bouncycastle.asn1.ASN1ObjectIdentifier r1 = r1.getAlgorithm()     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            java.util.Map r2 = r5.extraMappings     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            javax.crypto.Cipher r0 = r0.createAsymmetricWrapper(r1, r2)     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            org.bouncycastle.operator.jcajce.OperatorHelper r1 = r5.helper     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r2 = r5.getAlgorithmIdentifier()     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            java.security.AlgorithmParameters r1 = r1.createAlgorithmParameters(r2)     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            r2 = 4
            r3 = 0
            if (r1 == 0) goto L_0x0024
            java.security.PrivateKey r4 = r5.privKey     // Catch: GeneralSecurityException | IllegalStateException | UnsupportedOperationException | ProviderException | Exception -> 0x0048
            r0.init(r2, r4, r1)     // Catch: GeneralSecurityException | IllegalStateException | UnsupportedOperationException | ProviderException | Exception -> 0x0048
            goto L_0x0029
        L_0x0024:
            java.security.PrivateKey r1 = r5.privKey     // Catch: GeneralSecurityException | IllegalStateException | UnsupportedOperationException | ProviderException | Exception -> 0x0048
            r0.init(r2, r1)     // Catch: GeneralSecurityException | IllegalStateException | UnsupportedOperationException | ProviderException | Exception -> 0x0048
        L_0x0029:
            org.bouncycastle.operator.jcajce.OperatorHelper r1 = r5.helper     // Catch: GeneralSecurityException | IllegalStateException | UnsupportedOperationException | ProviderException | Exception -> 0x0048
            org.bouncycastle.asn1.ASN1ObjectIdentifier r2 = r6.getAlgorithm()     // Catch: GeneralSecurityException | IllegalStateException | UnsupportedOperationException | ProviderException | Exception -> 0x0048
            java.lang.String r1 = r1.getKeyAlgorithmName(r2)     // Catch: GeneralSecurityException | IllegalStateException | UnsupportedOperationException | ProviderException | Exception -> 0x0048
            r2 = 3
            java.security.Key r1 = r0.unwrap(r7, r1, r2)     // Catch: GeneralSecurityException | IllegalStateException | UnsupportedOperationException | ProviderException | Exception -> 0x0048
            boolean r2 = r5.unwrappedKeyMustBeEncodable     // Catch: GeneralSecurityException | IllegalStateException | UnsupportedOperationException | ProviderException -> 0x0046
            if (r2 == 0) goto L_0x0046
            byte[] r2 = r1.getEncoded()
            if (r2 == 0) goto L_0x0049
            int r2 = r2.length
            if (r2 != 0) goto L_0x0046
            goto L_0x0049
        L_0x0046:
            r3 = r1
            goto L_0x0049
        L_0x0048:
        L_0x0049:
            if (r3 != 0) goto L_0x0062
            r1 = 2
            java.security.PrivateKey r2 = r5.privKey     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            r0.init(r1, r2)     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            javax.crypto.spec.SecretKeySpec r3 = new javax.crypto.spec.SecretKeySpec     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            byte[] r7 = r0.doFinal(r7)     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = r6.getAlgorithm()     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            java.lang.String r0 = r0.getId()     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            r3.<init>(r7, r0)     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
        L_0x0062:
            org.bouncycastle.operator.jcajce.JceGenericKey r7 = new org.bouncycastle.operator.jcajce.JceGenericKey     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            r7.<init>(r6, r3)     // Catch: BadPaddingException -> 0x0068, IllegalBlockSizeException -> 0x0084, InvalidKeyException -> 0x00a0
            return r7
        L_0x0068:
            r6 = move-exception
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "bad padding: "
            r0.append(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        L_0x0084:
            r6 = move-exception
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "illegal blocksize: "
            r0.append(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        L_0x00a0:
            r6 = move-exception
            org.bouncycastle.operator.OperatorException r7 = new org.bouncycastle.operator.OperatorException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "key invalid: "
            r0.append(r1)
            java.lang.String r1 = r6.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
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
