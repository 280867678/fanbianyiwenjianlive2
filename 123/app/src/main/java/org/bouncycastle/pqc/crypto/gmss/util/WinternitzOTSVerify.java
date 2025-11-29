package org.bouncycastle.pqc.crypto.gmss.util;

import kotlin.UByte;
import org.bouncycastle.crypto.Digest;

/* loaded from: classes3.dex */
public class WinternitzOTSVerify {
    private int mdsize;
    private Digest messDigestOTS;
    private int w;

    public WinternitzOTSVerify(Digest digest, int i) {
        this.w = i;
        this.messDigestOTS = digest;
        this.mdsize = this.messDigestOTS.getDigestSize();
    }

    private void hashSignatureBlock(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (i2 < 1) {
            System.arraycopy(bArr, i, bArr2, i3, this.mdsize);
            return;
        }
        this.messDigestOTS.update(bArr, i, this.mdsize);
        while (true) {
            this.messDigestOTS.doFinal(bArr2, i3);
            i2--;
            if (i2 > 0) {
                this.messDigestOTS.update(bArr2, i3, this.mdsize);
            } else {
                return;
            }
        }
    }

    public byte[] Verify(byte[] bArr, byte[] bArr2) {
        int i;
        byte[] bArr3 = new byte[this.mdsize];
        this.messDigestOTS.update(bArr, 0, bArr.length);
        this.messDigestOTS.doFinal(bArr3, 0);
        int i2 = this.w;
        int i3 = ((this.mdsize << 3) + (i2 - 1)) / i2;
        int log = getLog((i3 << i2) + 1);
        int i4 = this.w;
        int i5 = this.mdsize;
        int i6 = ((((log + i4) - 1) / i4) + i3) * i5;
        if (i6 != bArr2.length) {
            return null;
        }
        byte[] bArr4 = new byte[i6];
        int i7 = 8;
        if (8 % i4 == 0) {
            int i8 = 8 / i4;
            int i9 = (1 << i4) - 1;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (i12 < bArr3.length) {
                int i13 = i11;
                int i14 = 0;
                while (i14 < i8) {
                    int i15 = bArr3[i12] & i9;
                    i10 += i15;
                    int i16 = this.mdsize;
                    hashSignatureBlock(bArr2, i13 * i16, i9 - i15, bArr4, i13 * i16);
                    bArr3[i12] = (byte) (bArr3[i12] >>> this.w);
                    i13++;
                    i14++;
                    i12 = i12;
                }
                i12++;
                i11 = i13;
            }
            int i17 = (i3 << this.w) - i10;
            int i18 = i11;
            int i19 = 0;
            while (i19 < log) {
                int i20 = this.mdsize;
                hashSignatureBlock(bArr2, i18 * i20, i9 - (i17 & i9), bArr4, i18 * i20);
                int i21 = this.w;
                i17 >>>= i21;
                i18++;
                i19 += i21;
            }
        } else if (i4 < 8) {
            int i22 = i5 / i4;
            int i23 = (1 << i4) - 1;
            int i24 = 0;
            int i25 = 0;
            int i26 = 0;
            int i27 = 0;
            while (i27 < i22) {
                int i28 = i24;
                int i29 = 0;
                long j = 0;
                while (i29 < this.w) {
                    j ^= (bArr3[i28] & UByte.MAX_VALUE) << (i29 << 3);
                    i28++;
                    i29++;
                    i3 = i3;
                }
                int i30 = i26;
                int i31 = 0;
                while (i31 < i7) {
                    int i32 = (int) (j & i23);
                    i25 += i32;
                    int i33 = this.mdsize;
                    hashSignatureBlock(bArr2, i30 * i33, i23 - i32, bArr4, i30 * i33);
                    j >>>= this.w;
                    i30++;
                    i31++;
                    i23 = i23;
                    i27 = i27;
                    i22 = i22;
                    i7 = 8;
                }
                i27++;
                i26 = i30;
                i24 = i28;
                i7 = 8;
                i3 = i3;
            }
            int i34 = this.mdsize % this.w;
            int i35 = i24;
            long j2 = 0;
            for (int i36 = 0; i36 < i34; i36++) {
                j2 ^= (bArr3[i35] & UByte.MAX_VALUE) << (i36 << 3);
                i35++;
            }
            int i37 = i34 << 3;
            int i38 = i26;
            int i39 = 0;
            while (i39 < i37) {
                int i40 = (int) (j2 & i23);
                i25 += i40;
                int i41 = this.mdsize;
                hashSignatureBlock(bArr2, i38 * i41, i23 - i40, bArr4, i38 * i41);
                int i42 = this.w;
                j2 >>>= i42;
                i38++;
                i39 += i42;
            }
            int i43 = (i3 << this.w) - i25;
            int i44 = 0;
            while (i44 < log) {
                int i45 = this.mdsize;
                hashSignatureBlock(bArr2, i38 * i45, i23 - (i43 & i23), bArr4, i38 * i45);
                int i46 = this.w;
                i43 >>>= i46;
                i38++;
                i44 += i46;
            }
        } else if (i4 < 57) {
            int i47 = (i5 << 3) - i4;
            int i48 = (1 << i4) - 1;
            byte[] bArr5 = new byte[i5];
            int i49 = 0;
            int i50 = 0;
            int i51 = 0;
            while (i49 <= i47) {
                int i52 = i49 >>> 3;
                int i53 = i49 % 8;
                i49 += this.w;
                int i54 = 0;
                long j3 = 0;
                while (i52 < ((i49 + 7) >>> 3)) {
                    j3 ^= (bArr3[i52] & UByte.MAX_VALUE) << (i54 << 3);
                    i54++;
                    i52++;
                    log = log;
                }
                long j4 = i48;
                long j5 = (j3 >>> i53) & j4;
                i50 = (int) (i50 + j5);
                int i55 = this.mdsize;
                System.arraycopy(bArr2, i51 * i55, bArr5, 0, i55);
                while (j5 < j4) {
                    this.messDigestOTS.update(bArr5, 0, bArr5.length);
                    this.messDigestOTS.doFinal(bArr5, 0);
                    j5++;
                }
                int i56 = this.mdsize;
                System.arraycopy(bArr5, 0, bArr4, i51 * i56, i56);
                i51++;
                i47 = i47;
                log = log;
            }
            int i57 = i49 >>> 3;
            if (i57 < this.mdsize) {
                int i58 = i49 % 8;
                int i59 = 0;
                long j6 = 0;
                while (true) {
                    i = this.mdsize;
                    if (i57 >= i) {
                        break;
                    }
                    j6 ^= (bArr3[i57] & UByte.MAX_VALUE) << (i59 << 3);
                    i59++;
                    i57++;
                }
                long j7 = i48;
                long j8 = (j6 >>> i58) & j7;
                i50 = (int) (i50 + j8);
                System.arraycopy(bArr2, i51 * i, bArr5, 0, i);
                while (j8 < j7) {
                    this.messDigestOTS.update(bArr5, 0, bArr5.length);
                    this.messDigestOTS.doFinal(bArr5, 0);
                    j8++;
                }
                int i60 = this.mdsize;
                System.arraycopy(bArr5, 0, bArr4, i51 * i60, i60);
                i51++;
            }
            int i61 = (i3 << this.w) - i50;
            int i62 = 0;
            while (i62 < log) {
                int i63 = this.mdsize;
                System.arraycopy(bArr2, i51 * i63, bArr5, 0, i63);
                for (long j9 = i61 & i48; j9 < i48; j9++) {
                    this.messDigestOTS.update(bArr5, 0, bArr5.length);
                    this.messDigestOTS.doFinal(bArr5, 0);
                }
                int i64 = this.mdsize;
                System.arraycopy(bArr5, 0, bArr4, i51 * i64, i64);
                int i65 = this.w;
                i61 >>>= i65;
                i51++;
                i62 += i65;
            }
        }
        this.messDigestOTS.update(bArr4, 0, bArr4.length);
        byte[] bArr6 = new byte[this.mdsize];
        this.messDigestOTS.doFinal(bArr6, 0);
        return bArr6;
    }

    public int getLog(int i) {
        int i2 = 1;
        int i3 = 2;
        while (i3 < i) {
            i3 <<= 1;
            i2++;
        }
        return i2;
    }

    public int getSignatureLength() {
        int digestSize = this.messDigestOTS.getDigestSize();
        int i = this.w;
        int i2 = ((digestSize << 3) + (i - 1)) / i;
        int log = getLog((i2 << i) + 1);
        int i3 = this.w;
        return digestSize * (i2 + (((log + i3) - 1) / i3));
    }
}
