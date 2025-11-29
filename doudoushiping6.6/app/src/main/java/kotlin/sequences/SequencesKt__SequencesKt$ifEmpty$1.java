package kotlin.sequences;

import android.support.p014f.C0460a;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.C19147ag;
import kotlin.C19193bi;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.intrinsics.C19397a;
import kotlin.coroutines.jvm.internal.AbstractC19403d;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "Lkotlin/sequences/SequenceScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"})
@AbstractC19403d(m11373b = "Sequences.kt", m11372c = {67, 69}, m11371d = {"$this$sequence", "iterator", "$this$sequence", "iterator"}, m11370e = {"L$0", "L$1", "L$0", "L$1"}, m11369f = {0, 0, 1, 1}, m11368g = "invokeSuspend", m11367h = "kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1")
/* loaded from: classes.dex */
final class SequencesKt__SequencesKt$ifEmpty$1 extends RestrictedSuspendLambda implements AbstractC19529m<AbstractC19712o<? super T>, AbstractC19336b<? super C19193bi>, Object> {
    final /* synthetic */ AbstractC19517a $defaultValue;
    final /* synthetic */ AbstractC19710m $this_ifEmpty;
    Object L$0;
    Object L$1;
    int label;

    /* renamed from: p$ */
    private AbstractC19712o f60226p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt__SequencesKt$ifEmpty$1(AbstractC19710m mVar, AbstractC19517a aVar, AbstractC19336b bVar) {
        super(2, bVar);
        this.$this_ifEmpty = mVar;
        this.$defaultValue = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @AbstractC21186d
    public final AbstractC19336b<C19193bi> create(@AbstractC21187e Object obj, @AbstractC21186d AbstractC19336b<?> completion) {
        C19563ae.m10736f(completion, "completion");
        SequencesKt__SequencesKt$ifEmpty$1 sequencesKt__SequencesKt$ifEmpty$1 = new SequencesKt__SequencesKt$ifEmpty$1(this.$this_ifEmpty, this.$defaultValue, completion);
        sequencesKt__SequencesKt$ifEmpty$1.f60226p$ = (AbstractC19712o) obj;
        return sequencesKt__SequencesKt$ifEmpty$1;
    }

    @Override // kotlin.jvm.p509a.AbstractC19529m
    public final Object invoke(Object obj, AbstractC19336b<? super C19193bi> bVar) {
        return ((SequencesKt__SequencesKt$ifEmpty$1) create(obj, bVar)).invokeSuspend(C19193bi.f59810a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @AbstractC21187e
    public final Object invokeSuspend(@AbstractC21186d Object obj) {
        Object b = C19397a.m11384b();
        int i = this.label;
        if (i == 0) {
            C19147ag.m14498a(obj);
            AbstractC19712o oVar = this.f60226p$;
            Iterator a = this.$this_ifEmpty.mo9448a();
            if (a.hasNext()) {
                this.L$0 = oVar;
                this.L$1 = a;
                this.label = 1;
                if (oVar.mo10221a(a, (AbstractC19336b<? super C19193bi>) this) == b) {
                    return b;
                }
            } else {
                this.L$0 = oVar;
                this.L$1 = a;
                this.label = 2;
                if (oVar.m10220a((AbstractC19710m) this.$defaultValue.invoke(), (AbstractC19336b<? super C19193bi>) this) == b) {
                    return b;
                }
            }
        } else if (i == 1 || i == 2) {
            Iterator it2 = (Iterator) this.L$1;
            AbstractC19712o oVar2 = (AbstractC19712o) this.L$0;
            C19147ag.m14498a(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return C19193bi.f59810a;
    }
}
