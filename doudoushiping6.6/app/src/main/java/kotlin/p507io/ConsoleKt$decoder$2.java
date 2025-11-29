package kotlin.p507io;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19517a;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m10020e = {"<anonymous>", "Ljava/nio/charset/CharsetDecoder;", "kotlin.jvm.PlatformType", "invoke"})
/* renamed from: kotlin.io.ConsoleKt$decoder$2 */
/* loaded from: classes.dex */
final class ConsoleKt$decoder$2 extends Lambda implements AbstractC19517a<CharsetDecoder> {
    public static final ConsoleKt$decoder$2 INSTANCE = new ConsoleKt$decoder$2();

    ConsoleKt$decoder$2() {
        super(0);
    }

    @Override // kotlin.jvm.p509a.AbstractC19517a
    public final CharsetDecoder invoke() {
        return Charset.defaultCharset().newDecoder();
    }
}
