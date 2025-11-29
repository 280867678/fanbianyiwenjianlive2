package kotlin.coroutines.experimental;

import kotlin.AbstractC19741t;
import kotlin.coroutines.experimental.AbstractC19371e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m10020e = {"<anonymous>", "", "acc", "element", "Lkotlin/coroutines/experimental/CoroutineContext$Element;", "invoke"})
/* loaded from: classes.dex */
final class CombinedContext$toString$1 extends Lambda implements AbstractC19529m<String, AbstractC19371e.AbstractC19373b, String> {
    public static final CombinedContext$toString$1 INSTANCE = new CombinedContext$toString$1();

    CombinedContext$toString$1() {
        super(2);
    }

    @AbstractC21186d
    public final String invoke(@AbstractC21186d String acc, @AbstractC21186d AbstractC19371e.AbstractC19373b element) {
        C19563ae.m10736f(acc, "acc");
        C19563ae.m10736f(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + ", " + element;
    }
}
