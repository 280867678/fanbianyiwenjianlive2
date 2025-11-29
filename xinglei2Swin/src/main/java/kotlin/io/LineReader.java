package kotlin.io;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0004H\u0002J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0010H\u0002J\u0018\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0002J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0002J\u0010\u0010#\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00060\u0012j\u0002`\u0013X\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lkotlin/io/LineReader;", "", "()V", "BUFFER_SIZE", "", "byteBuf", "Ljava/nio/ByteBuffer;", "bytes", "", "charBuf", "Ljava/nio/CharBuffer;", "chars", "", "decoder", "Ljava/nio/charset/CharsetDecoder;", "directEOL", "", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "compactBytes", "decode", "endOfInput", "decodeEndOfInput", "nBytes", "nChars", "readLine", "", "inputStream", "Ljava/io/InputStream;", "charset", "Ljava/nio/charset/Charset;", "resetAll", "", "trimStringBuilder", "updateCharset", "kotlin-stdlib"}, k = 1, mv = {1, 4, 0})
public final class LineReader {
    private static final int BUFFER_SIZE = 32;
    public static final LineReader INSTANCE = new LineReader();
    private static final ByteBuffer byteBuf;
    private static final byte[] bytes = new byte[32];
    private static final CharBuffer charBuf;
    private static final char[] chars = new char[32];
    private static CharsetDecoder decoder;
    private static boolean directEOL;
    private static final StringBuilder sb = new StringBuilder();

    static {
        ByteBuffer wrap = ByteBuffer.wrap(bytes);
        Intrinsics.checkNotNullExpressionValue(wrap, "ByteBuffer.wrap(bytes)");
        byteBuf = wrap;
        CharBuffer wrap2 = CharBuffer.wrap(chars);
        Intrinsics.checkNotNullExpressionValue(wrap2, "CharBuffer.wrap(chars)");
        charBuf = wrap2;
    }

    private LineReader() {
    }

