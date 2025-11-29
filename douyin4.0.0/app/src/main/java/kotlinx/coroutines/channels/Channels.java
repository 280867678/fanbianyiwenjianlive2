package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C7395g;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m3940d2 = {"sendBlocking", "", ExifInterface.f6153em, "Lkotlinx/coroutines/channels/SendChannel;", "element", "(Lkotlinx/coroutines/channels/SendChannel;Ljava/lang/Object;)V", "kotlinx-coroutines-core"}, m3939k = 5, m3938mv = {1, 1, 15}, m3935xs = "kotlinx/coroutines/channels/ChannelsKt")
/* renamed from: kotlinx.coroutines.channels.r */
/* loaded from: classes2.dex */
final /* synthetic */ class Channels {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final <E> void m3325a(@NotNull SendChannel<? super E> sendBlocking, E e) {
        Intrinsics.checkParameterIsNotNull(sendBlocking, "$this$sendBlocking");
        if (!sendBlocking.mo3120e(e)) {
            C7395g.m2479a((CoroutineContext) null, new C7089a(sendBlocking, e, null), 1, (Object) null);
        }
    }

    /* compiled from: Channels.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6153em, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$sendBlocking$1", m3931f = "Channels.kt", m3930i = {0}, m3929l = {27}, m3928m = "invokeSuspend", m3927n = {"$this$runBlocking"}, m3926s = {"L$0"})
    /* renamed from: kotlinx.coroutines.channels.r$a */
    /* loaded from: classes2.dex */
    static final class C7089a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Object $element;
        final /* synthetic */ SendChannel $this_sendBlocking;
        Object L$0;
        int label;

        /* renamed from: p$ */
        private CoroutineScope f35596p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7089a(SendChannel ahVar, Object obj, Continuation continuation) {
            super(2, continuation);
            this.$this_sendBlocking = ahVar;
            this.$element = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C7089a aVar = new C7089a(this.$this_sendBlocking, this.$element, completion);
            aVar.f35596p$ = (CoroutineScope) obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope apVar, Continuation<? super Unit> continuation) {
            return ((C7089a) create(apVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope apVar = this.f35596p$;
                    SendChannel ahVar = this.$this_sendBlocking;
                    Object obj2 = this.$element;
                    this.L$0 = apVar;
                    this.label = 1;
                    if (ahVar.mo3122a(obj2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    CoroutineScope apVar2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }
}
