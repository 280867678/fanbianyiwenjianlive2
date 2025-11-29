package com.seven.movie.hotfix.pack.signing;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.compress.utils.CharsetNames;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J7\u0010\t\u001a\u00020\n2*\u0010\u000b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\f\"\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u000fJ\f\u0010\u0010\u001a\u00020\u0003*\u00020\u0011H\u0002R\u001e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/AXML;", "", "b", "", "([B)V", "<set-?>", HttpHeaderValues.BYTES, "getBytes", "()[B", "findAndPatch", "", "patterns", "", "Lkotlin/Pair;", "", "([Lkotlin/Pair;)Z", "toShortBytes", "", "Companion", "RawByteStream", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class AXML {
    private static final int CHUNK_SIZE_OFF = 4;
    private static final int STRING_INDICES_OFF = 28;
    @NotNull
    private byte[] bytes;
    public static final Companion Companion = new Companion(null);
    private static final Charset UTF_16LE = Charset.forName(CharsetNames.UTF_16LE);

    public AXML(@NotNull byte[] b) {
        Intrinsics.checkNotNullParameter(b, "b");
        this.bytes = b;
    }

    @NotNull
    public final byte[] getBytes() {
        return this.bytes;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/AXML$Companion;", "", "()V", "CHUNK_SIZE_OFF", "", "STRING_INDICES_OFF", "UTF_16LE", "Ljava/nio/charset/Charset;", "kotlin.jvm.PlatformType", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean findAndPatch(@NotNull Pair<String, String>... pairArr) {
        boolean contains$default;
        String replace$default;
        Pair<String, String>[] patterns = pairArr;
        Intrinsics.checkNotNullParameter(patterns, "patterns");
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
        boolean z = false;
        while (i5 < i3) {
            int i6 = i4 + asIntBuffer.get();
            short s = order.getShort(i6);
            Charset UTF_16LE2 = UTF_16LE;
            Intrinsics.checkNotNullExpressionValue(UTF_16LE2, "UTF_16LE");
            String str = new String(this.bytes, i6 + 2, s * 2, UTF_16LE2);
            int length = patterns.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    arrayList.add(str);
                    break;
                }
                Pair<String, String> pair = patterns[i7];
                String component1 = pair.component1();
                String component2 = pair.component2();
                contains$default = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) component1, false, 2, (Object) null);
                if (contains$default) {
                    replace$default = StringsKt__StringsJVMKt.replace$default(str, component1, component2, false, 4, (Object) null);
                    arrayList.add(replace$default);
                    z = true;
                    break;
                }
                i7++;
                patterns = pairArr;
                length = length;
            }
            i5++;
            patterns = pairArr;
            asIntBuffer = asIntBuffer;
        }
        if (!z) {
            return false;
        }
        RawByteStream rawByteStream = new RawByteStream();
        rawByteStream.write(this.bytes, 0, i4);
        int[] iArr = new int[i3];
        for (int i8 = 0; i8 < i3; i8++) {
            iArr[i8] = rawByteStream.size() - i4;
            Object obj = arrayList.get(i8);
            Intrinsics.checkNotNullExpressionValue(obj, "strings[i]");
            String str2 = (String) obj;
            rawByteStream.write(toShortBytes(str2.length()));
            Charset UTF_16LE3 = UTF_16LE;
            Intrinsics.checkNotNullExpressionValue(UTF_16LE3, "UTF_16LE");
            if (str2 != null) {
                byte[] bytes = str2.getBytes(UTF_16LE3);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                rawByteStream.write(bytes);
                rawByteStream.write(0);
                rawByteStream.write(0);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        RawByteStream.align$default(rawByteStream, 0, 1, null);
        int size = (rawByteStream.size() - invoke) - i2;
        ByteBuffer order2 = ByteBuffer.wrap(rawByteStream.getOutBuf()).order(ByteOrder.LITTLE_ENDIAN);
        order2.putInt(4, order.getInt(4) + size);
        order2.putInt(i, size + i2);
        order2.position(invoke + 28);
        IntBuffer asIntBuffer2 = order2.asIntBuffer();
        for (int i9 : iArr) {
            asIntBuffer2.put(i9);
        }
        int i10 = invoke + i2;
        byte[] bArr = this.bytes;
        rawByteStream.write(bArr, i10, bArr.length - i10);
        byte[] byteArray = rawByteStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "baos.toByteArray()");
        this.bytes = byteArray;
        return true;
    }

    private final byte[] toShortBytes(int i) {
        ByteBuffer order = ByteBuffer.allocate(2).order(ByteOrder.LITTLE_ENDIAN);
        order.putShort((short) i);
        byte[] array = order.array();
        Intrinsics.checkNotNullExpressionValue(array, "b.array()");
        return array;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nR\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/AXML$RawByteStream;", "Ljava/io/ByteArrayOutputStream;", "()V", "outBuf", "", "getOutBuf", "()[B", "align", "", "alignment", "", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    private static final class RawByteStream extends ByteArrayOutputStream {
        @NotNull
        public final byte[] getOutBuf() {
            byte[] buf = ((ByteArrayOutputStream) this).buf;
            Intrinsics.checkNotNullExpressionValue(buf, "buf");
            return buf;
        }

        public static /* synthetic */ void align$default(RawByteStream rawByteStream, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 4;
            }
            rawByteStream.align(i);
        }

        public final void align(int i) {
            int i2 = ((ByteArrayOutputStream) this).count;
            int i3 = ((((i2 + i) - 1) / i) * i) - i2;
            for (int i4 = 0; i4 < i3; i4++) {
                write(0);
            }
        }
    }
}
