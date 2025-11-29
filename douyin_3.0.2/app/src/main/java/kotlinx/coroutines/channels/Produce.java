package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Inference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u001a\u0094\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b*\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2-\b\u0002\u0010\u000e\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000fj\u0004\u0018\u0001`\u00142/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0015¢\u0006\u0002\b\u0018H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0019\u001ae\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b*\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0015¢\u0006\u0002\b\u0018H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001a\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, m3936d2 = {"awaitClose", "", "Lkotlinx/coroutines/channels/ProducerScope;", "block", "Lkotlin/Function0;", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "produce", "Lkotlinx/coroutines/channels/ReceiveChannel;", ExifInterface.f4742eg, "Lkotlinx/coroutines/CoroutineScope;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "", "onCompletion", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlinx/coroutines/CompletionHandler;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/ReceiveChannel;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;ILkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/ReceiveChannel;", "kotlinx-coroutines-core"}, m3935k = 2, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.z */
/* loaded from: classes2.dex */
public final class Produce {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Produce.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0087@"}, m3936d2 = {"awaitClose", "", "Lkotlinx/coroutines/channels/ProducerScope;", "block", "Lkotlin/Function0;", "", "continuation", "Lkotlin/coroutines/Continuation;"}, m3935k = 3, m3934mv = {1, 1, 15})
    @DebugMetadata(m3928c = "kotlinx.coroutines.channels.ProduceKt", m3927f = "Produce.kt", m3926i = {0, 0}, m3925l = {145}, m3924m = "awaitClose", m3923n = {"$this$awaitClose", "block"}, m3922s = {"L$0", "L$1"})
    /* renamed from: kotlinx.coroutines.channels.z$a */
    /* loaded from: classes2.dex */
    public static final class C6067a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C6067a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Produce.m3109a(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Produce.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3936d2 = {"<anonymous>", "", "invoke"}, m3935k = 3, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.z$b */
    /* loaded from: classes2.dex */
    public static final class C6068b extends Lambda implements Functions<Unit> {

        /* renamed from: a */
        public static final C6068b f32109a = new C6068b();

        C6068b() {
            super(0);
        }

        /* renamed from: a */
        public final void m3107a() {
        }

        @Override // kotlin.jvm.functions.Functions
        public /* synthetic */ Unit invoke() {
            m3107a();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    @kotlinx.coroutines.ExperimentalCoroutinesApi
    @org.jetbrains.annotations.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m3109a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.ProducerScope<?> r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Functions<kotlin.Unit> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.channels.Produce.C6067a
            if (r0 == 0) goto L_0x0014
            r0 = r6
            kotlinx.coroutines.channels.z$a r0 = (kotlinx.coroutines.channels.Produce.C6067a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L_0x0014
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L_0x0019
        L_0x0014:
            kotlinx.coroutines.channels.z$a r0 = new kotlinx.coroutines.channels.z$a
            r0.<init>(r6)
        L_0x0019:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            switch(r2) {
                case 0: goto L_0x003b;
                case 1: goto L_0x002c;
                default: goto L_0x0024;
            }
        L_0x0024:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x002c:
            java.lang.Object r4 = r0.L$1
            r5 = r4
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Functions) r5
            java.lang.Object r4 = r0.L$0
            kotlinx.coroutines.channels.ab r4 = (kotlinx.coroutines.channels.ProducerScope) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: all -> 0x0039
            goto L_0x0085
        L_0x0039:
            r4 = move-exception
            goto L_0x008b
        L_0x003b:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.coroutines.CoroutineContext r6 = r0.getContext()
            kotlinx.coroutines.cd$b r2 = kotlinx.coroutines.Job.f31993b
            kotlin.coroutines.CoroutineContext$Key r2 = (kotlin.coroutines.CoroutineContext.Key) r2
            kotlin.coroutines.CoroutineContext$Element r6 = r6.get(r2)
            kotlinx.coroutines.cd r6 = (kotlinx.coroutines.Job) r6
            r2 = 1
            if (r6 != r4) goto L_0x0051
            r6 = 1
            goto L_0x0052
        L_0x0051:
            r6 = 0
        L_0x0052:
            if (r6 == 0) goto L_0x008f
            r0.L$0 = r4     // Catch: all -> 0x0039
            r0.L$1 = r5     // Catch: all -> 0x0039
            r0.label = r2     // Catch: all -> 0x0039
            r6 = r0
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: all -> 0x0039
            kotlinx.coroutines.o r3 = new kotlinx.coroutines.o     // Catch: all -> 0x0039
            kotlin.coroutines.Continuation r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r6)     // Catch: all -> 0x0039
            r3.<init>(r6, r2)     // Catch: all -> 0x0039
            r6 = r3
            kotlinx.coroutines.n r6 = (kotlinx.coroutines.CancellableContinuation) r6     // Catch: all -> 0x0039
            kotlinx.coroutines.channels.z$c r2 = new kotlinx.coroutines.channels.z$c     // Catch: all -> 0x0039
            r2.<init>(r6)     // Catch: all -> 0x0039
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch: all -> 0x0039
            r4.mo3142a(r2)     // Catch: all -> 0x0039
            java.lang.Object r4 = r3.m2216g()     // Catch: all -> 0x0039
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: all -> 0x0039
            if (r4 != r6) goto L_0x0082
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: all -> 0x0039
            kotlin.coroutines.jvm.internal.DebugProbes.probeCoroutineSuspended(r0)     // Catch: all -> 0x0039
        L_0x0082:
            if (r4 != r1) goto L_0x0085
            return r1
        L_0x0085:
            r5.invoke()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L_0x008b:
            r5.invoke()
            throw r4
        L_0x008f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can be invoke only from the producer context"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.Produce.m3109a(kotlinx.coroutines.channels.ab, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: a */
    public static /* synthetic */ Object m3108a(ProducerScope abVar, Functions function0, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = C6068b.f32109a;
        }
        return m3109a(abVar, function0, continuation);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Produce.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "", "invoke"}, m3935k = 3, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.z$c */
    /* loaded from: classes2.dex */
    public static final class C6069c extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ CancellableContinuation $cont;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6069c(CancellableContinuation nVar) {
            super(1);
            this.$cont = nVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Throwable th) {
            m3106a(th);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m3106a(@Nullable Throwable th) {
            Unit unit = Unit.INSTANCE;
            Result.Companion companion = Result.Companion;
            this.$cont.resumeWith(Result.m39008constructorimpl(unit));
        }
    }

    /* renamed from: a */
    public static /* synthetic */ ReceiveChannel m3110a(CoroutineScope apVar, CoroutineContext coroutineContext, int i, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return m3111a(apVar, coroutineContext, i, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <E> ReceiveChannel<E> m3111a(@NotNull CoroutineScope produce, @NotNull CoroutineContext context, int i, @Inference @NotNull Function2<? super ProducerScope<? super E>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(produce, "$this$produce");
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(block, "block");
        ProducerCoroutine aaVar = new ProducerCoroutine(kotlinx.coroutines.CoroutineContext.m3881a(produce, context), C6019p.m3497a(i));
        aaVar.m3910a(CoroutineStart.DEFAULT, (CoroutineStart) aaVar, (Function2<? super CoroutineStart, ? super Continuation<? super T>, ? extends Object>) block);
        return aaVar;
    }

    /* renamed from: a */
    public static /* synthetic */ ReceiveChannel m3112a(CoroutineScope apVar, CoroutineContext coroutineContext, int i, Function1 function1, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        return m3113a(apVar, coroutineContext, i, function1, function2);
    }

    @InternalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <E> ReceiveChannel<E> m3113a(@NotNull CoroutineScope produce, @NotNull CoroutineContext context, int i, @Nullable Function1<? super Throwable, Unit> function1, @Inference @NotNull Function2<? super ProducerScope<? super E>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(produce, "$this$produce");
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(block, "block");
        ProducerCoroutine aaVar = new ProducerCoroutine(kotlinx.coroutines.CoroutineContext.m3881a(produce, context), C6019p.m3497a(i));
        if (function1 != null) {
            aaVar.mo3000a_(function1);
        }
        aaVar.m3910a(CoroutineStart.DEFAULT, (CoroutineStart) aaVar, (Function2<? super CoroutineStart, ? super Continuation<? super T>, ? extends Object>) block);
        return aaVar;
    }
}
