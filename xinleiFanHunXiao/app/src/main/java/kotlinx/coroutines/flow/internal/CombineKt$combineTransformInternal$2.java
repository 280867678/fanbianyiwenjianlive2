package kotlinx.coroutines.flow.internal;

import com.tencent.smtt.sdk.TbsListener;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.selects.SelectBuilderImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\u00020\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T1", "T2", "R", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2", f = "Combine.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {TbsListener.ErrorCode.NEEDDOWNLOAD_4}, m = "invokeSuspend", n = {"$this$coroutineScope", "firstChannel", "secondChannel", "firstValue", "secondValue", "firstIsClosed", "secondIsClosed"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes3.dex */
public final class CombineKt$combineTransformInternal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Flow $first;
    final /* synthetic */ Flow $second;
    final /* synthetic */ FlowCollector $this_combineTransformInternal;
    final /* synthetic */ Function4 $transform;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    private CoroutineScope p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineKt$combineTransformInternal$2(FlowCollector flowCollector, Flow flow, Flow flow2, Function4 function4, Continuation continuation) {
        super(2, continuation);
        this.$this_combineTransformInternal = flowCollector;
        this.$first = flow;
        this.$second = flow2;
        this.$transform = function4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        CombineKt$combineTransformInternal$2 combineKt$combineTransformInternal$2 = new CombineKt$combineTransformInternal$2(this.$this_combineTransformInternal, this.$first, this.$second, this.$transform, continuation);
        combineKt$combineTransformInternal$2.p$ = (CoroutineScope) obj;
        return combineKt$combineTransformInternal$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CombineKt$combineTransformInternal$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:15|(1:40)|16|17|38|18|(1:20)(1:21)|22|(1:24)(1:25)|30|(1:32)|33|(1:35)(17:36|37|9|(1:11)|15|40|16|17|38|18|(0)(0)|22|(0)(0)|30|(0)|33|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x010d, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0113, code lost:
        r3.handleBuilderException(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b4 A[Catch: all -> 0x010d, TryCatch #0 {all -> 0x010d, blocks: (B:18:0x00ae, B:21:0x00b4, B:22:0x00d4, B:25:0x00ec), top: B:38:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ec A[Catch: all -> 0x010d, TRY_LEAVE, TryCatch #0 {all -> 0x010d, blocks: (B:18:0x00ae, B:21:0x00b4, B:22:0x00d4, B:25:0x00ec), top: B:38:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0128  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0128 -> B:37:0x0129). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        Object obj2;
        Ref.BooleanRef booleanRef;
        CoroutineScope coroutineScope;
        Ref.ObjectRef objectRef;
        Ref.BooleanRef booleanRef2;
        Ref.ObjectRef objectRef2;
        ReceiveChannel receiveChannel;
        ReceiveChannel receiveChannel2;
        CombineKt$combineTransformInternal$2 combineKt$combineTransformInternal$2;
        Object obj3;
        SelectBuilderImpl selectBuilderImpl;
        Object result;
        Object coroutine_suspended2;
        boolean z;
        boolean z2;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope2 = this.p$;
            receiveChannel2 = CombineKt.asFairChannel(coroutineScope2, this.$first);
            receiveChannel = CombineKt.asFairChannel(coroutineScope2, this.$second);
            objectRef2 = new Ref.ObjectRef();
            objectRef2.element = null;
            objectRef = new Ref.ObjectRef();
            objectRef.element = null;
            booleanRef2 = new Ref.BooleanRef();
            booleanRef2.element = false;
            booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            obj2 = coroutine_suspended;
            coroutineScope = coroutineScope2;
            combineKt$combineTransformInternal$2 = this;
            if (!booleanRef2.element) {
            }
            combineKt$combineTransformInternal$2.L$0 = coroutineScope;
            combineKt$combineTransformInternal$2.L$1 = receiveChannel2;
            combineKt$combineTransformInternal$2.L$2 = receiveChannel;
            combineKt$combineTransformInternal$2.L$3 = objectRef2;
            combineKt$combineTransformInternal$2.L$4 = objectRef;
            combineKt$combineTransformInternal$2.L$5 = booleanRef2;
            combineKt$combineTransformInternal$2.L$6 = booleanRef;
            combineKt$combineTransformInternal$2.L$7 = combineKt$combineTransformInternal$2;
            combineKt$combineTransformInternal$2.label = i2;
            SelectBuilderImpl selectBuilderImpl2 = new SelectBuilderImpl(combineKt$combineTransformInternal$2);
            z = booleanRef2.element;
            selectBuilderImpl = selectBuilderImpl2;
            obj3 = obj2;
            CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1 combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1 = new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1(null, combineKt$combineTransformInternal$2, booleanRef2, receiveChannel2, objectRef2, objectRef, booleanRef, receiveChannel);
            if (!z) {
            }
            z2 = booleanRef.element;
            CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3 combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3 = new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3(null, combineKt$combineTransformInternal$2, booleanRef2, receiveChannel2, objectRef2, objectRef, booleanRef, receiveChannel);
            if (!z2) {
            }
            result = selectBuilderImpl.getResult();
            coroutine_suspended2 = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (result == coroutine_suspended2) {
            }
            if (result != obj3) {
            }
        } else if (i == 1) {
            CombineKt$combineTransformInternal$2 combineKt$combineTransformInternal$22 = (CombineKt$combineTransformInternal$2) this.L$7;
            booleanRef = (Ref.BooleanRef) this.L$6;
            booleanRef2 = (Ref.BooleanRef) this.L$5;
            objectRef = (Ref.ObjectRef) this.L$4;
            objectRef2 = (Ref.ObjectRef) this.L$3;
            receiveChannel = (ReceiveChannel) this.L$2;
            receiveChannel2 = (ReceiveChannel) this.L$1;
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            combineKt$combineTransformInternal$2 = this;
            i2 = 1;
            if (!booleanRef2.element && booleanRef.element) {
                return Unit.INSTANCE;
            }
            combineKt$combineTransformInternal$2.L$0 = coroutineScope;
            combineKt$combineTransformInternal$2.L$1 = receiveChannel2;
            combineKt$combineTransformInternal$2.L$2 = receiveChannel;
            combineKt$combineTransformInternal$2.L$3 = objectRef2;
            combineKt$combineTransformInternal$2.L$4 = objectRef;
            combineKt$combineTransformInternal$2.L$5 = booleanRef2;
            combineKt$combineTransformInternal$2.L$6 = booleanRef;
            combineKt$combineTransformInternal$2.L$7 = combineKt$combineTransformInternal$2;
            combineKt$combineTransformInternal$2.label = i2;
            SelectBuilderImpl selectBuilderImpl22 = new SelectBuilderImpl(combineKt$combineTransformInternal$2);
            try {
            } catch (Throwable th) {
                Throwable th2 = th;
                selectBuilderImpl = selectBuilderImpl22;
                obj3 = obj2;
            }
            z = booleanRef2.element;
            selectBuilderImpl = selectBuilderImpl22;
            obj3 = obj2;
            CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1 combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$12 = new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1(null, combineKt$combineTransformInternal$2, booleanRef2, receiveChannel2, objectRef2, objectRef, booleanRef, receiveChannel);
            if (!z) {
                selectBuilderImpl.invoke(receiveChannel2.getOnReceiveOrNull(), new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$2(combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$12, null, combineKt$combineTransformInternal$2, booleanRef2, receiveChannel2, objectRef2, objectRef, booleanRef, receiveChannel));
            }
            z2 = booleanRef.element;
            CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3 combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$32 = new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3(null, combineKt$combineTransformInternal$2, booleanRef2, receiveChannel2, objectRef2, objectRef, booleanRef, receiveChannel);
            if (!z2) {
                selectBuilderImpl.invoke(receiveChannel.getOnReceiveOrNull(), new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$4(combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$32, null, combineKt$combineTransformInternal$2, booleanRef2, receiveChannel2, objectRef2, objectRef, booleanRef, receiveChannel));
            }
            result = selectBuilderImpl.getResult();
            coroutine_suspended2 = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (result == coroutine_suspended2) {
                DebugProbesKt.probeCoroutineSuspended(combineKt$combineTransformInternal$2);
            }
            if (result != obj3) {
                return obj3;
            }
            obj2 = obj3;
            i2 = 1;
            if (!booleanRef2.element) {
            }
            combineKt$combineTransformInternal$2.L$0 = coroutineScope;
            combineKt$combineTransformInternal$2.L$1 = receiveChannel2;
            combineKt$combineTransformInternal$2.L$2 = receiveChannel;
            combineKt$combineTransformInternal$2.L$3 = objectRef2;
            combineKt$combineTransformInternal$2.L$4 = objectRef;
            combineKt$combineTransformInternal$2.L$5 = booleanRef2;
            combineKt$combineTransformInternal$2.L$6 = booleanRef;
            combineKt$combineTransformInternal$2.L$7 = combineKt$combineTransformInternal$2;
            combineKt$combineTransformInternal$2.label = i2;
            SelectBuilderImpl selectBuilderImpl222 = new SelectBuilderImpl(combineKt$combineTransformInternal$2);
            z = booleanRef2.element;
            selectBuilderImpl = selectBuilderImpl222;
            obj3 = obj2;
            CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1 combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$122 = new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1(null, combineKt$combineTransformInternal$2, booleanRef2, receiveChannel2, objectRef2, objectRef, booleanRef, receiveChannel);
            if (!z) {
            }
            z2 = booleanRef.element;
            CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3 combineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$322 = new CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3(null, combineKt$combineTransformInternal$2, booleanRef2, receiveChannel2, objectRef2, objectRef, booleanRef, receiveChannel);
            if (!z2) {
            }
            result = selectBuilderImpl.getResult();
            coroutine_suspended2 = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (result == coroutine_suspended2) {
            }
            if (result != obj3) {
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
