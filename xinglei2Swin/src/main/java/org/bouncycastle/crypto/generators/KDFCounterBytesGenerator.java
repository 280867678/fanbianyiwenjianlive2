package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.MacDerivationFunction;
import org.bouncycastle.crypto.params.KDFCounterParameters;
import org.bouncycastle.crypto.params.KeyParameter;

public class KDFCounterBytesGenerator implements MacDerivationFunction {
    private static final BigInteger INTEGER_MAX = BigInteger.valueOf(2147483647L);
    private static final BigInteger TWO = BigInteger.valueOf(2);
    private byte[] fixedInputDataCtrPrefix;
    private byte[] fixedInputData_afterCtr;
    private int generatedBytes;
    private final int h;
    private byte[] ios;
    private byte[] k = new byte[this.h];
    private int maxSizeExcl;
    private final Mac prf;

    public KDFCounterBytesGenerator(Mac mac) {
        this.prf = mac;
        this.h = mac.getMacSize();
    }

    private void generateNext() {
        int i = (this.generatedBytes / this.h) + 1;
        byte[] bArr = this.ios;
        int length = bArr.length;
        if (length != 1) {
            if (length != 2) {
                if (length != 3) {
                    if (length == 4) {
                        bArr[0] = (byte) (i >>> 24);
                    } else {
                        throw new IllegalStateException("Unsupported size of counter i");
                    }
                }
                bArr = this.ios;
                bArr[bArr.length - 3] = (byte) (i >>> 16);
            }
            bArr = this.ios;
            bArr[bArr.length - 2] = (byte) (i >>> 8);
        }
        bArr = this.ios;
        bArr[bArr.length - 1] = (byte) i;
        Mac mac = this.prf;
        byte[] bArr2 = this.fixedInputDataCtrPrefix;
        mac.update(bArr2, 0, bArr2.length);
        mac = this.prf;
        bArr2 = this.ios;
        mac.update(bArr2, 0, bArr2.length);
        mac = this.prf;
        bArr2 = this.fixedInputData_afterCtr;
        mac.update(bArr2, 0, bArr2.length);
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
        if (derivationParameters instanceof KDFCounterParameters) {
            KDFCounterParameters kDFCounterParameters = (KDFCounterParameters) derivationParameters;
            this.prf.init(new KeyParameter(kDFCounterParameters.getKI()));
            this.fixedInputDataCtrPrefix = kDFCounterParameters.getFixedInputDataCounterPrefix();
            this.fixedInputData_afterCtr = kDFCounterParameters.getFixedInputDataCounterSuffix();
            int r = kDFCounterParameters.getR();
            this.ios = new byte[(r / 8)];
            BigInteger multiply = TWO.pow(r).multiply(BigInteger.valueOf((long) this.h));
            this.maxSizeExcl = multiply.compareTo(INTEGER_MAX) == 1 ? Integer.MAX_VALUE : multiply.intValue();
            this.generatedBytes = 0;
            return;
        }
        throw new IllegalArgumentException("Wrong type of arguments given");
    }
}
