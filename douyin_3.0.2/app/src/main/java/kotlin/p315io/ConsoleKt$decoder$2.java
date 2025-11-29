package kotlin.p315io;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.Metadata;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;

/* compiled from: Console.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m3936d2 = {"<anonymous>", "Ljava/nio/charset/CharsetDecoder;", "kotlin.jvm.PlatformType", "invoke"}, m3935k = 3, m3934mv = {1, 1, 15})
/* renamed from: kotlin.io.ConsoleKt$decoder$2 */
/* loaded from: classes2.dex */
final class ConsoleKt$decoder$2 extends Lambda implements Functions<CharsetDecoder> {
    public static final ConsoleKt$decoder$2 INSTANCE = new ConsoleKt$decoder$2();

    ConsoleKt$decoder$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Functions
    public final CharsetDecoder invoke() {
        return Charset.defaultCharset().newDecoder();
    }
}
