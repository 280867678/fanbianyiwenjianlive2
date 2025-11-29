package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.modes.gcm.BasicGCMExponentiator;
import org.bouncycastle.crypto.modes.gcm.GCMExponentiator;
import org.bouncycastle.crypto.modes.gcm.GCMMultiplier;
import org.bouncycastle.crypto.modes.gcm.GCMUtil;
import org.bouncycastle.crypto.modes.gcm.Tables4kGCMMultiplier;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;

public class GCMBlockCipher implements AEADBlockCipher {
    private static final int BLOCK_SIZE = 16;
    private byte[] H;
    private byte[] J0;
    private byte[] S;
    private byte[] S_at;
    private byte[] S_atPre;
    private byte[] atBlock;
    private int atBlockPos;
    private long atLength;
    private long atLengthPre;
    private int blocksRemaining;
    private byte[] bufBlock;
    private int bufOff;
    private BlockCipher cipher;
    private byte[] counter;
    private GCMExponentiator exp;
    private boolean forEncryption;
    private byte[] initialAssociatedText;
    private boolean initialised;
    private byte[] lastKey;
    private byte[] macBlock;
    private int macSize;
    private GCMMultiplier multiplier;
    private byte[] nonce;
    private long totalLength;

    public GCMBlockCipher(BlockCipher blockCipher) {
        this(blockCipher, null);
    }

    public GCMBlockCipher(BlockCipher blockCipher, GCMMultiplier gCMMultiplier) {
        if (blockCipher.getBlockSize() == 16) {
            if (gCMMultiplier == null) {
                gCMMultiplier = new Tables4kGCMMultiplier();
            }
            this.cipher = blockCipher;
            this.multiplier = gCMMultiplier;
            return;
        }
        throw new IllegalArgumentException("cipher required with a block size of 16.");
    }

    private void checkStatus() {
        if (!this.initialised) {
            if (this.forEncryption) {
                throw new IllegalStateException("GCM cipher cannot be reused for encryption");
            }
            throw new IllegalStateException("GCM cipher needs to be initialised");
        }
    }

    private void gHASH(byte[] bArr, byte[] bArr2, int i) {
        for (int i2 = 0; i2 < i; i2 += 16) {
            gHASHPartial(bArr, bArr2, i2, Math.min(i - i2, 16));
        }
    }

    private void gHASHBlock(byte[] bArr, byte[] bArr2) {
        GCMUtil.xor(bArr, bArr2);
        this.multiplier.multiplyH(bArr);
    }

    private void gHASHBlock(byte[] bArr, byte[] bArr2, int i) {
        GCMUtil.xor(bArr, bArr2, i);
        this.multiplier.multiplyH(bArr);
    }

    private void gHASHPartial(byte[] bArr, byte[] bArr2, int i, int i2) {
        GCMUtil.xor(bArr, bArr2, i, i2);
        this.multiplier.multiplyH(bArr);
    }

    private void getNextCTRBlock(byte[] bArr) {
        int i = this.blocksRemaining;
        if (i != 0) {
            this.blocksRemaining = i - 1;
            byte[] bArr2 = this.counter;
            int i2 = (bArr2[15] & 255) + 1;
            bArr2[15] = (byte) i2;
            int i3 = (i2 >>> 8) + (bArr2[14] & 255);
            bArr2[14] = (byte) i3;
            i3 = (i3 >>> 8) + (bArr2[13] & 255);
            bArr2[13] = (byte) i3;
            bArr2[12] = (byte) ((i3 >>> 8) + (bArr2[12] & 255));
            this.cipher.processBlock(bArr2, 0, bArr, 0);
            return;
        }
        throw new IllegalStateException("Attempt to process too many blocks");
    }

    private void initCipher() {
        if (this.atLength > 0) {
            System.arraycopy(this.S_at, 0, this.S_atPre, 0, 16);
            this.atLengthPre = this.atLength;
        }
        int i = this.atBlockPos;
        if (i > 0) {
            gHASHPartial(this.S_atPre, this.atBlock, 0, i);
            this.atLengthPre += (long) this.atBlockPos;
        }
        if (this.atLengthPre > 0) {
            System.arraycopy(this.S_atPre, 0, this.S, 0, 16);
        }
    }

