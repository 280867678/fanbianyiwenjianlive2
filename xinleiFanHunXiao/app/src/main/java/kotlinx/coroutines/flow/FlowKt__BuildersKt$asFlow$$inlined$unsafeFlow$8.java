package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes2.dex */
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8 implements Flow<Long> {
    final /* synthetic */ long[] $this_asFlow$inlined;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¨\u0006\b"}, d2 = {"collect", "", ExifInterface.GPS_DIRECTION_TRUE, "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "continuation", "Lkotlin/coroutines/Continuation;", "", "kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8", f = "Builders.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {115}, m = "collect", n = {"this", "collector", "continuation", "$receiver", "$this$forEach$iv", "element$iv", "value"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8.this.collect(null, this);
        }
    }

    public FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8(long[] jArr) {
        this.$this_asFlow$inlined = jArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0098 -> B:19:0x009b). Please submit an issue!!! */
    @Override // kotlinx.coroutines.flow.Flow
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull FlowCollector<? super Long> flowCollector, @NotNull Continuation continuation) {
        AnonymousClass1 r2;
        Object coroutine_suspended;
        int i;
        Object obj;
        long[] jArr;
        Continuation continuation2;
        FlowCollector<? super Long> flowCollector2;
        long[] jArr2;
        int i2;
        int i3;
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8;
        FlowCollector<? super Long> flowCollector3;
        if (continuation instanceof AnonymousClass1) {
            r2 = (AnonymousClass1) continuation;
            int i4 = r2.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                r2.label = i4 - Integer.MIN_VALUE;
                Object obj2 = r2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = r2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    long[] jArr3 = this.$this_asFlow$inlined;
                    flowCollector2 = flowCollector;
                    jArr2 = jArr3;
                    jArr = jArr2;
                    continuation2 = r2;
                    obj = coroutine_suspended;
                    i2 = jArr3.length;
                    i3 = 0;
                    flowCollector3 = flowCollector2;
                    flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8 = this;
                    if (i3 < i2) {
                    }
                } else if (i == 1) {
                    long j = r2.J$1;
                    long j2 = r2.J$0;
                    i3 = r2.I$1;
                    i2 = r2.I$0;
                    jArr2 = (long[]) r2.L$5;
                    jArr = (long[]) r2.L$4;
                    FlowCollector<? super Long> flowCollector4 = (FlowCollector) r2.L$3;
                    continuation2 = (Continuation) r2.L$2;
                    flowCollector2 = (FlowCollector) r2.L$1;
                    flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8 = (FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8) r2.L$0;
                    ResultKt.throwOnFailure(obj2);
                    obj = coroutine_suspended;
                    int i5 = 1;
                    FlowCollector<? super Long> flowCollector5 = flowCollector4;
                    i3 += i5;
                    flowCollector3 = flowCollector5;
                    if (i3 < i2) {
                        long j3 = jArr2[i3];
                        long longValue = Boxing.boxLong(j3).longValue();
                        Long boxLong = Boxing.boxLong(longValue);
                        r2.L$0 = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8;
                        r2.L$1 = flowCollector2;
                        r2.L$2 = continuation2;
                        r2.L$3 = flowCollector3;
                        r2.L$4 = jArr;
                        r2.L$5 = jArr2;
                        r2.I$0 = i2;
                        r2.I$1 = i3;
                        r2.J$0 = j3;
                        r2.J$1 = longValue;
                        i5 = 1;
                        r2.label = 1;
                        Object emit = flowCollector3.emit(boxLong, r2);
                        flowCollector5 = flowCollector3;
                        if (emit == obj) {
                            return obj;
                        }
                        i3 += i5;
                        flowCollector3 = flowCollector5;
                        if (i3 < i2) {
                            return Unit.INSTANCE;
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        r2 = new AnonymousClass1(continuation);
        Object obj22 = r2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = r2.label;
        if (i != 0) {
        }
    }
}
