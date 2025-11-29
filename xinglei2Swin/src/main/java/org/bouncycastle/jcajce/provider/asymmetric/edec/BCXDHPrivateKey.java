package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.X25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.X448PrivateKeyParameters;
import org.bouncycastle.jcajce.interfaces.XDHPrivateKey;
import org.bouncycastle.jcajce.interfaces.XDHPublicKey;
import org.bouncycastle.jcajce.spec.XDHParameterSpec;
import org.bouncycastle.util.Arrays;

public class BCXDHPrivateKey implements XDHPrivateKey {
    static final long serialVersionUID = 1;
    private final byte[] attributes;
    private final boolean hasPublicKey;
    transient AsymmetricKeyParameter xdhPrivateKey;

    BCXDHPrivateKey(PrivateKeyInfo privateKeyInfo) throws IOException {
        this.hasPublicKey = privateKeyInfo.hasPublicKey();
        this.attributes = privateKeyInfo.getAttributes() != null ? privateKeyInfo.getAttributes().getEncoded() : null;
        populateFromPrivateKeyInfo(privateKeyInfo);
    }

    BCXDHPrivateKey(AsymmetricKeyParameter asymmetricKeyParameter) {
        this.hasPublicKey = true;
        this.attributes = null;
        this.xdhPrivateKey = asymmetricKeyParameter;
    }

    private void populateFromPrivateKeyInfo(PrivateKeyInfo privateKeyInfo) throws IOException {
        Object privateKey = privateKeyInfo.getPrivateKey();
        byte[] octets = privateKey.getOctets();
        if (!(octets.length == 32 || octets.length == 56)) {
            privateKey = ASN1OctetString.getInstance(privateKeyInfo.parsePrivateKey());
        }
        this.xdhPrivateKey = EdECObjectIdentifiers.id_X448.equals(privateKeyInfo.getPrivateKeyAlgorithm().getAlgorithm()) ? new X448PrivateKeyParameters(ASN1OctetString.getInstance(privateKey).getOctets(), 0) : new X25519PrivateKeyParameters(ASN1OctetString.getInstance(privateKey).getOctets(), 0);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPrivateKeyInfo(PrivateKeyInfo.getInstance((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    AsymmetricKeyParameter engineGetKeyParameters() {
        return this.xdhPrivateKey;
    }

    public boolean equals(Object obj) {
        return obj == this ? true : !(obj instanceof PrivateKey) ? false : Arrays.areEqual(((PrivateKey) obj).getEncoded(), getEncoded());
    }

    public String getAlgorithm() {
        return this.xdhPrivateKey instanceof X448PrivateKeyParameters ? XDHParameterSpec.X448 : XDHParameterSpec.X25519;
    }

    public byte[] getEncoded() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.attributes;	 Catch:{ IOException -> 0x002f }
        r0 = org.bouncycastle.asn1.ASN1Set.getInstance(r0);	 Catch:{ IOException -> 0x002f }
        r1 = r4.xdhPrivateKey;	 Catch:{ IOException -> 0x002f }
        r1 = org.bouncycastle.crypto.util.PrivateKeyInfoFactory.createPrivateKeyInfo(r1, r0);	 Catch:{ IOException -> 0x002f }
        r2 = r4.hasPublicKey;	 Catch:{ IOException -> 0x002f }
        if (r2 == 0) goto L_0x001d;	 Catch:{ IOException -> 0x002f }
    L_0x0010:
        r2 = "org.bouncycastle.pkcs8.v1_info_only";	 Catch:{ IOException -> 0x002f }
        r2 = org.bouncycastle.util.Properties.isOverrideSet(r2);	 Catch:{ IOException -> 0x002f }
        if (r2 != 0) goto L_0x001d;	 Catch:{ IOException -> 0x002f }
    L_0x0018:
        r0 = r1.getEncoded();	 Catch:{ IOException -> 0x002f }
        return r0;	 Catch:{ IOException -> 0x002f }
    L_0x001d:
        r2 = new org.bouncycastle.asn1.pkcs.PrivateKeyInfo;	 Catch:{ IOException -> 0x002f }
        r3 = r1.getPrivateKeyAlgorithm();	 Catch:{ IOException -> 0x002f }
        r1 = r1.parsePrivateKey();	 Catch:{ IOException -> 0x002f }
        r2.<init>(r3, r1, r0);	 Catch:{ IOException -> 0x002f }
        r0 = r2.getEncoded();	 Catch:{ IOException -> 0x002f }
        return r0;
    L_0x002f:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.edec.BCXDHPrivateKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public XDHPublicKey getPublicKey() {
        AsymmetricKeyParameter asymmetricKeyParameter = this.xdhPrivateKey;
        return asymmetricKeyParameter instanceof X448PrivateKeyParameters ? new BCXDHPublicKey(((X448PrivateKeyParameters) asymmetricKeyParameter).generatePublicKey()) : new BCXDHPublicKey(((X25519PrivateKeyParameters) asymmetricKeyParameter).generatePublicKey());
    }

    public int hashCode() {
        return Arrays.hashCode(getEncoded());
    }

    public String toString() {
        AsymmetricKeyParameter asymmetricKeyParameter = this.xdhPrivateKey;
        return Utils.keyToString("Private Key", getAlgorithm(), asymmetricKeyParameter instanceof X448PrivateKeyParameters ? ((X448PrivateKeyParameters) asymmetricKeyParameter).generatePublicKey() : ((X25519PrivateKeyParameters) asymmetricKeyParameter).generatePublicKey());
    }
}
