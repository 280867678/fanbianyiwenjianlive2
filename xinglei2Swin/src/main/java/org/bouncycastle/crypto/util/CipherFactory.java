package org.bouncycastle.crypto.util;

import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1Null;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.cms.GCMParameters;
import org.bouncycastle.asn1.kisa.KISAObjectIdentifiers;
import org.bouncycastle.asn1.misc.CAST5CBCParameters;
import org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.ntt.NTTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.RC2CBCParameter;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.CAST5Engine;
import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.engines.RC2Engine;
import org.bouncycastle.crypto.engines.RC4Engine;
import org.bouncycastle.crypto.io.CipherOutputStream;
import org.bouncycastle.crypto.modes.AEADBlockCipher;
import org.bouncycastle.crypto.modes.AEADCipher;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.crypto.paddings.PKCS7Padding;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.RC2Parameters;

public class CipherFactory {
    private static final short[] rc2Ekb = new short[]{(short) 93, (short) 190, (short) 155, (short) 139, (short) 17, (short) 153, (short) 110, (short) 77, (short) 89, (short) 243, (short) 133, (short) 166, (short) 63, (short) 183, (short) 131, (short) 197, (short) 228, (short) 115, (short) 107, (short) 58, (short) 104, (short) 90, (short) 192, (short) 71, (short) 160, (short) 100, (short) 52, (short) 12, (short) 241, (short) 208, (short) 82, (short) 165, (short) 185, (short) 30, (short) 150, (short) 67, (short) 65, (short) 216, (short) 212, (short) 44, (short) 219, (short) 248, (short) 7, (short) 119, (short) 42, (short) 202, (short) 235, (short) 239, (short) 16, (short) 28, (short) 22, (short) 13, (short) 56, (short) 114, (short) 47, (short) 137, (short) 193, (short) 249, (short) 128, (short) 196, (short) 109, (short) 174, (short) 48, (short) 61, (short) 206, (short) 32, (short) 99, (short) 254, (short) 230, (short) 26, (short) 199, (short) 184, (short) 80, (short) 232, (short) 36, (short) 23, (short) 252, (short) 37, (short) 111, (short) 187, (short) 106, (short) 163, (short) 68, (short) 83, (short) 217, (short) 162, (short) 1, (short) 171, (short) 188, (short) 182, (short) 31, (short) 152, (short) 238, (short) 154, (short) 167, (short) 45, (short) 79, (short) 158, (short) 142, (short) 172, (short) 224, (short) 198, (short) 73, (short) 70, (short) 41, (short) 244, (short) 148, (short) 138, (short) 175, (short) 225, (short) 91, (short) 195, (short) 179, (short) 123, (short) 87, (short) 209, (short) 124, (short) 156, (short) 237, (short) 135, (short) 64, (short) 140, (short) 226, (short) 203, (short) 147, (short) 20, (short) 201, (short) 97, (short) 46, (short) 229, (short) 204, (short) 246, (short) 94, (short) 168, (short) 92, (short) 214, (short) 117, (short) 141, (short) 98, (short) 149, (short) 88, (short) 105, (short) 118, (short) 161, (short) 74, (short) 181, (short) 85, (short) 9, (short) 120, (short) 51, (short) 130, (short) 215, (short) 221, (short) 121, (short) 245, (short) 27, (short) 11, (short) 222, (short) 38, (short) 33, (short) 40, (short) 116, (short) 4, (short) 151, (short) 86, (short) 223, (short) 60, (short) 240, (short) 55, (short) 57, (short) 220, (short) 255, (short) 6, (short) 164, (short) 234, (short) 66, (short) 8, (short) 218, (short) 180, (short) 113, (short) 176, (short) 207, (short) 18, (short) 122, (short) 78, (short) 250, (short) 108, (short) 29, (short) 132, (short) 0, (short) 200, (short) 127, (short) 145, (short) 69, (short) 170, (short) 43, (short) 194, (short) 177, (short) 143, (short) 213, (short) 186, (short) 242, (short) 173, (short) 25, (short) 178, (short) 103, (short) 54, (short) 247, (short) 15, (short) 10, (short) 146, (short) 125, (short) 227, (short) 157, (short) 233, (short) 144, (short) 62, (short) 35, (short) 39, (short) 102, (short) 19, (short) 236, (short) 129, (short) 21, (short) 189, (short) 34, (short) 191, (short) 159, (short) 126, (short) 169, (short) 81, (short) 75, (short) 76, (short) 251, (short) 2, (short) 211, (short) 112, (short) 134, (short) 49, (short) 231, (short) 59, (short) 5, (short) 3, (short) 84, (short) 96, (short) 72, (short) 101, (short) 24, (short) 210, (short) 205, (short) 95, (short) 50, (short) 136, (short) 14, (short) 53, (short) 253};

