package org.bouncycastle.crypto.engines;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import org.bouncycastle.crypto.BasicAgreement;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.EphemeralKeyPair;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.KeyParser;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.generators.EphemeralKeyPairGenerator;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.IESParameters;
import org.bouncycastle.crypto.params.IESWithCipherParameters;
import org.bouncycastle.crypto.params.KDFParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.BigIntegers;
import org.bouncycastle.util.Pack;

public class EthereumIESEngine {
    private byte[] IV;
    byte[] V;
    BasicAgreement agree;
    BufferedBlockCipher cipher;
    byte[] commonMac;
    boolean forEncryption;
    DerivationFunction kdf;
    private EphemeralKeyPairGenerator keyPairGenerator;
    private KeyParser keyParser;
    Mac mac;
    byte[] macBuf;
    IESParameters param;
    CipherParameters privParam;
    CipherParameters pubParam;

    public EthereumIESEngine(BasicAgreement basicAgreement, DerivationFunction derivationFunction, Mac mac, byte[] bArr) {
        this.agree = basicAgreement;
        this.kdf = derivationFunction;
        this.mac = mac;
        this.macBuf = new byte[mac.getMacSize()];
        this.commonMac = bArr;
        this.cipher = null;
    }

    public EthereumIESEngine(BasicAgreement basicAgreement, DerivationFunction derivationFunction, Mac mac, byte[] bArr, BufferedBlockCipher bufferedBlockCipher) {
        this.agree = basicAgreement;
        this.kdf = derivationFunction;
        this.mac = mac;
        this.macBuf = new byte[mac.getMacSize()];
        this.commonMac = bArr;
        this.cipher = bufferedBlockCipher;
    }

    private byte[] decryptBlock(byte[] bArr, int i, int i2) throws InvalidCipherTextException {
        if (i2 >= this.V.length + this.mac.getMacSize()) {
            byte[] bArr2;
            byte[] bArr3;
            int i3;
            byte[] bArr4;
            Object obj;
            Object obj2;
            if (this.cipher == null) {
                obj = new byte[((i2 - this.V.length) - this.mac.getMacSize())];
                bArr2 = new byte[(this.param.getMacKeySize() / 8)];
                obj2 = new byte[(obj.length + bArr2.length)];
                this.kdf.generateBytes(obj2, 0, obj2.length);
                if (this.V.length != 0) {
                    System.arraycopy(obj2, 0, bArr2, 0, bArr2.length);
                    System.arraycopy(obj2, bArr2.length, obj, 0, obj.length);
                } else {
                    System.arraycopy(obj2, 0, obj, 0, obj.length);
                    System.arraycopy(obj2, obj.length, bArr2, 0, bArr2.length);
                }
                byte[] bArr5 = new byte[obj.length];
                for (int i4 = 0; i4 != obj.length; i4++) {
                    bArr5[i4] = (byte) (bArr[(this.V.length + i) + i4] ^ obj[i4]);
                }
                bArr3 = bArr5;
                i3 = 0;
            } else {
                obj = new byte[(((IESWithCipherParameters) this.param).getCipherKeySize() / 8)];
                bArr2 = new byte[(this.param.getMacKeySize() / 8)];
                obj2 = new byte[(obj.length + bArr2.length)];
                this.kdf.generateBytes(obj2, 0, obj2.length);
                System.arraycopy(obj2, 0, obj, 0, obj.length);
                System.arraycopy(obj2, obj.length, bArr2, 0, bArr2.length);
                CipherParameters keyParameter = new KeyParameter(obj);
                bArr3 = this.IV;
                if (bArr3 != null) {
                    keyParameter = new ParametersWithIV(keyParameter, bArr3);
                }
                this.cipher.init(false, keyParameter);
                bArr3 = new byte[this.cipher.getOutputSize((i2 - this.V.length) - this.mac.getMacSize())];
                BufferedBlockCipher bufferedBlockCipher = this.cipher;
                bArr4 = this.V;
                i3 = bufferedBlockCipher.processBytes(bArr, bArr4.length + i, (i2 - bArr4.length) - this.mac.getMacSize(), bArr3, 0);
            }
            bArr4 = this.param.getEncodingV();
            byte[] bArr6 = null;
            if (this.V.length != 0) {
                bArr6 = getLengthTag(bArr4);
            }
            int i5 = i + i2;
            byte[] copyOfRange = Arrays.copyOfRange(bArr, i5 - this.mac.getMacSize(), i5);
            byte[] bArr7 = new byte[copyOfRange.length];
            Digest sHA256Digest = new SHA256Digest();
            byte[] bArr8 = new byte[sHA256Digest.getDigestSize()];
            sHA256Digest.reset();
            sHA256Digest.update(bArr2, 0, bArr2.length);
            sHA256Digest.doFinal(bArr8, 0);
            this.mac.init(new KeyParameter(bArr8));
            Mac mac = this.mac;
            byte[] bArr9 = this.IV;
            mac.update(bArr9, 0, bArr9.length);
            mac = this.mac;
            bArr9 = this.V;
            mac.update(bArr, i + bArr9.length, (i2 - bArr9.length) - bArr7.length);
            if (bArr4 != null) {
                this.mac.update(bArr4, 0, bArr4.length);
            }
            if (this.V.length != 0) {
                this.mac.update(bArr6, 0, bArr6.length);
            }
            Mac mac2 = this.mac;
            byte[] bArr10 = this.commonMac;
            mac2.update(bArr10, 0, bArr10.length);
            this.mac.doFinal(bArr7, 0);
            if (Arrays.constantTimeAreEqual(copyOfRange, bArr7)) {
                BufferedBlockCipher bufferedBlockCipher2 = this.cipher;
                return bufferedBlockCipher2 == null ? bArr3 : Arrays.copyOfRange(bArr3, 0, i3 + bufferedBlockCipher2.doFinal(bArr3, i3));
            } else {
                throw new InvalidCipherTextException("invalid MAC");
            }
        }
        throw new InvalidCipherTextException("length of input must be greater than the MAC and V combined");
    }

