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
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "R", "Lkotlin/sequences/SequenceScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"})
@AbstractC19403d(m11373b = "_Sequences.kt", m11372c = {1702}, m11371d = {"$this$result", "iterator", "current", "next"}, m11370e = {"L$0", "L$1", "L$2", "L$3"}, m11369f = {0, 0, 0, 0}, m11368g = "invokeSuspend", m11367h = "kotlin.sequences.SequencesKt___SequencesKt$zipWithNext$2")
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$zipWithNext$2 extends RestrictedSuspendLambda implements AbstractC19529m<AbstractC19712o<? super R>, AbstractC19336b<? super C19193bi>, Object> {
    final /* synthetic */ AbstractC19710m $this_zipWithNext;
    final /* synthetic */ AbstractC19529m $transform;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* renamed from: p$ */
    private AbstractC19712o f60227p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$zipWithNext$2(AbstractC19710m mVar, AbstractC19529m mVar2, AbstractC19336b bVar) {
        super(2, bVar);
        this.$this_zipWithNext = mVar;
        this.$transform = mVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @AbstractC21186d
    public final AbstractC19336b<C19193bi> create(@AbstractC21187e Object obj, @AbstractC21186d AbstractC19336b<?> completion) {
        C19563ae.m10736f(completion, "completion");
        SequencesKt___SequencesKt$zipWithNext$2 sequencesKt___SequencesKt$zipWithNext$2 = new SequencesKt___SequencesKt$zipWithNext$2(this.$this_zipWithNext, this.$transform, completion);
        sequencesKt___SequencesKt$zipWithNext$2.f60227p$ = (AbstractC19712o) obj;
        return sequencesKt___SequencesKt$zipWithNext$2;
    }

    @Override // kotlin.jvm.p509a.AbstractC19529m
    public final Object invoke(Object obj, AbstractC19336b<? super C19193bi> bVar) {
        return ((SequencesKt___SequencesKt$zipWithNext$2) create(obj, bVar)).invokeSuspend(C19193bi.f59810a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @AbstractC21187e
    public final Object invokeSuspend(@AbstractC21186d Object obj) {
        SequencesKt___SequencesKt$zipWithNext$2 sequencesKt___SequencesKt$zipWithNext$2;
        AbstractC19712o oVar;
        Iterator it2;
        Object obj2;
        Object obj3;
        Object b = C19397a.m11384b();
        int i = this.label;
        if (i == 0) {
            C19147ag.m14498a(obj);
            oVar = this.f60227p$;
            Iterator a = this.$this_zipWithNext.mo9448a();
            if (!a.hasNext()) {
                return C19193bi.f59810a;
            }
            Object next = a.next();
            sequencesKt___SequencesKt$zipWithNext$2 = this;
            obj2 = b;
            obj3 = next;
            it2 = a;
        } else if (i == 1) {
            obj3 = this.L$3;
            Object obj4 = this.L$2;
            it2 = (Iterator) this.L$1;
            oVar = (AbstractC19712o) this.L$0;
            C19147ag.m14498a(obj);
            sequencesKt___SequencesKt$zipWithNext$2 = this;
            obj2 = b;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it2.hasNext()) {
            Object next2 = it2.next();
            Object invoke = sequencesKt___SequencesKt$zipWithNext$2.$transform.invoke(obj3, next2);
            sequencesKt___SequencesKt$zipWithNext$2.L$0 = oVar;
            sequencesKt___SequencesKt$zipWithNext$2.L$1 = it2;
            sequencesKt___SequencesKt$zipWithNext$2.L$2 = obj3;
            sequencesKt___SequencesKt$zipWithNext$2.L$3 = next2;
            sequencesKt___SequencesKt$zipWithNext$2.label = 1;
            if (oVar.mo10222a((AbstractC19712o) invoke, (AbstractC19336b<? super C19193bi>) sequencesKt___SequencesKt$zipWithNext$2) == obj2) {
                return obj2;
            }
            obj3 = next2;
        }
        return C19193bi.f59810a;
    }
}
