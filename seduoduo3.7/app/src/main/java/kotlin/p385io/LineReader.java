package kotlin.p385io;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Console.kt */
/* renamed from: kotlin.io.LineReader */
/* loaded from: classes.dex */
public final class LineReader {

    /* renamed from: a */
    public static CharsetDecoder f40503a;

    /* renamed from: d */
    public static final ByteBuffer f40506d;

    /* renamed from: e */
    public static final CharBuffer f40507e;
    @NotNull

    /* renamed from: g */
    public static final LineReader f40509g = new LineReader();

    /* renamed from: b */
    public static final byte[] f40504b = new byte[32];

    /* renamed from: c */
    public static final char[] f40505c = new char[32];

    /* renamed from: f */
    public static final StringBuilder f40508f = new StringBuilder();

    static {
        ByteBuffer wrap = ByteBuffer.wrap(f40504b);
        Intrinsics.m3926b(wrap, "ByteBuffer.wrap(bytes)");
        f40506d = wrap;
        CharBuffer wrap2 = CharBuffer.wrap(f40505c);
        Intrinsics.m3926b(wrap2, "CharBuffer.wrap(chars)");
        f40507e = wrap2;
    }

    /* renamed from: a */
    public static final /* synthetic */ CharsetDecoder m3966a(LineReader lineReader) {
        CharsetDecoder charsetDecoder = f40503a;
        if (charsetDecoder != null) {
            return charsetDecoder;
        }
        Intrinsics.m3918f("decoder");
        throw null;
    }
}
