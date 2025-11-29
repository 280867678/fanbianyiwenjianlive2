package kotlin.coroutines.experimental;

import kotlin.AbstractC19741t;
import kotlin.coroutines.experimental.AbstractC19371e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m10020e = {"<anonymous>", "Lkotlin/coroutines/experimental/CoroutineContext;", "acc", "element", "Lkotlin/coroutines/experimental/CoroutineContext$Element;", "invoke"})
/* loaded from: classes.dex */
public final class CoroutineContext$plus$1 extends Lambda implements AbstractC19529m<AbstractC19371e, AbstractC19371e.AbstractC19373b, AbstractC19371e> {
    public static final CoroutineContext$plus$1 INSTANCE = new CoroutineContext$plus$1();

    CoroutineContext$plus$1() {
        super(2);
    }

    @AbstractC21186d
    public final AbstractC19371e invoke(@AbstractC21186d AbstractC19371e acc, @AbstractC21186d AbstractC19371e.AbstractC19373b element) {
        C19354b bVar;
        C19563ae.m10736f(acc, "acc");
        C19563ae.m10736f(element, "element");
        AbstractC19371e b = acc.mo11410b(element.mo11427a());
        if (b == C19377g.f59934a) {
            return element;
        }
        AbstractC19368d dVar = (AbstractC19368d) b.mo11412a(AbstractC19368d.f59932a);
        if (dVar == null) {
            bVar = new C19354b(b, element);
        } else {
            AbstractC19371e b2 = b.mo11410b(AbstractC19368d.f59932a);
            bVar = b2 == C19377g.f59934a ? new C19354b(element, dVar) : new C19354b(new C19354b(b2, element), dVar);
        }
        return bVar;
    }
}
