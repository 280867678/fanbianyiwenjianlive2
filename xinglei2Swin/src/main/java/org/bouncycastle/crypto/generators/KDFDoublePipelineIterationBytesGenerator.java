package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.MacDerivationFunction;
import org.bouncycastle.crypto.params.KDFDoublePipelineIterationParameters;
import org.bouncycastle.crypto.params.KeyParameter;

public class KDFDoublePipelineIterationBytesGenerator implements MacDerivationFunction {
    private static final BigInteger INTEGER_MAX = BigInteger.valueOf(2147483647L);
    private static final BigInteger TWO = BigInteger.valueOf(2);
    private byte[] a;
    private byte[] fixedInputData;
    private int generatedBytes;
    private final int h;
    private byte[] ios;
    private byte[] k;
    private int maxSizeExcl;
    private final Mac prf;
    private boolean useCounter;

    public KDFDoublePipelineIterationBytesGenerator(Mac mac) {
        this.prf = mac;
        this.h = mac.getMacSize();
        int i = this.h;
        this.a = new byte[i];
        this.k = new byte[i];
    }

    private void generateNext() {
        Mac mac;
        byte[] bArr;
        if (this.generatedBytes == 0) {
            mac = this.prf;
            bArr = this.fixedInputData;
            mac.update(bArr, 0, bArr.length);
            this.prf.doFinal(this.a, 0);
        } else {
            mac = this.prf;
            bArr = this.a;
            mac.update(bArr, 0, bArr.length);
            this.prf.doFinal(this.a, 0);
        }
        mac = this.prf;
        bArr = this.a;
        mac.update(bArr, 0, bArr.length);
        if (this.useCounter) {
            int i = (this.generatedBytes / this.h) + 1;
            byte[] bArr2 = this.ios;
            int length = bArr2.length;
            if (length != 1) {
                if (length != 2) {
                    if (length != 3) {
                        if (length == 4) {
                            bArr2[0] = (byte) (i >>> 24);
                        } else {
                            throw new IllegalStateException("Unsupported size of counter i");
                        }
                    }
                    bArr2 = this.ios;
                    bArr2[bArr2.length - 3] = (byte) (i >>> 16);
                }
                bArr2 = this.ios;
                bArr2[bArr2.length - 2] = (byte) (i >>> 8);
            }
            bArr2 = this.ios;
            bArr2[bArr2.length - 1] = (byte) i;
            this.prf.update(bArr2, 0, bArr2.length);
        }
        mac = this.prf;
        bArr = this.fixedInputData;
        mac.update(bArr, 0, bArr.length);
        this.prf.doFinal(this.k, 0);
    }

    public int generateBytes(byte[] bArr, int i, int i2) throws DataLengthException, IllegalArgumentException {
        int i3 = this.generatedBytes;
        int i4 = i3 + i2;
        if (i4 < 0 || i4 >= this.maxSizeExcl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Current KDFCTR may only be used for ");
            stringBuilder.append(this.maxSizeExcl);
            stringBuilder.append(" bytes");
            throw new DataLengthException(stringBuilder.toString());
        }
        if (i3 % this.h == 0) {
            generateNext();
        }
        i3 = this.generatedBytes;
        i4 = this.h;
        int i5 = i3 % i4;
        i3 = Math.min(i4 - (i3 % i4), i2);
        System.arraycopy(this.k, i5, bArr, i, i3);
        this.generatedBytes += i3;
        i4 = i2 - i3;
        while (true) {
            i += i3;
            if (i4 <= 0) {
                return i2;
            }
            generateNext();
            i3 = Math.min(this.h, i4);
            System.arraycopy(this.k, 0, bArr, i, i3);
            this.generatedBytes += i3;
            i4 -= i3;
        }
    }

    public Mac getMac() {
        return this.prf;
    }

    public void init(DerivationParameters derivationParameters) {
        if (derivationParameters instanceof KDFDoublePipelineIterationParameters) {
            KDFDoublePipelineIterationParameters kDFDoublePipelineIterationParameters = (KDFDoublePipelineIterationParameters) derivationParameters;
            this.prf.init(new KeyParameter(kDFDoublePipelineIterationParameters.getKI()));
            this.fixedInputData = kDFDoublePipelineIterationParameters.getFixedInputData();
            int r = kDFDoublePipelineIterationParameters.getR();
            this.ios = new byte[(r / 8)];
            int i = Integer.MAX_VALUE;
            if (kDFDoublePipelineIterationParameters.useCounter()) {
                BigInteger multiply = TWO.pow(r).multiply(BigInteger.valueOf((long) this.h));
                if (multiply.compareTo(INTEGER_MAX) != 1) {
                    i = multiply.intValue();
                }
            }
            this.maxSizeExcl = i;
            this.useCounter = kDFDoublePipelineIterationParameters.useCounter();
            this.generatedBytes = 0;
            return;
        }
        throw new IllegalArgumentException("Wrong type of arguments given");
    }
}
