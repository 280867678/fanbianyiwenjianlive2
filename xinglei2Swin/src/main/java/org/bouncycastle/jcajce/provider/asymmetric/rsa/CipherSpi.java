package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource.PSpecified;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.encodings.ISO9796d1Encoding;
import org.bouncycastle.crypto.encodings.OAEPEncoding;
import org.bouncycastle.crypto.encodings.PKCS1Encoding;
import org.bouncycastle.crypto.engines.RSABlindedEngine;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseCipherSpi;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import org.bouncycastle.jcajce.provider.util.DigestFactory;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.bouncycastle.util.Strings;

public class CipherSpi extends BaseCipherSpi {
    private ErasableOutputStream bOut = new ErasableOutputStream();
    private AsymmetricBlockCipher cipher;
    private AlgorithmParameters engineParams;
    private final JcaJceHelper helper = new BCJcaJceHelper();
    private AlgorithmParameterSpec paramSpec;
    private boolean privateKeyOnly = false;
    private boolean publicKeyOnly = false;

    public CipherSpi(OAEPParameterSpec oAEPParameterSpec) {
        try {
            initFromSpec(oAEPParameterSpec);
        } catch (NoSuchPaddingException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public CipherSpi(AsymmetricBlockCipher asymmetricBlockCipher) {
        this.cipher = asymmetricBlockCipher;
    }

    public CipherSpi(boolean z, boolean z2, AsymmetricBlockCipher asymmetricBlockCipher) {
        this.publicKeyOnly = z;
        this.privateKeyOnly = z2;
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
            this.cipher = new OAEPEncoding(new RSABlindedEngine(), digest, ((PSpecified) oAEPParameterSpec.getPSource()).getValue());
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
            String str = "too much data for RSA block";
            if (this.cipher instanceof RSABlindedEngine) {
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
        String str = "too much data for RSA block";
        if (this.cipher instanceof RSABlindedEngine) {
            if (this.bOut.size() > this.cipher.getInputBlockSize() + 1) {
                throw new ArrayIndexOutOfBoundsException(str);
            }
        } else if (this.bOut.size() > this.cipher.getInputBlockSize()) {
            throw new ArrayIndexOutOfBoundsException(str);
        }
        return getOutput();
    }

    protected int engineGetBlockSize() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.cipher;	 Catch:{ NullPointerException -> 0x0007 }
        r0 = r0.getInputBlockSize();	 Catch:{ NullPointerException -> 0x0007 }
        return r0;
    L_0x0007:
        r0 = new java.lang.IllegalStateException;
        r1 = "RSA Cipher not initialised";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.rsa.CipherSpi.engineGetBlockSize():int");
    }

    protected int engineGetKeySize(Key key) {
        BigInteger modulus;
        if (key instanceof RSAPrivateKey) {
            modulus = ((RSAPrivateKey) key).getModulus();
        } else if (key instanceof RSAPublicKey) {
            modulus = ((RSAPublicKey) key).getModulus();
        } else {
            throw new IllegalArgumentException("not an RSA key!");
        }
        return modulus.bitLength();
    }

    protected int engineGetOutputSize(int r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r2 = r1.cipher;	 Catch:{ NullPointerException -> 0x0007 }
        r2 = r2.getOutputBlockSize();	 Catch:{ NullPointerException -> 0x0007 }
        return r2;
    L_0x0007:
        r2 = new java.lang.IllegalStateException;
        r0 = "RSA Cipher not initialised";
        r2.<init>(r0);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.rsa.CipherSpi.engineGetOutputSize(int):int");
    }

    protected AlgorithmParameters engineGetParameters() {
        if (this.engineParams == null && this.paramSpec != null) {
            try {
                this.engineParams = this.helper.createAlgorithmParameters("OAEP");
                this.engineParams.init(this.paramSpec);
            } catch (Exception e) {
                throw new RuntimeException(e.toString());
            }
        }
        return this.engineParams;
    }

    protected void engineInit(int i, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec parameterSpec;
        if (algorithmParameters != null) {
            try {
                parameterSpec = algorithmParameters.getParameterSpec(OAEPParameterSpec.class);
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("cannot recognise parameters: ");
                stringBuilder.append(e.toString());
                throw new InvalidAlgorithmParameterException(stringBuilder.toString(), e);
            }
        }
        parameterSpec = null;
        this.engineParams = algorithmParameters;
        engineInit(i, key, parameterSpec, secureRandom);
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
        if (algorithmParameterSpec != null) {
            if (!(algorithmParameterSpec instanceof OAEPParameterSpec)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("unknown parameter type: ");
                stringBuilder.append(algorithmParameterSpec.getClass().getName());
                throw new InvalidAlgorithmParameterException(stringBuilder.toString());
            }
        }
        if (key instanceof RSAPublicKey) {
            if (this.privateKeyOnly) {
                if (i == 1) {
                    throw new InvalidKeyException("mode 1 requires RSAPrivateKey");
                }
            }
            generatePublicKeyParameter = RSAUtil.generatePublicKeyParameter((RSAPublicKey) key);
        } else if (key instanceof RSAPrivateKey) {
            if (this.publicKeyOnly) {
                if (i == 1) {
                    throw new InvalidKeyException("mode 2 requires RSAPublicKey");
                }
            }
            generatePublicKeyParameter = RSAUtil.generatePrivateKeyParameter((RSAPrivateKey) key);
        } else {
            throw new InvalidKeyException("unknown key type passed to RSA");
        }
        if (algorithmParameterSpec != null) {
            OAEPParameterSpec oAEPParameterSpec = (OAEPParameterSpec) algorithmParameterSpec;
            this.paramSpec = algorithmParameterSpec;
            if (!oAEPParameterSpec.getMGFAlgorithm().equalsIgnoreCase("MGF1")) {
                if (!oAEPParameterSpec.getMGFAlgorithm().equals(PKCSObjectIdentifiers.id_mgf1.getId())) {
                    throw new InvalidAlgorithmParameterException("unknown mask generation function specified");
                }
            }
            if (oAEPParameterSpec.getMGFParameters() instanceof MGF1ParameterSpec) {
                Digest digest = DigestFactory.getDigest(oAEPParameterSpec.getDigestAlgorithm());
                if (digest != null) {
                    MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters();
                    Digest digest2 = DigestFactory.getDigest(mGF1ParameterSpec.getDigestAlgorithm());
                    if (digest2 != null) {
                        this.cipher = new OAEPEncoding(new RSABlindedEngine(), digest, digest2, ((PSpecified) oAEPParameterSpec.getPSource()).getValue());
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
        }
        CipherParameters parametersWithRandom = !(this.cipher instanceof RSABlindedEngine) ? secureRandom != null ? new ParametersWithRandom(generatePublicKeyParameter, secureRandom) : new ParametersWithRandom(generatePublicKeyParameter, CryptoServicesRegistrar.getSecureRandom()) : generatePublicKeyParameter;
        this.bOut.reset();
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("unknown opmode ");
                        stringBuilder2.append(i);
                        stringBuilder2.append(" passed to RSA");
                        throw new InvalidParameterException(stringBuilder2.toString());
                    }
                }
            }
            this.cipher.init(false, parametersWithRandom);
            return;
        }
        this.cipher.init(true, parametersWithRandom);
    }

    protected void engineSetMode(String str) throws NoSuchAlgorithmException {
        String toUpperCase = Strings.toUpperCase(str);
        if (!toUpperCase.equals("NONE")) {
            if (!toUpperCase.equals("ECB")) {
                if (toUpperCase.equals("1")) {
                    this.privateKeyOnly = true;
                    this.publicKeyOnly = false;
                } else if (toUpperCase.equals("2")) {
                    this.privateKeyOnly = false;
                    this.publicKeyOnly = true;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("can't support mode ");
                    stringBuilder.append(str);
                    throw new NoSuchAlgorithmException(stringBuilder.toString());
                }
            }
        }
    }

    protected void engineSetPadding(String str) throws NoSuchPaddingException {
        AsymmetricBlockCipher rSABlindedEngine;
        String toUpperCase = Strings.toUpperCase(str);
        if (toUpperCase.equals("NOPADDING")) {
            rSABlindedEngine = new RSABlindedEngine();
        } else if (toUpperCase.equals("PKCS1PADDING")) {
            rSABlindedEngine = new PKCS1Encoding(new RSABlindedEngine());
        } else if (toUpperCase.equals("ISO9796-1PADDING")) {
            rSABlindedEngine = new ISO9796d1Encoding(new RSABlindedEngine());
        } else {
            OAEPParameterSpec oAEPParameterSpec;
            String str2 = "MGF1";
            String str3;
            if (toUpperCase.equals("OAEPWITHMD5ANDMGF1PADDING")) {
                str3 = "MD5";
                oAEPParameterSpec = new OAEPParameterSpec(str3, str2, new MGF1ParameterSpec(str3), PSpecified.DEFAULT);
            } else {
                if (!(toUpperCase.equals("OAEPPADDING") || toUpperCase.equals("OAEPWITHSHA1ANDMGF1PADDING"))) {
                    if (!toUpperCase.equals("OAEPWITHSHA-1ANDMGF1PADDING")) {
                        if (!toUpperCase.equals("OAEPWITHSHA224ANDMGF1PADDING")) {
                            if (!toUpperCase.equals("OAEPWITHSHA-224ANDMGF1PADDING")) {
                                if (!toUpperCase.equals("OAEPWITHSHA256ANDMGF1PADDING")) {
                                    if (!toUpperCase.equals("OAEPWITHSHA-256ANDMGF1PADDING")) {
                                        if (!toUpperCase.equals("OAEPWITHSHA384ANDMGF1PADDING")) {
                                            if (!toUpperCase.equals("OAEPWITHSHA-384ANDMGF1PADDING")) {
                                                if (!toUpperCase.equals("OAEPWITHSHA512ANDMGF1PADDING")) {
                                                    if (!toUpperCase.equals("OAEPWITHSHA-512ANDMGF1PADDING")) {
                                                        if (toUpperCase.equals("OAEPWITHSHA3-224ANDMGF1PADDING")) {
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
                                                            stringBuilder.append(" unavailable with RSA.");
                                                            throw new NoSuchPaddingException(stringBuilder.toString());
                                                        }
                                                    }
                                                }
                                                oAEPParameterSpec = new OAEPParameterSpec("SHA-512", str2, MGF1ParameterSpec.SHA512, PSpecified.DEFAULT);
                                            }
                                        }
                                        oAEPParameterSpec = new OAEPParameterSpec(McElieceCCA2KeyGenParameterSpec.SHA384, str2, MGF1ParameterSpec.SHA384, PSpecified.DEFAULT);
                                    }
                                }
                                oAEPParameterSpec = new OAEPParameterSpec("SHA-256", str2, MGF1ParameterSpec.SHA256, PSpecified.DEFAULT);
                            }
                        }
                        str3 = McElieceCCA2KeyGenParameterSpec.SHA224;
                        oAEPParameterSpec = new OAEPParameterSpec(str3, str2, new MGF1ParameterSpec(str3), PSpecified.DEFAULT);
                    }
                }
                oAEPParameterSpec = OAEPParameterSpec.DEFAULT;
            }
            initFromSpec(oAEPParameterSpec);
            return;
        }
        this.cipher = rSABlindedEngine;
    }

    protected int engineUpdate(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        this.bOut.write(bArr, i, i2);
        String str = "too much data for RSA block";
        if (this.cipher instanceof RSABlindedEngine) {
            if (this.bOut.size() > this.cipher.getInputBlockSize() + 1) {
                throw new ArrayIndexOutOfBoundsException(str);
            }
        } else if (this.bOut.size() > this.cipher.getInputBlockSize()) {
            throw new ArrayIndexOutOfBoundsException(str);
        }
        return 0;
    }

    protected byte[] engineUpdate(byte[] bArr, int i, int i2) {
        this.bOut.write(bArr, i, i2);
        String str = "too much data for RSA block";
        if (this.cipher instanceof RSABlindedEngine) {
            if (this.bOut.size() > this.cipher.getInputBlockSize() + 1) {
                throw new ArrayIndexOutOfBoundsException(str);
            }
        } else if (this.bOut.size() > this.cipher.getInputBlockSize()) {
            throw new ArrayIndexOutOfBoundsException(str);
        }
        return null;
    }
}
