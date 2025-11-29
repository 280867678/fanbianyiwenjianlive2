package org.bouncycastle.math.p154ec.rfc8032;

import com.tencent.smtt.sdk.TbsListener;
import java.security.SecureRandom;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.Xof;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.math.p154ec.rfc7748.X448;
import org.bouncycastle.math.p154ec.rfc7748.X448Field;
import org.bouncycastle.math.raw.Nat;
import org.bouncycastle.util.Arrays;

/* renamed from: org.bouncycastle.math.ec.rfc8032.Ed448 */
/* loaded from: classes3.dex */
public abstract class Ed448 {
    private static final int C_d = -39081;
    private static final int L4_0 = 43969588;
    private static final int L4_1 = 30366549;
    private static final int L4_2 = 163752818;
    private static final int L4_3 = 258169998;
    private static final int L4_4 = 96434764;
    private static final int L4_5 = 227822194;
    private static final int L4_6 = 149865618;
    private static final int L4_7 = 550336261;
    private static final int L_0 = 78101261;
    private static final int L_1 = 141809365;
    private static final int L_2 = 175155932;
    private static final int L_3 = 64542499;
    private static final int L_4 = 158326419;
    private static final int L_5 = 191173276;
    private static final int L_6 = 104575268;
    private static final int L_7 = 137584065;
    private static final long M26L = 67108863;
    private static final long M28L = 268435455;
    private static final long M32L = 4294967295L;
    private static final int POINT_BYTES = 57;
    private static final int PRECOMP_BLOCKS = 5;
    private static final int PRECOMP_MASK = 15;
    private static final int PRECOMP_POINTS = 16;
    private static final int PRECOMP_SPACING = 18;
    private static final int PRECOMP_TEETH = 5;
    public static final int PREHASH_SIZE = 64;
    public static final int PUBLIC_KEY_SIZE = 57;
    private static final int SCALAR_BYTES = 57;
    private static final int SCALAR_INTS = 14;
    public static final int SECRET_KEY_SIZE = 57;
    public static final int SIGNATURE_SIZE = 114;
    private static final int WNAF_WIDTH_BASE = 7;
    private static final byte[] DOM4_PREFIX = {TarConstants.LF_GNUTYPE_SPARSE, 105, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 69, 100, TarConstants.LF_BLK, TarConstants.LF_BLK, 56};

