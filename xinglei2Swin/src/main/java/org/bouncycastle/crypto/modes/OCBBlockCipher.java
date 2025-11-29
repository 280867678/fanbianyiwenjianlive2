package org.bouncycastle.crypto.modes;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.util.Vector;
import kotlin.jvm.internal.ByteCompanionObject;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Arrays;

public class OCBBlockCipher implements AEADBlockCipher {
    private static final int BLOCK_SIZE = 16;
    private byte[] Checksum;
    private byte[] KtopInput = null;
    private Vector L;
    private byte[] L_Asterisk;
    private byte[] L_Dollar;
    private byte[] OffsetHASH;
    private byte[] OffsetMAIN = new byte[16];
    private byte[] OffsetMAIN_0 = new byte[16];
    private byte[] Stretch = new byte[24];
    private byte[] Sum;
    private boolean forEncryption;
    private byte[] hashBlock;
    private long hashBlockCount;
    private int hashBlockPos;
    private BlockCipher hashCipher;
    private byte[] initialAssociatedText;
    private byte[] macBlock;
    private int macSize;
    private byte[] mainBlock;
    private long mainBlockCount;
    private int mainBlockPos;
    private BlockCipher mainCipher;

    public OCBBlockCipher(BlockCipher blockCipher, BlockCipher blockCipher2) {
        if (blockCipher == null) {
            throw new IllegalArgumentException("'hashCipher' cannot be null");
        } else if (blockCipher.getBlockSize() != 16) {
            throw new IllegalArgumentException("'hashCipher' must have a block size of 16");
        } else if (blockCipher2 == null) {
            throw new IllegalArgumentException("'mainCipher' cannot be null");
        } else if (blockCipher2.getBlockSize() != 16) {
            throw new IllegalArgumentException("'mainCipher' must have a block size of 16");
        } else if (blockCipher.getAlgorithmName().equals(blockCipher2.getAlgorithmName())) {
            this.hashCipher = blockCipher;
            this.mainCipher = blockCipher2;
        } else {
            throw new IllegalArgumentException("'hashCipher' and 'mainCipher' must be the same algorithm");
        }
    }

