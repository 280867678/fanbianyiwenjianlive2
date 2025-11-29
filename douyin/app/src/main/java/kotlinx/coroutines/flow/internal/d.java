package kotlinx.coroutines.flow.internal;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.a0;
import kotlinx.coroutines.channels.c0;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.sync.SemaphoreKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Merge.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B5\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u001f\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0094@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0014J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u000f\u001a\u00020\u0015H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lkotlinx/coroutines/flow/internal/ChannelFlowMerge;", ExifInterface.d5, "Lkotlinx/coroutines/flow/internal/ChannelFlow;", "flow", "Lkotlinx/coroutines/flow/Flow;", "concurrency", "", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "(Lkotlinx/coroutines/flow/Flow;ILkotlin/coroutines/CoroutineContext;I)V", "additionalToStringProps", "", "collectTo", "", "scope", "Lkotlinx/coroutines/channels/ProducerScope;", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "create", "produceImpl", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlinx/coroutines/CoroutineScope;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class d<T> extends kotlinx.coroutines.flow.internal.a<T> {

    /* renamed from: c  reason: collision with root package name */
    private final e<e<T>> f10086c;

    /* renamed from: d  reason: collision with root package name */
    private final int f10087d;

    /* compiled from: Collect.kt */
    /* loaded from: classes2.dex */
    public static final class a implements f<e<? extends T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d2 f10088a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.sync.e f10089b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a0 f10090c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ r f10091d;

        public a(d2 d2Var, kotlinx.coroutines.sync.e eVar, a0 a0Var, r rVar) {
            this.f10088a = d2Var;
            this.f10089b = eVar;
            this.f10090c = a0Var;
            this.f10091d = rVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
        @Override // kotlinx.coroutines.flow.f
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(java.lang.Object r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$$inlined$collect$1$1
                if (r0 == 0) goto L_0x0013
                r0 = r9
                kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$$inlined$collect$1$1 r0 = (kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$$inlined$collect$1$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$$inlined$collect$1$1 r0 = new kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$$inlined$collect$1$1
                r0.<init>(r7, r9)
            L_0x0018:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x003f
                if (r2 != r3) goto L_0x0037
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.e r8 = (kotlinx.coroutines.flow.e) r8
                java.lang.Object r1 = r0.L$2
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r1 = r0.L$1
                java.lang.Object r0 = r0.L$0
                kotlinx.coroutines.flow.internal.d$a r0 = (kotlinx.coroutines.flow.internal.d.a) r0
                kotlin.ResultKt.throwOnFailure(r9)
                goto L_0x0061
            L_0x0037:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L_0x003f:
                kotlin.ResultKt.throwOnFailure(r9)
                r9 = r8
                kotlinx.coroutines.flow.e r9 = (kotlinx.coroutines.flow.e) r9
                kotlinx.coroutines.d2 r2 = r7.f10088a
                if (r2 == 0) goto L_0x004c
                kotlinx.coroutines.g2.c(r2)
            L_0x004c:
                kotlinx.coroutines.sync.e r2 = r7.f10089b
                r0.L$0 = r7
                r0.L$1 = r8
                r0.L$2 = r0
                r0.L$3 = r9
                r0.label = r3
                java.lang.Object r8 = r2.a(r0)
                if (r8 != r1) goto L_0x005f
                return r1
            L_0x005f:
                r0 = r7
                r8 = r9
            L_0x0061:
                kotlinx.coroutines.channels.a0 r1 = r0.f10090c
                r2 = 0
                r3 = 0
                kotlinx.coroutines.flow.internal.c r4 = new kotlinx.coroutines.flow.internal.c
                r9 = 0
                r4.<init>(r8, r9, r0)
                r5 = 3
                r6 = 0
                kotlinx.coroutines.g.b(r1, r2, r3, r4, r5, r6)
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.d.a.a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ d(e eVar, int i, CoroutineContext coroutineContext, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, i, (i3 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i3 & 8) != 0 ? -2 : i2);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    @NotNull
    protected kotlinx.coroutines.flow.internal.a<T> a(@NotNull CoroutineContext context, int i) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new d(this.f10086c, this.f10087d, context, i);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    @NotNull
    public c0<T> a(@NotNull p0 scope) {
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        return l.a(scope, this.f10084a, this.f10085b, b());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull e<? extends e<? extends T>> flow, int i, @NotNull CoroutineContext context, int i2) {
        super(context, i2);
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f10086c = flow;
        this.f10087d = i;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    @Nullable
    protected Object a(@NotNull a0<? super T> a0Var, @NotNull Continuation<? super Unit> continuation) {
        return this.f10086c.a(new a((d2) continuation.getContext().get(d2.y), SemaphoreKt.a(this.f10087d, 0, 2, null), a0Var, new r(a0Var)), continuation);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    @NotNull
    public String a() {
        return "concurrency=" + this.f10087d + ", ";
    }
}
