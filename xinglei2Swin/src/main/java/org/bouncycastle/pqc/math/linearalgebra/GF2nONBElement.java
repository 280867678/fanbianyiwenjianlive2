package org.bouncycastle.pqc.math.linearalgebra;

import android.support.v4.media.session.PlaybackStateCompat;
import com.danikula.videocache.file.strategy.StorageCacheManager;
import com.slzhibo.library.utils.ConstantUtils;
import java.math.BigInteger;
import java.security.SecureRandom;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.util.Arrays;

public class GF2nONBElement extends GF2nElement {
    private static final int MAXLONG = 64;
    private static final long[] mBitmask = new long[]{1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384, 32768, 65536, 131072, PlaybackStateCompat.ACTION_SET_REPEAT_MODE, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED, 1048576, 2097152, 4194304, 8388608, 16777216, 33554432, 67108864, 134217728, 268435456, 536870912, 1073741824, 2147483648L, 4294967296L, 8589934592L, 17179869184L, 34359738368L, 68719476736L, 137438953472L, 274877906944L, 549755813888L, StorageCacheManager.MEM_UNIT_MAX_M, 2199023255552L, 4398046511104L, 8796093022208L, 17592186044416L, 35184372088832L, 70368744177664L, 140737488355328L, 281474976710656L, 562949953421312L, 1125899906842624L, 2251799813685248L, 4503599627370496L, 9007199254740992L, 18014398509481984L, 36028797018963968L, 72057594037927936L, 144115188075855872L, 288230376151711744L, 576460752303423488L, LockFreeTaskQueueCore.FROZEN_MASK, LockFreeTaskQueueCore.CLOSED_MASK, 4611686018427387904L, Long.MIN_VALUE};
    private static final int[] mIBY64 = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5};
    private static final long[] mMaxmask = new long[]{1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, WebSocketProtocol.PAYLOAD_SHORT_MAX, 131071, 262143, 524287, 1048575, TarConstants.MAXID, 4194303, 8388607, 16777215, 33554431, 67108863, 134217727, 268435455, 536870911, LockFreeTaskQueueCore.HEAD_MASK, 2147483647L, BodyPartID.bodyIdMax, TarConstants.MAXSIZE, 17179869183L, 34359738367L, 68719476735L, 137438953471L, 274877906943L, 549755813887L, 1099511627775L, 2199023255551L, 4398046511103L, 8796093022207L, 17592186044415L, 35184372088831L, 70368744177663L, 140737488355327L, 281474976710655L, 562949953421311L, 1125899906842623L, 2251799813685247L, 4503599627370495L, 9007199254740991L, 18014398509481983L, 36028797018963967L, 72057594037927935L, 144115188075855871L, 288230376151711743L, 576460752303423487L, 1152921504606846975L, 2305843009213693951L, 4611686018427387903L, Long.MAX_VALUE, -1};
    private int mBit;
    private int mLength;
    private long[] mPol;

    public GF2nONBElement(GF2nONBElement gF2nONBElement) {
        this.mField = gF2nONBElement.mField;
        this.mDegree = this.mField.getDegree();
        this.mLength = ((GF2nONBField) this.mField).getONBLength();
        this.mBit = ((GF2nONBField) this.mField).getONBBit();
        this.mPol = new long[this.mLength];
        assign(gF2nONBElement.getElement());
    }

    public GF2nONBElement(GF2nONBField gF2nONBField, BigInteger bigInteger) {
        this.mField = gF2nONBField;
        this.mDegree = this.mField.getDegree();
        this.mLength = gF2nONBField.getONBLength();
        this.mBit = gF2nONBField.getONBBit();
        this.mPol = new long[this.mLength];
        assign(bigInteger);
    }

    public GF2nONBElement(GF2nONBField gF2nONBField, SecureRandom secureRandom) {
        this.mField = gF2nONBField;
        this.mDegree = this.mField.getDegree();
        this.mLength = gF2nONBField.getONBLength();
        this.mBit = gF2nONBField.getONBBit();
        int i = this.mLength;
        this.mPol = new long[i];
        int i2 = 0;
        if (i > 1) {
            while (i2 < this.mLength - 1) {
                this.mPol[i2] = secureRandom.nextLong();
                i2++;
            }
            this.mPol[this.mLength - 1] = secureRandom.nextLong() >>> (64 - this.mBit);
            return;
        }
        this.mPol[0] = secureRandom.nextLong();
        long[] jArr = this.mPol;
        jArr[0] = jArr[0] >>> (64 - this.mBit);
    }

    public GF2nONBElement(GF2nONBField gF2nONBField, byte[] bArr) {
        this.mField = gF2nONBField;
        this.mDegree = this.mField.getDegree();
        this.mLength = gF2nONBField.getONBLength();
        this.mBit = gF2nONBField.getONBBit();
        this.mPol = new long[this.mLength];
        assign(bArr);
    }

    private GF2nONBElement(GF2nONBField gF2nONBField, long[] jArr) {
        this.mField = gF2nONBField;
        this.mDegree = this.mField.getDegree();
        this.mLength = gF2nONBField.getONBLength();
        this.mBit = gF2nONBField.getONBBit();
        this.mPol = jArr;
    }

    public static GF2nONBElement ONE(GF2nONBField gF2nONBField) {
        int oNBLength = gF2nONBField.getONBLength();
        long[] jArr = new long[oNBLength];
        int i = 0;
        while (true) {
            int i2 = oNBLength - 1;
            if (i < i2) {
                jArr[i] = -1;
                i++;
            } else {
                jArr[i2] = mMaxmask[gF2nONBField.getONBBit() - 1];
                return new GF2nONBElement(gF2nONBField, jArr);
            }
        }
    }

    public static GF2nONBElement ZERO(GF2nONBField gF2nONBField) {
        return new GF2nONBElement(gF2nONBField, new long[gF2nONBField.getONBLength()]);
    }

    private void assign(BigInteger bigInteger) {
        assign(bigInteger.toByteArray());
    }

    private void assign(byte[] bArr) {
        this.mPol = new long[this.mLength];
        for (int i = 0; i < bArr.length; i++) {
            long[] jArr = this.mPol;
            int i2 = i >>> 3;
            jArr[i2] = jArr[i2] | ((((long) bArr[(bArr.length - 1) - i]) & 255) << ((i & 7) << 3));
        }
    }

    private void assign(long[] jArr) {
        System.arraycopy(jArr, 0, this.mPol, 0, this.mLength);
    }

    private long[] getElement() {
        Object obj = this.mPol;
        Object obj2 = new long[obj.length];
        System.arraycopy(obj, 0, obj2, 0, obj.length);
        return obj2;
    }

    private long[] getElementReverseOrder() {
        long[] jArr = new long[this.mPol.length];
        int i = 0;
        while (true) {
            int i2 = this.mDegree;
            if (i >= i2) {
                return jArr;
            }
            if (testBit((i2 - i) - 1)) {
                i2 = i >>> 6;
                jArr[i2] = jArr[i2] | mBitmask[i & 63];
            }
            i++;
        }
    }

    public GFElement add(GFElement gFElement) throws RuntimeException {
        GFElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.addToThis(gFElement);
        return gF2nONBElement;
    }

    public void addToThis(GFElement gFElement) throws RuntimeException {
        if (gFElement instanceof GF2nONBElement) {
            GF2nONBElement gF2nONBElement = (GF2nONBElement) gFElement;
            if (this.mField.equals(gF2nONBElement.mField)) {
                for (int i = 0; i < this.mLength; i++) {
                    long[] jArr = this.mPol;
                    jArr[i] = jArr[i] ^ gF2nONBElement.mPol[i];
                }
                return;
            }
            throw new RuntimeException();
        }
        throw new RuntimeException();
    }

    void assignOne() {
        int i = 0;
        while (true) {
            int i2 = this.mLength;
            if (i < i2 - 1) {
                this.mPol[i] = -1;
                i++;
            } else {
                this.mPol[i2 - 1] = mMaxmask[this.mBit - 1];
                return;
            }
        }
    }

    void assignZero() {
        this.mPol = new long[this.mLength];
    }

    public Object clone() {
        return new GF2nONBElement(this);
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (obj instanceof GF2nONBElement) {
                GF2nONBElement gF2nONBElement = (GF2nONBElement) obj;
                for (int i = 0; i < this.mLength; i++) {
                    if (this.mPol[i] != gF2nONBElement.mPol[i]) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.mPol);
    }

    public GF2nElement increase() {
        GF2nElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.increaseThis();
        return gF2nONBElement;
    }

    public void increaseThis() {
        addToThis(ONE((GF2nONBField) this.mField));
    }

    public GFElement invert() throws ArithmeticException {
        GFElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.invertThis();
        return gF2nONBElement;
    }

    public void invertThis() throws ArithmeticException {
        if (isZero()) {
            throw new ArithmeticException();
        }
        int i = 31;
        Object obj = null;
        while (obj == null && i >= 0) {
            if ((((long) (this.mDegree - 1)) & mBitmask[i]) != 0) {
                obj = 1;
            }
            i--;
        }
        i++;
        ZERO((GF2nONBField) this.mField);
        obj = new GF2nONBElement(this);
        int i2 = 1;
        for (i--; i >= 0; i--) {
            GF2nElement gF2nElement = (GF2nElement) obj.clone();
            for (int i3 = 1; i3 <= i2; i3++) {
                gF2nElement.squareThis();
            }
            obj.multiplyThisBy(gF2nElement);
            i2 <<= 1;
            if ((((long) (this.mDegree - 1)) & mBitmask[i]) != 0) {
                obj.squareThis();
                obj.multiplyThisBy(this);
                i2++;
            }
        }
        obj.squareThis();
    }

    public boolean isOne() {
        boolean z = true;
        for (int i = 0; i < this.mLength - 1 && z; i++) {
            z = z && (this.mPol[i] & -1) == -1;
        }
        if (!z) {
            return z;
        }
        if (z) {
            long j = this.mPol[this.mLength - 1];
            long[] jArr = mMaxmask;
            int i2 = this.mBit;
            if ((j & jArr[i2 - 1]) == jArr[i2 - 1]) {
                return true;
            }
        }
        return false;
    }

    public boolean isZero() {
        boolean z = true;
        for (int i = 0; i < this.mLength && z; i++) {
            z = z && (this.mPol[i] & -1) == 0;
        }
        return z;
    }

    public GFElement multiply(GFElement gFElement) throws RuntimeException {
        GFElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.multiplyThisBy(gFElement);
        return gF2nONBElement;
    }

    public void multiplyThisBy(GFElement gFElement) throws RuntimeException {
        GF2nElement gF2nElement = this;
        GFElement gFElement2 = gFElement;
        if (gFElement2 instanceof GF2nONBElement) {
            GF2nONBElement gF2nONBElement = (GF2nONBElement) gFElement2;
            if (!gF2nElement.mField.equals(gF2nONBElement.mField)) {
                throw new RuntimeException();
            } else if (equals(gFElement)) {
                squareThis();
                return;
            } else {
                long[] jArr = gF2nElement.mPol;
                long[] jArr2 = gF2nONBElement.mPol;
                int i = gF2nElement.mLength;
                long[] jArr3 = new long[i];
                int[][] iArr = ((GF2nONBField) gF2nElement.mField).mMult;
                i--;
                int i2 = gF2nElement.mBit - 1;
                long[] jArr4 = mBitmask;
                long j = jArr4[63];
                long j2 = jArr4[i2];
                int i3 = 0;
                for (int i4 = 0; i4 < gF2nElement.mDegree; i4++) {
                    int i5;
                    int i6 = 0;
                    int i7 = 0;
                    while (i6 < gF2nElement.mDegree) {
                        int[] iArr2 = mIBY64;
                        int i8 = iArr2[i6];
                        int i9 = i6 & 63;
                        i5 = iArr2[iArr[i6][i3]];
                        int i10 = iArr[i6][i3] & 63;
                        long j3 = jArr[i8];
                        long[] jArr5 = mBitmask;
                        if ((j3 & jArr5[i9]) != 0) {
                            if ((jArr2[i5] & jArr5[i10]) != 0) {
                                i7 ^= 1;
                            }
                            if (iArr[i6][1] != -1) {
                                if ((jArr2[mIBY64[iArr[i6][1]]] & mBitmask[iArr[i6][1] & 63]) != 0) {
                                    i7 ^= 1;
                                }
                            }
                        }
                        i6++;
                        i3 = 0;
                    }
                    i5 = mIBY64[i4];
                    i3 = i4 & 63;
                    if (i7 != 0) {
                        jArr3[i5] = jArr3[i5] ^ mBitmask[i3];
                    }
                    Object obj;
                    if (gF2nElement.mLength > 1) {
                        i3 = i - 1;
                        Object obj2 = (jArr[i] & 1) == 1 ? 1 : null;
                        i5 = i3;
                        while (i5 >= 0) {
                            Object obj3 = (jArr[i5] & 1) != 0 ? 1 : null;
                            jArr[i5] = jArr[i5] >>> 1;
                            if (obj2 != null) {
                                jArr[i5] = jArr[i5] ^ j;
                            }
                            i5--;
                            obj2 = obj3;
                        }
                        jArr[i] = jArr[i] >>> 1;
                        if (obj2 != null) {
                            jArr[i] = jArr[i] ^ j2;
                        }
                        obj = (jArr2[i] & 1) == 1 ? 1 : null;
                        while (i3 >= 0) {
                            obj2 = (jArr2[i3] & 1) != 0 ? 1 : null;
                            jArr2[i3] = jArr2[i3] >>> 1;
                            if (obj != null) {
                                jArr2[i3] = jArr2[i3] ^ j;
                            }
                            i3--;
                            obj = obj2;
                        }
                        jArr2[i] = jArr2[i] >>> 1;
                        if (obj != null) {
                            jArr2[i] = jArr2[i] ^ j2;
                        }
                        i3 = 0;
                    } else {
                        i3 = 0;
                        obj = (jArr[0] & 1) == 1 ? 1 : null;
                        jArr[0] = jArr[0] >>> 1;
                        if (obj != null) {
                            jArr[0] = jArr[0] ^ j2;
                        }
                        obj = (jArr2[0] & 1) == 1 ? 1 : null;
                        jArr2[0] = jArr2[0] >>> 1;
                        if (obj != null) {
                            jArr2[0] = jArr2[0] ^ j2;
                        }
                    }
                }
                assign(jArr3);
                return;
            }
        }
        throw new RuntimeException("The elements have different representation: not yet implemented");
    }

    void reverseOrder() {
        this.mPol = getElementReverseOrder();
    }

    public GF2nElement solveQuadraticEquation() throws RuntimeException {
        GF2nElement gF2nElement = this;
        if (trace() != 1) {
            int i;
            long j = mBitmask[63];
            long[] jArr = new long[gF2nElement.mLength];
            int i2 = 0;
            long j2 = 0;
            while (true) {
                i = gF2nElement.mLength;
                if (i2 >= i - 1) {
                    break;
                }
                long j3 = j2;
                int i3 = 1;
                while (i3 < 64) {
                    long[] jArr2 = mBitmask;
                    if ((jArr2[i3] & gF2nElement.mPol[i2]) == 0 || (jArr2[i3 - 1] & j3) == 0) {
                        long j4 = gF2nElement.mPol[i2];
                        long[] jArr3 = mBitmask;
                        if ((j4 & jArr3[i3]) != 0 || (jArr3[i3 - 1] & j3) != 0) {
                            j3 ^= mBitmask[i3];
                        }
                    }
                    i3++;
                }
                jArr[i2] = j3;
                j3 &= j;
                j2 = ((j3 == 0 || (gF2nElement.mPol[i2 + 1] & 1) != 1) && !(j3 == 0 && (gF2nElement.mPol[i2 + 1] & 1) == 0)) ? 1 : 0;
                i2++;
            }
            int i4 = gF2nElement.mDegree & 63;
            j = gF2nElement.mPol[i - 1];
            int i5 = 1;
            while (i5 < i4) {
                long[] jArr4 = mBitmask;
                if ((jArr4[i5] & j) == 0 || (jArr4[i5 - 1] & j2) == 0) {
                    jArr4 = mBitmask;
                    if ((jArr4[i5] & j) != 0 || (jArr4[i5 - 1] & j2) != 0) {
                        j2 = mBitmask[i5] ^ j2;
                    }
                }
                i5++;
            }
            jArr[gF2nElement.mLength - 1] = j2;
            return new GF2nONBElement((GF2nONBField) gF2nElement.mField, jArr);
        }
        throw new RuntimeException();
    }

    public GF2nElement square() {
        GF2nElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.squareThis();
        return gF2nONBElement;
    }

    public GF2nElement squareRoot() {
        GF2nElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.squareRootThis();
        return gF2nONBElement;
    }

    public void squareRootThis() {
        long[] element = getElement();
        int i = this.mLength - 1;
        int i2 = this.mBit - 1;
        long j = mBitmask[63];
        Object obj = (element[0] & 1) != 0 ? 1 : null;
        int i3 = i;
        while (i3 >= 0) {
            Object obj2 = (element[i3] & 1) != 0 ? 1 : null;
            element[i3] = element[i3] >>> 1;
            if (obj != null) {
                if (i3 == i) {
                    element[i3] = element[i3] ^ mBitmask[i2];
                } else {
                    element[i3] = element[i3] ^ j;
                }
            }
            i3--;
            obj = obj2;
        }
        assign(element);
    }

    public void squareThis() {
        long[] element = getElement();
        int i = this.mLength - 1;
        int i2 = this.mBit - 1;
        long[] jArr = mBitmask;
        long j = jArr[63];
        Object obj = null;
        Object obj2 = (element[i] & jArr[i2]) != 0 ? 1 : null;
        int i3 = 0;
        while (i3 < i) {
            Object obj3 = (element[i3] & j) != 0 ? 1 : null;
            element[i3] = element[i3] << 1;
            if (obj2 != null) {
                element[i3] = 1 ^ element[i3];
            }
            i3++;
            obj2 = obj3;
        }
        if ((element[i] & mBitmask[i2]) != 0) {
            obj = 1;
        }
        element[i] = element[i] << 1;
        if (obj2 != null) {
            element[i] = element[i] ^ 1;
        }
        if (obj != null) {
            element[i] = mBitmask[i2 + 1] ^ element[i];
        }
        assign(element);
    }

    boolean testBit(int i) {
        return i >= 0 ? i > this.mDegree ? false : (this.mPol[i >>> 6] & mBitmask[i & 63]) != 0 : false;
    }

    public boolean testRightmostBit() {
        return (this.mPol[this.mLength - 1] & mBitmask[this.mBit - 1]) != 0;
    }

    public byte[] toByteArray() {
        int i = ((this.mDegree - 1) >> 3) + 1;
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (i2 & 7) << 3;
            bArr[(i - i2) - 1] = (byte) ((int) ((this.mPol[i2 >>> 3] & (255 << i3)) >>> i3));
        }
        return bArr;
    }

    public BigInteger toFlexiBigInt() {
        return new BigInteger(1, toByteArray());
    }

    public String toString() {
        return toString(16);
    }

    public String toString(int i) {
        long[] element = getElement();
        int i2 = this.mBit;
        String str = "";
        StringBuilder stringBuilder;
        int i3;
        if (i == 2) {
            String str2;
            String str3;
            i2--;
            while (true) {
                str2 = "0";
                str3 = "1";
                if (i2 < 0) {
                    break;
                }
                if ((element[element.length - 1] & (1 << i2)) == 0) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(str2);
                    str2 = stringBuilder.toString();
                } else {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str);
                    stringBuilder2.append(str3);
                    str2 = stringBuilder2.toString();
                }
                str = str2;
                i2--;
            }
            for (i2 = element.length - 2; i2 >= 0; i2--) {
                for (i3 = 63; i3 >= 0; i3--) {
                    StringBuilder stringBuilder3;
                    if ((element[i2] & mBitmask[i3]) == 0) {
                        stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(str);
                        stringBuilder3.append(str2);
                    } else {
                        stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(str);
                        stringBuilder3.append(str3);
                    }
                    str = stringBuilder3.toString();
                }
            }
        } else if (i == 16) {
            char[] cArr = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
            for (i3 = element.length - 1; i3 >= 0; i3--) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 60)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 56)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 52)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 48)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 44)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 40)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 36)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 32)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 28)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 24)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 20)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 16)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 12)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 8)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) (element[i3] >>> 4)) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(cArr[((int) element[i3]) & 15]);
                str = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                str = stringBuilder.toString();
            }
        }
        return str;
    }

    public int trace() {
        int i = this.mLength - 1;
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int i4 = i3;
            for (i3 = 0; i3 < 64; i3++) {
                if ((this.mPol[i2] & mBitmask[i3]) != 0) {
                    i4 ^= 1;
                }
            }
            i2++;
            i3 = i4;
        }
        i2 = this.mBit;
        for (int i5 = 0; i5 < i2; i5++) {
            if ((this.mPol[i] & mBitmask[i5]) != 0) {
                i3 ^= 1;
            }
        }
        return i3;
    }
}
