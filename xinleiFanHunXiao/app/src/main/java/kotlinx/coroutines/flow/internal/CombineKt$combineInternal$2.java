package kotlinx.coroutines.flow.internal;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.smtt.sdk.TbsListener;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.selects.SelectBuilderImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u00020\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {TbsListener.ErrorCode.NEEDDOWNLOAD_4}, m = "invokeSuspend", n = {"$this$coroutineScope", "size", "channels", "latestValues", "isClosed", "nonClosed", "remainingNulls"}, s = {"L$0", "I$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes3.dex */
public final class CombineKt$combineInternal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0 $arrayFactory;
    final /* synthetic */ Flow[] $flows;
    final /* synthetic */ FlowCollector $this_combineInternal;
    final /* synthetic */ Function3 $transform;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    private CoroutineScope p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineKt$combineInternal$2(FlowCollector flowCollector, Flow[] flowArr, Function0 function0, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.$this_combineInternal = flowCollector;
        this.$flows = flowArr;
        this.$arrayFactory = function0;
        this.$transform = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(this.$this_combineInternal, this.$flows, this.$arrayFactory, this.$transform, continuation);
        combineKt$combineInternal$2.p$ = (CoroutineScope) obj;
        return combineKt$combineInternal$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CombineKt$combineInternal$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0123 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0124 -> B:37:0x0127). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        Ref.IntRef intRef;
        Object obj2;
        CoroutineScope coroutineScope;
        Ref.IntRef intRef2;
        Boolean[] boolArr;
        Object[] objArr;
        ReceiveChannel[] receiveChannelArr;
        int i;
        CombineKt$combineInternal$2 combineKt$combineInternal$2;
        SelectBuilderImpl selectBuilderImpl;
        Object obj3;
        Throwable th;
        Object result;
        Object coroutine_suspended2;
        ReceiveChannel asFairChannel;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        int i3 = 1;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope2 = this.p$;
            i = this.$flows.length;
            receiveChannelArr = new ReceiveChannel[i];
            for (int i4 = 0; i4 < i; i4++) {
                asFairChannel = CombineKt.asFairChannel(coroutineScope2, this.$flows[Boxing.boxInt(i4).intValue()]);
                receiveChannelArr[i4] = asFairChannel;
            }
            objArr = new Object[i];
            boolArr = new Boolean[i];
            for (int i5 = 0; i5 < i; i5++) {
                Boxing.boxInt(i5).intValue();
                boolArr[i5] = Boxing.boxBoolean(false);
            }
            intRef2 = new Ref.IntRef();
            intRef2.element = i;
            Ref.IntRef intRef3 = new Ref.IntRef();
            intRef3.element = i;
            obj2 = coroutine_suspended;
            intRef = intRef3;
            coroutineScope = coroutineScope2;
            combineKt$combineInternal$2 = this;
            if (intRef2.element != 0) {
            }
        } else if (i2 == 1) {
            CombineKt$combineInternal$2 combineKt$combineInternal$22 = (CombineKt$combineInternal$2) this.L$6;
            intRef = (Ref.IntRef) this.L$5;
            intRef2 = (Ref.IntRef) this.L$4;
            boolArr = (Boolean[]) this.L$3;
            objArr = (Object[]) this.L$2;
            receiveChannelArr = (ReceiveChannel[]) this.L$1;
            int i6 = this.I$0;
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            combineKt$combineInternal$2 = this;
            i = i6;
            i3 = 1;
            if (intRef2.element != 0) {
                combineKt$combineInternal$2.L$0 = coroutineScope;
                combineKt$combineInternal$2.I$0 = i;
                combineKt$combineInternal$2.L$1 = receiveChannelArr;
                combineKt$combineInternal$2.L$2 = objArr;
                combineKt$combineInternal$2.L$3 = boolArr;
                combineKt$combineInternal$2.L$4 = intRef2;
                combineKt$combineInternal$2.L$5 = intRef;
                combineKt$combineInternal$2.L$6 = combineKt$combineInternal$2;
                combineKt$combineInternal$2.label = i3;
                SelectBuilderImpl selectBuilderImpl2 = new SelectBuilderImpl(combineKt$combineInternal$2);
                int i7 = 0;
                while (i7 < i) {
                    try {
                    } catch (Throwable th2) {
                        th = th2;
                        selectBuilderImpl = selectBuilderImpl2;
                        obj3 = obj2;
                        intRef = intRef;
                    }
                    boolean booleanValue = boolArr[i7].booleanValue();
                    ReceiveChannel receiveChannel = receiveChannelArr[i7];
                    selectBuilderImpl = selectBuilderImpl2;
                    obj3 = obj2;
                    intRef = intRef;
                    try {
                    } catch (Throwable th3) {
                        th = th3;
                        selectBuilderImpl.handleBuilderException(th);
                        result = selectBuilderImpl.getResult();
                        coroutine_suspended2 = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (result == coroutine_suspended2) {
                        }
                        if (result != obj3) {
                        }
                    }
                    CombineKt$combineInternal$2$invokeSuspend$$inlined$select$lambda$1 combineKt$combineInternal$2$invokeSuspend$$inlined$select$lambda$1 = new CombineKt$combineInternal$2$invokeSuspend$$inlined$select$lambda$1(i7, null, combineKt$combineInternal$2, i, boolArr, receiveChannelArr, objArr, intRef, intRef2);
                    if (!booleanValue) {
                        selectBuilderImpl.invoke(receiveChannel.getOnReceiveOrNull(), new CombineKt$combineInternal$2$invokeSuspend$$inlined$select$lambda$2(combineKt$combineInternal$2$invokeSuspend$$inlined$select$lambda$1, null, i7, combineKt$combineInternal$2, i, boolArr, receiveChannelArr, objArr, intRef, intRef2));
                    }
                    i7++;
                    selectBuilderImpl2 = selectBuilderImpl;
                    obj2 = obj3;
                    intRef = intRef;
                }
                selectBuilderImpl = selectBuilderImpl2;
                obj3 = obj2;
                intRef = intRef;
                result = selectBuilderImpl.getResult();
                coroutine_suspended2 = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (result == coroutine_suspended2) {
                    DebugProbesKt.probeCoroutineSuspended(combineKt$combineInternal$2);
                }
                if (result != obj3) {
                    return obj3;
                }
                obj2 = obj3;
                i3 = 1;
                if (intRef2.element != 0) {
                    return Unit.INSTANCE;
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