    public static final /* synthetic */ CharsetDecoder access$getDecoder$p(LineReader lineReader) {
        lineReader = decoder;
        if (lineReader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoder");
        }
        return lineReader;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.Nullable
    public final synchronized java.lang.String readLine(@org.jetbrains.annotations.NotNull java.io.InputStream r11, @org.jetbrains.annotations.NotNull java.nio.charset.Charset r12) {
        /*
        r10 = this;
        monitor-enter(r10);
        r0 = "inputStream";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0);	 Catch:{ all -> 0x00da }
        r0 = "charset";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0);	 Catch:{ all -> 0x00da }
        r0 = decoder;	 Catch:{ all -> 0x00da }
        r1 = 1;
        if (r0 == 0) goto L_0x0024;
    L_0x0010:
        r0 = decoder;	 Catch:{ all -> 0x00da }
        if (r0 != 0) goto L_0x0019;
    L_0x0014:
        r2 = "decoder";
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2);	 Catch:{ all -> 0x00da }
    L_0x0019:
        r0 = r0.charset();	 Catch:{ all -> 0x00da }
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r12);	 Catch:{ all -> 0x00da }
        r0 = r0 ^ r1;
        if (r0 == 0) goto L_0x0027;
    L_0x0024:
        r10.updateCharset(r12);	 Catch:{ all -> 0x00da }
    L_0x0027:
        r12 = 0;
        r0 = 0;
        r2 = 0;
    L_0x002a:
        r3 = r11.read();	 Catch:{ all -> 0x00da }
        r4 = 32;
        r5 = 10;
        r6 = -1;
        if (r3 != r6) goto L_0x004e;
    L_0x0035:
        r11 = sb;	 Catch:{ all -> 0x00da }
        r11 = r11.length();	 Catch:{ all -> 0x00da }
        if (r11 != 0) goto L_0x003f;
    L_0x003d:
        r11 = 1;
        goto L_0x0040;
    L_0x003f:
        r11 = 0;
    L_0x0040:
        if (r11 == 0) goto L_0x0049;
    L_0x0042:
        if (r0 != 0) goto L_0x0049;
    L_0x0044:
        if (r2 != 0) goto L_0x0049;
    L_0x0046:
        r11 = 0;
        monitor-exit(r10);
        return r11;
    L_0x0049:
        r11 = r10.decodeEndOfInput(r0, r2);	 Catch:{ all -> 0x00da }
        goto L_0x007e;
    L_0x004e:
        r6 = bytes;	 Catch:{ all -> 0x00da }
        r7 = r0 + 1;
        r8 = (byte) r3;	 Catch:{ all -> 0x00da }
        r6[r0] = r8;	 Catch:{ all -> 0x00da }
        if (r3 == r5) goto L_0x0060;
    L_0x0057:
        if (r7 == r4) goto L_0x0060;
    L_0x0059:
        r0 = directEOL;	 Catch:{ all -> 0x00da }
        if (r0 != 0) goto L_0x005e;
    L_0x005d:
        goto L_0x0060;
    L_0x005e:
        r0 = r7;
        goto L_0x002a;
    L_0x0060:
        r0 = byteBuf;	 Catch:{ all -> 0x00da }
        r0.limit(r7);	 Catch:{ all -> 0x00da }
        r0 = charBuf;	 Catch:{ all -> 0x00da }
        r0.position(r2);	 Catch:{ all -> 0x00da }
        r0 = r10.decode(r12);	 Catch:{ all -> 0x00da }
        if (r0 <= 0) goto L_0x00d1;
    L_0x0070:
        r2 = chars;	 Catch:{ all -> 0x00da }
        r3 = r0 + -1;
        r2 = r2[r3];	 Catch:{ all -> 0x00da }
        if (r2 != r5) goto L_0x00d1;
    L_0x0078:
        r11 = byteBuf;	 Catch:{ all -> 0x00da }
        r11.position(r12);	 Catch:{ all -> 0x00da }
        r11 = r0;
    L_0x007e:
        if (r11 <= 0) goto L_0x0098;
    L_0x0080:
        r0 = chars;	 Catch:{ all -> 0x00da }
        r2 = r11 + -1;
        r0 = r0[r2];	 Catch:{ all -> 0x00da }
        if (r0 != r5) goto L_0x0098;
    L_0x0088:
        r11 = r11 + -1;
        if (r11 <= 0) goto L_0x0098;
    L_0x008c:
        r0 = chars;	 Catch:{ all -> 0x00da }
        r2 = r11 + -1;
        r0 = r0[r2];	 Catch:{ all -> 0x00da }
        r2 = 13;
        if (r0 != r2) goto L_0x0098;
    L_0x0096:
        r11 = r11 + -1;
    L_0x0098:
        r0 = sb;	 Catch:{ all -> 0x00da }
        r0 = r0.length();	 Catch:{ all -> 0x00da }
        if (r0 != 0) goto L_0x00a1;
    L_0x00a0:
        goto L_0x00a2;
    L_0x00a1:
        r1 = 0;
    L_0x00a2:
        if (r1 == 0) goto L_0x00ad;
    L_0x00a4:
        r0 = chars;	 Catch:{ all -> 0x00da }
        r1 = new java.lang.String;	 Catch:{ all -> 0x00da }
        r1.<init>(r0, r12, r11);	 Catch:{ all -> 0x00da }
        monitor-exit(r10);
        return r1;
    L_0x00ad:
        r0 = sb;	 Catch:{ all -> 0x00da }
        r1 = chars;	 Catch:{ all -> 0x00da }
        r0.append(r1, r12, r11);	 Catch:{ all -> 0x00da }
        r11 = sb;	 Catch:{ all -> 0x00da }
        r11 = r11.toString();	 Catch:{ all -> 0x00da }
        r0 = "sb.toString()";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0);	 Catch:{ all -> 0x00da }
        r0 = sb;	 Catch:{ all -> 0x00da }
        r0 = r0.length();	 Catch:{ all -> 0x00da }
        if (r0 <= r4) goto L_0x00ca;
    L_0x00c7:
        r10.trimStringBuilder();	 Catch:{ all -> 0x00da }
    L_0x00ca:
        r0 = sb;	 Catch:{ all -> 0x00da }
        r0.setLength(r12);	 Catch:{ all -> 0x00da }
        monitor-exit(r10);
        return r11;
    L_0x00d1:
        r2 = r10.compactBytes();	 Catch:{ all -> 0x00da }
        r9 = r2;
        r2 = r0;
        r0 = r9;
        goto L_0x002a;
    L_0x00da:
        r11 = move-exception;
        monitor-exit(r10);
        goto L_0x00de;
    L_0x00dd:
        throw r11;
    L_0x00de:
        goto L_0x00dd;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.LineReader.readLine(java.io.InputStream, java.nio.charset.Charset):java.lang.String");
    }

    private final int decode(boolean z) {
        while (true) {
            CharsetDecoder charsetDecoder = decoder;
            if (charsetDecoder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("decoder");
            }
            CoderResult decode = charsetDecoder.decode(byteBuf, charBuf, z);
            Intrinsics.checkNotNullExpressionValue(decode, "decoder.decode(byteBuf, charBuf, endOfInput)");
            if (decode.isError()) {
                resetAll();
                decode.throwException();
            }
            int position = charBuf.position();
            if (!decode.isOverflow()) {
                return position;
            }
            position--;
            sb.append(chars, 0, position);
            charBuf.position(0);
            charBuf.limit(32);
            charBuf.put(chars[position]);
        }
    }

    private final int compactBytes() {
        ByteBuffer byteBuffer = byteBuf;
        byteBuffer.compact();
        int position = byteBuffer.position();
        byteBuffer.position(0);
        return position;
    }

    private final int decodeEndOfInput(int i, int i2) {
        byteBuf.limit(i);
        charBuf.position(i2);
        i = decode(1);
        i2 = decoder;
        if (i2 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("decoder");
        }
        i2.reset();
        byteBuf.position(0);
        return i;
    }

    private final void updateCharset(Charset charset) {
        charset = charset.newDecoder();
        Intrinsics.checkNotNullExpressionValue(charset, "charset.newDecoder()");
        decoder = charset;
        byteBuf.clear();
        charBuf.clear();
        byteBuf.put((byte) 10);
        byteBuf.flip();
        charset = decoder;
        if (charset == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoder");
        }
        charset.decode(byteBuf, charBuf, false);
        boolean z = true;
        if (charBuf.position() != 1 || charBuf.get(0) != 10) {
            z = false;
        }
        directEOL = z;
        resetAll();
    }

    private final void resetAll() {
        CharsetDecoder charsetDecoder = decoder;
        if (charsetDecoder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("decoder");
        }
        charsetDecoder.reset();
        byteBuf.position(0);
        sb.setLength(0);
    }

    private final void trimStringBuilder() {
        sb.setLength(32);
        sb.trimToSize();
    }
}
