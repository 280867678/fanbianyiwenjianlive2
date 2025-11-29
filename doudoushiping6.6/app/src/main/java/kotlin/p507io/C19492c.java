package kotlin.p507io;

import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import kotlin.AbstractC19639o;
import kotlin.AbstractC19741t;
import kotlin.C19640p;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19570al;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.reflect.AbstractC19672k;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0005\n\u0002\u0010\f\n\u0002\u0010\u0019\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\u0010\t\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0087\b\u001a\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\rH\u0087\b\u001a\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000eH\u0087\b\u001a\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000fH\u0087\b\u001a\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0010H\u0087\b\u001a\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0011H\u0087\b\u001a\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0012H\u0087\b\u001a\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0001H\u0087\b\u001a\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0013H\u0087\b\u001a\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0014H\u0087\b\u001a\t\u0010\u0015\u001a\u00020\nH\u0087\b\u001a\u0013\u0010\u0015\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0087\b\u001a\u0011\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\rH\u0087\b\u001a\u0011\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000eH\u0087\b\u001a\u0011\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000fH\u0087\b\u001a\u0011\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0010H\u0087\b\u001a\u0011\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0011H\u0087\b\u001a\u0011\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0012H\u0087\b\u001a\u0011\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0001H\u0087\b\u001a\u0011\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0013H\u0087\b\u001a\u0011\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0014H\u0087\b\u001a\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u001a\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\f\u0010\u001a\u001a\u00020\r*\u00020\u001bH\u0002\u001a\f\u0010\u001c\u001a\u00020\n*\u00020\u001dH\u0002\u001a\u0018\u0010\u001e\u001a\u00020\n*\u00020\u001b2\n\u0010\u001f\u001a\u00060 j\u0002`!H\u0002\u001a$\u0010\"\u001a\u00020\r*\u00020\u00042\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\rH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006'"}, m10020e = {"BUFFER_SIZE", "", "LINE_SEPARATOR_MAX_LENGTH", "decoder", "Ljava/nio/charset/CharsetDecoder;", "getDecoder", "()Ljava/nio/charset/CharsetDecoder;", "decoder$delegate", "Lkotlin/Lazy;", SharePatchInfo.FINGER_PRINT, "", C17720u.f56325aw, "", "", "", "", "", "", "", "", "", "println", "readLine", "", "inputStream", "Ljava/io/InputStream;", "endsWithLineSeparator", "Ljava/nio/CharBuffer;", "flipBack", "Ljava/nio/Buffer;", "offloadPrefixTo", "builder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "tryDecode", "byteBuffer", "Ljava/nio/ByteBuffer;", "charBuffer", "isEndOfStream", "kotlin-stdlib"})
@AbstractC19544e(m10785a = "ConsoleKt")
/* renamed from: kotlin.io.c */
/* loaded from: classes.dex */
public final class C19492c {

    /* renamed from: b */
    private static final int f60051b = 32;

    /* renamed from: c */
    private static final int f60052c = 2;

    /* renamed from: a */
    static final /* synthetic */ AbstractC19672k[] f60050a = {C19570al.m10694a(new PropertyReference0Impl(C19570al.m10688b(C19492c.class, "kotlin-stdlib"), "decoder", "getDecoder()Ljava/nio/charset/CharsetDecoder;"))};

    /* renamed from: d */
    private static final AbstractC19639o f60053d = C19640p.m10403a((AbstractC19517a) ConsoleKt$decoder$2.INSTANCE);

    /* renamed from: c */
    private static final CharsetDecoder m10911c() {
        AbstractC19639o oVar = f60053d;
        AbstractC19672k kVar = f60050a[0];
        return (CharsetDecoder) oVar.getValue();
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m10930a(Object obj) {
        System.out.print(obj);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m10933a(int i) {
        System.out.print(i);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m10932a(long j) {
        System.out.print(j);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m10937a(byte b) {
        System.out.print(Byte.valueOf(b));
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m10925a(short s) {
        System.out.print(Short.valueOf(s));
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m10936a(char c) {
        System.out.print(c);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m10924a(boolean z) {
        System.out.print(z);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m10934a(float f) {
        System.out.print(f);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m10935a(double d) {
        System.out.print(d);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m10923a(char[] cArr) {
        System.out.print(cArr);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final void m10915b(Object obj) {
        System.out.println(obj);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final void m10917b(int i) {
        System.out.println(i);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final void m10916b(long j) {
        System.out.println(j);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final void m10921b(byte b) {
        System.out.println(Byte.valueOf(b));
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final void m10914b(short s) {
        System.out.println(Short.valueOf(s));
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final void m10920b(char c) {
        System.out.println(c);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final void m10913b(boolean z) {
        System.out.println(z);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final void m10918b(float f) {
        System.out.println(f);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final void m10919b(double d) {
        System.out.println(d);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final void m10912b(char[] cArr) {
        System.out.println(cArr);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final void m10922b() {
        System.out.println();
    }

    @AbstractC21187e
    /* renamed from: a */
    public static final String m10938a() {
        InputStream inputStream = System.in;
        C19563ae.m10749b(inputStream, "System.`in`");
        return m10931a(inputStream, m10911c());
    }

    @AbstractC21187e
    /* renamed from: a */
    public static final String m10931a(@AbstractC21186d InputStream inputStream, @AbstractC21186d CharsetDecoder decoder) {
        C19563ae.m10736f(inputStream, "inputStream");
        C19563ae.m10736f(decoder, "decoder");
        if (decoder.maxCharsPerByte() <= ((float) 1)) {
            ByteBuffer byteBuffer = ByteBuffer.allocate(32);
            CharBuffer charBuffer = CharBuffer.allocate(4);
            StringBuilder sb = new StringBuilder();
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            do {
                byteBuffer.put((byte) read);
                C19563ae.m10749b(byteBuffer, "byteBuffer");
                C19563ae.m10749b(charBuffer, "charBuffer");
                if (m10926a(decoder, byteBuffer, charBuffer, false)) {
                    if (m10928a(charBuffer)) {
                        break;
                    } else if (charBuffer.remaining() < 2) {
                        m10927a(charBuffer, sb);
                    }
                }
                read = inputStream.read();
            } while (read != -1);
            m10926a(decoder, byteBuffer, charBuffer, true);
            decoder.reset();
            int position = charBuffer.position();
            if (position > 0 && charBuffer.get(position - 1) == '\n' && position - 1 > 0 && charBuffer.get(position - 1) == '\r') {
                position--;
            }
            charBuffer.flip();
            for (int i = 0; i < position; i++) {
                sb.append(charBuffer.get());
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("Encodings with multiple chars per byte are not supported".toString());
    }

    /* renamed from: a */
    private static final boolean m10926a(@AbstractC21186d CharsetDecoder charsetDecoder, ByteBuffer byteBuffer, CharBuffer charBuffer, boolean z) {
        int position = charBuffer.position();
        byteBuffer.flip();
        CoderResult decode = charsetDecoder.decode(byteBuffer, charBuffer, z);
        if (decode.isError()) {
            decode.throwException();
        }
        boolean z2 = charBuffer.position() > position;
        if (z2) {
            byteBuffer.clear();
        } else {
            m10929a((Buffer) byteBuffer);
        }
        return z2;
    }

    /* renamed from: a */
    private static final boolean m10928a(@AbstractC21186d CharBuffer charBuffer) {
        int position = charBuffer.position();
        return position > 0 && charBuffer.get(position - 1) == '\n';
    }

    /* renamed from: a */
    private static final void m10929a(@AbstractC21186d Buffer buffer) {
        buffer.position(buffer.limit());
        buffer.limit(buffer.capacity());
    }

    /* renamed from: a */
    private static final void m10927a(@AbstractC21186d CharBuffer charBuffer, StringBuilder sb) {
        charBuffer.flip();
        int limit = charBuffer.limit() - 1;
        for (int i = 0; i < limit; i++) {
            sb.append(charBuffer.get());
        }
        charBuffer.compact();
    }
}
