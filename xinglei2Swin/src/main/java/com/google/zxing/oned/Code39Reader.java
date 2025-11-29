package com.google.zxing.oned;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.util.Arrays;
import java.util.Map;
import kotlin.text.Typography;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public final class Code39Reader extends OneDReader {
    static final String ALPHABET_STRING = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. *$/+%";
    static final int ASTERISK_ENCODING;
    static final int[] CHARACTER_ENCODINGS;
    private static final String CHECK_DIGIT_STRING = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%";
    private final int[] counters;
    private final StringBuilder decodeRowResult;
    private final boolean extendedMode;
    private final boolean usingCheckDigit;

    static {
        int[] iArr = new int[]{52, ConstantUtils.MSG_TYPE_OTHER, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 25, 280, 88, 13, 268, 76, 28, 259, 67, ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, ErrorCode.NEEDDOWNLOAD_6, 400, 208, 133, 388, 196, 148, ErrorCode.STARTDOWNLOAD_9, 162, TsExtractor.TS_STREAM_TYPE_DTS, 42};
        CHARACTER_ENCODINGS = iArr;
        ASTERISK_ENCODING = iArr[39];
    }

    public Code39Reader() {
        this(false);
    }

    public Code39Reader(boolean z) {
        this(z, false);
    }

    public Code39Reader(boolean z, boolean z2) {
        this.usingCheckDigit = z;
        this.extendedMode = z2;
        this.decodeRowResult = new StringBuilder(true);
        this.counters = new int[true];
    }

    public Result decodeRow(int i, BitArray bitArray, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int i2;
        int nextSet;
        map = this.counters;
        Arrays.fill(map, 0);
        Object obj = this.decodeRowResult;
        obj.setLength(0);
        int[] findAsteriskPattern = findAsteriskPattern(bitArray, map);
        int nextSet2 = bitArray.getNextSet(findAsteriskPattern[1]);
        int size = bitArray.getSize();
        while (true) {
            OneDReader.recordPattern(bitArray, nextSet2, map);
            int toNarrowWidePattern = toNarrowWidePattern(map);
            if (toNarrowWidePattern >= 0) {
                char patternToChar = patternToChar(toNarrowWidePattern);
                obj.append(patternToChar);
                i2 = nextSet2;
                for (int i3 : map) {
                    i2 += i3;
                }
                nextSet = bitArray.getNextSet(i2);
                if (patternToChar == '*') {
                    break;
                }
                nextSet2 = nextSet;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        obj.setLength(obj.length() - 1);
        int i4 = 0;
        for (int i22 : map) {
            i4 += i22;
        }
        bitArray = (nextSet - nextSet2) - i4;
        if (nextSet != size) {
            if ((bitArray << 1) < i4) {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (this.usingCheckDigit != null) {
            String str;
            Map<DecodeHintType, ?> length = obj.length() - 1;
            map = null;
            size = 0;
            while (true) {
                str = CHECK_DIGIT_STRING;
                if (map >= length) {
                    break;
                }
                size += str.indexOf(this.decodeRowResult.charAt(map));
                map++;
            }
            if (obj.charAt(length) == str.charAt(size % 43)) {
                obj.setLength(length);
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
        if (obj.length() != null) {
            if (this.extendedMode != null) {
                bitArray = decodeExtended(obj);
            } else {
                bitArray = obj.toString();
            }
            float f = ((float) nextSet2) + (((float) i4) / 2.0f);
            r5 = new ResultPoint[2];
            i = (float) i;
            r5[0] = new ResultPoint(((float) (findAsteriskPattern[1] + findAsteriskPattern[0])) / 1073741824, i);
            r5[1] = new ResultPoint(f, i);
            return new Result(bitArray, null, r5, BarcodeFormat.CODE_39);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static int[] findAsteriskPattern(BitArray bitArray, int[] iArr) throws NotFoundException {
        int size = bitArray.getSize();
        int nextSet = bitArray.getNextSet(0);
        int length = iArr.length;
        int i = nextSet;
        int i2 = 0;
        int i3 = 0;
        while (nextSet < size) {
            if ((bitArray.get(nextSet) ^ i2) != 0) {
                iArr[i3] = iArr[i3] + 1;
            } else {
                int i4 = length - 1;
                if (i3 != i4) {
                    i3++;
                } else if (toNarrowWidePattern(iArr) == ASTERISK_ENCODING && bitArray.isRange(Math.max(0, i - ((nextSet - i) / 2)), i, false)) {
                    return new int[]{i, nextSet};
                } else {
                    i += iArr[0] + iArr[1];
                    int i5 = length - 2;
                    System.arraycopy(iArr, 2, iArr, 0, i5);
                    iArr[i5] = 0;
                    iArr[i4] = 0;
                    i3--;
                }
                iArr[i3] = 1;
                i2 ^= 1;
            }
            nextSet++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static int toNarrowWidePattern(int[] iArr) {
        int i;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            int i3 = Integer.MAX_VALUE;
            for (int i4 : iArr) {
                if (i4 < i3 && i4 > r2) {
                    i3 = i4;
                }
            }
            int i5 = 0;
            i = 0;
            int i42 = 0;
            for (i2 = 0; i2 < length; i2++) {
                int i6 = iArr[i2];
                if (i6 > i3) {
                    i |= 1 << ((length - 1) - i2);
                    i5++;
                    i42 += i6;
                }
            }
            if (i5 == 3) {
                break;
            } else if (i5 <= 3) {
                return -1;
            } else {
                i2 = i3;
            }
        }
        for (int i7 = 0; i7 < length && i5 > 0; i7++) {
            i2 = iArr[i7];
            if (i2 > i3) {
                i5--;
                if ((i2 << 1) >= i42) {
                    return -1;
                }
            }
        }
        return i;
    }

    private static char patternToChar(int i) throws NotFoundException {
        int i2 = 0;
        while (true) {
            int[] iArr = CHARACTER_ENCODINGS;
            if (i2 >= iArr.length) {
                throw NotFoundException.getNotFoundInstance();
            } else if (iArr[i2] == i) {
                return ALPHABET_STRING.charAt(i2);
            } else {
                i2++;
            }
        }
    }

    private static String decodeExtended(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        StringBuilder stringBuilder = new StringBuilder(length);
        int i = 0;
        while (i < length) {
            int i2;
            char charAt = charSequence.charAt(i);
            if (!(charAt == '+' || charAt == Typography.dollar || charAt == '%')) {
                if (charAt != IOUtils.DIR_SEPARATOR_UNIX) {
                    stringBuilder.append(charAt);
                    i++;
                }
            }
            i++;
            char charAt2 = charSequence.charAt(i);
            if (charAt != Typography.dollar) {
                if (charAt != '%') {
                    if (charAt != '+') {
                        if (charAt != IOUtils.DIR_SEPARATOR_UNIX) {
                            charAt = '\u0000';
                        } else if (charAt2 >= 'A' && charAt2 <= 'O') {
                            i2 = charAt2 - 32;
                        } else if (charAt2 == Matrix.MATRIX_TYPE_ZERO) {
                            charAt = ':';
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                        stringBuilder.append(charAt);
                        i++;
                    } else if (charAt2 < 'A' || charAt2 > Matrix.MATRIX_TYPE_ZERO) {
                        throw FormatException.getFormatInstance();
                    } else {
                        i2 = charAt2 + 32;
                    }
                } else if (charAt2 >= 'A' && charAt2 <= 'E') {
                    i2 = charAt2 - 38;
                } else if (charAt2 < 'F' || charAt2 > 'W') {
                    throw FormatException.getFormatInstance();
                } else {
                    i2 = charAt2 - 11;
                }
            } else if (charAt2 < 'A' || charAt2 > Matrix.MATRIX_TYPE_ZERO) {
                throw FormatException.getFormatInstance();
            } else {
                i2 = charAt2 - 64;
            }
            charAt = (char) i2;
            stringBuilder.append(charAt);
            i++;
        }
        return stringBuilder.toString();
    }
}
