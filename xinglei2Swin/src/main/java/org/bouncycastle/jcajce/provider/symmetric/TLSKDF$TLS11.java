package org.bouncycastle.jcajce.provider.symmetric;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.jcajce.spec.TLSKeyMaterialSpec;

public final class TLSKDF$TLS11 extends TLSKDF$TLSKeyMaterialFactory {
    public TLSKDF$TLS11() {
        super("TLS11KDF");
    }

    protected SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof TLSKeyMaterialSpec) {
            return new SecretKeySpec(TLSKDF.access$000((TLSKeyMaterialSpec) keySpec), this.algName);
        }
        throw new InvalidKeySpecException("Invalid KeySpec");
    }
}
