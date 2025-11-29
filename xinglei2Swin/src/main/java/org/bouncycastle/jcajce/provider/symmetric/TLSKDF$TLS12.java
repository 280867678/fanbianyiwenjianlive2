package org.bouncycastle.jcajce.provider.symmetric;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.jcajce.spec.TLSKeyMaterialSpec;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

public class TLSKDF$TLS12 extends TLSKDF$TLSKeyMaterialFactory {
    private final Mac prf;

    protected TLSKDF$TLS12(String str, Mac mac) {
        super(str);
        this.prf = mac;
    }

    private byte[] PRF(TLSKeyMaterialSpec tLSKeyMaterialSpec, Mac mac) {
        byte[] concatenate = Arrays.concatenate(Strings.toByteArray(tLSKeyMaterialSpec.getLabel()), tLSKeyMaterialSpec.getSeed());
        byte[] secret = tLSKeyMaterialSpec.getSecret();
        byte[] bArr = new byte[tLSKeyMaterialSpec.getLength()];
        TLSKDF.access$100(mac, secret, concatenate, bArr);
        return bArr;
    }

    protected SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof TLSKeyMaterialSpec) {
            return new SecretKeySpec(PRF((TLSKeyMaterialSpec) keySpec, this.prf), this.algName);
        }
        throw new InvalidKeySpecException("Invalid KeySpec");
    }
}
