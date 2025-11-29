package com.seven.movie.hotfix.pack.signing;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.utils.CharsetNames;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J7\u0010\t\u001a\u00020\n2*\u0010\u000b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\f\"\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u000fJ\f\u0010\u0010\u001a\u00020\u0003*\u00020\u0011H\u0002R\u001e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/AXML;", "", "b", "", "([B)V", "<set-?>", "bytes", "getBytes", "()[B", "findAndPatch", "", "patterns", "", "Lkotlin/Pair;", "", "([Lkotlin/Pair;)Z", "toShortBytes", "", "Companion", "RawByteStream", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class AXML {
    private static final int CHUNK_SIZE_OFF = 4;
    public static final Companion Companion = new Companion();
    private static final int STRING_INDICES_OFF = 28;
    private static final Charset UTF_16LE = Charset.forName(CharsetNames.UTF_16LE);
    @NotNull
    private byte[] bytes;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/AXML$Companion;", "", "()V", "CHUNK_SIZE_OFF", "", "STRING_INDICES_OFF", "UTF_16LE", "Ljava/nio/charset/Charset;", "kotlin.jvm.PlatformType", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nR\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/AXML$RawByteStream;", "Ljava/io/ByteArrayOutputStream;", "()V", "outBuf", "", "getOutBuf", "()[B", "align", "", "alignment", "", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
    private static final class RawByteStream extends ByteArrayOutputStream {
        @NotNull
        public final byte[] getOutBuf() {
            Object obj = this.buf;
            Intrinsics.checkNotNullExpressionValue(obj, "buf");
            return obj;
        }

        public static /* synthetic */ void align$default(RawByteStream rawByteStream, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 4;
            }
            rawByteStream.align(i);
        }

        public final void align(int i) {
            int i2 = this.count;
            int i3 = ((((i2 + i) - 1) / i) * i) - i2;
            for (i2 = 0; i2 < i3; i2++) {
                write(0);
            }
        }
    }

    public AXML(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "b");
        this.bytes = bArr;
    }

    @NotNull
    public final byte[] getBytes() {
        return this.bytes;
    }

    public final boolean findAndPatch(@NotNull Pair<String, String>... pairArr) {
        Object obj = pairArr;
        Intrinsics.checkNotNullParameter(obj, "patterns");
        ByteBuffer order = ByteBuffer.wrap(this.bytes).order(ByteOrder.LITTLE_ENDIAN);
        int invoke = new AXML$findAndPatch$1(this, order).invoke();
        if (invoke < 0) {
            return false;
        }
        int i = invoke + 4;
        order.position(i);
        IntBuffer asIntBuffer = order.asIntBuffer();
        int i2 = asIntBuffer.get();
        int i3 = asIntBuffer.get();
        asIntBuffer.get();
        asIntBuffer.get();
        int i4 = asIntBuffer.get() + invoke;
        asIntBuffer.get();
        ArrayList arrayList = new ArrayList(i3);
        int i5 = 0;
        Object obj2 = null;
        while (true) {
            String str = "UTF_16LE";
            if (i5 >= i3) {
                break;
            }
            int i6 = i4 + asIntBuffer.get();
            short s = order.getShort(i6);
            byte[] bArr = r0.bytes;
            i6 += 2;
            IntBuffer intBuffer = asIntBuffer;
            int i7 = s * 2;
            Charset charset = UTF_16LE;
            Intrinsics.checkNotNullExpressionValue(charset, str);
            CharSequence str2 = new String(bArr, i6, i7, charset);
            int length = obj.length;
            i7 = 0;
            while (i7 < length) {
                Pair pair = obj[i7];
                String str3 = (String) pair.component1();
                String str4 = (String) pair.component2();
                int i8 = length;
                if (StringsKt.contains$default(str2, str3, false, 2, null)) {
                    arrayList.add(StringsKt.replace$default(str2, str3, str4, false, 4, null));
                    obj2 = 1;
                    break;
                }
                i7++;
                obj = pairArr;
                length = i8;
            }
            arrayList.add(str2);
            i5++;
            obj = pairArr;
            asIntBuffer = intBuffer;
        }
        if (obj2 == null) {
            return false;
        }
        ByteArrayOutputStream rawByteStream = new RawByteStream();
        rawByteStream.write(r0.bytes, 0, i4);
        int[] iArr = new int[i3];
        i7 = 0;
        while (i7 < i3) {
            iArr[i7] = rawByteStream.size() - i4;
            Object obj3 = arrayList.get(i7);
            Intrinsics.checkNotNullExpressionValue(obj3, "strings[i]");
            String str5 = (String) obj3;
            rawByteStream.write(toShortBytes(str5.length()));
            Charset charset2 = UTF_16LE;
            Intrinsics.checkNotNullExpressionValue(charset2, str);
            if (str5 != null) {
                obj3 = str5.getBytes(charset2);
                Intrinsics.checkNotNullExpressionValue(obj3, "(this as java.lang.String).getBytes(charset)");
                rawByteStream.write(obj3);
                rawByteStream.write(0);
                rawByteStream.write(0);
                i7++;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        i5 = 0;
        RawByteStream.align$default(rawByteStream, 0, 1, null);
        i7 = (rawByteStream.size() - invoke) - i2;
        ByteBuffer order2 = ByteBuffer.wrap(rawByteStream.getOutBuf()).order(ByteOrder.LITTLE_ENDIAN);
        order2.putInt(4, order.getInt(4) + i7);
        order2.putInt(i, i7 + i2);
        order2.position(invoke + 28);
        IntBuffer asIntBuffer2 = order2.asIntBuffer();
        i = iArr.length;
        while (i5 < i) {
            asIntBuffer2.put(iArr[i5]);
            i5++;
        }
        invoke += i2;
        byte[] bArr2 = r0.bytes;
        rawByteStream.write(bArr2, invoke, bArr2.length - invoke);
        obj = rawByteStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(obj, "baos.toByteArray()");
        r0.bytes = obj;
        return true;
    }

    private final byte[] toShortBytes(int i) {
        ByteBuffer order = ByteBuffer.allocate(2).order(ByteOrder.LITTLE_ENDIAN);
        order.putShort((short) i);
        i = order.array();
        Intrinsics.checkNotNullExpressionValue(i, "b.array()");
        return i;
    }
}
