package org.bouncycastle.jcajce.provider.symmetric;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import org.bouncycastle.crypto.PasswordConverter;
import org.bouncycastle.crypto.generators.SCrypt;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.spec.ScryptKeySpec;

public class SCRYPT$BasePBKDF2 extends BaseSecretKeyFactory {
    private int scheme;

    public SCRYPT$BasePBKDF2(String str, int i) {
        super(str, MiscObjectIdentifiers.id_scrypt);
        this.scheme = i;
    }

    protected SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof ScryptKeySpec) {
            ScryptKeySpec scryptKeySpec = (ScryptKeySpec) keySpec;
            if (scryptKeySpec.getSalt() == null) {
                throw new IllegalArgumentException("Salt S must be provided.");
            } else if (scryptKeySpec.getCostParameter() <= 1) {
                throw new IllegalArgumentException("Cost parameter N must be > 1.");
            } else if (scryptKeySpec.getKeyLength() <= 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("positive key length required: ");
                stringBuilder.append(scryptKeySpec.getKeyLength());
                throw new InvalidKeySpecException(stringBuilder.toString());
            } else if (scryptKeySpec.getPassword().length != 0) {
                return new BCPBEKey(this.algName, new KeyParameter(SCrypt.generate(PasswordConverter.UTF8.convert(scryptKeySpec.getPassword()), scryptKeySpec.getSalt(), scryptKeySpec.getCostParameter(), scryptKeySpec.getBlockSize(), scryptKeySpec.getParallelizationParameter(), scryptKeySpec.getKeyLength() / 8)));
            } else {
                throw new IllegalArgumentException("password empty");
            }
        }
        throw new InvalidKeySpecException("Invalid KeySpec");
    }
}
