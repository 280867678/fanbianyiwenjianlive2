package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.X25519PublicKeyParameters;
import org.bouncycastle.crypto.params.X448PublicKeyParameters;
import org.bouncycastle.jcajce.interfaces.XDHPublicKey;
import org.bouncycastle.jcajce.spec.XDHParameterSpec;
import org.bouncycastle.util.Arrays;

public class BCXDHPublicKey implements XDHPublicKey {
    static final long serialVersionUID = 1;
    transient AsymmetricKeyParameter xdhPublicKey;

    BCXDHPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        populateFromPubKeyInfo(subjectPublicKeyInfo);
    }

    BCXDHPublicKey(AsymmetricKeyParameter asymmetricKeyParameter) {
        this.xdhPublicKey = asymmetricKeyParameter;
    }

    BCXDHPublicKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException {
        int length = bArr.length;
        String str = "raw key data not recognised";
        if (Utils.isValidPrefix(bArr, bArr2)) {
            AsymmetricKeyParameter x448PublicKeyParameters;
            if (bArr2.length - length == 56) {
                x448PublicKeyParameters = new X448PublicKeyParameters(bArr2, length);
            } else if (bArr2.length - length == 32) {
                x448PublicKeyParameters = new X25519PublicKeyParameters(bArr2, length);
            } else {
                throw new InvalidKeySpecException(str);
            }
            this.xdhPublicKey = x448PublicKeyParameters;
            return;
        }
        throw new InvalidKeySpecException(str);
    }

    private void populateFromPubKeyInfo(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        this.xdhPublicKey = EdECObjectIdentifiers.id_X448.equals(subjectPublicKeyInfo.getAlgorithm().getAlgorithm()) ? new X448PublicKeyParameters(subjectPublicKeyInfo.getPublicKeyData().getOctets(), 0) : new X25519PublicKeyParameters(subjectPublicKeyInfo.getPublicKeyData().getOctets(), 0);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(SubjectPublicKeyInfo.getInstance((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    AsymmetricKeyParameter engineGetKeyParameters() {
        return this.xdhPublicKey;
    }

    public boolean equals(Object obj) {
        return obj == this ? true : !(obj instanceof PublicKey) ? false : Arrays.areEqual(((PublicKey) obj).getEncoded(), getEncoded());
    }

    public String getAlgorithm() {
        return this.xdhPublicKey instanceof X448PublicKeyParameters ? XDHParameterSpec.X448 : XDHParameterSpec.X25519;
    }

    public byte[] getEncoded() {
        if (this.xdhPublicKey instanceof X448PublicKeyParameters) {
            Object obj = KeyFactorySpi.x448Prefix;
            Object obj2 = new byte[(obj.length + 56)];
            System.arraycopy(obj, 0, obj2, 0, obj.length);
            ((X448PublicKeyParameters) this.xdhPublicKey).encode(obj2, KeyFactorySpi.x448Prefix.length);
            return obj2;
        }
        obj = KeyFactorySpi.x25519Prefix;
        obj2 = new byte[(obj.length + 32)];
        System.arraycopy(obj, 0, obj2, 0, obj.length);
        ((X25519PublicKeyParameters) this.xdhPublicKey).encode(obj2, KeyFactorySpi.x25519Prefix.length);
        return obj2;
    }

    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return Arrays.hashCode(getEncoded());
    }

    public String toString() {
        return Utils.keyToString("Public Key", getAlgorithm(), this.xdhPublicKey);
    }
}
