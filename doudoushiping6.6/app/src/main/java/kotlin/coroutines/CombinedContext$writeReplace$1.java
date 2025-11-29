package kotlin.coroutines;

import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.coroutines.AbstractC19342e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m10020e = {"<anonymous>", "", "<anonymous parameter 0>", "element", "Lkotlin/coroutines/CoroutineContext$Element;", "invoke", "(Lkotlin/Unit;Lkotlin/coroutines/CoroutineContext$Element;)V"})
/* loaded from: classes.dex */
final class CombinedContext$writeReplace$1 extends Lambda implements AbstractC19529m<C19193bi, AbstractC19342e.AbstractC19344b, C19193bi> {
    final /* synthetic */ AbstractC19342e[] $elements;
    final /* synthetic */ Ref.IntRef $index;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedContext$writeReplace$1(AbstractC19342e[] eVarArr, Ref.IntRef intRef) {
        super(2);
        this.$elements = eVarArr;
        this.$index = intRef;
    }

    @Override // kotlin.jvm.p509a.AbstractC19529m
    public /* bridge */ /* synthetic */ C19193bi invoke(C19193bi biVar, AbstractC19342e.AbstractC19344b bVar) {
        invoke2(biVar, bVar);
        return C19193bi.f59810a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(@AbstractC21186d C19193bi biVar, @AbstractC21186d AbstractC19342e.AbstractC19344b element) {
        C19563ae.m10736f(biVar, "<anonymous parameter 0>");
        C19563ae.m10736f(element, "element");
        AbstractC19342e[] eVarArr = this.$elements;
        Ref.IntRef intRef = this.$index;
        int i = intRef.element;
        intRef.element = i + 1;
        eVarArr[i] = element;
    }
}
