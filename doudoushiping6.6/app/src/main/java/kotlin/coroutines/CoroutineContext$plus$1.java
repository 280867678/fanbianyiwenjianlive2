package kotlin.coroutines;

import kotlin.AbstractC19741t;
import kotlin.coroutines.AbstractC19342e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m10020e = {"<anonymous>", "Lkotlin/coroutines/CoroutineContext;", "acc", "element", "Lkotlin/coroutines/CoroutineContext$Element;", "invoke"})
/* loaded from: classes.dex */
public final class CoroutineContext$plus$1 extends Lambda implements AbstractC19529m<AbstractC19342e, AbstractC19342e.AbstractC19344b, AbstractC19342e> {
    public static final CoroutineContext$plus$1 INSTANCE = new CoroutineContext$plus$1();

    CoroutineContext$plus$1() {
        super(2);
    }

    @AbstractC21186d
    public final AbstractC19342e invoke(@AbstractC21186d AbstractC19342e acc, @AbstractC21186d AbstractC19342e.AbstractC19344b element) {
        CombinedContext combinedContext;
        C19563ae.m10736f(acc, "acc");
        C19563ae.m10736f(element, "element");
        AbstractC19342e minusKey = acc.minusKey(element.mo11456a());
        if (minusKey == EmptyCoroutineContext.INSTANCE) {
            return element;
        }
        AbstractC19337c cVar = (AbstractC19337c) minusKey.get(AbstractC19337c.f59903a);
        if (cVar == null) {
            combinedContext = new CombinedContext(minusKey, element);
        } else {
            AbstractC19342e minusKey2 = minusKey.minusKey(AbstractC19337c.f59903a);
            combinedContext = minusKey2 == EmptyCoroutineContext.INSTANCE ? new CombinedContext(element, cVar) : new CombinedContext(new CombinedContext(minusKey2, element), cVar);
        }
        return combinedContext;
    }
}
