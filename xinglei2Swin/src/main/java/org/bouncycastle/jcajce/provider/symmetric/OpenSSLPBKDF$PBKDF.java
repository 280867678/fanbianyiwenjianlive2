package org.bouncycastle.jcajce.provider.symmetric;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.crypto.generators.OpenSSLPBEParametersGenerator;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.util.Strings;

public class OpenSSLPBKDF$PBKDF extends BaseSecretKeyFactory {
    public OpenSSLPBKDF$PBKDF() {
        super("PBKDF-OpenSSL", null);
    }

    protected SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof PBEKeySpec) {
            PBEKeySpec pBEKeySpec = (PBEKeySpec) keySpec;
            if (pBEKeySpec.getSalt() == null) {
                throw new InvalidKeySpecException("missing required salt");
            } else if (pBEKeySpec.getIterationCount() <= 0) {
                r1 = new StringBuilder();
                r1.append("positive iteration count required: ");
                r1.append(pBEKeySpec.getIterationCount());
                throw new InvalidKeySpecException(r1.toString());
            } else if (pBEKeySpec.getKeyLength() <= 0) {
                r1 = new StringBuilder();
                r1.append("positive key length required: ");
                r1.append(pBEKeySpec.getKeyLength());
                throw new InvalidKeySpecException(r1.toString());
            } else if (pBEKeySpec.getPassword().length != 0) {
                OpenSSLPBEParametersGenerator openSSLPBEParametersGenerator = new OpenSSLPBEParametersGenerator();
                openSSLPBEParametersGenerator.init(Strings.toUTF8ByteArray(pBEKeySpec.getPassword()), pBEKeySpec.getSalt());
                return new SecretKeySpec(((KeyParameter) openSSLPBEParametersGenerator.generateDerivedParameters(pBEKeySpec.getKeyLength())).getKey(), "OpenSSLPBKDF");
            } else {
                throw new IllegalArgumentException("password empty");
            }
        }
        throw new InvalidKeySpecException("Invalid KeySpec");
    }
}
