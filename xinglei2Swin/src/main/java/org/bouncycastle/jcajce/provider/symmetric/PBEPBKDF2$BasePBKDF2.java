package org.bouncycastle.jcajce.provider.symmetric;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.crypto.PasswordConverter;
import org.bouncycastle.jcajce.PBKDF2Key;
import org.bouncycastle.jcajce.provider.symmetric.util.BCPBEKey;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.PBE.Util;
import org.bouncycastle.jcajce.spec.PBKDF2KeySpec;

public class PBEPBKDF2$BasePBKDF2 extends BaseSecretKeyFactory {
    private int defaultDigest;
    private int scheme;

    public PBEPBKDF2$BasePBKDF2(String str, int i) {
        this(str, i, 1);
    }

    public PBEPBKDF2$BasePBKDF2(String str, int i, int i2) {
        super(str, PKCSObjectIdentifiers.id_PBKDF2);
        this.scheme = i;
        this.defaultDigest = i2;
    }

    private int getDigestCode(ASN1ObjectIdentifier aSN1ObjectIdentifier) throws InvalidKeySpecException {
        Integer num = (Integer) PBEPBKDF2.access$000().get(aSN1ObjectIdentifier);
        if (num != null) {
            return num.intValue();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid KeySpec: unknown PRF algorithm ");
        stringBuilder.append(aSN1ObjectIdentifier);
        throw new InvalidKeySpecException(stringBuilder.toString());
    }

    protected SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof PBEKeySpec) {
            PBEKeySpec pBEKeySpec = (PBEKeySpec) keySpec;
            if (pBEKeySpec.getSalt() == null) {
                return new PBKDF2Key(pBEKeySpec.getPassword(), this.scheme == 1 ? PasswordConverter.ASCII : PasswordConverter.UTF8);
            } else if (pBEKeySpec.getIterationCount() <= 0) {
                r0 = new StringBuilder();
                r0.append("positive iteration count required: ");
                r0.append(pBEKeySpec.getIterationCount());
                throw new InvalidKeySpecException(r0.toString());
            } else if (pBEKeySpec.getKeyLength() <= 0) {
                r0 = new StringBuilder();
                r0.append("positive key length required: ");
                r0.append(pBEKeySpec.getKeyLength());
                throw new InvalidKeySpecException(r0.toString());
            } else if (pBEKeySpec.getPassword().length == 0) {
                throw new IllegalArgumentException("password empty");
            } else if (pBEKeySpec instanceof PBKDF2KeySpec) {
                r5 = getDigestCode(((PBKDF2KeySpec) pBEKeySpec).getPrf().getAlgorithm());
                r6 = pBEKeySpec.getKeyLength();
                return new BCPBEKey(this.algName, this.algOid, this.scheme, r5, r6, -1, pBEKeySpec, Util.makePBEMacParameters(pBEKeySpec, this.scheme, r5, r6));
            } else {
                r5 = this.defaultDigest;
                r6 = pBEKeySpec.getKeyLength();
                return new BCPBEKey(this.algName, this.algOid, this.scheme, r5, r6, -1, pBEKeySpec, Util.makePBEMacParameters(pBEKeySpec, this.scheme, r5, r6));
            }
        }
        throw new InvalidKeySpecException("Invalid KeySpec");
    }
}
