package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Collect.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$5"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$5$lambda$1 implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ f f10020a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$5 f10021b;

    public FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$5$lambda$1(f fVar, FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$5 flowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$5) {
        this.f10020a = fVar;
        this.f10021b = flowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$5;
    }

    @Override // kotlinx.coroutines.flow.f
    @Nullable
    public Object a(Object obj, @NotNull Continuation continuation) {
        return this.f10021b.f10019b.invoke(this.f10020a, obj, continuation);
    }

    @Nullable
    public Object b(Object obj, @NotNull Continuation continuation) {
        InlineMarker.mark(4);
        new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$5$lambda$1.1
            int label;
            /* synthetic */ Object result;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj2) {
                this.result = obj2;
                this.label |= Integer.MIN_VALUE;
                return FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$5$lambda$1.this.a(null, this);
            }
        };
        InlineMarker.mark(5);
        return this.f10021b.f10019b.invoke(this.f10020a, obj, continuation);
    }
}
