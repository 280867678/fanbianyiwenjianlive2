package org.bouncycastle.jcajce.provider.symmetric;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;

public class DESede$KeyFactory extends BaseSecretKeyFactory {
    public DESede$KeyFactory() {
        super("DESede", null);
    }

    protected SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
        return keySpec instanceof DESedeKeySpec ? new SecretKeySpec(((DESedeKeySpec) keySpec).getKey(), "DESede") : super.engineGenerateSecret(keySpec);
    }

    protected KeySpec engineGetKeySpec(SecretKey secretKey, Class cls) throws InvalidKeySpecException {
        if (cls == null) {
            throw new InvalidKeySpecException("keySpec parameter is null");
        } else if (secretKey == null) {
            throw new InvalidKeySpecException("key parameter is null");
        } else if (SecretKeySpec.class.isAssignableFrom(cls)) {
            return new SecretKeySpec(secretKey.getEncoded(), this.algName);
        } else {
            if (DESedeKeySpec.class.isAssignableFrom(cls)) {
                Object encoded = secretKey.getEncoded();
                try {
                    if (encoded.length != 16) {
                        return new DESedeKeySpec(encoded);
                    }
                    Object obj = new byte[24];
                    System.arraycopy(encoded, 0, obj, 0, 16);
                    System.arraycopy(encoded, 0, obj, 16, 8);
                    return new DESedeKeySpec(obj);
                } catch (Exception e) {
                    throw new InvalidKeySpecException(e.toString());
                }
            }
            throw new InvalidKeySpecException("Invalid KeySpec");
        }
    }
}
