package kotlin.sequences;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.util.C1050l;
import com.slzhibo.library.utils.live.vod.widget.PlayStateParams;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m104d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "C", "R", "Lkotlin/sequences/SequenceScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m103k = 3, m102mv = {1, 4, 0})
@DebugMetadata(m96c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", m95f = "Sequences.kt", m94i = {0, 0, 0, 0}, m93l = {PlayStateParams.STATE_PREPARING}, m92m = "invokeSuspend", m91n = {"$this$sequence", "index", "element", C1050l.f661c}, m90s = {"L$0", "I$0", "L$1", "L$3"})
/* loaded from: classes12.dex */
final class SequencesKt__SequencesKt$flatMapIndexed$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super R>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1 $iterator;
    final /* synthetic */ Sequence $source;
    final /* synthetic */ Function2 $transform;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* renamed from: p$ */
    private SequenceScope f4430p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt__SequencesKt$flatMapIndexed$1(Sequence sequence, Function2 function2, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$source = sequence;
        this.$transform = function2;
        this.$iterator = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        SequencesKt__SequencesKt$flatMapIndexed$1 sequencesKt__SequencesKt$flatMapIndexed$1 = new SequencesKt__SequencesKt$flatMapIndexed$1(this.$source, this.$transform, this.$iterator, completion);
        sequencesKt__SequencesKt$flatMapIndexed$1.f4430p$ = (SequenceScope) obj;
        return sequencesKt__SequencesKt$flatMapIndexed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((SequencesKt__SequencesKt$flatMapIndexed$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        SequencesKt__SequencesKt$flatMapIndexed$1 sequencesKt__SequencesKt$flatMapIndexed$1;
        SequenceScope sequenceScope;
        Object obj2;
        Iterator it2;
        int i;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            sequenceScope = this.f4430p$;
            it2 = this.$source.iterator();
            sequencesKt__SequencesKt$flatMapIndexed$1 = this;
            obj2 = coroutine_suspended;
            i = 0;
        } else if (i2 == 1) {
            it2 = (Iterator) this.L$2;
            i = this.I$0;
            sequenceScope = (SequenceScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            sequencesKt__SequencesKt$flatMapIndexed$1 = this;
            obj2 = coroutine_suspended;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it2.hasNext()) {
            Object next = it2.next();
            Function2 function2 = sequencesKt__SequencesKt$flatMapIndexed$1.$transform;
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Object invoke = function2.invoke(Boxing.boxInt(i), next);
            sequencesKt__SequencesKt$flatMapIndexed$1.L$0 = sequenceScope;
            sequencesKt__SequencesKt$flatMapIndexed$1.I$0 = i3;
            sequencesKt__SequencesKt$flatMapIndexed$1.L$1 = next;
            sequencesKt__SequencesKt$flatMapIndexed$1.L$2 = it2;
            sequencesKt__SequencesKt$flatMapIndexed$1.L$3 = invoke;
            sequencesKt__SequencesKt$flatMapIndexed$1.label = 1;
            if (sequenceScope.yieldAll((Iterator) sequencesKt__SequencesKt$flatMapIndexed$1.$iterator.invoke(invoke), sequencesKt__SequencesKt$flatMapIndexed$1) == obj2) {
                return obj2;
            }
            i = i3;
        }
        return Unit.INSTANCE;
    }
}
