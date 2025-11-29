package kotlin.sequences;

import androidx.exifinterface.media.ExifInterface;
import com.slzhibo.library.p115ui.view.widget.pickView.utils.LunarCalendar;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m104d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlin/sequences/SequenceScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m103k = 3, m102mv = {1, 4, 0})
@DebugMetadata(m96c = "kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1", m95f = "_Sequences.kt", m94i = {0, 1, 1, 1, 1}, m93l = {LunarCalendar.MAX_YEAR, 2104}, m92m = "invokeSuspend", m91n = {"$this$sequence", "$this$sequence", "index", "accumulator", "element"}, m90s = {"L$0", "L$0", "I$0", "L$1", "L$2"})
/* loaded from: classes12.dex */
final class SequencesKt___SequencesKt$runningFoldIndexed$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super R>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $initial;
    final /* synthetic */ Function3 $operation;
    final /* synthetic */ Sequence $this_runningFoldIndexed;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* renamed from: p$ */
    private SequenceScope f4434p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$runningFoldIndexed$1(Sequence sequence, Object obj, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.$this_runningFoldIndexed = sequence;
        this.$initial = obj;
        this.$operation = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        SequencesKt___SequencesKt$runningFoldIndexed$1 sequencesKt___SequencesKt$runningFoldIndexed$1 = new SequencesKt___SequencesKt$runningFoldIndexed$1(this.$this_runningFoldIndexed, this.$initial, this.$operation, completion);
        sequencesKt___SequencesKt$runningFoldIndexed$1.f4434p$ = (SequenceScope) obj;
        return sequencesKt___SequencesKt$runningFoldIndexed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((SequencesKt___SequencesKt$runningFoldIndexed$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        SequencesKt___SequencesKt$runningFoldIndexed$1 sequencesKt___SequencesKt$runningFoldIndexed$1;
        SequenceScope sequenceScope;
        Object obj2;
        Object obj3;
        Iterator it2;
        int i;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            sequenceScope = this.f4434p$;
            Object obj4 = this.$initial;
            this.L$0 = sequenceScope;
            this.label = 1;
            if (sequenceScope.yield(obj4, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i2 == 1) {
            sequenceScope = (SequenceScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i2 == 2) {
            it2 = (Iterator) this.L$3;
            obj3 = this.L$1;
            i = this.I$0;
            sequenceScope = (SequenceScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            sequencesKt___SequencesKt$runningFoldIndexed$1 = this;
            obj2 = coroutine_suspended;
            while (it2.hasNext()) {
                Object next = it2.next();
                Function3 function3 = sequencesKt___SequencesKt$runningFoldIndexed$1.$operation;
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                obj3 = function3.invoke(Boxing.boxInt(i), obj3, next);
                sequencesKt___SequencesKt$runningFoldIndexed$1.L$0 = sequenceScope;
                sequencesKt___SequencesKt$runningFoldIndexed$1.I$0 = i3;
                sequencesKt___SequencesKt$runningFoldIndexed$1.L$1 = obj3;
                sequencesKt___SequencesKt$runningFoldIndexed$1.L$2 = next;
                sequencesKt___SequencesKt$runningFoldIndexed$1.L$3 = it2;
                sequencesKt___SequencesKt$runningFoldIndexed$1.label = 2;
                if (sequenceScope.yield(obj3, sequencesKt___SequencesKt$runningFoldIndexed$1) == obj2) {
                    return obj2;
                }
                i = i3;
            }
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj3 = this.$initial;
        it2 = this.$this_runningFoldIndexed.iterator();
        sequencesKt___SequencesKt$runningFoldIndexed$1 = this;
        obj2 = coroutine_suspended;
        i = 0;
        while (it2.hasNext()) {
        }
        return Unit.INSTANCE;
    }
}
