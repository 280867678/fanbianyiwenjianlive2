package org.bouncycastle.jcajce.provider.symmetric;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.cryptopro.GOST28147Parameters;
import org.bouncycastle.jcajce.provider.symmetric.GOST28147.BaseAlgParams;
import org.bouncycastle.jcajce.spec.GOST28147ParameterSpec;

public class GOST28147$AlgParams extends BaseAlgParams {
    private byte[] iv;
    private ASN1ObjectIdentifier sBox = CryptoProObjectIdentifiers.id_Gost28147_89_CryptoPro_A_ParamSet;

    protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        if (algorithmParameterSpec instanceof IvParameterSpec) {
            this.iv = ((IvParameterSpec) algorithmParameterSpec).getIV();
        } else if (algorithmParameterSpec instanceof GOST28147ParameterSpec) {
            this.iv = ((GOST28147ParameterSpec) algorithmParameterSpec).getIV();
            try {
                this.sBox = BaseAlgParams.getSBoxOID(((GOST28147ParameterSpec) algorithmParameterSpec).getSBox());
            } catch (IllegalArgumentException e) {
                throw new InvalidParameterSpecException(e.getMessage());
            }
        } else {
            throw new InvalidParameterSpecException("IvParameterSpec required to initialise a IV parameters algorithm parameters object");
        }
    }

    protected String engineToString() {
        return "GOST 28147 IV Parameters";
    }

    protected AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls == IvParameterSpec.class) {
            return new IvParameterSpec(this.iv);
        }
        if (cls != GOST28147ParameterSpec.class) {
            if (cls != AlgorithmParameterSpec.class) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("AlgorithmParameterSpec not recognized: ");
                stringBuilder.append(cls.getName());
                throw new InvalidParameterSpecException(stringBuilder.toString());
            }
        }
        return new GOST28147ParameterSpec(this.sBox, this.iv);
    }

    protected byte[] localGetEncoded() throws IOException {
        return new GOST28147Parameters(this.iv, this.sBox).getEncoded();
    }

    protected void localInit(byte[] bArr) throws IOException {
        ASN1Primitive fromByteArray = ASN1Primitive.fromByteArray(bArr);
        if (fromByteArray instanceof ASN1OctetString) {
            this.iv = ASN1OctetString.getInstance(fromByteArray).getOctets();
        } else if (fromByteArray instanceof ASN1Sequence) {
            GOST28147Parameters instance = GOST28147Parameters.getInstance(fromByteArray);
            this.sBox = instance.getEncryptionParamSet();
            this.iv = instance.getIV();
        } else {
            throw new IOException("Unable to recognize parameters");
        }
    }
}
