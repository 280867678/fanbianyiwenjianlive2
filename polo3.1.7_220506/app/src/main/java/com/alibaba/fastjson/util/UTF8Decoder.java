package com.alibaba.fastjson.util;

import com.alibaba.fastjson.asm.Opcodes;
import com.flurry.android.Constants;
import com.tencent.smtt.sdk.TbsListener;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

/* loaded from: classes.dex */
public class UTF8Decoder extends CharsetDecoder {
    public static final Charset charset = Charset.forName("UTF-8");

    public UTF8Decoder() {
        super(charset, 1.0f, 1.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0093, code lost:
        return xflow(r13, r5, r6, r14, r8, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ca, code lost:
        return xflow(r13, r5, r6, r14, r8, 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x012f, code lost:
        return xflow(r13, r5, r6, r14, r8, 4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private CoderResult decodeArrayLoop(ByteBuffer byteBuffer, CharBuffer charBuffer) {
        byte[] array = byteBuffer.array();
        int arrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
        int arrayOffset2 = byteBuffer.arrayOffset() + byteBuffer.limit();
        char[] array2 = charBuffer.array();
        int arrayOffset3 = charBuffer.arrayOffset() + charBuffer.position();
        int arrayOffset4 = charBuffer.arrayOffset() + charBuffer.limit();
        int min = Math.min(arrayOffset2 - arrayOffset, arrayOffset4 - arrayOffset3) + arrayOffset3;
        while (arrayOffset3 < min && array[arrayOffset] >= 0) {
            arrayOffset3++;
            arrayOffset++;
            array2[arrayOffset3] = (char) array[arrayOffset];
        }
        int i = arrayOffset;
        loop1: while (true) {
            while (i < arrayOffset2) {
                byte b = array[i];
                if (b >= 0) {
                    if (arrayOffset3 >= arrayOffset4) {
                        return xflow(byteBuffer, i, arrayOffset2, charBuffer, arrayOffset3, 1);
                    }
                    arrayOffset3++;
                    array2[arrayOffset3] = (char) b;
                    i++;
                } else if ((b >> 5) == -2) {
                    if (arrayOffset2 - i < 2 || arrayOffset3 >= arrayOffset4) {
                        break loop1;
                    }
                    byte b2 = array[i + 1];
                    if (isMalformed2(b, b2)) {
                        return malformed(byteBuffer, i, charBuffer, arrayOffset3, 2);
                    }
                    arrayOffset3++;
                    array2[arrayOffset3] = (char) (((b << 6) ^ b2) ^ 3968);
                    i += 2;
                } else if ((b >> 4) == -2) {
                    if (arrayOffset2 - i < 3 || arrayOffset3 >= arrayOffset4) {
                        break loop1;
                    }
                    byte b3 = array[i + 1];
                    byte b4 = array[i + 2];
                    if (isMalformed3(b, b3, b4)) {
                        return malformed(byteBuffer, i, charBuffer, arrayOffset3, 3);
                    }
                    arrayOffset3++;
                    array2[arrayOffset3] = (char) ((((b << 12) ^ (b3 << 6)) ^ b4) ^ 8064);
                    i += 3;
                } else if ((b >> 3) != -2) {
                    return malformed(byteBuffer, i, charBuffer, arrayOffset3, 1);
                } else {
                    if (arrayOffset2 - i < 4 || arrayOffset4 - arrayOffset3 < 2) {
                        break;
                    }
                    byte b5 = array[i + 1];
                    byte b6 = array[i + 2];
                    byte b7 = array[i + 3];
                    int i2 = ((b & 7) << 18) | ((b5 & 63) << 12) | ((b6 & 63) << 6) | (b7 & 63);
                    if (isMalformed4(b5, b6, b7) || i2 < 65536 || i2 > 1114111) {
                        break;
                    }
                    int i3 = arrayOffset3 + 1;
                    int i4 = i2 - 65536;
                    array2[arrayOffset3] = (char) (((i4 >> 10) & 1023) | 55296);
                    arrayOffset3 = i3 + 1;
                    array2[i3] = (char) ((i4 & 1023) | 56320);
                    i += 4;
                }
            }
            return xflow(byteBuffer, i, arrayOffset2, charBuffer, arrayOffset3, 0);
        }
        return malformed(byteBuffer, i, charBuffer, arrayOffset3, 4);
    }

    public static boolean isMalformed2(int i, int i2) {
        return (i & 30) == 0 || (i2 & Opcodes.CHECKCAST) != 128;
    }

    public static boolean isMalformed3(int i, int i2, int i3) {
        return ((i != -32 || (i2 & TbsListener.ErrorCode.EXCEED_INCR_UPDATE) != 128) && (i2 & Opcodes.CHECKCAST) == 128 && (i3 & Opcodes.CHECKCAST) == 128) ? false : true;
    }

    public static boolean isMalformed4(int i, int i2, int i3) {
        return ((i & Opcodes.CHECKCAST) == 128 && (i2 & Opcodes.CHECKCAST) == 128 && (i3 & Opcodes.CHECKCAST) == 128) ? false : true;
    }

    public static boolean isNotContinuation(int i) {
        return (i & Opcodes.CHECKCAST) != 128;
    }

    public static CoderResult lookupN(ByteBuffer byteBuffer, int i) {
        for (int i2 = 1; i2 < i; i2++) {
            if (isNotContinuation(byteBuffer.get())) {
                return CoderResult.malformedForLength(i2);
            }
        }
        return CoderResult.malformedForLength(i);
    }

    public static CoderResult malformed(ByteBuffer byteBuffer, int i, CharBuffer charBuffer, int i2, int i3) {
        byteBuffer.position(i - byteBuffer.arrayOffset());
        CoderResult malformedN = malformedN(byteBuffer, i3);
        byteBuffer.position(i);
        charBuffer.position(i2);
        return malformedN;
    }

    public static CoderResult malformedN(ByteBuffer byteBuffer, int i) {
        int i2 = 1;
        if (i == 1) {
            byte b = byteBuffer.get();
            if ((b >> 2) == -2) {
                return byteBuffer.remaining() < 4 ? CoderResult.UNDERFLOW : lookupN(byteBuffer, 5);
            }
            if ((b >> 1) != -2) {
                return CoderResult.malformedForLength(1);
            }
            if (byteBuffer.remaining() < 5) {
                return CoderResult.UNDERFLOW;
            }
            return lookupN(byteBuffer, 6);
        } else if (i == 2) {
            return CoderResult.malformedForLength(1);
        } else {
            if (i == 3) {
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                if (!(b2 == -32 && (b3 & 224) == 128) && !isNotContinuation(b3)) {
                    i2 = 2;
                }
                return CoderResult.malformedForLength(i2);
            } else if (i == 4) {
                int i3 = byteBuffer.get() & Constants.UNKNOWN;
                int i4 = byteBuffer.get() & Constants.UNKNOWN;
                if (i3 > 244 || ((i3 == 240 && (i4 < 144 || i4 > 191)) || ((i3 == 244 && (i4 & 240) != 128) || isNotContinuation(i4)))) {
                    return CoderResult.malformedForLength(1);
                }
                return isNotContinuation(byteBuffer.get()) ? CoderResult.malformedForLength(2) : CoderResult.malformedForLength(3);
            } else {
                throw new IllegalStateException();
            }
        }
    }

    public static CoderResult xflow(Buffer buffer, int i, int i2, Buffer buffer2, int i3, int i4) {
        buffer.position(i);
        buffer2.position(i3);
        return (i4 == 0 || i2 - i < i4) ? CoderResult.UNDERFLOW : CoderResult.OVERFLOW;
    }

    @Override // java.nio.charset.CharsetDecoder
    public CoderResult decodeLoop(ByteBuffer byteBuffer, CharBuffer charBuffer) {
        return decodeArrayLoop(byteBuffer, charBuffer);
    }
}