    protected static byte[] OCB_double(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) ((TsExtractor.TS_STREAM_TYPE_E_AC3 >>> ((1 - shiftLeft(bArr, bArr2)) << 3)) ^ bArr2[15]);
        return bArr2;
    }

    protected static void OCB_extend(byte[] bArr, int i) {
        bArr[i] = ByteCompanionObject.MIN_VALUE;
        while (true) {
            i++;
            if (i < 16) {
                bArr[i] = (byte) 0;
            } else {
                return;
            }
        }
    }

    protected static int OCB_ntz(long j) {
        if (j == 0) {
            return 64;
        }
        int i = 0;
        while ((1 & j) == 0) {
            i++;
            j >>>= 1;
        }
        return i;
    }

    protected static int shiftLeft(byte[] bArr, byte[] bArr2) {
        int i = 16;
        int i2 = 0;
        while (true) {
            i--;
            if (i < 0) {
                return i2;
            }
            int i3 = bArr[i] & 255;
            bArr2[i] = (byte) (i2 | (i3 << 1));
            i2 = (i3 >>> 7) & 1;
        }
    }

    protected static void xor(byte[] bArr, byte[] bArr2) {
        for (int i = 15; i >= 0; i--) {
            bArr[i] = (byte) (bArr[i] ^ bArr2[i]);
        }
    }

    protected void clear(byte[] bArr) {
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    public int doFinal(byte[] bArr, int i) throws IllegalStateException, InvalidCipherTextException {
        byte[] bArr2;
        int i2;
        int i3;
        int i4;
        if (this.forEncryption) {
            bArr2 = null;
        } else {
            i2 = this.mainBlockPos;
            i3 = this.macSize;
            if (i2 >= i3) {
                this.mainBlockPos = i2 - i3;
                bArr2 = new byte[i3];
                System.arraycopy(this.mainBlock, this.mainBlockPos, bArr2, 0, i3);
            } else {
                throw new InvalidCipherTextException("data too short");
            }
        }
        i3 = this.hashBlockPos;
        if (i3 > 0) {
            OCB_extend(this.hashBlock, i3);
            updateHASH(this.L_Asterisk);
        }
        i3 = this.mainBlockPos;
        String str = "Output buffer too short";
        if (i3 > 0) {
            if (this.forEncryption) {
                OCB_extend(this.mainBlock, i3);
                xor(this.Checksum, this.mainBlock);
            }
            xor(this.OffsetMAIN, this.L_Asterisk);
            byte[] bArr3 = new byte[16];
            this.hashCipher.processBlock(this.OffsetMAIN, 0, bArr3, 0);
            xor(this.mainBlock, bArr3);
            i3 = bArr.length;
            i4 = this.mainBlockPos;
            if (i3 >= i + i4) {
                System.arraycopy(this.mainBlock, 0, bArr, i, i4);
                if (!this.forEncryption) {
                    OCB_extend(this.mainBlock, this.mainBlockPos);
                    xor(this.Checksum, this.mainBlock);
                }
            } else {
                throw new OutputLengthException(str);
            }
        }
        xor(this.Checksum, this.OffsetMAIN);
        xor(this.Checksum, this.L_Dollar);
        BlockCipher blockCipher = this.hashCipher;
        byte[] bArr4 = this.Checksum;
        blockCipher.processBlock(bArr4, 0, bArr4, 0);
        xor(this.Checksum, this.Sum);
        i3 = this.macSize;
        this.macBlock = new byte[i3];
        System.arraycopy(this.Checksum, 0, this.macBlock, 0, i3);
        i3 = this.mainBlockPos;
        if (this.forEncryption) {
            i2 = bArr.length;
            i += i3;
            i4 = this.macSize;
            if (i2 >= i + i4) {
                System.arraycopy(this.macBlock, 0, bArr, i, i4);
                i3 += this.macSize;
            } else {
                throw new OutputLengthException(str);
            }
        } else if (!Arrays.constantTimeAreEqual(this.macBlock, bArr2)) {
            throw new InvalidCipherTextException("mac check in OCB failed");
        }
        reset(false);
        return i3;
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mainCipher.getAlgorithmName());
        stringBuilder.append("/OCB");
        return stringBuilder.toString();
    }

    protected byte[] getLSub(int i) {
        while (i >= this.L.size()) {
            Vector vector = this.L;
            vector.addElement(OCB_double((byte[]) vector.lastElement()));
        }
        return (byte[]) this.L.elementAt(i);
    }

    public byte[] getMac() {
        byte[] bArr = this.macBlock;
        return bArr == null ? new byte[this.macSize] : Arrays.clone(bArr);
    }

    public int getOutputSize(int i) {
        i += this.mainBlockPos;
        if (this.forEncryption) {
            return i + this.macSize;
        }
        int i2 = this.macSize;
        return i < i2 ? 0 : i - i2;
    }

    public BlockCipher getUnderlyingCipher() {
        return this.mainCipher;
    }

    public int getUpdateOutputSize(int i) {
        i += this.mainBlockPos;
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
        boolean z2 = this.forEncryption;
        this.forEncryption = z;
        this.macBlock = null;
        if (cipherParameters instanceof AEADParameters) {
            AEADParameters aEADParameters = (AEADParameters) cipherParameters;
            nonce = aEADParameters.getNonce();
            this.initialAssociatedText = aEADParameters.getAssociatedText();
            int macSize = aEADParameters.getMacSize();
            if (macSize < 64 || macSize > 128 || macSize % 8 != 0) {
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
            throw new IllegalArgumentException("invalid parameters passed to OCB");
        }
        this.hashBlock = new byte[16];
        this.mainBlock = new byte[(z ? 16 : this.macSize + 16)];
        if (nonce == null) {
            nonce = new byte[0];
        }
        if (nonce.length <= 15) {
            if (cipherParameters != null) {
                this.hashCipher.init(true, cipherParameters);
                this.mainCipher.init(z, cipherParameters);
                this.KtopInput = null;
            } else if (z2 != z) {
                throw new IllegalArgumentException("cannot change encrypting state without providing key.");
            }
            this.L_Asterisk = new byte[16];
            BlockCipher blockCipher = this.hashCipher;
            byte[] bArr = this.L_Asterisk;
            blockCipher.processBlock(bArr, 0, bArr, 0);
            this.L_Dollar = OCB_double(this.L_Asterisk);
            this.L = new Vector();
            this.L.addElement(OCB_double(this.L_Dollar));
            int processNonce = processNonce(nonce);
            int i = processNonce % 8;
            processNonce /= 8;
            if (i == 0) {
                System.arraycopy(this.Stretch, processNonce, this.OffsetMAIN_0, 0, 16);
            } else {
                int i2 = processNonce;
                for (processNonce = 0; processNonce < 16; processNonce++) {
                    byte[] bArr2 = this.Stretch;
                    int i3 = bArr2[i2] & 255;
                    i2++;
                    this.OffsetMAIN_0[processNonce] = (byte) (((bArr2[i2] & 255) >>> (8 - i)) | (i3 << i));
                }
            }
            this.hashBlockPos = 0;
            this.mainBlockPos = 0;
            this.hashBlockCount = 0;
            this.mainBlockCount = 0;
            this.OffsetHASH = new byte[16];
            this.Sum = new byte[16];
            System.arraycopy(this.OffsetMAIN_0, 0, this.OffsetMAIN, 0, 16);
            this.Checksum = new byte[16];
            byte[] bArr3 = this.initialAssociatedText;
            if (bArr3 != null) {
                processAADBytes(bArr3, 0, bArr3.length);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("IV must be no more than 15 bytes");
    }

    public void processAADByte(byte b) {
        byte[] bArr = this.hashBlock;
        int i = this.hashBlockPos;
        bArr[i] = b;
        i++;
        this.hashBlockPos = i;
        if (i == bArr.length) {
            processHashBlock();
        }
    }

    public void processAADBytes(byte[] bArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr2 = this.hashBlock;
            int i4 = this.hashBlockPos;
            bArr2[i4] = bArr[i + i3];
            i4++;
            this.hashBlockPos = i4;
            if (i4 == bArr2.length) {
                processHashBlock();
            }
        }
    }

    public int processByte(byte b, byte[] bArr, int i) throws DataLengthException {
        byte[] bArr2 = this.mainBlock;
        int i2 = this.mainBlockPos;
        bArr2[i2] = b;
        i2++;
        this.mainBlockPos = i2;
        if (i2 != bArr2.length) {
            return 0;
        }
        processMainBlock(bArr, i);
        return 16;
    }

    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws DataLengthException {
        if (bArr.length >= i + i2) {
            int i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                byte[] bArr3 = this.mainBlock;
                int i6 = this.mainBlockPos;
                bArr3[i6] = bArr[i + i5];
                i6++;
                this.mainBlockPos = i6;
                if (i6 == bArr3.length) {
                    processMainBlock(bArr2, i3 + i4);
                    i4 += 16;
                }
            }
            return i4;
        }
        throw new DataLengthException("Input buffer too short");
    }

    protected void processHashBlock() {
        long j = this.hashBlockCount + 1;
        this.hashBlockCount = j;
        updateHASH(getLSub(OCB_ntz(j)));
        this.hashBlockPos = 0;
    }

    protected void processMainBlock(byte[] bArr, int i) {
        if (bArr.length >= i + 16) {
            if (this.forEncryption) {
                xor(this.Checksum, this.mainBlock);
                this.mainBlockPos = 0;
            }
            byte[] bArr2 = this.OffsetMAIN;
            long j = this.mainBlockCount + 1;
            this.mainBlockCount = j;
            xor(bArr2, getLSub(OCB_ntz(j)));
            xor(this.mainBlock, this.OffsetMAIN);
            BlockCipher blockCipher = this.mainCipher;
            byte[] bArr3 = this.mainBlock;
            blockCipher.processBlock(bArr3, 0, bArr3, 0);
            xor(this.mainBlock, this.OffsetMAIN);
            System.arraycopy(this.mainBlock, 0, bArr, i, 16);
            if (!this.forEncryption) {
                xor(this.Checksum, this.mainBlock);
                Object obj = this.mainBlock;
                System.arraycopy(obj, 16, obj, 0, this.macSize);
                this.mainBlockPos = this.macSize;
                return;
            }
            return;
        }
        throw new OutputLengthException("Output buffer too short");
    }

    protected int processNonce(byte[] bArr) {
        Object obj = new byte[16];
        int i = 0;
        System.arraycopy(bArr, 0, obj, obj.length - bArr.length, bArr.length);
        obj[0] = (byte) (this.macSize << 4);
        int length = 15 - bArr.length;
        obj[length] = (byte) (obj[length] | 1);
        length = obj[15] & 63;
        obj[15] = (byte) (obj[15] & 192);
        byte[] bArr2 = this.KtopInput;
        if (bArr2 == null || !Arrays.areEqual(obj, bArr2)) {
            Object obj2 = new byte[16];
            this.KtopInput = obj;
            this.hashCipher.processBlock(this.KtopInput, 0, obj2, 0);
            System.arraycopy(obj2, 0, this.Stretch, 0, 16);
            while (i < 8) {
                byte[] bArr3 = this.Stretch;
                int i2 = i + 16;
                byte b = obj2[i];
                i++;
                bArr3[i2] = (byte) (b ^ obj2[i]);
            }
        }
        return length;
    }

    public void reset() {
        reset(true);
    }

    protected void reset(boolean z) {
        this.hashCipher.reset();
        this.mainCipher.reset();
        clear(this.hashBlock);
        clear(this.mainBlock);
        this.hashBlockPos = 0;
        this.mainBlockPos = 0;
        this.hashBlockCount = 0;
        this.mainBlockCount = 0;
        clear(this.OffsetHASH);
        clear(this.Sum);
        System.arraycopy(this.OffsetMAIN_0, 0, this.OffsetMAIN, 0, 16);
        clear(this.Checksum);
        if (z) {
            this.macBlock = null;
        }
        byte[] bArr = this.initialAssociatedText;
        if (bArr != null) {
            processAADBytes(bArr, 0, bArr.length);
        }
    }

    protected void updateHASH(byte[] bArr) {
        xor(this.OffsetHASH, bArr);
        xor(this.hashBlock, this.OffsetHASH);
        BlockCipher blockCipher = this.hashCipher;
        byte[] bArr2 = this.hashBlock;
        blockCipher.processBlock(bArr2, 0, bArr2, 0);
        xor(this.Sum, this.hashBlock);
    }
}
