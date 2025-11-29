package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource.PSpecified;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.encodings.ISO9796d1Encoding;
import org.bouncycastle.crypto.encodings.OAEPEncoding;
import org.bouncycastle.crypto.encodings.PKCS1Encoding;
import org.bouncycastle.crypto.engines.ElGamalEngine;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import org.bouncycastle.jcajce.provider.util.DigestFactory;
import org.bouncycastle.jce.interfaces.ElGamalKey;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.bouncycastle.util.Strings;

public class CipherSpi extends BaseCipherSpi {
    private ErasableOutputStream bOut = new ErasableOutputStream();
    private AsymmetricBlockCipher cipher;
    private AlgorithmParameters engineParams;
    private AlgorithmParameterSpec paramSpec;

    public CipherSpi(AsymmetricBlockCipher asymmetricBlockCipher) {
        this.cipher = asymmetricBlockCipher;
    }

    private byte[] getOutput() throws BadPaddingException {
        String str = "unable to decrypt block";
        try {
            str = this.cipher.processBlock(this.bOut.getBuf(), 0, this.bOut.size());
            this.bOut.erase();
            return str;
        } catch (Throwable e) {
            throw new BadBlockException(str, e);
        } catch (Throwable e2) {
            throw new BadBlockException(str, e2);
        } catch (Throwable th) {
            this.bOut.erase();
        }
    }