    private static AEADBlockCipher createAEADCipher(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        if (!(NISTObjectIdentifiers.id_aes128_GCM.equals((ASN1Primitive) aSN1ObjectIdentifier) || NISTObjectIdentifiers.id_aes192_GCM.equals((ASN1Primitive) aSN1ObjectIdentifier))) {
            if (!NISTObjectIdentifiers.id_aes256_GCM.equals((ASN1Primitive) aSN1ObjectIdentifier)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("cannot recognise cipher: ");
                stringBuilder.append(aSN1ObjectIdentifier);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return new GCMBlockCipher(new AESEngine());
    }

    private static BufferedBlockCipher createCipher(ASN1ObjectIdentifier aSN1ObjectIdentifier) throws IllegalArgumentException {
        BlockCipher cBCBlockCipher;
        if (!(NISTObjectIdentifiers.id_aes128_CBC.equals((ASN1Primitive) aSN1ObjectIdentifier) || NISTObjectIdentifiers.id_aes192_CBC.equals((ASN1Primitive) aSN1ObjectIdentifier))) {
            if (!NISTObjectIdentifiers.id_aes256_CBC.equals((ASN1Primitive) aSN1ObjectIdentifier)) {
                if (PKCSObjectIdentifiers.des_EDE3_CBC.equals((ASN1Primitive) aSN1ObjectIdentifier)) {
                    cBCBlockCipher = new CBCBlockCipher(new DESedeEngine());
                } else if (OIWObjectIdentifiers.desCBC.equals((ASN1Primitive) aSN1ObjectIdentifier)) {
                    cBCBlockCipher = new CBCBlockCipher(new DESEngine());
                } else if (PKCSObjectIdentifiers.RC2_CBC.equals((ASN1Primitive) aSN1ObjectIdentifier)) {
                    cBCBlockCipher = new CBCBlockCipher(new RC2Engine());
                } else if (MiscObjectIdentifiers.cast5CBC.equals((ASN1Primitive) aSN1ObjectIdentifier)) {
                    cBCBlockCipher = new CBCBlockCipher(new CAST5Engine());
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("cannot recognise cipher: ");
                    stringBuilder.append(aSN1ObjectIdentifier);
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
                return new PaddedBufferedBlockCipher(cBCBlockCipher, new PKCS7Padding());
            }
        }
        cBCBlockCipher = new CBCBlockCipher(new AESEngine());
        return new PaddedBufferedBlockCipher(cBCBlockCipher, new PKCS7Padding());
    }

    public static Object createContentCipher(boolean z, CipherParameters cipherParameters, AlgorithmIdentifier algorithmIdentifier) throws IllegalArgumentException {
        ASN1Primitive algorithm = algorithmIdentifier.getAlgorithm();
        if (algorithm.equals(PKCSObjectIdentifiers.rc4)) {
            StreamCipher rC4Engine = new RC4Engine();
            rC4Engine.init(z, cipherParameters);
            return rC4Engine;
        }
        if (!(algorithm.equals(NISTObjectIdentifiers.id_aes128_GCM) || algorithm.equals(NISTObjectIdentifiers.id_aes192_GCM))) {
            if (!algorithm.equals(NISTObjectIdentifiers.id_aes256_GCM)) {
                BufferedBlockCipher createCipher = createCipher(algorithmIdentifier.getAlgorithm());
                ASN1Primitive toASN1Primitive = algorithmIdentifier.getParameters().toASN1Primitive();
                if (toASN1Primitive == null || (toASN1Primitive instanceof ASN1Null)) {
                    if (!(algorithm.equals(PKCSObjectIdentifiers.des_EDE3_CBC) || algorithm.equals(AlgorithmIdentifierFactory.IDEA_CBC))) {
                        if (!algorithm.equals(AlgorithmIdentifierFactory.CAST5_CBC)) {
                            createCipher.init(z, cipherParameters);
                        }
                    }
                    createCipher.init(z, new ParametersWithIV(cipherParameters, new byte[8]));
                } else {
                    CipherParameters parametersWithIV;
                    if (!(algorithm.equals(PKCSObjectIdentifiers.des_EDE3_CBC) || algorithm.equals(AlgorithmIdentifierFactory.IDEA_CBC) || algorithm.equals(NISTObjectIdentifiers.id_aes128_CBC) || algorithm.equals(NISTObjectIdentifiers.id_aes192_CBC) || algorithm.equals(NISTObjectIdentifiers.id_aes256_CBC) || algorithm.equals(NTTObjectIdentifiers.id_camellia128_cbc) || algorithm.equals(NTTObjectIdentifiers.id_camellia192_cbc) || algorithm.equals(NTTObjectIdentifiers.id_camellia256_cbc) || algorithm.equals(KISAObjectIdentifiers.id_seedCBC))) {
                        if (!algorithm.equals(OIWObjectIdentifiers.desCBC)) {
                            if (algorithm.equals(AlgorithmIdentifierFactory.CAST5_CBC)) {
                                parametersWithIV = new ParametersWithIV(cipherParameters, CAST5CBCParameters.getInstance(toASN1Primitive).getIV());
                            } else if (algorithm.equals(PKCSObjectIdentifiers.RC2_CBC)) {
                                RC2CBCParameter instance = RC2CBCParameter.getInstance(toASN1Primitive);
                                parametersWithIV = new ParametersWithIV(new RC2Parameters(((KeyParameter) cipherParameters).getKey(), rc2Ekb[instance.getRC2ParameterVersion().intValue()]), instance.getIV());
                            } else {
                                throw new IllegalArgumentException("cannot match parameters");
                            }
                            createCipher.init(z, parametersWithIV);
                        }
                    }
                    parametersWithIV = new ParametersWithIV(cipherParameters, ASN1OctetString.getInstance(toASN1Primitive).getOctets());
                    createCipher.init(z, parametersWithIV);
                }
                return createCipher;
            }
        }
        AEADCipher createAEADCipher = createAEADCipher(algorithmIdentifier.getAlgorithm());
        GCMParameters instance2 = GCMParameters.getInstance(algorithmIdentifier.getParameters());
        if (cipherParameters instanceof KeyParameter) {
            createAEADCipher.init(z, new AEADParameters((KeyParameter) cipherParameters, instance2.getIcvLen() * 8, instance2.getNonce()));
            return createAEADCipher;
        }
        throw new IllegalArgumentException("key data must be accessible for GCM operation");
    }

    public static CipherOutputStream createOutputStream(OutputStream outputStream, Object obj) {
        if (obj instanceof BufferedBlockCipher) {
            return new CipherOutputStream(outputStream, (BufferedBlockCipher) obj);
        }
        if (obj instanceof StreamCipher) {
            return new CipherOutputStream(outputStream, (StreamCipher) obj);
        }
        if (obj instanceof AEADBlockCipher) {
            return new CipherOutputStream(outputStream, (AEADBlockCipher) obj);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unknown cipher object: ");
        stringBuilder.append(obj);
        throw new IllegalArgumentException(stringBuilder.toString());
    }
}
