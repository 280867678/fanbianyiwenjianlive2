package org.bouncycastle.crypto.util;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves;
import org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import org.bouncycastle.asn1.oiw.ElGamalParameter;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.DHParameter;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.RSAPrivateKey;
import org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers;
import org.bouncycastle.asn1.sec.ECPrivateKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.DSAParameter;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.asn1.x9.ECNamedCurveTable;
import org.bouncycastle.asn1.x9.X962Parameters;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPrivateKeyParameters;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECGOST3410Parameters;
import org.bouncycastle.crypto.params.ECNamedDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.ElGamalParameters;
import org.bouncycastle.crypto.params.ElGamalPrivateKeyParameters;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;
import org.bouncycastle.crypto.params.X25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.X448PrivateKeyParameters;
import org.bouncycastle.util.Arrays;

public class PrivateKeyFactory {
    public static AsymmetricKeyParameter createKey(InputStream inputStream) throws IOException {
        return createKey(PrivateKeyInfo.getInstance(new ASN1InputStream(inputStream).readObject()));
    }

    public static AsymmetricKeyParameter createKey(PrivateKeyInfo privateKeyInfo) throws IOException {
        AlgorithmIdentifier privateKeyAlgorithm = privateKeyInfo.getPrivateKeyAlgorithm();
        ASN1Primitive algorithm = privateKeyAlgorithm.getAlgorithm();
        if (!(algorithm.equals(PKCSObjectIdentifiers.rsaEncryption) || algorithm.equals(PKCSObjectIdentifiers.id_RSASSA_PSS))) {
            if (!algorithm.equals(X509ObjectIdentifiers.id_ea_rsa)) {
                ECDomainParameters eCDomainParameters = null;
                int i = 0;
                ASN1Integer aSN1Integer;
                if (algorithm.equals(PKCSObjectIdentifiers.dhKeyAgreement)) {
                    DHParameter instance = DHParameter.getInstance(privateKeyAlgorithm.getParameters());
                    aSN1Integer = (ASN1Integer) privateKeyInfo.parsePrivateKey();
                    BigInteger l = instance.getL();
                    if (l != null) {
                        i = l.intValue();
                    }
                    return new DHPrivateKeyParameters(aSN1Integer.getValue(), new DHParameters(instance.getP(), instance.getG(), null, i));
                } else if (algorithm.equals(OIWObjectIdentifiers.elGamalAlgorithm)) {
                    ElGamalParameter instance2 = ElGamalParameter.getInstance(privateKeyAlgorithm.getParameters());
                    return new ElGamalPrivateKeyParameters(((ASN1Integer) privateKeyInfo.parsePrivateKey()).getValue(), new ElGamalParameters(instance2.getP(), instance2.getG()));
                } else if (algorithm.equals(X9ObjectIdentifiers.id_dsa)) {
                    DSAParameters dSAParameters;
                    aSN1Integer = (ASN1Integer) privateKeyInfo.parsePrivateKey();
                    ASN1Encodable parameters = privateKeyAlgorithm.getParameters();
                    if (parameters != null) {
                        DSAParameter instance3 = DSAParameter.getInstance(parameters.toASN1Primitive());
                        dSAParameters = new DSAParameters(instance3.getP(), instance3.getQ(), instance3.getG());
                    }
                    return new DSAPrivateKeyParameters(aSN1Integer.getValue(), dSAParameters);
                } else if (algorithm.equals(X9ObjectIdentifiers.id_ecPublicKey)) {
                    ECDomainParameters eCNamedDomainParameters;
                    X962Parameters instance4 = X962Parameters.getInstance(privateKeyAlgorithm.getParameters());
                    boolean isNamedCurve = instance4.isNamedCurve();
                    ASN1Primitive parameters2 = instance4.getParameters();
                    if (isNamedCurve) {
                        ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) parameters2;
                        X9ECParameters byOID = CustomNamedCurves.getByOID(aSN1ObjectIdentifier);
                        if (byOID == null) {
                            byOID = ECNamedCurveTable.getByOID(aSN1ObjectIdentifier);
                        }
                        eCNamedDomainParameters = new ECNamedDomainParameters(aSN1ObjectIdentifier, byOID);
                    } else {
                        X9ECParameters instance5 = X9ECParameters.getInstance(parameters2);
                        eCNamedDomainParameters = new ECDomainParameters(instance5.getCurve(), instance5.getG(), instance5.getN(), instance5.getH(), instance5.getSeed());
                    }
                    return new ECPrivateKeyParameters(ECPrivateKey.getInstance(privateKeyInfo.parsePrivateKey()).getKey(), eCNamedDomainParameters);
                } else if (algorithm.equals(EdECObjectIdentifiers.id_X25519)) {
                    return new X25519PrivateKeyParameters(getRawKey(privateKeyInfo, 32), 0);
                } else {
                    if (algorithm.equals(EdECObjectIdentifiers.id_X448)) {
                        return new X448PrivateKeyParameters(getRawKey(privateKeyInfo, 56), 0);
                    }
                    if (algorithm.equals(EdECObjectIdentifiers.id_Ed25519)) {
                        return new Ed25519PrivateKeyParameters(getRawKey(privateKeyInfo, 32), 0);
                    }
                    if (algorithm.equals(EdECObjectIdentifiers.id_Ed448)) {
                        return new Ed448PrivateKeyParameters(getRawKey(privateKeyInfo, 57), 0);
                    }
                    BigInteger positiveValue;
                    if (!(algorithm.equals(CryptoProObjectIdentifiers.gostR3410_2001) || algorithm.equals(RosstandartObjectIdentifiers.id_tc26_gost_3410_12_512))) {
                        if (!algorithm.equals(RosstandartObjectIdentifiers.id_tc26_gost_3410_12_256)) {
                            throw new RuntimeException("algorithm identifier in private key not recognised");
                        }
                    }
                    GOST3410PublicKeyAlgParameters instance6 = GOST3410PublicKeyAlgParameters.getInstance(privateKeyInfo.getPrivateKeyAlgorithm().getParameters());
                    ASN1Primitive toASN1Primitive = privateKeyInfo.getPrivateKeyAlgorithm().getParameters().toASN1Primitive();
                    ASN1Encodable parsePrivateKey;
                    if ((toASN1Primitive instanceof ASN1Sequence) && (ASN1Sequence.getInstance(toASN1Primitive).size() == 2 || ASN1Sequence.getInstance(toASN1Primitive).size() == 3)) {
                        eCDomainParameters = new ECGOST3410Parameters(new ECNamedDomainParameters(instance6.getPublicKeyParamSet(), ECGOST3410NamedCurves.getByOIDX9(instance6.getPublicKeyParamSet())), instance6.getPublicKeyParamSet(), instance6.getDigestParamSet(), instance6.getEncryptionParamSet());
                        ASN1OctetString privateKey = privateKeyInfo.getPrivateKey();
                        if (privateKey.getOctets().length != 32) {
                            if (privateKey.getOctets().length != 64) {
                                parsePrivateKey = privateKeyInfo.parsePrivateKey();
                                positiveValue = parsePrivateKey instanceof ASN1Integer ? ASN1Integer.getInstance(parsePrivateKey).getPositiveValue() : new BigInteger(1, Arrays.reverse(ASN1OctetString.getInstance(parsePrivateKey).getOctets()));
                            }
                        }
                        positiveValue = new BigInteger(1, Arrays.reverse(privateKey.getOctets()));
                    } else {
                        X962Parameters instance7 = X962Parameters.getInstance(privateKeyInfo.getPrivateKeyAlgorithm().getParameters());
                        if (instance7.isNamedCurve()) {
                            ASN1ObjectIdentifier instance8 = ASN1ObjectIdentifier.getInstance(instance7.getParameters());
                            eCDomainParameters = new ECGOST3410Parameters(new ECNamedDomainParameters(instance8, ECNamedCurveTable.getByOID(instance8)), instance6.getPublicKeyParamSet(), instance6.getDigestParamSet(), instance6.getEncryptionParamSet());
                        } else if (!instance7.isImplicitlyCA()) {
                            eCDomainParameters = new ECGOST3410Parameters(new ECNamedDomainParameters(algorithm, X9ECParameters.getInstance(instance7.getParameters())), instance6.getPublicKeyParamSet(), instance6.getDigestParamSet(), instance6.getEncryptionParamSet());
                        }
                        parsePrivateKey = privateKeyInfo.parsePrivateKey();
                        positiveValue = parsePrivateKey instanceof ASN1Integer ? ASN1Integer.getInstance(parsePrivateKey).getValue() : ECPrivateKey.getInstance(parsePrivateKey).getKey();
                    }
                    return new ECPrivateKeyParameters(positiveValue, new ECGOST3410Parameters(eCDomainParameters, instance6.getPublicKeyParamSet(), instance6.getDigestParamSet(), instance6.getEncryptionParamSet()));
                }
            }
        }
        RSAPrivateKey instance9 = RSAPrivateKey.getInstance(privateKeyInfo.parsePrivateKey());
        return new RSAPrivateCrtKeyParameters(instance9.getModulus(), instance9.getPublicExponent(), instance9.getPrivateExponent(), instance9.getPrime1(), instance9.getPrime2(), instance9.getExponent1(), instance9.getExponent2(), instance9.getCoefficient());
    }

    public static AsymmetricKeyParameter createKey(byte[] bArr) throws IOException {
        return createKey(PrivateKeyInfo.getInstance(ASN1Primitive.fromByteArray(bArr)));
    }

    private static byte[] getRawKey(PrivateKeyInfo privateKeyInfo, int i) throws IOException {
        byte[] octets = ASN1OctetString.getInstance(privateKeyInfo.parsePrivateKey()).getOctets();
        if (i == octets.length) {
            return octets;
        }
        throw new RuntimeException("private key encoding has incorrect length");
    }
}
