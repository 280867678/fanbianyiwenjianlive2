package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.bouncycastle.crypto.params.Ed448PublicKeyParameters;
import org.bouncycastle.jcajce.interfaces.EdDSAPublicKey;
import org.bouncycastle.jcajce.spec.EdDSAParameterSpec;
import org.bouncycastle.util.Arrays;

public class BCEdDSAPublicKey implements EdDSAPublicKey {
    static final long serialVersionUID = 1;
    transient AsymmetricKeyParameter eddsaPublicKey;

    BCEdDSAPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        populateFromPubKeyInfo(subjectPublicKeyInfo);
    }

    BCEdDSAPublicKey(AsymmetricKeyParameter asymmetricKeyParameter) {
        this.eddsaPublicKey = asymmetricKeyParameter;
    }

    BCEdDSAPublicKey(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException {
        int length = bArr.length;
        String str = "raw key data not recognised";
        if (Utils.isValidPrefix(bArr, bArr2)) {
            AsymmetricKeyParameter ed448PublicKeyParameters;
            if (bArr2.length - length == 57) {
                ed448PublicKeyParameters = new Ed448PublicKeyParameters(bArr2, length);
            } else if (bArr2.length - length == 32) {
                ed448PublicKeyParameters = new Ed25519PublicKeyParameters(bArr2, length);
            } else {
                throw new InvalidKeySpecException(str);
            }
            this.eddsaPublicKey = ed448PublicKeyParameters;
            return;
        }
        throw new InvalidKeySpecException(str);
    }

    private void populateFromPubKeyInfo(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        this.eddsaPublicKey = EdECObjectIdentifiers.id_Ed448.equals(subjectPublicKeyInfo.getAlgorithm().getAlgorithm()) ? new Ed448PublicKeyParameters(subjectPublicKeyInfo.getPublicKeyData().getOctets(), 0) : new Ed25519PublicKeyParameters(subjectPublicKeyInfo.getPublicKeyData().getOctets(), 0);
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
        return this.eddsaPublicKey;
    }

    public boolean equals(Object obj) {
        return obj == this ? true : !(obj instanceof PublicKey) ? false : Arrays.areEqual(((PublicKey) obj).getEncoded(), getEncoded());
    }

    public String getAlgorithm() {
        return this.eddsaPublicKey instanceof Ed448PublicKeyParameters ? EdDSAParameterSpec.Ed448 : EdDSAParameterSpec.Ed25519;
    }

    public byte[] getEncoded() {
        if (this.eddsaPublicKey instanceof Ed448PublicKeyParameters) {
            Object obj = KeyFactorySpi.Ed448Prefix;
            Object obj2 = new byte[(obj.length + 57)];
            System.arraycopy(obj, 0, obj2, 0, obj.length);
            ((Ed448PublicKeyParameters) this.eddsaPublicKey).encode(obj2, KeyFactorySpi.Ed448Prefix.length);
            return obj2;
        }
        obj = KeyFactorySpi.Ed25519Prefix;
        obj2 = new byte[(obj.length + 32)];
        System.arraycopy(obj, 0, obj2, 0, obj.length);
        ((Ed25519PublicKeyParameters) this.eddsaPublicKey).encode(obj2, KeyFactorySpi.Ed25519Prefix.length);
        return obj2;
    }

    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return Arrays.hashCode(getEncoded());
    }

    public String toString() {
        return Utils.keyToString("Public Key", getAlgorithm(), this.eddsaPublicKey);
    }
}
