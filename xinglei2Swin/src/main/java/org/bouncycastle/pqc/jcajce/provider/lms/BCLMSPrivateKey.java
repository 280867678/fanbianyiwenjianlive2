package org.bouncycastle.pqc.jcajce.provider.lms;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.pqc.crypto.lms.HSSPrivateKeyParameters;
import org.bouncycastle.pqc.crypto.lms.LMSKeyParameters;
import org.bouncycastle.pqc.crypto.lms.LMSPrivateKeyParameters;
import org.bouncycastle.pqc.crypto.util.PrivateKeyFactory;
import org.bouncycastle.pqc.jcajce.interfaces.LMSPrivateKey;

public class BCLMSPrivateKey implements PrivateKey, LMSPrivateKey {
    private static final long serialVersionUID = 8568701712864512338L;
    private transient ASN1Set attributes;
    private transient LMSKeyParameters keyParams;

    public BCLMSPrivateKey(PrivateKeyInfo privateKeyInfo) throws IOException {
        init(privateKeyInfo);
    }

    public BCLMSPrivateKey(LMSKeyParameters lMSKeyParameters) {
        this.keyParams = lMSKeyParameters;
    }

    private void init(PrivateKeyInfo privateKeyInfo) throws IOException {
        this.attributes = privateKeyInfo.getAttributes();
        this.keyParams = (LMSKeyParameters) PrivateKeyFactory.createKey(privateKeyInfo);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        init(PrivateKeyInfo.getInstance((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(java.lang.Object r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        if (r2 != r1) goto L_0x0004;
    L_0x0002:
        r2 = 1;
        return r2;
    L_0x0004:
        r0 = r2 instanceof org.bouncycastle.pqc.jcajce.provider.lms.BCLMSPrivateKey;
        if (r0 == 0) goto L_0x0023;
    L_0x0008:
        r2 = (org.bouncycastle.pqc.jcajce.provider.lms.BCLMSPrivateKey) r2;
        r0 = r1.keyParams;	 Catch:{ IOException -> 0x001b }
        r0 = r0.getEncoded();	 Catch:{ IOException -> 0x001b }
        r2 = r2.keyParams;	 Catch:{ IOException -> 0x001b }
        r2 = r2.getEncoded();	 Catch:{ IOException -> 0x001b }
        r2 = org.bouncycastle.util.Arrays.areEqual(r0, r2);	 Catch:{ IOException -> 0x001b }
        return r2;
    L_0x001b:
        r2 = new java.lang.IllegalStateException;
        r0 = "unable to perform equals";
        r2.<init>(r0);
        throw r2;
    L_0x0023:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.jcajce.provider.lms.BCLMSPrivateKey.equals(java.lang.Object):boolean");
    }

    public LMSPrivateKey extractKeyShard(int i) {
        LMSKeyParameters lMSKeyParameters = this.keyParams;
        return lMSKeyParameters instanceof LMSPrivateKeyParameters ? new BCLMSPrivateKey(((LMSPrivateKeyParameters) lMSKeyParameters).extractKeyShard(i)) : new BCLMSPrivateKey(((HSSPrivateKeyParameters) lMSKeyParameters).extractKeyShard(i));
    }

    public String getAlgorithm() {
        return "LMS";
    }

    public byte[] getEncoded() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.keyParams;	 Catch:{ IOException -> 0x000d }
        r1 = r2.attributes;	 Catch:{ IOException -> 0x000d }
        r0 = org.bouncycastle.pqc.crypto.util.PrivateKeyInfoFactory.createPrivateKeyInfo(r0, r1);	 Catch:{ IOException -> 0x000d }
        r0 = r0.getEncoded();	 Catch:{ IOException -> 0x000d }
        return r0;
    L_0x000d:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.jcajce.provider.lms.BCLMSPrivateKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public long getIndex() {
        if (getUsagesRemaining() != 0) {
            LMSKeyParameters lMSKeyParameters = this.keyParams;
            return lMSKeyParameters instanceof LMSPrivateKeyParameters ? (long) ((LMSPrivateKeyParameters) lMSKeyParameters).getIndex() : ((HSSPrivateKeyParameters) lMSKeyParameters).getIndex();
        } else {
            throw new IllegalStateException("key exhausted");
        }
    }

    CipherParameters getKeyParams() {
        return this.keyParams;
    }

    public int getLevels() {
        LMSKeyParameters lMSKeyParameters = this.keyParams;
        return lMSKeyParameters instanceof LMSPrivateKeyParameters ? 1 : ((HSSPrivateKeyParameters) lMSKeyParameters).getL();
    }

    public long getUsagesRemaining() {
        LMSKeyParameters lMSKeyParameters = this.keyParams;
        return lMSKeyParameters instanceof LMSPrivateKeyParameters ? ((LMSPrivateKeyParameters) lMSKeyParameters).getUsagesRemaining() : ((HSSPrivateKeyParameters) lMSKeyParameters).getUsagesRemaining();
    }

    public int hashCode() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.keyParams;	 Catch:{ IOException -> 0x000b }
        r0 = r0.getEncoded();	 Catch:{ IOException -> 0x000b }
        r0 = org.bouncycastle.util.Arrays.hashCode(r0);	 Catch:{ IOException -> 0x000b }
        return r0;
    L_0x000b:
        r0 = new java.lang.IllegalStateException;
        r1 = "unable to calculate hashCode";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.jcajce.provider.lms.BCLMSPrivateKey.hashCode():int");
    }
}