    private void initFromSpec(OAEPParameterSpec oAEPParameterSpec) throws NoSuchPaddingException {
        MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters();
        Digest digest = DigestFactory.getDigest(mGF1ParameterSpec.getDigestAlgorithm());
        if (digest != null) {
            this.cipher = new OAEPEncoding(new ElGamalEngine(), digest, ((PSpecified) oAEPParameterSpec.getPSource()).getValue());
            this.paramSpec = oAEPParameterSpec;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("no match on OAEP constructor for digest algorithm: ");
        stringBuilder.append(mGF1ParameterSpec.getDigestAlgorithm());
        throw new NoSuchPaddingException(stringBuilder.toString());
    }

    protected int engineDoFinal(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
        if (engineGetOutputSize(i2) + i3 <= bArr2.length) {
            if (bArr != null) {
                this.bOut.write(bArr, i, i2);
            }
            String str = "too much data for ElGamal block";
            if (this.cipher instanceof ElGamalEngine) {
                if (this.bOut.size() > this.cipher.getInputBlockSize() + 1) {
                    throw new ArrayIndexOutOfBoundsException(str);
                }
            } else if (this.bOut.size() > this.cipher.getInputBlockSize()) {
                throw new ArrayIndexOutOfBoundsException(str);
            }
            bArr = getOutput();
            for (i = 0; i != bArr.length; i++) {
                bArr2[i3 + i] = bArr[i];
            }
            return bArr.length;
        }
        throw new ShortBufferException("output buffer too short for input.");
    }

    protected byte[] engineDoFinal(byte[] bArr, int i, int i2) throws IllegalBlockSizeException, BadPaddingException {
        if (bArr != null) {
            this.bOut.write(bArr, i, i2);
        }
        String str = "too much data for ElGamal block";
        if (this.cipher instanceof ElGamalEngine) {
            if (this.bOut.size() > this.cipher.getInputBlockSize() + 1) {
                throw new ArrayIndexOutOfBoundsException(str);
            }
        } else if (this.bOut.size() > this.cipher.getInputBlockSize()) {
            throw new ArrayIndexOutOfBoundsException(str);
        }
        return getOutput();
    }

    protected int engineGetBlockSize() {
        return this.cipher.getInputBlockSize();
    }

    protected int engineGetKeySize(Key key) {
        BigInteger p;
        if (key instanceof ElGamalKey) {
            p = ((ElGamalKey) key).getParameters().getP();
        } else if (key instanceof DHKey) {
            p = ((DHKey) key).getParams().getP();
        } else {
            throw new IllegalArgumentException("not an ElGamal key!");
        }
        return p.bitLength();
    }

    protected int engineGetOutputSize(int i) {
        return this.cipher.getOutputBlockSize();
    }

    protected AlgorithmParameters engineGetParameters() {
        if (this.engineParams == null && this.paramSpec != null) {
            try {
                this.engineParams = createParametersInstance("OAEP");
                this.engineParams.init(this.paramSpec);
            } catch (Exception e) {
                throw new RuntimeException(e.toString());
            }
        }
        return this.engineParams;
    }

    protected void engineInit(int i, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("can't handle parameters in ElGamal");
    }

    protected void engineInit(int i, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i, key, null, secureRandom);
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Eeeek! ");
            stringBuilder.append(e.toString());
            throw new InvalidKeyException(stringBuilder.toString(), e);
        }
    }

    protected void engineInit(int i, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        CipherParameters generatePublicKeyParameter;
        AsymmetricBlockCipher asymmetricBlockCipher;
        if (key instanceof DHPublicKey) {
            generatePublicKeyParameter = ElGamalUtil.generatePublicKeyParameter((PublicKey) key);
        } else if (key instanceof DHPrivateKey) {
            generatePublicKeyParameter = ElGamalUtil.generatePrivateKeyParameter((PrivateKey) key);
        } else {
            throw new InvalidKeyException("unknown key type passed to ElGamal");
        }
        if (algorithmParameterSpec instanceof OAEPParameterSpec) {
            OAEPParameterSpec oAEPParameterSpec = (OAEPParameterSpec) algorithmParameterSpec;
            this.paramSpec = algorithmParameterSpec;
            if (!oAEPParameterSpec.getMGFAlgorithm().equalsIgnoreCase("MGF1")) {
                if (!oAEPParameterSpec.getMGFAlgorithm().equals(PKCSObjectIdentifiers.id_mgf1.getId())) {
                    throw new InvalidAlgorithmParameterException("unknown mask generation function specified");
                }
            }
            if (oAEPParameterSpec.getMGFParameters() instanceof MGF1ParameterSpec) {
                Digest digest = DigestFactory.getDigest(oAEPParameterSpec.getDigestAlgorithm());
                StringBuilder stringBuilder;
                if (digest != null) {
                    MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters();
                    Digest digest2 = DigestFactory.getDigest(mGF1ParameterSpec.getDigestAlgorithm());
                    if (digest2 != null) {
                        this.cipher = new OAEPEncoding(new ElGamalEngine(), digest, digest2, ((PSpecified) oAEPParameterSpec.getPSource()).getValue());
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("no match on MGF digest algorithm: ");
                        stringBuilder.append(mGF1ParameterSpec.getDigestAlgorithm());
                        throw new InvalidAlgorithmParameterException(stringBuilder.toString());
                    }
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("no match on digest algorithm: ");
                stringBuilder.append(oAEPParameterSpec.getDigestAlgorithm());
                throw new InvalidAlgorithmParameterException(stringBuilder.toString());
            }
            throw new InvalidAlgorithmParameterException("unkown MGF parameters");
        } else if (algorithmParameterSpec != null) {
            throw new InvalidAlgorithmParameterException("unknown parameter type.");
        }
        if (secureRandom != null) {
            generatePublicKeyParameter = new ParametersWithRandom(generatePublicKeyParameter, secureRandom);
        }
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("unknown opmode ");
                        stringBuilder2.append(i);
                        stringBuilder2.append(" passed to ElGamal");
                        throw new InvalidParameterException(stringBuilder2.toString());
                    }
                }
            }
            asymmetricBlockCipher = this.cipher;
            z = false;
            asymmetricBlockCipher.init(z, generatePublicKeyParameter);
        }
        asymmetricBlockCipher = this.cipher;
        asymmetricBlockCipher.init(z, generatePublicKeyParameter);
    }

    protected void engineSetMode(String str) throws NoSuchAlgorithmException {
        String toUpperCase = Strings.toUpperCase(str);
        if (!toUpperCase.equals("NONE")) {
            if (!toUpperCase.equals("ECB")) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("can't support mode ");
                stringBuilder.append(str);
                throw new NoSuchAlgorithmException(stringBuilder.toString());
            }
        }
    }

    protected void engineSetPadding(String str) throws NoSuchPaddingException {
        AsymmetricBlockCipher elGamalEngine;
        String toUpperCase = Strings.toUpperCase(str);
        if (toUpperCase.equals("NOPADDING")) {
            elGamalEngine = new ElGamalEngine();
        } else if (toUpperCase.equals("PKCS1PADDING")) {
            elGamalEngine = new PKCS1Encoding(new ElGamalEngine());
        } else if (toUpperCase.equals("ISO9796-1PADDING")) {
            elGamalEngine = new ISO9796d1Encoding(new ElGamalEngine());
        } else {
            OAEPParameterSpec oAEPParameterSpec;
            if (!toUpperCase.equals("OAEPPADDING")) {
                String str2 = "MGF1";
                String str3;
                if (toUpperCase.equals("OAEPWITHMD5ANDMGF1PADDING")) {
                    str3 = "MD5";
                    oAEPParameterSpec = new OAEPParameterSpec(str3, str2, new MGF1ParameterSpec(str3), PSpecified.DEFAULT);
                } else if (!toUpperCase.equals("OAEPWITHSHA1ANDMGF1PADDING")) {
                    if (toUpperCase.equals("OAEPWITHSHA224ANDMGF1PADDING")) {
                        str3 = McElieceCCA2KeyGenParameterSpec.SHA224;
                        oAEPParameterSpec = new OAEPParameterSpec(str3, str2, new MGF1ParameterSpec(str3), PSpecified.DEFAULT);
                    } else if (toUpperCase.equals("OAEPWITHSHA256ANDMGF1PADDING")) {
                        oAEPParameterSpec = new OAEPParameterSpec("SHA-256", str2, MGF1ParameterSpec.SHA256, PSpecified.DEFAULT);
                    } else if (toUpperCase.equals("OAEPWITHSHA384ANDMGF1PADDING")) {
                        oAEPParameterSpec = new OAEPParameterSpec(McElieceCCA2KeyGenParameterSpec.SHA384, str2, MGF1ParameterSpec.SHA384, PSpecified.DEFAULT);
                    } else if (toUpperCase.equals("OAEPWITHSHA512ANDMGF1PADDING")) {
                        oAEPParameterSpec = new OAEPParameterSpec("SHA-512", str2, MGF1ParameterSpec.SHA512, PSpecified.DEFAULT);
                    } else if (toUpperCase.equals("OAEPWITHSHA3-224ANDMGF1PADDING")) {
                        str3 = "SHA3-224";
                        oAEPParameterSpec = new OAEPParameterSpec(str3, str2, new MGF1ParameterSpec(str3), PSpecified.DEFAULT);
                    } else if (toUpperCase.equals("OAEPWITHSHA3-256ANDMGF1PADDING")) {
                        str3 = "SHA3-256";
                        oAEPParameterSpec = new OAEPParameterSpec(str3, str2, new MGF1ParameterSpec(str3), PSpecified.DEFAULT);
                    } else if (toUpperCase.equals("OAEPWITHSHA3-384ANDMGF1PADDING")) {
                        str3 = "SHA3-384";
                        oAEPParameterSpec = new OAEPParameterSpec(str3, str2, new MGF1ParameterSpec(str3), PSpecified.DEFAULT);
                    } else if (toUpperCase.equals("OAEPWITHSHA3-512ANDMGF1PADDING")) {
                        str3 = "SHA3-512";
                        oAEPParameterSpec = new OAEPParameterSpec(str3, str2, new MGF1ParameterSpec(str3), PSpecified.DEFAULT);
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(" unavailable with ElGamal.");
                        throw new NoSuchPaddingException(stringBuilder.toString());
                    }
                }
                initFromSpec(oAEPParameterSpec);
                return;
            }
            oAEPParameterSpec = OAEPParameterSpec.DEFAULT;
            initFromSpec(oAEPParameterSpec);
            return;
        }
        this.cipher = elGamalEngine;
    }

    protected int engineUpdate(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        this.bOut.write(bArr, i, i2);
        return 0;
    }

    protected byte[] engineUpdate(byte[] bArr, int i, int i2) {
        this.bOut.write(bArr, i, i2);
        return null;
    }
}