    /* renamed from: P */
    private static final int[] f5386P = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};

    /* renamed from: L */
    private static final int[] f5385L = {-1420278541, 595116690, -1916432555, 560775794, -1361693040, -1001465015, 2093622249, -1, -1, -1, -1, -1, -1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK};
    private static final int[] B_x = {118276190, 40534716, 9670182, 135141552, 85017403, 259173222, 68333082, 171784774, 174973732, 15824510, 73756743, 57518561, 94773951, 248652241, 107736333, 82941708};
    private static final int[] B_y = {36764180, 8885695, 130592152, 20104429, 163904957, 30304195, 121295871, 5901357, 125344798, 171541512, 175338348, 209069246, 3626697, 38307682, 24032956, 110359655};
    private static final Object precompLock = new Object();
    private static PointExt[] precompBaseTable = null;
    private static int[] precompBase = null;

    /* renamed from: org.bouncycastle.math.ec.rfc8032.Ed448$Algorithm */
    /* loaded from: classes3.dex */
    public static final class Algorithm {
        public static final int Ed448 = 0;
        public static final int Ed448ph = 1;
    }

    /* renamed from: org.bouncycastle.math.ec.rfc8032.Ed448$F */
    /* loaded from: classes3.dex */
    private static class C9916F extends X448Field {
        private C9916F() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.bouncycastle.math.ec.rfc8032.Ed448$PointExt */
    /* loaded from: classes3.dex */
    public static class PointExt {

        /* renamed from: x */
        int[] f5387x;

        /* renamed from: y */
        int[] f5388y;

        /* renamed from: z */
        int[] f5389z;

        private PointExt() {
            this.f5387x = X448Field.create();
            this.f5388y = X448Field.create();
            this.f5389z = X448Field.create();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.bouncycastle.math.ec.rfc8032.Ed448$PointPrecomp */
    /* loaded from: classes3.dex */
    public static class PointPrecomp {

        /* renamed from: x */
        int[] f5390x;

        /* renamed from: y */
        int[] f5391y;

        private PointPrecomp() {
            this.f5390x = X448Field.create();
            this.f5391y = X448Field.create();
        }
    }

    private static byte[] calculateS(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[28];
        decodeScalar(bArr, 0, iArr);
        int[] iArr2 = new int[14];
        decodeScalar(bArr2, 0, iArr2);
        int[] iArr3 = new int[14];
        decodeScalar(bArr3, 0, iArr3);
        Nat.mulAddTo(14, iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[114];
        for (int i = 0; i < iArr.length; i++) {
            encode32(iArr[i], bArr4, i * 4);
        }
        return reduceScalar(bArr4);
    }

    private static boolean checkContextVar(byte[] bArr) {
        return bArr != null && bArr.length < 256;
    }

    private static int checkPoint(int[] iArr, int[] iArr2) {
        int[] create = X448Field.create();
        int[] create2 = X448Field.create();
        int[] create3 = X448Field.create();
        X448Field.sqr(iArr, create2);
        X448Field.sqr(iArr2, create3);
        X448Field.mul(create2, create3, create);
        X448Field.add(create2, create3, create2);
        X448Field.mul(create, 39081, create);
        X448Field.subOne(create);
        X448Field.add(create, create2, create);
        X448Field.normalize(create);
        return X448Field.isZero(create);
    }

    private static int checkPoint(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] create = X448Field.create();
        int[] create2 = X448Field.create();
        int[] create3 = X448Field.create();
        int[] create4 = X448Field.create();
        X448Field.sqr(iArr, create2);
        X448Field.sqr(iArr2, create3);
        X448Field.sqr(iArr3, create4);
        X448Field.mul(create2, create3, create);
        X448Field.add(create2, create3, create2);
        X448Field.mul(create2, create4, create2);
        X448Field.sqr(create4, create4);
        X448Field.mul(create, 39081, create);
        X448Field.sub(create, create4, create);
        X448Field.add(create, create2, create);
        X448Field.normalize(create);
        return X448Field.isZero(create);
    }

    private static boolean checkPointVar(byte[] bArr) {
        if ((bArr[56] & ByteCompanionObject.MAX_VALUE) != 0) {
            return false;
        }
        int[] iArr = new int[14];
        decode32(bArr, 0, iArr, 0, 14);
        return !Nat.gte(14, iArr, f5386P);
    }

    private static boolean checkScalarVar(byte[] bArr) {
        if (bArr[56] != 0) {
            return false;
        }
        int[] iArr = new int[14];
        decodeScalar(bArr, 0, iArr);
        return !Nat.gte(14, iArr, f5385L);
    }

    public static Xof createPrehash() {
        return createXof();
    }

    private static Xof createXof() {
        return new SHAKEDigest(256);
    }

    private static int decode16(byte[] bArr, int i) {
        return ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | (bArr[i] & UByte.MAX_VALUE);
    }

    private static int decode24(byte[] bArr, int i) {
        int i2 = i + 1;
        return ((bArr[i2 + 1] & UByte.MAX_VALUE) << 16) | (bArr[i] & UByte.MAX_VALUE) | ((bArr[i2] & UByte.MAX_VALUE) << 8);
    }

    private static int decode32(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = i2 + 1;
        return (bArr[i3 + 1] << 24) | (bArr[i] & UByte.MAX_VALUE) | ((bArr[i2] & UByte.MAX_VALUE) << 8) | ((bArr[i3] & UByte.MAX_VALUE) << 16);
    }

    private static void decode32(byte[] bArr, int i, int[] iArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i2 + i4] = decode32(bArr, (i4 * 4) + i);
        }
    }

    private static boolean decodePointVar(byte[] bArr, int i, boolean z, PointExt pointExt) {
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i, i + 57);
        boolean z2 = false;
        if (!checkPointVar(copyOfRange)) {
            return false;
        }
        int i2 = (copyOfRange[56] & ByteCompanionObject.MIN_VALUE) >>> 7;
        copyOfRange[56] = (byte) (copyOfRange[56] & ByteCompanionObject.MAX_VALUE);
        X448Field.decode(copyOfRange, 0, pointExt.f5388y);
        int[] create = X448Field.create();
        int[] create2 = X448Field.create();
        X448Field.sqr(pointExt.f5388y, create);
        X448Field.mul(create, 39081, create2);
        X448Field.negate(create, create);
        X448Field.addOne(create);
        X448Field.addOne(create2);
        if (!X448Field.sqrtRatioVar(create, create2, pointExt.f5387x)) {
            return false;
        }
        X448Field.normalize(pointExt.f5387x);
        if (i2 == 1 && X448Field.isZeroVar(pointExt.f5387x)) {
            return false;
        }
        if (i2 != (pointExt.f5387x[0] & 1)) {
            z2 = true;
        }
        if (z ^ z2) {
            int[] iArr = pointExt.f5387x;
            X448Field.negate(iArr, iArr);
        }
        pointExtendXY(pointExt);
        return true;
    }

    private static void decodeScalar(byte[] bArr, int i, int[] iArr) {
        decode32(bArr, i, iArr, 0, 14);
    }

    private static void dom4(Xof xof, byte b, byte[] bArr) {
        byte[] bArr2 = DOM4_PREFIX;
        int length = bArr2.length;
        int i = length + 2;
        byte[] bArr3 = new byte[bArr.length + i];
        System.arraycopy(bArr2, 0, bArr3, 0, length);
        bArr3[length] = b;
        bArr3[length + 1] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr3, i, bArr.length);
        xof.update(bArr3, 0, bArr3.length);
    }

    private static void encode24(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >>> 8);
        bArr[i3 + 1] = (byte) (i >>> 16);
    }

    private static void encode32(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >>> 8);
        int i4 = i3 + 1;
        bArr[i4] = (byte) (i >>> 16);
        bArr[i4 + 1] = (byte) (i >>> 24);
    }

    private static void encode56(long j, byte[] bArr, int i) {
        encode32((int) j, bArr, i);
        encode24((int) (j >>> 32), bArr, i + 4);
    }

    private static int encodePoint(PointExt pointExt, byte[] bArr, int i) {
        int[] create = X448Field.create();
        int[] create2 = X448Field.create();
        X448Field.inv(pointExt.f5389z, create2);
        X448Field.mul(pointExt.f5387x, create2, create);
        X448Field.mul(pointExt.f5388y, create2, create2);
        X448Field.normalize(create);
        X448Field.normalize(create2);
        int checkPoint = checkPoint(create, create2);
        X448Field.encode(create2, bArr, i);
        bArr[(i + 57) - 1] = (byte) ((create[0] & 1) << 7);
        return checkPoint;
    }

    public static void generatePrivateKey(SecureRandom secureRandom, byte[] bArr) {
        secureRandom.nextBytes(bArr);
    }

    public static void generatePublicKey(byte[] bArr, int i, byte[] bArr2, int i2) {
        Xof createXof = createXof();
        byte[] bArr3 = new byte[114];
        createXof.update(bArr, i, 57);
        createXof.doFinal(bArr3, 0, bArr3.length);
        byte[] bArr4 = new byte[57];
        pruneScalar(bArr3, 0, bArr4);
        scalarMultBaseEncoded(bArr4, bArr2, i2);
    }

    private static int getWindow4(int[] iArr, int i) {
        return (iArr[i >>> 3] >>> ((i & 7) << 2)) & 15;
    }

    private static byte[] getWnafVar(int[] iArr, int i) {
        int[] iArr2 = new int[28];
        int length = iArr2.length;
        int i2 = 0;
        int i3 = 14;
        int i4 = 0;
        while (true) {
            i3--;
            if (i3 < 0) {
                break;
            }
            int i5 = iArr[i3];
            int i6 = length - 1;
            iArr2[i6] = (i4 << 16) | (i5 >>> 16);
            length = i6 - 1;
            iArr2[length] = i5;
            i4 = i5;
        }
        byte[] bArr = new byte[447];
        int i7 = 1 << i;
        int i8 = i7 - 1;
        int i9 = i7 >>> 1;
        int i10 = 0;
        int i11 = 0;
        while (i2 < iArr2.length) {
            int i12 = iArr2[i2];
            while (i10 < 16) {
                int i13 = i12 >>> i10;
                if ((i13 & 1) == i11) {
                    i10++;
                } else {
                    int i14 = (i13 & i8) + i11;
                    int i15 = i14 & i9;
                    int i16 = i14 - (i15 << 1);
                    i11 = i15 >>> (i - 1);
                    bArr[(i2 << 4) + i10] = (byte) i16;
                    i10 += i;
                }
            }
            i2++;
            i10 -= 16;
        }
        return bArr;
    }

    private static void implSign(Xof xof, byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4, byte b, byte[] bArr5, int i2, int i3, byte[] bArr6, int i4) {
        dom4(xof, b, bArr4);
        xof.update(bArr, 57, 57);
        xof.update(bArr5, i2, i3);
        xof.doFinal(bArr, 0, bArr.length);
        byte[] reduceScalar = reduceScalar(bArr);
        byte[] bArr7 = new byte[57];
        scalarMultBaseEncoded(reduceScalar, bArr7, 0);
        dom4(xof, b, bArr4);
        xof.update(bArr7, 0, 57);
        xof.update(bArr3, i, 57);
        xof.update(bArr5, i2, i3);
        xof.doFinal(bArr, 0, bArr.length);
        byte[] calculateS = calculateS(reduceScalar, reduceScalar(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i4, 57);
        System.arraycopy(calculateS, 0, bArr6, i4 + 57, 57);
    }

    private static void implSign(byte[] bArr, int i, byte[] bArr2, byte b, byte[] bArr3, int i2, int i3, byte[] bArr4, int i4) {
        if (checkContextVar(bArr2)) {
            Xof createXof = createXof();
            byte[] bArr5 = new byte[114];
            createXof.update(bArr, i, 57);
            createXof.doFinal(bArr5, 0, bArr5.length);
            byte[] bArr6 = new byte[57];
            pruneScalar(bArr5, 0, bArr6);
            byte[] bArr7 = new byte[57];
            scalarMultBaseEncoded(bArr6, bArr7, 0);
            implSign(createXof, bArr5, bArr6, bArr7, 0, bArr2, b, bArr3, i2, i3, bArr4, i4);
            return;
        }
        throw new IllegalArgumentException("ctx");
    }

    private static void implSign(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte b, byte[] bArr4, int i3, int i4, byte[] bArr5, int i5) {
        if (checkContextVar(bArr3)) {
            Xof createXof = createXof();
            byte[] bArr6 = new byte[114];
            createXof.update(bArr, i, 57);
            createXof.doFinal(bArr6, 0, bArr6.length);
            byte[] bArr7 = new byte[57];
            pruneScalar(bArr6, 0, bArr7);
            implSign(createXof, bArr6, bArr7, bArr2, i2, bArr3, b, bArr4, i3, i4, bArr5, i5);
            return;
        }
        throw new IllegalArgumentException("ctx");
    }

    private static boolean implVerify(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte b, byte[] bArr4, int i3, int i4) {
        if (checkContextVar(bArr3)) {
            int i5 = i + 57;
            byte[] copyOfRange = Arrays.copyOfRange(bArr, i, i5);
            byte[] copyOfRange2 = Arrays.copyOfRange(bArr, i5, i + 114);
            if (!checkPointVar(copyOfRange) || !checkScalarVar(copyOfRange2)) {
                return false;
            }
            PointExt pointExt = new PointExt();
            if (!decodePointVar(bArr2, i2, true, pointExt)) {
                return false;
            }
            Xof createXof = createXof();
            byte[] bArr5 = new byte[114];
            dom4(createXof, b, bArr3);
            createXof.update(copyOfRange, 0, 57);
            createXof.update(bArr2, i2, 57);
            createXof.update(bArr4, i3, i4);
            createXof.doFinal(bArr5, 0, bArr5.length);
            byte[] reduceScalar = reduceScalar(bArr5);
            int[] iArr = new int[14];
            decodeScalar(copyOfRange2, 0, iArr);
            int[] iArr2 = new int[14];
            decodeScalar(reduceScalar, 0, iArr2);
            PointExt pointExt2 = new PointExt();
            scalarMultStrausVar(iArr, iArr2, pointExt, pointExt2);
            byte[] bArr6 = new byte[57];
            return encodePoint(pointExt2, bArr6, 0) != 0 && Arrays.areEqual(bArr6, copyOfRange);
        }
        throw new IllegalArgumentException("ctx");
    }

    private static void pointAdd(PointExt pointExt, PointExt pointExt2) {
        int[] create = X448Field.create();
        int[] create2 = X448Field.create();
        int[] create3 = X448Field.create();
        int[] create4 = X448Field.create();
        int[] create5 = X448Field.create();
        int[] create6 = X448Field.create();
        int[] create7 = X448Field.create();
        int[] create8 = X448Field.create();
        X448Field.mul(pointExt.f5389z, pointExt2.f5389z, create);
        X448Field.sqr(create, create2);
        X448Field.mul(pointExt.f5387x, pointExt2.f5387x, create3);
        X448Field.mul(pointExt.f5388y, pointExt2.f5388y, create4);
        X448Field.mul(create3, create4, create5);
        X448Field.mul(create5, 39081, create5);
        X448Field.add(create2, create5, create6);
        X448Field.sub(create2, create5, create7);
        X448Field.add(pointExt.f5387x, pointExt.f5388y, create2);
        X448Field.add(pointExt2.f5387x, pointExt2.f5388y, create5);
        X448Field.mul(create2, create5, create8);
        X448Field.add(create4, create3, create2);
        X448Field.sub(create4, create3, create5);
        X448Field.carry(create2);
        X448Field.sub(create8, create2, create8);
        X448Field.mul(create8, create, create8);
        X448Field.mul(create5, create, create5);
        X448Field.mul(create6, create8, pointExt2.f5387x);
        X448Field.mul(create5, create7, pointExt2.f5388y);
        X448Field.mul(create6, create7, pointExt2.f5389z);
    }

    private static void pointAddPrecomp(PointPrecomp pointPrecomp, PointExt pointExt) {
        int[] create = X448Field.create();
        int[] create2 = X448Field.create();
        int[] create3 = X448Field.create();
        int[] create4 = X448Field.create();
        int[] create5 = X448Field.create();
        int[] create6 = X448Field.create();
        int[] create7 = X448Field.create();
        X448Field.sqr(pointExt.f5389z, create);
        X448Field.mul(pointPrecomp.f5390x, pointExt.f5387x, create2);
        X448Field.mul(pointPrecomp.f5391y, pointExt.f5388y, create3);
        X448Field.mul(create2, create3, create4);
        X448Field.mul(create4, 39081, create4);
        X448Field.add(create, create4, create5);
        X448Field.sub(create, create4, create6);
        X448Field.add(pointPrecomp.f5390x, pointPrecomp.f5391y, create);
        X448Field.add(pointExt.f5387x, pointExt.f5388y, create4);
        X448Field.mul(create, create4, create7);
        X448Field.add(create3, create2, create);
        X448Field.sub(create3, create2, create4);
        X448Field.carry(create);
        X448Field.sub(create7, create, create7);
        X448Field.mul(create7, pointExt.f5389z, create7);
        X448Field.mul(create4, pointExt.f5389z, create4);
        X448Field.mul(create5, create7, pointExt.f5387x);
        X448Field.mul(create4, create6, pointExt.f5388y);
        X448Field.mul(create5, create6, pointExt.f5389z);
    }

    private static void pointAddVar(boolean z, PointExt pointExt, PointExt pointExt2) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] create = X448Field.create();
        int[] create2 = X448Field.create();
        int[] create3 = X448Field.create();
        int[] create4 = X448Field.create();
        int[] create5 = X448Field.create();
        int[] create6 = X448Field.create();
        int[] create7 = X448Field.create();
        int[] create8 = X448Field.create();
        if (z) {
            X448Field.sub(pointExt.f5388y, pointExt.f5387x, create8);
            iArr2 = create2;
            iArr3 = create5;
            iArr4 = create6;
            iArr = create7;
        } else {
            X448Field.add(pointExt.f5388y, pointExt.f5387x, create8);
            iArr3 = create2;
            iArr2 = create5;
            iArr = create6;
            iArr4 = create7;
        }
        X448Field.mul(pointExt.f5389z, pointExt2.f5389z, create);
        X448Field.sqr(create, create2);
        X448Field.mul(pointExt.f5387x, pointExt2.f5387x, create3);
        X448Field.mul(pointExt.f5388y, pointExt2.f5388y, create4);
        X448Field.mul(create3, create4, create5);
        X448Field.mul(create5, 39081, create5);
        X448Field.add(create2, create5, iArr);
        X448Field.sub(create2, create5, iArr4);
        X448Field.add(pointExt2.f5387x, pointExt2.f5388y, create5);
        X448Field.mul(create8, create5, create8);
        X448Field.add(create4, create3, iArr3);
        X448Field.sub(create4, create3, iArr2);
        X448Field.carry(iArr3);
        X448Field.sub(create8, create2, create8);
        X448Field.mul(create8, create, create8);
        X448Field.mul(create5, create, create5);
        X448Field.mul(create6, create8, pointExt2.f5387x);
        X448Field.mul(create5, create7, pointExt2.f5388y);
        X448Field.mul(create6, create7, pointExt2.f5389z);
    }

    private static PointExt pointCopy(PointExt pointExt) {
        PointExt pointExt2 = new PointExt();
        pointCopy(pointExt, pointExt2);
        return pointExt2;
    }

    private static void pointCopy(PointExt pointExt, PointExt pointExt2) {
        X448Field.copy(pointExt.f5387x, 0, pointExt2.f5387x, 0);
        X448Field.copy(pointExt.f5388y, 0, pointExt2.f5388y, 0);
        X448Field.copy(pointExt.f5389z, 0, pointExt2.f5389z, 0);
    }

    private static void pointDouble(PointExt pointExt) {
        int[] create = X448Field.create();
        int[] create2 = X448Field.create();
        int[] create3 = X448Field.create();
        int[] create4 = X448Field.create();
        int[] create5 = X448Field.create();
        int[] create6 = X448Field.create();
        X448Field.add(pointExt.f5387x, pointExt.f5388y, create);
        X448Field.sqr(create, create);
        X448Field.sqr(pointExt.f5387x, create2);
        X448Field.sqr(pointExt.f5388y, create3);
        X448Field.add(create2, create3, create4);
        X448Field.carry(create4);
        X448Field.sqr(pointExt.f5389z, create5);
        X448Field.add(create5, create5, create5);
        X448Field.carry(create5);
        X448Field.sub(create4, create5, create6);
        X448Field.sub(create, create4, create);
        X448Field.sub(create2, create3, create2);
        X448Field.mul(create, create6, pointExt.f5387x);
        X448Field.mul(create4, create2, pointExt.f5388y);
        X448Field.mul(create4, create6, pointExt.f5389z);
    }

    private static void pointExtendXY(PointExt pointExt) {
        X448Field.one(pointExt.f5389z);
    }

    private static void pointLookup(int i, int i2, PointPrecomp pointPrecomp) {
        int i3 = i * 16 * 2 * 16;
        for (int i4 = 0; i4 < 16; i4++) {
            int i5 = ((i4 ^ i2) - 1) >> 31;
            X448Field.cmov(i5, precompBase, i3, pointPrecomp.f5390x, 0);
            int i6 = i3 + 16;
            X448Field.cmov(i5, precompBase, i6, pointPrecomp.f5391y, 0);
            i3 = i6 + 16;
        }
    }

    private static void pointLookup(int[] iArr, int i, int[] iArr2, PointExt pointExt) {
        int window4 = getWindow4(iArr, i);
        int i2 = (window4 >>> 3) ^ 1;
        int i3 = (window4 ^ (-i2)) & 7;
        int i4 = 0;
        for (int i5 = 0; i5 < 8; i5++) {
            int i6 = ((i5 ^ i3) - 1) >> 31;
            X448Field.cmov(i6, iArr2, i4, pointExt.f5387x, 0);
            int i7 = i4 + 16;
            X448Field.cmov(i6, iArr2, i7, pointExt.f5388y, 0);
            int i8 = i7 + 16;
            X448Field.cmov(i6, iArr2, i8, pointExt.f5389z, 0);
            i4 = i8 + 16;
        }
        X448Field.cnegate(i2, pointExt.f5387x);
    }

    private static int[] pointPrecompute(PointExt pointExt, int i) {
        PointExt pointCopy = pointCopy(pointExt);
        PointExt pointCopy2 = pointCopy(pointCopy);
        pointDouble(pointCopy2);
        int[] createTable = X448Field.createTable(i * 3);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            X448Field.copy(pointCopy.f5387x, 0, createTable, i2);
            int i4 = i2 + 16;
            X448Field.copy(pointCopy.f5388y, 0, createTable, i4);
            int i5 = i4 + 16;
            X448Field.copy(pointCopy.f5389z, 0, createTable, i5);
            i2 = i5 + 16;
            i3++;
            if (i3 == i) {
                return createTable;
            }
            pointAdd(pointCopy2, pointCopy);
        }
    }

    private static PointExt[] pointPrecomputeVar(PointExt pointExt, int i) {
        PointExt pointCopy = pointCopy(pointExt);
        pointDouble(pointCopy);
        PointExt[] pointExtArr = new PointExt[i];
        pointExtArr[0] = pointCopy(pointExt);
        for (int i2 = 1; i2 < i; i2++) {
            pointExtArr[i2] = pointCopy(pointExtArr[i2 - 1]);
            pointAddVar(false, pointCopy, pointExtArr[i2]);
        }
        return pointExtArr;
    }

    private static void pointSetNeutral(PointExt pointExt) {
        X448Field.zero(pointExt.f5387x);
        X448Field.one(pointExt.f5388y);
        X448Field.one(pointExt.f5389z);
    }

    public static void precompute() {
        synchronized (precompLock) {
            if (precompBase == null) {
                PointExt pointExt = new PointExt();
                X448Field.copy(B_x, 0, pointExt.f5387x, 0);
                X448Field.copy(B_y, 0, pointExt.f5388y, 0);
                pointExtendXY(pointExt);
                precompBaseTable = pointPrecomputeVar(pointExt, 32);
                precompBase = X448Field.createTable(TbsListener.ErrorCode.STARTDOWNLOAD_1);
                int i = 0;
                int i2 = 0;
                while (i < 5) {
                    PointExt[] pointExtArr = new PointExt[5];
                    PointExt pointExt2 = new PointExt();
                    pointSetNeutral(pointExt2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= 5) {
                            break;
                        }
                        pointAddVar(true, pointExt, pointExt2);
                        pointDouble(pointExt);
                        pointExtArr[i3] = pointCopy(pointExt);
                        if (i + i3 != 8) {
                            for (int i4 = 1; i4 < 18; i4++) {
                                pointDouble(pointExt);
                            }
                        }
                        i3++;
                    }
                    PointExt[] pointExtArr2 = new PointExt[16];
                    pointExtArr2[0] = pointExt2;
                    int i5 = 0;
                    int i6 = 1;
                    while (i5 < 4) {
                        int i7 = 1 << i5;
                        int i8 = i6;
                        int i9 = 0;
                        while (i9 < i7) {
                            pointExtArr2[i8] = pointCopy(pointExtArr2[i8 - i7]);
                            pointAddVar(false, pointExtArr[i5], pointExtArr2[i8]);
                            i9++;
                            i8++;
                        }
                        i5++;
                        i6 = i8;
                    }
                    int[] createTable = X448Field.createTable(16);
                    int[] create = X448Field.create();
                    X448Field.copy(pointExtArr2[0].f5389z, 0, create, 0);
                    X448Field.copy(create, 0, createTable, 0);
                    int i10 = 0;
                    while (true) {
                        i10++;
                        if (i10 >= 16) {
                            break;
                        }
                        X448Field.mul(create, pointExtArr2[i10].f5389z, create);
                        X448Field.copy(create, 0, createTable, i10 * 16);
                    }
                    X448Field.invVar(create, create);
                    int i11 = i10 - 1;
                    int[] create2 = X448Field.create();
                    while (i11 > 0) {
                        int i12 = i11 - 1;
                        X448Field.copy(createTable, i12 * 16, create2, 0);
                        X448Field.mul(create2, create, create2);
                        X448Field.copy(create2, 0, createTable, i11 * 16);
                        X448Field.mul(create, pointExtArr2[i11].f5389z, create);
                        i11 = i12;
                    }
                    X448Field.copy(create, 0, createTable, 0);
                    int i13 = i2;
                    for (int i14 = 0; i14 < 16; i14++) {
                        PointExt pointExt3 = pointExtArr2[i14];
                        X448Field.copy(createTable, i14 * 16, pointExt3.f5389z, 0);
                        X448Field.mul(pointExt3.f5387x, pointExt3.f5389z, pointExt3.f5387x);
                        X448Field.mul(pointExt3.f5388y, pointExt3.f5389z, pointExt3.f5388y);
                        X448Field.copy(pointExt3.f5387x, 0, precompBase, i13);
                        int i15 = i13 + 16;
                        X448Field.copy(pointExt3.f5388y, 0, precompBase, i15);
                        i13 = i15 + 16;
                    }
                    i++;
                    i2 = i13;
                }
            }
        }
    }

    private static void pruneScalar(byte[] bArr, int i, byte[] bArr2) {
        System.arraycopy(bArr, i, bArr2, 0, 56);
        bArr2[0] = (byte) (bArr2[0] & 252);
        bArr2[55] = (byte) (bArr2[55] | ByteCompanionObject.MIN_VALUE);
        bArr2[56] = 0;
    }

    private static byte[] reduceScalar(byte[] bArr) {
        long decode32 = decode32(bArr, 7) & 4294967295L;
        long decode24 = (decode24(bArr, 11) << 4) & 4294967295L;
        long decode322 = decode32(bArr, 14) & 4294967295L;
        long decode242 = (decode24(bArr, 18) << 4) & 4294967295L;
        long decode323 = decode32(bArr, 21) & 4294967295L;
        long decode243 = (decode24(bArr, 25) << 4) & 4294967295L;
        long decode324 = decode32(bArr, 28) & 4294967295L;
        long decode244 = (decode24(bArr, 32) << 4) & 4294967295L;
        long decode325 = decode32(bArr, 35) & 4294967295L;
        long decode245 = (decode24(bArr, 39) << 4) & 4294967295L;
        long decode326 = decode32(bArr, 42) & 4294967295L;
        long decode246 = (decode24(bArr, 46) << 4) & 4294967295L;
        long decode327 = decode32(bArr, 49) & 4294967295L;
        long decode247 = (decode24(bArr, 53) << 4) & 4294967295L;
        long decode248 = (decode24(bArr, 74) << 4) & 4294967295L;
        long decode328 = decode32(bArr, 77) & 4294967295L;
        long decode249 = (decode24(bArr, 81) << 4) & 4294967295L;
        long decode329 = decode32(bArr, 84) & 4294967295L;
        long decode2410 = (decode24(bArr, 88) << 4) & 4294967295L;
        long decode3210 = decode32(bArr, 91) & 4294967295L;
        long decode2411 = (decode24(bArr, 95) << 4) & 4294967295L;
        long decode3211 = decode32(bArr, 98) & 4294967295L;
        long decode2412 = (decode24(bArr, 102) << 4) & 4294967295L;
        long decode3212 = decode32(bArr, 105) & 4294967295L;
        long decode2413 = (decode24(bArr, 109) << 4) & 4294967295L;
        long decode16 = 4294967295L & decode16(bArr, 112);
        long j = decode2413 + (decode3212 >>> 28);
        long j2 = decode3212 & M28L;
        long decode3213 = (decode32(bArr, 56) & 4294967295L) + (decode16 * 43969588) + (j * 30366549);
        long decode2414 = ((decode24(bArr, 60) << 4) & 4294967295L) + (decode16 * 30366549) + (j * 163752818);
        long decode3214 = (decode32(bArr, 63) & 4294967295L) + (decode16 * 163752818) + (j * 258169998);
        long decode2415 = ((decode24(bArr, 67) << 4) & 4294967295L) + (decode16 * 258169998) + (j * 96434764);
        long j3 = decode328 + (decode16 * 149865618) + (j * 550336261);
        long j4 = decode327 + (j2 * 43969588);
        long j5 = decode2412 + (decode3211 >>> 28);
        long j6 = decode3211 & M28L;
        long decode3215 = (decode32(bArr, 70) & 4294967295L) + (decode16 * 96434764) + (j * 227822194) + (j2 * 149865618) + (j5 * 550336261);
        long j7 = decode326 + (j6 * 43969588);
        long j8 = decode2411 + (decode3210 >>> 28);
        long j9 = decode3210 & M28L;
        long j10 = decode3214 + (j2 * 96434764) + (j5 * 227822194) + (j6 * 149865618) + (j8 * 550336261);
        long j11 = decode325 + (j9 * 43969588);
        long j12 = decode2414 + (j2 * 258169998) + (j5 * 96434764) + (j6 * 227822194) + (j8 * 149865618) + (j9 * 550336261);
        long j13 = decode2410 + (decode329 >>> 28);
        long j14 = decode329 & M28L;
        long j15 = decode248 + (decode16 * 227822194) + (j * 149865618) + (j2 * 550336261) + (decode3215 >>> 28);
        long j16 = decode3215 & M28L;
        long j17 = j3 + (j15 >>> 28);
        long j18 = j15 & M28L;
        long j19 = decode249 + (decode16 * 550336261) + (j17 >>> 28);
        long j20 = j17 & M28L;
        long j21 = j14 + (j19 >>> 28);
        long j22 = j19 & M28L;
        long j23 = j4 + (j5 * 30366549) + (j6 * 163752818) + (j8 * 258169998) + (j9 * 96434764) + (j13 * 227822194) + (j21 * 149865618) + (j22 * 550336261);
        long j24 = decode323 + (j20 * 43969588);
        long j25 = j10 + (j12 >>> 28);
        long j26 = j12 & M28L;
        long j27 = decode2415 + (j2 * 227822194) + (j5 * 149865618) + (j6 * 550336261) + (j25 >>> 28);
        long j28 = j25 & M28L;
        long j29 = j16 + (j27 >>> 28);
        long j30 = j27 & M28L;
        long j31 = j18 + (j29 >>> 28);
        long j32 = j29 & M28L;
        long j33 = decode245 + (j8 * 43969588) + (j9 * 30366549) + (j13 * 163752818) + (j21 * 258169998) + (j22 * 96434764) + (j20 * 227822194) + (j31 * 149865618) + (j32 * 550336261);
        long j34 = decode322 + (j32 * 43969588) + (j30 * 30366549);
        long j35 = decode242 + (j31 * 43969588) + (j32 * 30366549) + (j30 * 163752818);
        long j36 = j24 + (j31 * 30366549) + (j32 * 163752818) + (j30 * 258169998);
        long j37 = decode243 + (j22 * 43969588) + (j20 * 30366549) + (j31 * 163752818) + (j32 * 258169998) + (j30 * 96434764);
        long j38 = decode324 + (j21 * 43969588) + (j22 * 30366549) + (j20 * 163752818) + (j31 * 258169998) + (j32 * 96434764) + (j30 * 227822194);
        long j39 = decode244 + (j13 * 43969588) + (j21 * 30366549) + (j22 * 163752818) + (j20 * 258169998) + (j31 * 96434764) + (j32 * 227822194) + (j30 * 149865618);
        long j40 = j11 + (j13 * 30366549) + (j21 * 163752818) + (j22 * 258169998) + (j20 * 96434764) + (j31 * 227822194) + (j32 * 149865618) + (j30 * 550336261);
        long j41 = decode247 + (j * 43969588) + (j2 * 30366549) + (j5 * 163752818) + (j6 * 258169998) + (j8 * 96434764) + (j9 * 227822194) + (j13 * 149865618) + (j21 * 550336261) + (j23 >>> 28);
        long j42 = j23 & M28L;
        long j43 = decode3213 + (j2 * 163752818) + (j5 * 258169998) + (j6 * 96434764) + (j8 * 227822194) + (j9 * 149865618) + (j13 * 550336261) + (j41 >>> 28);
        long j44 = j41 & M28L;
        long j45 = j26 + (j43 >>> 28);
        long j46 = j43 & M28L;
        long j47 = j28 + (j45 >>> 28);
        long j48 = j45 & M28L;
        long j49 = decode32 + (j47 * 43969588);
        long j50 = decode24 + (j30 * 43969588) + (j47 * 30366549);
        long decode2416 = ((decode24(bArr, 4) << 4) & 4294967295L) + (43969588 * j48);
        long j51 = j44 & M26L;
        long j52 = (j46 * 4) + (j44 >>> 26) + 1;
        long decode3216 = (decode32(bArr, 0) & 4294967295L) + (78101261 * j52);
        long j53 = j34 + (j47 * 163752818) + (258169998 * j48) + (158326419 * j52);
        long j54 = j35 + (j47 * 258169998) + (96434764 * j48) + (191173276 * j52);
        long j55 = j36 + (j47 * 96434764) + (227822194 * j48) + (104575268 * j52);
        long j56 = j37 + (j47 * 227822194) + (149865618 * j48) + (j52 * 137584065);
        long j57 = decode2416 + (141809365 * j52) + (decode3216 >>> 28);
        long j58 = decode3216 & M28L;
        long j59 = j49 + (30366549 * j48) + (175155932 * j52) + (j57 >>> 28);
        long j60 = j57 & M28L;
        long j61 = j50 + (163752818 * j48) + (64542499 * j52) + (j59 >>> 28);
        long j62 = j59 & M28L;
        long j63 = j53 + (j61 >>> 28);
        long j64 = j61 & M28L;
        long j65 = j54 + (j63 >>> 28);
        long j66 = j63 & M28L;
        long j67 = j55 + (j65 >>> 28);
        long j68 = j65 & M28L;
        long j69 = j56 + (j67 >>> 28);
        long j70 = j67 & M28L;
        long j71 = j38 + (j47 * 149865618) + (j48 * 550336261) + (j69 >>> 28);
        long j72 = j69 & M28L;
        long j73 = j39 + (j47 * 550336261) + (j71 >>> 28);
        long j74 = j71 & M28L;
        long j75 = j40 + (j73 >>> 28);
        long j76 = j73 & M28L;
        long j77 = j33 + (j75 >>> 28);
        long j78 = j75 & M28L;
        long j79 = j7 + (j8 * 30366549) + (j9 * 163752818) + (j13 * 258169998) + (j21 * 96434764) + (j22 * 227822194) + (j20 * 149865618) + (j31 * 550336261) + (j77 >>> 28);
        long j80 = j77 & M28L;
        long j81 = decode246 + (j5 * 43969588) + (j6 * 30366549) + (j8 * 163752818) + (j9 * 258169998) + (j13 * 96434764) + (j21 * 227822194) + (j22 * 149865618) + (j20 * 550336261) + (j79 >>> 28);
        long j82 = j79 & M28L;
        long j83 = j42 + (j81 >>> 28);
        long j84 = j81 & M28L;
        long j85 = j51 + (j83 >>> 28);
        long j86 = j83 & M28L;
        long j87 = j85 >>> 26;
        long j88 = j85 & M26L;
        long j89 = j87 - 1;
        long j90 = j58 - (j89 & 78101261);
        long j91 = (j60 - (j89 & 141809365)) + (j90 >> 28);
        long j92 = j90 & M28L;
        long j93 = (j62 - (j89 & 175155932)) + (j91 >> 28);
        long j94 = j91 & M28L;
        long j95 = (j64 - (j89 & 64542499)) + (j93 >> 28);
        long j96 = j93 & M28L;
        long j97 = (j66 - (j89 & 158326419)) + (j95 >> 28);
        long j98 = j95 & M28L;
        long j99 = (j68 - (j89 & 191173276)) + (j97 >> 28);
        long j100 = j97 & M28L;
        long j101 = (j70 - (j89 & 104575268)) + (j99 >> 28);
        long j102 = j99 & M28L;
        long j103 = (j72 - (j89 & 137584065)) + (j101 >> 28);
        long j104 = j101 & M28L;
        long j105 = j74 + (j103 >> 28);
        long j106 = j103 & M28L;
        long j107 = j76 + (j105 >> 28);
        long j108 = j105 & M28L;
        long j109 = j78 + (j107 >> 28);
        long j110 = j107 & M28L;
        long j111 = j80 + (j109 >> 28);
        long j112 = j109 & M28L;
        long j113 = j82 + (j111 >> 28);
        long j114 = j111 & M28L;
        long j115 = j84 + (j113 >> 28);
        long j116 = j113 & M28L;
        long j117 = j86 + (j115 >> 28);
        long j118 = j115 & M28L;
        long j119 = j117 & M28L;
        byte[] bArr2 = new byte[57];
        encode56((j94 << 28) | j92, bArr2, 0);
        encode56((j98 << 28) | j96, bArr2, 7);
        encode56(j100 | (j102 << 28), bArr2, 14);
        encode56(j104 | (j106 << 28), bArr2, 21);
        encode56(j108 | (j110 << 28), bArr2, 28);
        encode56(j112 | (j114 << 28), bArr2, 35);
        encode56(j116 | (j118 << 28), bArr2, 42);
        encode56(((j88 + (j117 >> 28)) << 28) | j119, bArr2, 49);
        return bArr2;
    }

    private static void scalarMult(byte[] bArr, PointExt pointExt, PointExt pointExt2) {
        int[] iArr = new int[14];
        decodeScalar(bArr, 0, iArr);
        Nat.shiftDownBits(14, iArr, 2, 0);
        Nat.cadd(14, (iArr[0] ^ (-1)) & 1, iArr, f5385L, iArr);
        Nat.shiftDownBit(14, iArr, 1);
        int[] pointPrecompute = pointPrecompute(pointExt, 8);
        PointExt pointExt3 = new PointExt();
        pointLookup(iArr, 111, pointPrecompute, pointExt2);
        for (int i = 110; i >= 0; i--) {
            for (int i2 = 0; i2 < 4; i2++) {
                pointDouble(pointExt2);
            }
            pointLookup(iArr, i, pointPrecompute, pointExt3);
            pointAdd(pointExt3, pointExt2);
        }
        for (int i3 = 0; i3 < 2; i3++) {
            pointDouble(pointExt2);
        }
    }

    private static void scalarMultBase(byte[] bArr, PointExt pointExt) {
        precompute();
        int[] iArr = new int[15];
        decodeScalar(bArr, 0, iArr);
        iArr[14] = Nat.cadd(14, (iArr[0] ^ (-1)) & 1, iArr, f5385L, iArr) + 4;
        Nat.shiftDownBit(iArr.length, iArr, 0);
        PointPrecomp pointPrecomp = new PointPrecomp();
        pointSetNeutral(pointExt);
        int i = 17;
        while (true) {
            int i2 = i;
            int i3 = 0;
            while (i3 < 5) {
                int i4 = i2;
                int i5 = 0;
                for (int i6 = 0; i6 < 5; i6++) {
                    i5 = (i5 & ((1 << i6) ^ (-1))) ^ ((iArr[i4 >>> 5] >>> (i4 & 31)) << i6);
                    i4 += 18;
                }
                int i7 = (i5 >>> 4) & 1;
                pointLookup(i3, ((-i7) ^ i5) & 15, pointPrecomp);
                X448Field.cnegate(i7, pointPrecomp.f5390x);
                pointAddPrecomp(pointPrecomp, pointExt);
                i3++;
                i2 = i4;
            }
            i--;
            if (i >= 0) {
                pointDouble(pointExt);
            } else {
                return;
            }
        }
    }

    private static void scalarMultBaseEncoded(byte[] bArr, byte[] bArr2, int i) {
        PointExt pointExt = new PointExt();
        scalarMultBase(bArr, pointExt);
        if (encodePoint(pointExt, bArr2, i) == 0) {
            throw new IllegalStateException();
        }
    }

    public static void scalarMultBaseXY(X448.Friend friend, byte[] bArr, int i, int[] iArr, int[] iArr2) {
        if (friend != null) {
            byte[] bArr2 = new byte[57];
            pruneScalar(bArr, i, bArr2);
            PointExt pointExt = new PointExt();
            scalarMultBase(bArr2, pointExt);
            if (checkPoint(pointExt.f5387x, pointExt.f5388y, pointExt.f5389z) != 0) {
                X448Field.copy(pointExt.f5387x, 0, iArr, 0);
                X448Field.copy(pointExt.f5388y, 0, iArr2, 0);
                return;
            }
            throw new IllegalStateException();
        }
        throw new NullPointerException("This method is only for use by X448");
    }

    private static void scalarMultStrausVar(int[] iArr, int[] iArr2, PointExt pointExt, PointExt pointExt2) {
        precompute();
        byte[] wnafVar = getWnafVar(iArr, 7);
        byte[] wnafVar2 = getWnafVar(iArr2, 5);
        PointExt[] pointPrecomputeVar = pointPrecomputeVar(pointExt, 8);
        pointSetNeutral(pointExt2);
        int i = 446;
        while (true) {
            byte b = wnafVar[i];
            boolean z = false;
            if (b != 0) {
                int i2 = b >> 31;
                pointAddVar(i2 != 0, precompBaseTable[(b ^ i2) >>> 1], pointExt2);
            }
            byte b2 = wnafVar2[i];
            if (b2 != 0) {
                int i3 = b2 >> 31;
                int i4 = (b2 ^ i3) >>> 1;
                if (i3 != 0) {
                    z = true;
                }
                pointAddVar(z, pointPrecomputeVar[i4], pointExt2);
            }
            i--;
            if (i >= 0) {
                pointDouble(pointExt2);
            } else {
                return;
            }
        }
    }

    public static void sign(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, int i4, byte[] bArr5, int i5) {
        implSign(bArr, i, bArr2, i2, bArr3, (byte) 0, bArr4, i3, i4, bArr5, i5);
    }

    public static void sign(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, int i2, int i3, byte[] bArr4, int i4) {
        implSign(bArr, i, bArr2, (byte) 0, bArr3, i2, i3, bArr4, i4);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, Xof xof, byte[] bArr4, int i3) {
        byte[] bArr5 = new byte[64];
        if (64 == xof.doFinal(bArr5, 0, 64)) {
            implSign(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr5, 0, bArr5.length, bArr4, i3);
            return;
        }
        throw new IllegalArgumentException("ph");
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, byte[] bArr5, int i4) {
        implSign(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr4, i3, 64, bArr5, i4);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, Xof xof, byte[] bArr3, int i2) {
        byte[] bArr4 = new byte[64];
        if (64 == xof.doFinal(bArr4, 0, 64)) {
            implSign(bArr, i, bArr2, (byte) 1, bArr4, 0, bArr4.length, bArr3, i2);
            return;
        }
        throw new IllegalArgumentException("ph");
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, int i2, byte[] bArr4, int i3) {
        implSign(bArr, i, bArr2, (byte) 1, bArr3, i2, 64, bArr4, i3);
    }

    public static boolean verify(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, int i4) {
        return implVerify(bArr, i, bArr2, i2, bArr3, (byte) 0, bArr4, i3, i4);
    }

    public static boolean verifyPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, Xof xof) {
        byte[] bArr4 = new byte[64];
        if (64 == xof.doFinal(bArr4, 0, 64)) {
            return implVerify(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr4, 0, bArr4.length);
        }
        throw new IllegalArgumentException("ph");
    }

    public static boolean verifyPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3) {
        return implVerify(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr4, i3, 64);
    }
}