    private byte[] encryptBlock(byte[] bArr, int i, int i2) throws InvalidCipherTextException {
        Object obj;
        byte[] bArr2;
        Object obj2;
        if (this.cipher == null) {
            obj = new byte[i2];
            bArr2 = new byte[(this.param.getMacKeySize() / 8)];
            obj2 = new byte[(obj.length + bArr2.length)];
            this.kdf.generateBytes(obj2, 0, obj2.length);
            if (this.V.length != 0) {
                System.arraycopy(obj2, 0, bArr2, 0, bArr2.length);
                System.arraycopy(obj2, bArr2.length, obj, 0, obj.length);
            } else {
                System.arraycopy(obj2, 0, obj, 0, obj.length);
                System.arraycopy(obj2, i2, bArr2, 0, bArr2.length);
            }
            obj2 = new byte[i2];
            for (int i3 = 0; i3 != i2; i3++) {
                obj2[i3] = (byte) (bArr[i + i3] ^ obj[i3]);
            }
            obj = obj2;
        } else {
            BufferedBlockCipher bufferedBlockCipher;
            CipherParameters parametersWithIV;
            obj = new byte[(((IESWithCipherParameters) this.param).getCipherKeySize() / 8)];
            bArr2 = new byte[(this.param.getMacKeySize() / 8)];
            obj2 = new byte[(obj.length + bArr2.length)];
            this.kdf.generateBytes(obj2, 0, obj2.length);
            System.arraycopy(obj2, 0, obj, 0, obj.length);
            System.arraycopy(obj2, obj.length, bArr2, 0, bArr2.length);
            if (this.IV != null) {
                bufferedBlockCipher = this.cipher;
                parametersWithIV = new ParametersWithIV(new KeyParameter(obj), this.IV);
            } else {
                bufferedBlockCipher = this.cipher;
                parametersWithIV = new KeyParameter(obj);
            }
            bufferedBlockCipher.init(true, parametersWithIV);
            obj = new byte[this.cipher.getOutputSize(i2)];
            int processBytes = this.cipher.processBytes(bArr, i, i2, obj, 0);
            i2 = processBytes + this.cipher.doFinal(obj, processBytes);
        }
        bArr = this.param.getEncodingV();
        byte[] bArr3 = null;
        if (this.V.length != 0) {
            bArr3 = getLengthTag(bArr);
        }
        obj2 = new byte[this.mac.getMacSize()];
        Digest sHA256Digest = new SHA256Digest();
        byte[] bArr4 = new byte[sHA256Digest.getDigestSize()];
        sHA256Digest.reset();
        sHA256Digest.update(bArr2, 0, bArr2.length);
        sHA256Digest.doFinal(bArr4, 0);
        this.mac.init(new KeyParameter(bArr4));
        Mac mac = this.mac;
        byte[] bArr5 = this.IV;
        mac.update(bArr5, 0, bArr5.length);
        this.mac.update(obj, 0, obj.length);
        if (bArr != null) {
            this.mac.update(bArr, 0, bArr.length);
        }
        if (this.V.length != 0) {
            this.mac.update(bArr3, 0, bArr3.length);
        }
        Mac mac2 = this.mac;
        bArr3 = this.commonMac;
        mac2.update(bArr3, 0, bArr3.length);
        this.mac.doFinal(obj2, 0);
        Object obj3 = this.V;
        Object obj4 = new byte[((obj3.length + i2) + obj2.length)];
        System.arraycopy(obj3, 0, obj4, 0, obj3.length);
        System.arraycopy(obj, 0, obj4, this.V.length, i2);
        System.arraycopy(obj2, 0, obj4, this.V.length + i2, obj2.length);
        return obj4;
    }

