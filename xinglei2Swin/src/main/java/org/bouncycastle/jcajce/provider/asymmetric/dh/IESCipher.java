package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.io.ByteArrayOutputStream;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.KeyEncoder;
import org.bouncycastle.crypto.agreement.DHBasicAgreement;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.engines.IESEngine;
import org.bouncycastle.crypto.generators.DHKeyPairGenerator;
import org.bouncycastle.crypto.generators.EphemeralKeyPairGenerator;
import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DHKeyGenerationParameters;
import org.bouncycastle.crypto.params.DHKeyParameters;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPublicKeyParameters;
import org.bouncycastle.crypto.params.IESWithCipherParameters;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.parsers.DHIESPublicKeyParser;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.jcajce.provider.asymmetric.util.DHUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.IESUtil;
import org.bouncycastle.jcajce.provider.util.BadBlockException;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.interfaces.IESKey;
import org.bouncycastle.jce.spec.IESParameterSpec;
import org.bouncycastle.util.BigIntegers;
import org.bouncycastle.util.Strings;

public class IESCipher extends CipherSpi {
    private ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    private boolean dhaesMode = false;
    private IESEngine engine;
    private AlgorithmParameters engineParam = null;
    private IESParameterSpec engineSpec = null;
    private final JcaJceHelper helper = new BCJcaJceHelper();
    private final int ivLength;
    private AsymmetricKeyParameter key;
    private AsymmetricKeyParameter otherKeyParameter = null;
    private SecureRandom random;
    private int state = -1;

    public static class IES extends IESCipher {
        public IES() {
            super(new IESEngine(new DHBasicAgreement(), new KDF2BytesGenerator(DigestFactory.createSHA1()), new HMac(DigestFactory.createSHA1())));
        }
    }

    public static class IESwithAESCBC extends IESCipher {
        public IESwithAESCBC() {
            super(new IESEngine(new DHBasicAgreement(), new KDF2BytesGenerator(DigestFactory.createSHA1()), new HMac(DigestFactory.createSHA1()), new PaddedBufferedBlockCipher(new CBCBlockCipher(new AESEngine()))), 16);
        }
    }

    public static class IESwithDESedeCBC extends IESCipher {
        public IESwithDESedeCBC() {
            super(new IESEngine(new DHBasicAgreement(), new KDF2BytesGenerator(DigestFactory.createSHA1()), new HMac(DigestFactory.createSHA1()), new PaddedBufferedBlockCipher(new CBCBlockCipher(new DESedeEngine()))), 8);
        }
    }

    public IESCipher(IESEngine iESEngine) {
        this.engine = iESEngine;
        this.ivLength = 0;
    }

    public IESCipher(IESEngine iESEngine, int i) {
        this.engine = iESEngine;
        this.ivLength = i;
    }

    public int engineDoFinal(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
        Object engineDoFinal = engineDoFinal(bArr, i, i2);
        System.arraycopy(engineDoFinal, 0, bArr2, i3, engineDoFinal.length);
        return engineDoFinal.length;
    }

