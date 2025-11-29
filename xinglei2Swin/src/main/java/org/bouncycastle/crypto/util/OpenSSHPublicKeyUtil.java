package org.bouncycastle.crypto.util;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAPublicKeyParameters;
import org.bouncycastle.crypto.params.ECNamedDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class OpenSSHPublicKeyUtil {
    private static final String DSS = "ssh-dss";
    private static final String ECDSA = "ecdsa";
    private static final String ED_25519 = "ssh-ed25519";
    private static final String RSA = "ssh-rsa";

    private OpenSSHPublicKeyUtil() {
    }

    public static byte[] encodePublicKey(AsymmetricKeyParameter asymmetricKeyParameter) throws IOException {
        if (asymmetricKeyParameter == null) {
            throw new IllegalArgumentException("cipherParameters was null.");
        } else if (asymmetricKeyParameter instanceof RSAKeyParameters) {
            if (asymmetricKeyParameter.isPrivate()) {
                throw new IllegalArgumentException("RSAKeyParamaters was for encryption");
            }
            RSAKeyParameters rSAKeyParameters = (RSAKeyParameters) asymmetricKeyParameter;
            r0 = new SSHBuilder();
            r0.writeString(RSA);
            r0.writeBigNum(rSAKeyParameters.getExponent());
            r0.writeBigNum(rSAKeyParameters.getModulus());
            return r0.getBytes();
        } else if (asymmetricKeyParameter instanceof ECPublicKeyParameters) {
            r0 = new SSHBuilder();
            ECPublicKeyParameters eCPublicKeyParameters = (ECPublicKeyParameters) asymmetricKeyParameter;
            String nameForParameters = SSHNamedCurves.getNameForParameters(eCPublicKeyParameters.getParameters());
            if (nameForParameters != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ecdsa-sha2-");
                stringBuilder.append(nameForParameters);
                r0.writeString(stringBuilder.toString());
                r0.writeString(nameForParameters);
                r0.writeBlock(eCPublicKeyParameters.getQ().getEncoded(false));
                return r0.getBytes();
            }
            r1 = new StringBuilder();
            r1.append("unable to derive ssh curve name for ");
            r1.append(eCPublicKeyParameters.getParameters().getCurve().getClass().getName());
            throw new IllegalArgumentException(r1.toString());
        } else if (asymmetricKeyParameter instanceof DSAPublicKeyParameters) {
            DSAPublicKeyParameters dSAPublicKeyParameters = (DSAPublicKeyParameters) asymmetricKeyParameter;
            DSAParameters parameters = dSAPublicKeyParameters.getParameters();
            SSHBuilder sSHBuilder = new SSHBuilder();
            sSHBuilder.writeString(DSS);
            sSHBuilder.writeBigNum(parameters.getP());
            sSHBuilder.writeBigNum(parameters.getQ());
            sSHBuilder.writeBigNum(parameters.getG());
            sSHBuilder.writeBigNum(dSAPublicKeyParameters.getY());
            return sSHBuilder.getBytes();
        } else if (asymmetricKeyParameter instanceof Ed25519PublicKeyParameters) {
            r0 = new SSHBuilder();
            r0.writeString(ED_25519);
            r0.writeBlock(((Ed25519PublicKeyParameters) asymmetricKeyParameter).getEncoded());
            return r0.getBytes();
        } else {
            r1 = new StringBuilder();
            r1.append("unable to convert ");
            r1.append(asymmetricKeyParameter.getClass().getName());
            r1.append(" to private key");
            throw new IllegalArgumentException(r1.toString());
        }
    }

    public static AsymmetricKeyParameter parsePublicKey(SSHBuffer sSHBuffer) {
        AsymmetricKeyParameter rSAKeyParameters;
        String readString = sSHBuffer.readString();
        if (RSA.equals(readString)) {
            rSAKeyParameters = new RSAKeyParameters(false, sSHBuffer.readBigNumPositive(), sSHBuffer.readBigNumPositive());
        } else {
            AsymmetricKeyParameter dSAPublicKeyParameters;
            if (DSS.equals(readString)) {
                dSAPublicKeyParameters = new DSAPublicKeyParameters(sSHBuffer.readBigNumPositive(), new DSAParameters(sSHBuffer.readBigNumPositive(), sSHBuffer.readBigNumPositive(), sSHBuffer.readBigNumPositive()));
            } else if (readString.startsWith(ECDSA)) {
                String readString2 = sSHBuffer.readString();
                ASN1ObjectIdentifier byName = SSHNamedCurves.getByName(readString2);
                X9ECParameters parameters = SSHNamedCurves.getParameters(byName);
                if (parameters != null) {
                    dSAPublicKeyParameters = new ECPublicKeyParameters(parameters.getCurve().decodePoint(sSHBuffer.readBlock()), new ECNamedDomainParameters(byName, parameters));
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("unable to find curve for ");
                    stringBuilder.append(readString);
                    stringBuilder.append(" using curve name ");
                    stringBuilder.append(readString2);
                    throw new IllegalStateException(stringBuilder.toString());
                }
            } else if (ED_25519.equals(readString)) {
                byte[] readBlock = sSHBuffer.readBlock();
                if (readBlock.length == 32) {
                    rSAKeyParameters = new Ed25519PublicKeyParameters(readBlock, 0);
                } else {
                    throw new IllegalStateException("public key value of wrong length");
                }
            } else {
                rSAKeyParameters = null;
            }
            rSAKeyParameters = dSAPublicKeyParameters;
        }
        if (rSAKeyParameters == null) {
            throw new IllegalArgumentException("unable to parse key");
        } else if (!sSHBuffer.hasRemaining()) {
            return rSAKeyParameters;
        } else {
            throw new IllegalArgumentException("decoded key has trailing data");
        }
    }

    public static AsymmetricKeyParameter parsePublicKey(byte[] bArr) {
        return parsePublicKey(new SSHBuffer(bArr));
    }
}