    private void processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        if (bArr2.length - i2 >= 16) {
            if (this.totalLength == 0) {
                initCipher();
            }
            Object obj = new byte[16];
            getNextCTRBlock(obj);
            if (this.forEncryption) {
                GCMUtil.xor(obj, bArr, i);
                gHASHBlock(this.S, obj);
                System.arraycopy(obj, 0, bArr2, i2, 16);
            } else {
                gHASHBlock(this.S, bArr, i);
                GCMUtil.xor(obj, 0, bArr, i, bArr2, i2);
            }
            this.totalLength += 16;
            return;
        }
        throw new OutputLengthException("Output buffer too short");
    }

    private void processPartial(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        byte[] bArr3 = new byte[16];
        getNextCTRBlock(bArr3);
        if (this.forEncryption) {
            GCMUtil.xor(bArr, i, bArr3, 0, i2);
            gHASHPartial(this.S, bArr, i, i2);
        } else {
            gHASHPartial(this.S, bArr, i, i2);
            GCMUtil.xor(bArr, i, bArr3, 0, i2);
        }
        System.arraycopy(bArr, i, bArr2, i3, i2);
        this.totalLength += (long) i2;
    }

    private void reset(boolean z) {
        this.cipher.reset();
        this.S = new byte[16];
        this.S_at = new byte[16];
        this.S_atPre = new byte[16];
        this.atBlock = new byte[16];
        this.atBlockPos = 0;
        this.atLength = 0;
        this.atLengthPre = 0;
        this.counter = Arrays.clone(this.J0);
        this.blocksRemaining = -2;
        this.bufOff = 0;
        this.totalLength = 0;
        byte[] bArr = this.bufBlock;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
        if (z) {
            this.macBlock = null;
        }
        if (this.forEncryption) {
            this.initialised = false;
            return;
        }
        byte[] bArr2 = this.initialAssociatedText;
        if (bArr2 != null) {
            processAADBytes(bArr2, 0, bArr2.length);
        }
    }

    public int doFinal(byte[] bArr, int i) throws IllegalStateException, InvalidCipherTextException {
        int i2;
        checkStatus();
        if (this.totalLength == 0) {
            initCipher();
        }
        int i3 = this.bufOff;
        String str = "Output buffer too short";
        if (!this.forEncryption) {
            i2 = this.macSize;
            if (i3 >= i2) {
                i3 -= i2;
                if (bArr.length - i < i3) {
                    throw new OutputLengthException(str);
                }
            }
            throw new InvalidCipherTextException("data too short");
        } else if (bArr.length - i < this.macSize + i3) {
            throw new OutputLengthException(str);
        }
        if (i3 > 0) {
            processPartial(this.bufBlock, 0, i3, bArr, i);
        }
        long j = this.atLength;
        i2 = this.atBlockPos;
        this.atLength = j + ((long) i2);
        if (this.atLength > this.atLengthPre) {
            if (i2 > 0) {
                gHASHPartial(this.S_at, this.atBlock, 0, i2);
            }
            if (this.atLengthPre > 0) {
                GCMUtil.xor(this.S_at, this.S_atPre);
            }
            long j2 = ((this.totalLength * 8) + 127) >>> 7;
            byte[] bArr2 = new byte[16];
            if (this.exp == null) {
                this.exp = new BasicGCMExponentiator();
                this.exp.init(this.H);
            }
            this.exp.exponentiateX(j2, bArr2);
            GCMUtil.multiply(this.S_at, bArr2);
            GCMUtil.xor(this.S, this.S_at);
        }
        byte[] bArr3 = new byte[16];
        Pack.longToBigEndian(this.atLength * 8, bArr3, 0);
        Pack.longToBigEndian(this.totalLength * 8, bArr3, 8);
        gHASHBlock(this.S, bArr3);
        Object obj = new byte[16];
        this.cipher.processBlock(this.J0, 0, obj, 0);
        GCMUtil.xor(obj, this.S);
        int i4 = this.macSize;
        this.macBlock = new byte[i4];
        System.arraycopy(obj, 0, this.macBlock, 0, i4);
        if (this.forEncryption) {
            System.arraycopy(this.macBlock, 0, bArr, i + this.bufOff, this.macSize);
            i3 += this.macSize;
        } else {
            int i5 = this.macSize;
            Object obj2 = new byte[i5];
            System.arraycopy(this.bufBlock, i3, obj2, 0, i5);
            if (!Arrays.constantTimeAreEqual(this.macBlock, obj2)) {
                throw new InvalidCipherTextException("mac check in GCM failed");
            }
        }
        reset(false);
        return i3;
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.cipher.getAlgorithmName());
        stringBuilder.append("/GCM");
        return stringBuilder.toString();
    }

    public byte[] getMac() {
        byte[] bArr = this.macBlock;
        return bArr == null ? new byte[this.macSize] : Arrays.clone(bArr);
    }

    public int getOutputSize(int i) {
        i += this.bufOff;
        if (this.forEncryption) {
            return i + this.macSize;
        }
        int i2 = this.macSize;
        return i < i2 ? 0 : i - i2;
    }

    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    public int getUpdateOutputSize(int i) {
        i += this.bufOff;
        if (!this.forEncryption) {
            int i2 = this.macSize;
            if (i < i2) {
                return 0;
            }
            i -= i2;
        }
        return i - (i % 16);
    }

    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        byte[] nonce;
        this.forEncryption = z;
        this.macBlock = null;
        this.initialised = true;
        if (cipherParameters instanceof AEADParameters) {
            AEADParameters aEADParameters = (AEADParameters) cipherParameters;
            nonce = aEADParameters.getNonce();
            this.initialAssociatedText = aEADParameters.getAssociatedText();
            int macSize = aEADParameters.getMacSize();
            if (macSize < 32 || macSize > 128 || macSize % 8 != 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid value for MAC size: ");
                stringBuilder.append(macSize);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            this.macSize = macSize / 8;
            cipherParameters = aEADParameters.getKey();
        } else if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            nonce = parametersWithIV.getIV();
            this.initialAssociatedText = null;
            this.macSize = 16;
            cipherParameters = (KeyParameter) parametersWithIV.getParameters();
        } else {
            throw new IllegalArgumentException("invalid parameters passed to GCM");
        }
        this.bufBlock = new byte[(z ? 16 : this.macSize + 16)];
        if (nonce == null || nonce.length < 1) {
            throw new IllegalArgumentException("IV must be at least 1 byte");
        }
        byte[] bArr;
        if (z) {
            byte[] bArr2 = this.nonce;
            if (bArr2 != null && Arrays.areEqual(bArr2, nonce)) {
                String str = "cannot reuse nonce for GCM encryption";
                if (cipherParameters != null) {
                    byte[] bArr3 = this.lastKey;
                    if (bArr3 != null) {
                        if (Arrays.areEqual(bArr3, cipherParameters.getKey())) {
                            throw new IllegalArgumentException(str);
                        }
                    }
                } else {
                    throw new IllegalArgumentException(str);
                }
            }
        }
        this.nonce = nonce;
        if (cipherParameters != null) {
            this.lastKey = cipherParameters.getKey();
        }
        if (cipherParameters != null) {
            this.cipher.init(true, cipherParameters);
            this.H = new byte[16];
            BlockCipher blockCipher = this.cipher;
            nonce = this.H;
            blockCipher.processBlock(nonce, 0, nonce, 0);
            this.multiplier.init(this.H);
            this.exp = null;
        } else if (this.H == null) {
            throw new IllegalArgumentException("Key must be specified in initial init");
        }
        this.J0 = new byte[16];
        Object obj = this.nonce;
        if (obj.length == 12) {
            System.arraycopy(obj, 0, this.J0, 0, obj.length);
            this.J0[15] = (byte) 1;
        } else {
            gHASH(this.J0, obj, obj.length);
            bArr = new byte[16];
            Pack.longToBigEndian(((long) this.nonce.length) * 8, bArr, 8);
            gHASHBlock(this.J0, bArr);
        }
        this.S = new byte[16];
        this.S_at = new byte[16];
        this.S_atPre = new byte[16];
        this.atBlock = new byte[16];
        this.atBlockPos = 0;
        this.atLength = 0;
        this.atLengthPre = 0;
        this.counter = Arrays.clone(this.J0);
        this.blocksRemaining = -2;
        this.bufOff = 0;
        this.totalLength = 0;
        bArr = this.initialAssociatedText;
        if (bArr != null) {
            processAADBytes(bArr, 0, bArr.length);
        }
    }

    public void processAADByte(byte b) {
        checkStatus();
        byte[] bArr = this.atBlock;
        int i = this.atBlockPos;
        bArr[i] = b;
        i++;
        this.atBlockPos = i;
        if (i == 16) {
            gHASHBlock(this.S_at, bArr);
            this.atBlockPos = 0;
            this.atLength += 16;
        }
    }

    public void processAADBytes(byte[] bArr, int i, int i2) {
        checkStatus();
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr2 = this.atBlock;
            int i4 = this.atBlockPos;
            bArr2[i4] = bArr[i + i3];
            i4++;
            this.atBlockPos = i4;
            if (i4 == 16) {
                gHASHBlock(this.S_at, bArr2);
                this.atBlockPos = 0;
                this.atLength += 16;
            }
        }
    }

    public int processByte(byte b, byte[] bArr, int i) throws DataLengthException {
        checkStatus();
        byte[] bArr2 = this.bufBlock;
        int i2 = this.bufOff;
        bArr2[i2] = b;
        i2++;
        this.bufOff = i2;
        if (i2 != bArr2.length) {
            return 0;
        }
        processBlock(bArr2, 0, bArr, i);
        if (this.forEncryption) {
            this.bufOff = 0;
        } else {
            Object obj = this.bufBlock;
            System.arraycopy(obj, 16, obj, 0, this.macSize);
            this.bufOff = this.macSize;
        }
        return 16;
    }

    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws DataLengthException {
        checkStatus();
        if (bArr.length - i < i2) {
            throw new DataLengthException("Input buffer too short");
        } else if (this.forEncryption) {
            if (this.bufOff != 0) {
                while (i2 > 0) {
                    i2--;
                    byte[] bArr3 = this.bufBlock;
                    r3 = this.bufOff;
                    int i4 = i + 1;
                    bArr3[r3] = bArr[i];
                    r3++;
                    this.bufOff = r3;
                    if (r3 == 16) {
                        processBlock(bArr3, 0, bArr2, i3);
                        this.bufOff = 0;
                        i = i4;
                        r0 = 16;
                        break;
                    }
                    i = i4;
                }
            }
            r0 = 0;
            while (i2 >= 16) {
                processBlock(bArr, i, bArr2, i3 + r0);
                i += 16;
                i2 -= 16;
                r0 += 16;
            }
            if (i2 <= 0) {
                return r0;
            }
            System.arraycopy(bArr, i, this.bufBlock, 0, i2);
            this.bufOff = i2;
            return r0;
        } else {
            r3 = 0;
            for (r0 = 0; r0 < i2; r0++) {
                byte[] bArr4 = this.bufBlock;
                int i5 = this.bufOff;
                bArr4[i5] = bArr[i + r0];
                i5++;
                this.bufOff = i5;
                if (i5 == bArr4.length) {
                    processBlock(bArr4, 0, bArr2, i3 + r3);
                    Object obj = this.bufBlock;
                    System.arraycopy(obj, 16, obj, 0, this.macSize);
                    this.bufOff = this.macSize;
                    r3 += 16;
                }
            }
            return r3;
        }
    }

    public void reset() {
        reset(true);
    }
}