    public byte[] engineDoFinal(byte[] bArr, int i, int i2) throws IllegalBlockSizeException, BadPaddingException {
        if (i2 != 0) {
            this.buffer.write(bArr, i, i2);
        }
        bArr = this.buffer.toByteArray();
        this.buffer.reset();
        CipherParameters iESWithCipherParameters = new IESWithCipherParameters(this.engineSpec.getDerivationV(), this.engineSpec.getEncodingV(), this.engineSpec.getMacKeySize(), this.engineSpec.getCipherKeySize());
        if (this.engineSpec.getNonce() != null) {
            iESWithCipherParameters = new ParametersWithIV(iESWithCipherParameters, this.engineSpec.getNonce());
        }
        DHParameters parameters = ((DHKeyParameters) this.key).getParameters();
        CipherParameters cipherParameters = this.otherKeyParameter;
        String str = "unable to process block";
        if (cipherParameters != null) {
            try {
                if (this.state != 1) {
                    if (this.state != 3) {
                        this.engine.init(false, this.key, cipherParameters, iESWithCipherParameters);
                        return this.engine.processBlock(bArr, 0, bArr.length);
                    }
                }
                this.engine.init(true, this.otherKeyParameter, this.key, iESWithCipherParameters);
                return this.engine.processBlock(bArr, 0, bArr.length);
            } catch (Throwable e) {
                throw new BadBlockException(str, e);
            }
        }
        int i3 = this.state;
        if (i3 != 1) {
            if (i3 != 3) {
                if (i3 != 2) {
                    if (i3 != 4) {
                        throw new IllegalStateException("IESCipher not initialised");
                    }
                }
                try {
                    this.engine.init(this.key, iESWithCipherParameters, new DHIESPublicKeyParser(((DHKeyParameters) this.key).getParameters()));
                    return this.engine.processBlock(bArr, 0, bArr.length);
                } catch (Throwable e2) {
                    throw new BadBlockException(str, e2);
                }
            }
        }
        AsymmetricCipherKeyPairGenerator dHKeyPairGenerator = new DHKeyPairGenerator();
        dHKeyPairGenerator.init(new DHKeyGenerationParameters(this.random, parameters));
        try {
            this.engine.init(this.key, iESWithCipherParameters, new EphemeralKeyPairGenerator(dHKeyPairGenerator, new KeyEncoder() {
                public byte[] getEncoded(AsymmetricKeyParameter asymmetricKeyParameter) {
                    Object obj = new byte[((((DHKeyParameters) asymmetricKeyParameter).getParameters().getP().bitLength() + 7) / 8)];
                    Object asUnsignedByteArray = BigIntegers.asUnsignedByteArray(((DHPublicKeyParameters) asymmetricKeyParameter).getY());
                    if (asUnsignedByteArray.length <= obj.length) {
                        System.arraycopy(asUnsignedByteArray, 0, obj, obj.length - asUnsignedByteArray.length, asUnsignedByteArray.length);
                        return obj;
                    }
                    throw new IllegalArgumentException("Senders's public key longer than expected.");
                }
            }));
            return this.engine.processBlock(bArr, 0, bArr.length);
        } catch (Throwable e22) {
            throw new BadBlockException(str, e22);
        }
    }

    public int engineGetBlockSize() {
        return this.engine.getCipher() != null ? this.engine.getCipher().getBlockSize() : 0;
    }

    public byte[] engineGetIV() {
        IESParameterSpec iESParameterSpec = this.engineSpec;
        return iESParameterSpec != null ? iESParameterSpec.getNonce() : null;
    }

    public int engineGetKeySize(Key key) {
        if (key instanceof DHKey) {
            return ((DHKey) key).getParams().getP().bitLength();
        }
        throw new IllegalArgumentException("not a DH key");
    }

    public int engineGetOutputSize(int i) {
        String str = "cipher not initialised";
        if (this.key != null) {
            int macSize = this.engine.getMac().getMacSize();
            int bitLength = this.otherKeyParameter == null ? (((((DHKeyParameters) this.key).getParameters().getP().bitLength() + 7) * 2) / 8) + 1 : 0;
            if (this.engine.getCipher() != null) {
                BufferedBlockCipher cipher;
                int i2 = this.state;
                if (i2 != 1) {
                    if (i2 != 3) {
                        if (i2 != 2) {
                            if (i2 != 4) {
                                throw new IllegalStateException(str);
                            }
                        }
                        cipher = this.engine.getCipher();
                        i = (i - macSize) - bitLength;
                        i = cipher.getOutputSize(i);
                    }
                }
                cipher = this.engine.getCipher();
                i = cipher.getOutputSize(i);
            }
            int i3 = this.state;
            if (i3 != 1) {
                if (i3 != 3) {
                    if (i3 != 2) {
                        if (i3 != 4) {
                            throw new IllegalStateException("IESCipher not initialised");
                        }
                    }
                    i3 = (this.buffer.size() - macSize) - bitLength;
                    return i3 + i;
                }
            }
            i3 = (this.buffer.size() + macSize) + bitLength;
            return i3 + i;
        }
        throw new IllegalStateException(str);
    }

    public AlgorithmParameters engineGetParameters() {
        if (this.engineParam == null && this.engineSpec != null) {
            try {
                this.engineParam = this.helper.createAlgorithmParameters("IES");
                this.engineParam.init(this.engineSpec);
            } catch (Exception e) {
                throw new RuntimeException(e.toString());
            }
        }
        return this.engineParam;
    }

