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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.nio.charset.CoderResult decodeArrayLoop(java.nio.ByteBuffer r13, java.nio.CharBuffer r14) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.util.UTF8Decoder.decodeArrayLoop(java.nio.ByteBuffer, java.nio.CharBuffer):java.nio.charset.CoderResult");
    }

    public static boolean isMalformed2(int i2, int i3) {
        return (i2 & 30) == 0 || (i3 & Opcodes.CHECKCAST) != 128;
    }

    public static boolean isMalformed3(int i2, int i3, int i4) {
        return ((i2 != -32 || (i3 & TbsListener.ErrorCode.EXCEED_INCR_UPDATE) != 128) && (i3 & Opcodes.CHECKCAST) == 128 && (i4 & Opcodes.CHECKCAST) == 128) ? false : true;
    }

    public static boolean isMalformed4(int i2, int i3, int i4) {
        return ((i2 & Opcodes.CHECKCAST) == 128 && (i3 & Opcodes.CHECKCAST) == 128 && (i4 & Opcodes.CHECKCAST) == 128) ? false : true;
    }

    public static boolean isNotContinuation(int i2) {
        return (i2 & Opcodes.CHECKCAST) != 128;
    }

    public static CoderResult lookupN(ByteBuffer byteBuffer, int i2) {
        for (int i3 = 1; i3 < i2; i3++) {
            if (isNotContinuation(byteBuffer.get())) {
                return CoderResult.malformedForLength(i3);
            }
        }
        return CoderResult.malformedForLength(i2);
    }

    public static CoderResult malformed(ByteBuffer byteBuffer, int i2, CharBuffer charBuffer, int i3, int i4) {
        byteBuffer.position(i2 - byteBuffer.arrayOffset());
        CoderResult malformedN = malformedN(byteBuffer, i4);
        byteBuffer.position(i2);
        charBuffer.position(i3);
        return malformedN;
    }

    public static CoderResult malformedN(ByteBuffer byteBuffer, int i2) {
        int i3 = 1;
        if (i2 == 1) {
            byte b2 = byteBuffer.get();
            if ((b2 >> 2) == -2) {
                return byteBuffer.remaining() < 4 ? CoderResult.UNDERFLOW : lookupN(byteBuffer, 5);
            }
            if ((b2 >> 1) != -2) {
                return CoderResult.malformedForLength(1);
            }
            if (byteBuffer.remaining() < 5) {
                return CoderResult.UNDERFLOW;
            }
            return lookupN(byteBuffer, 6);
        } else if (i2 == 2) {
            return CoderResult.malformedForLength(1);
        } else {
            if (i2 == 3) {
                byte b3 = byteBuffer.get();
                byte b4 = byteBuffer.get();
                if (!(b3 == -32 && (b4 & 224) == 128) && !isNotContinuation(b4)) {
                    i3 = 2;
                }
                return CoderResult.malformedForLength(i3);
            } else if (i2 == 4) {
                int i4 = byteBuffer.get() & Constants.UNKNOWN;
                int i5 = byteBuffer.get() & Constants.UNKNOWN;
                if (i4 > 244 || ((i4 == 240 && (i5 < 144 || i5 > 191)) || ((i4 == 244 && (i5 & 240) != 128) || isNotContinuation(i5)))) {
                    return CoderResult.malformedForLength(1);
                }
                return isNotContinuation(byteBuffer.get()) ? CoderResult.malformedForLength(2) : CoderResult.malformedForLength(3);
            } else {
                throw new IllegalStateException();
            }
        }
    }

    public static CoderResult xflow(Buffer buffer, int i2, int i3, Buffer buffer2, int i4, int i5) {
        buffer.position(i2);
        buffer2.position(i4);
        return (i5 == 0 || i3 - i2 < i5) ? CoderResult.UNDERFLOW : CoderResult.OVERFLOW;
    }

    @Override // java.nio.charset.CharsetDecoder
    public CoderResult decodeLoop(ByteBuffer byteBuffer, CharBuffer charBuffer) {
        return decodeArrayLoop(byteBuffer, charBuffer);
    }
}
