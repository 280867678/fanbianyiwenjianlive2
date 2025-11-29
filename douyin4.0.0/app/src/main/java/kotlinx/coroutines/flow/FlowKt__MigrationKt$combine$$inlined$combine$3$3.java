package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.C7363v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Zip.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u008a@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$2", "kotlinx/coroutines/flow/FlowKt__MigrationKt$combine$$inlined$unsafeFlow$3$lambda$2"}, m3939k = 3, m3938mv = {1, 1, 15})
@DebugMetadata(m3932c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$combine$$inlined$combine$3$3", m3931f = "Zip.kt", m3930i = {0, 0}, m3929l = {325}, m3928m = "invokeSuspend", m3927n = {"$receiver", "it"}, m3926s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class FlowKt__MigrationKt$combine$$inlined$combine$3$3 extends SuspendLambda implements Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* renamed from: p$ */
    private FlowCollector f35691p$;
    private Object[] p$0;
    final /* synthetic */ C7363v.C7366c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__MigrationKt$combine$$inlined$combine$3$3(Continuation continuation, C7363v.C7366c cVar) {
        super(3, continuation);
        this.this$0 = cVar;
    }

    @NotNull
    public final Continuation<Unit> create(@NotNull FlowCollector<? super R> create, @NotNull Object[] it, @NotNull Continuation<? super Unit> continuation) {
        Intrinsics.checkParameterIsNotNull(create, "$this$create");
        Intrinsics.checkParameterIsNotNull(it, "it");
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        FlowKt__MigrationKt$combine$$inlined$combine$3$3 flowKt__MigrationKt$combine$$inlined$combine$3$3 = new FlowKt__MigrationKt$combine$$inlined$combine$3$3(continuation, this.this$0);
        flowKt__MigrationKt$combine$$inlined$combine$3$3.f35691p$ = create;
        flowKt__MigrationKt$combine$$inlined$combine$3$3.p$0 = it;
        return flowKt__MigrationKt$combine$$inlined$combine$3$3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object[] objArr, Continuation<? super Unit> continuation) {
        return ((FlowKt__MigrationKt$combine$$inlined$combine$3$3) create((FlowCollector) obj, objArr, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                FlowCollector fVar = this.f35691p$;
                Object[] objArr = this.p$0;
                Object invoke = this.this$0.f35989b.invoke(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], this);
                this.L$0 = fVar;
                this.L$1 = objArr;
                this.label = 1;
                if (fVar.mo2482a(invoke, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                Object[] objArr2 = (Object[]) this.L$1;
                FlowCollector fVar2 = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invokeSuspend$$forInline(@NotNull Object obj) {
        FlowCollector fVar = this.f35691p$;
        Object[] objArr = this.p$0;
        Object invoke = this.this$0.f35989b.invoke(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], this);
        InlineMarker.mark(0);
        fVar.mo2482a(invoke, this);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return Unit.INSTANCE;
    }
}