    private void extractParams(CipherParameters cipherParameters) {
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            this.IV = parametersWithIV.getIV();
            cipherParameters = parametersWithIV.getParameters();
        } else {
            this.IV = null;
        }
        this.param = (IESParameters) cipherParameters;
    }

    public BufferedBlockCipher getCipher() {
        return this.cipher;
    }

    protected byte[] getLengthTag(byte[] bArr) {
        byte[] bArr2 = new byte[8];
        if (bArr != null) {
            Pack.longToBigEndian(((long) bArr.length) * 8, bArr2, 0);
        }
        return bArr2;
    }

    public Mac getMac() {
        return this.mac;
    }

    public void init(AsymmetricKeyParameter asymmetricKeyParameter, CipherParameters cipherParameters, KeyParser keyParser) {
        this.forEncryption = false;
        this.privParam = asymmetricKeyParameter;
        this.keyParser = keyParser;
        extractParams(cipherParameters);
    }

    public void init(AsymmetricKeyParameter asymmetricKeyParameter, CipherParameters cipherParameters, EphemeralKeyPairGenerator ephemeralKeyPairGenerator) {
        this.forEncryption = true;
        this.pubParam = asymmetricKeyParameter;
        this.keyPairGenerator = ephemeralKeyPairGenerator;
        extractParams(cipherParameters);
    }

    public void init(boolean z, CipherParameters cipherParameters, CipherParameters cipherParameters2, CipherParameters cipherParameters3) {
        this.forEncryption = z;
        this.privParam = cipherParameters;
        this.pubParam = cipherParameters2;
        this.V = new byte[0];
        extractParams(cipherParameters3);
    }

    public byte[] processBlock(byte[] bArr, int i, int i2) throws InvalidCipherTextException {
        StringBuilder stringBuilder;
        String str = "unable to recover ephemeral public key: ";
        if (this.forEncryption) {
            EphemeralKeyPairGenerator ephemeralKeyPairGenerator = this.keyPairGenerator;
            if (ephemeralKeyPairGenerator != null) {
                EphemeralKeyPair generate = ephemeralKeyPairGenerator.generate();
                this.privParam = generate.getKeyPair().getPrivate();
                this.V = generate.getEncodedPublicKey();
            }
        } else if (this.keyParser != null) {
            InputStream byteArrayInputStream = new ByteArrayInputStream(bArr, i, i2);
            try {
                this.pubParam = this.keyParser.readKey(byteArrayInputStream);
                this.V = Arrays.copyOfRange(bArr, i, (i2 - byteArrayInputStream.available()) + i);
            } catch (Throwable e) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(e.getMessage());
                throw new InvalidCipherTextException(stringBuilder.toString(), e);
            } catch (Throwable e2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(e2.getMessage());
                throw new InvalidCipherTextException(stringBuilder.toString(), e2);
            }
        }
        this.agree.init(this.privParam);
        byte[] asUnsignedByteArray = BigIntegers.asUnsignedByteArray(this.agree.getFieldSize(), this.agree.calculateAgreement(this.pubParam));
        byte[] bArr2 = this.V;
        if (bArr2.length != 0) {
            bArr2 = Arrays.concatenate(bArr2, asUnsignedByteArray);
            Arrays.fill(asUnsignedByteArray, (byte) 0);
            asUnsignedByteArray = bArr2;
        }
        try {
            this.kdf.init(new KDFParameters(asUnsignedByteArray, this.param.getDerivationV()));
            bArr = this.forEncryption ? encryptBlock(bArr, i, i2) : decryptBlock(bArr, i, i2);
            Arrays.fill(asUnsignedByteArray, (byte) 0);
            return bArr;
        } catch (Throwable th) {
            Arrays.fill(asUnsignedByteArray, (byte) 0);
        }
    }
}
