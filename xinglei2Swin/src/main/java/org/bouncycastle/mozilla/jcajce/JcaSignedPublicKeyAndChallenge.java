package org.bouncycastle.mozilla.jcajce;

import java.security.Provider;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jcajce.util.NamedJcaJceHelper;
import org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import org.bouncycastle.mozilla.SignedPublicKeyAndChallenge;

public class JcaSignedPublicKeyAndChallenge extends SignedPublicKeyAndChallenge {
    JcaJceHelper helper = new DefaultJcaJceHelper();

    private JcaSignedPublicKeyAndChallenge(org.bouncycastle.asn1.mozilla.SignedPublicKeyAndChallenge signedPublicKeyAndChallenge, JcaJceHelper jcaJceHelper) {
        super(signedPublicKeyAndChallenge);
        this.helper = jcaJceHelper;
    }

    public JcaSignedPublicKeyAndChallenge(byte[] bArr) {
        super(bArr);
    }

    public java.security.PublicKey getPublicKey() throws java.security.NoSuchAlgorithmException, java.security.NoSuchProviderException, java.security.InvalidKeyException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.spkacSeq;	 Catch:{ Exception -> 0x002a }
        r0 = r0.getPublicKeyAndChallenge();	 Catch:{ Exception -> 0x002a }
        r0 = r0.getSubjectPublicKeyInfo();	 Catch:{ Exception -> 0x002a }
        r1 = new java.security.spec.X509EncodedKeySpec;	 Catch:{ Exception -> 0x002a }
        r2 = r0.getEncoded();	 Catch:{ Exception -> 0x002a }
        r1.<init>(r2);	 Catch:{ Exception -> 0x002a }
        r0 = r0.getAlgorithm();	 Catch:{ Exception -> 0x002a }
        r2 = r3.helper;	 Catch:{ Exception -> 0x002a }
        r0 = r0.getAlgorithm();	 Catch:{ Exception -> 0x002a }
        r0 = r0.getId();	 Catch:{ Exception -> 0x002a }
        r0 = r2.createKeyFactory(r0);	 Catch:{ Exception -> 0x002a }
        r0 = r0.generatePublic(r1);	 Catch:{ Exception -> 0x002a }
        return r0;
    L_0x002a:
        r0 = new java.security.InvalidKeyException;
        r1 = "error encoding public key";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.mozilla.jcajce.JcaSignedPublicKeyAndChallenge.getPublicKey():java.security.PublicKey");
    }

    public JcaSignedPublicKeyAndChallenge setProvider(String str) {
        return new JcaSignedPublicKeyAndChallenge(this.spkacSeq, new NamedJcaJceHelper(str));
    }

    public JcaSignedPublicKeyAndChallenge setProvider(Provider provider) {
        return new JcaSignedPublicKeyAndChallenge(this.spkacSeq, new ProviderJcaJceHelper(provider));
    }
}