    public void engineInit(int i, Key key, AlgorithmParameters algorithmParameters, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec parameterSpec;
        if (algorithmParameters != null) {
            try {
                parameterSpec = algorithmParameters.getParameterSpec(IESParameterSpec.class);
            } catch (Exception e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("cannot recognise parameters: ");
                stringBuilder.append(e.toString());
                throw new InvalidAlgorithmParameterException(stringBuilder.toString());
            }
        }
        parameterSpec = null;
        this.engineParam = algorithmParameters;
        engineInit(i, key, parameterSpec, secureRandom);
    }

    public void engineInit(int i, Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            engineInit(i, key, null, secureRandom);
        } catch (InvalidAlgorithmParameterException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cannot handle supplied parameter spec: ");
            stringBuilder.append(e.getMessage());
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException, InvalidKeyException {
        byte[] bArr;
        int i2;
        IESParameterSpec guessParameterSpec;
        if (algorithmParameterSpec == null) {
            bArr = null;
            i2 = this.ivLength;
            if (i2 != 0 && i == 1) {
                bArr = new byte[i2];
                secureRandom.nextBytes(bArr);
            }
            guessParameterSpec = IESUtil.guessParameterSpec(this.engine.getCipher(), bArr);
        } else if (algorithmParameterSpec instanceof IESParameterSpec) {
            guessParameterSpec = (IESParameterSpec) algorithmParameterSpec;
        } else {
            throw new InvalidAlgorithmParameterException("must be passed IES parameters");
        }
        this.engineSpec = guessParameterSpec;
        bArr = this.engineSpec.getNonce();
        i2 = this.ivLength;
        if (i2 != 0) {
            if (bArr == null || bArr.length != i2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("NONCE in IES Parameters needs to be ");
                stringBuilder.append(this.ivLength);
                stringBuilder.append(" bytes long");
                throw new InvalidAlgorithmParameterException(stringBuilder.toString());
            }
        }
        if (i != 1) {
            if (i != 3) {
                PrivateKey privateKey;
                if (i != 2) {
                    if (i != 4) {
                        throw new InvalidKeyException("must be passed EC key");
                    }
                }
                if (key instanceof DHPrivateKey) {
                    privateKey = (PrivateKey) key;
                } else if (key instanceof IESKey) {
                    IESKey iESKey = (IESKey) key;
                    this.otherKeyParameter = DHUtil.generatePublicKeyParameter(iESKey.getPublic());
                    privateKey = iESKey.getPrivate();
                } else {
                    throw new InvalidKeyException("must be passed recipient's private DH key for decryption");
                }
                AsymmetricKeyParameter generatePrivateKeyParameter = DHUtil.generatePrivateKeyParameter(privateKey);
                this.key = generatePrivateKeyParameter;
                this.random = secureRandom;
                this.state = i;
                this.buffer.reset();
            }
        }
        if (key instanceof DHPublicKey) {
            generatePrivateKeyParameter = DHUtil.generatePublicKeyParameter((PublicKey) key);
            this.key = generatePrivateKeyParameter;
            this.random = secureRandom;
            this.state = i;
            this.buffer.reset();
        } else if (key instanceof IESKey) {
            iESKey = (IESKey) key;
            this.key = DHUtil.generatePublicKeyParameter(iESKey.getPublic());
            this.otherKeyParameter = DHUtil.generatePrivateKeyParameter(iESKey.getPrivate());
            this.random = secureRandom;
            this.state = i;
            this.buffer.reset();
        } else {
            throw new InvalidKeyException("must be passed recipient's public DH key for encryption");
        }
    }

    public void engineSetMode(String str) throws NoSuchAlgorithmException {
        boolean z;
        String toUpperCase = Strings.toUpperCase(str);
        if (toUpperCase.equals("NONE")) {
            z = false;
        } else if (toUpperCase.equals("DHAES")) {
            z = true;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("can't support mode ");
            stringBuilder.append(str);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.dhaesMode = z;
    }

    public void engineSetPadding(String str) throws NoSuchPaddingException {
        str = Strings.toUpperCase(str);
        if (!str.equals("NOPADDING")) {
            if (!str.equals("PKCS5PADDING")) {
                if (!str.equals("PKCS7PADDING")) {
                    throw new NoSuchPaddingException("padding not available with IESCipher");
                }
            }
        }
    }

    public int engineUpdate(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        this.buffer.write(bArr, i, i2);
        return 0;
    }

    public byte[] engineUpdate(byte[] bArr, int i, int i2) {
        this.buffer.write(bArr, i, i2);
        return null;
    }
}
