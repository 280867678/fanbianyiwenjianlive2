package org.bouncycastle.math.ec;

import java.math.BigInteger;

class ECCurve$1 extends AbstractECLookupTable {
    final /* synthetic */ ECCurve this$0;
    final /* synthetic */ int val$FE_BYTES;
    final /* synthetic */ int val$len;
    final /* synthetic */ byte[] val$table;

    ECCurve$1(ECCurve eCCurve, int i, int i2, byte[] bArr) {
        this.this$0 = eCCurve;
        this.val$len = i;
        this.val$FE_BYTES = i2;
        this.val$table = bArr;
    }

    private ECPoint createPoint(byte[] bArr, byte[] bArr2) {
        ECCurve eCCurve = this.this$0;
        return eCCurve.createRawPoint(eCCurve.fromBigInteger(new BigInteger(1, bArr)), this.this$0.fromBigInteger(new BigInteger(1, bArr2)));
    }

    public int getSize() {
        return this.val$len;
    }

    public ECPoint lookup(int i) {
        int i2 = this.val$FE_BYTES;
        byte[] bArr = new byte[i2];
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < this.val$len; i4++) {
            int i5;
            int i6 = ((i4 ^ i) - 1) >> 31;
            int i7 = 0;
            while (true) {
                i5 = this.val$FE_BYTES;
                if (i7 >= i5) {
                    break;
                }
                byte b = bArr[i7];
                byte[] bArr3 = this.val$table;
                bArr[i7] = (byte) (b ^ (bArr3[i3 + i7] & i6));
                bArr2[i7] = (byte) ((bArr3[(i5 + i3) + i7] & i6) ^ bArr2[i7]);
                i7++;
            }
            i3 += i5 * 2;
        }
        return createPoint(bArr, bArr2);
    }

    public ECPoint lookupVar(int i) {
        int i2 = this.val$FE_BYTES;
        byte[] bArr = new byte[i2];
        byte[] bArr2 = new byte[i2];
        i = (i * i2) * 2;
        i2 = 0;
        while (true) {
            int i3 = this.val$FE_BYTES;
            if (i2 >= i3) {
                return createPoint(bArr, bArr2);
            }
            byte[] bArr3 = this.val$table;
            bArr[i2] = bArr3[i + i2];
            bArr2[i2] = bArr3[(i3 + i) + i2];
            i2++;
        }
    }
}
