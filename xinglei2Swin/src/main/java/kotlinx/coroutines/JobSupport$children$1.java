package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lkotlinx/coroutines/ChildJob;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", i = {0, 0, 1, 1, 1, 1, 1, 1}, l = {949, 951}, m = "invokeSuspend", n = {"$this$sequence", "state", "$this$sequence", "state", "list", "this_$iv", "cur$iv", "it"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
final class JobSupport$children$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super ChildJob>, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    private SequenceScope p$;
    final /* synthetic */ JobSupport this$0;

    JobSupport$children$1(JobSupport jobSupport, Continuation continuation) {
        this.this$0 = jobSupport;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation jobSupport$children$1 = new JobSupport$children$1(this.this$0, continuation);
        jobSupport$children$1.p$ = (SequenceScope) obj;
        return jobSupport$children$1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((JobSupport$children$1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r10 = this;
        r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r1 = r10.label;
        r2 = 2;
        r3 = 1;
        if (r1 == 0) goto L_0x003b;
    L_0x000a:
        if (r1 == r3) goto L_0x0032;
    L_0x000c:
        if (r1 != r2) goto L_0x002a;
    L_0x000e:
        r1 = r10.L$5;
        r1 = (kotlinx.coroutines.ChildHandleNode) r1;
        r1 = r10.L$4;
        r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1;
        r4 = r10.L$3;
        r4 = (kotlinx.coroutines.internal.LockFreeLinkedListHead) r4;
        r5 = r10.L$2;
        r5 = (kotlinx.coroutines.NodeList) r5;
        r6 = r10.L$1;
        r7 = r10.L$0;
        r7 = (kotlin.sequences.SequenceScope) r7;
        kotlin.ResultKt.throwOnFailure(r11);
        r11 = r10;
        goto L_0x009b;
    L_0x002a:
        r11 = new java.lang.IllegalStateException;
        r0 = "call to 'resume' before 'invoke' with coroutine";
        r11.<init>(r0);
        throw r11;
    L_0x0032:
        r0 = r10.L$0;
        r0 = (kotlin.sequences.SequenceScope) r0;
        kotlin.ResultKt.throwOnFailure(r11);
        goto L_0x00a8;
    L_0x003b:
        kotlin.ResultKt.throwOnFailure(r11);
        r11 = r10.p$;
        r1 = r10.this$0;
        r1 = r1.getState$kotlinx_coroutines_core();
        r4 = r1 instanceof kotlinx.coroutines.ChildHandleNode;
        if (r4 == 0) goto L_0x005c;
    L_0x004a:
        r2 = r1;
        r2 = (kotlinx.coroutines.ChildHandleNode) r2;
        r2 = r2.childJob;
        r10.L$0 = r11;
        r10.L$1 = r1;
        r10.label = r3;
        r11 = r11.yield(r2, r10);
        if (r11 != r0) goto L_0x00a8;
    L_0x005b:
        return r0;
    L_0x005c:
        r4 = r1 instanceof kotlinx.coroutines.Incomplete;
        if (r4 == 0) goto L_0x00a8;
    L_0x0060:
        r4 = r1;
        r4 = (kotlinx.coroutines.Incomplete) r4;
        r4 = r4.getList();
        if (r4 == 0) goto L_0x00a8;
    L_0x0069:
        r5 = r4.getNext();
        if (r5 == 0) goto L_0x00a0;
    L_0x006f:
        r5 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r5;
        r7 = r11;
        r6 = r1;
        r1 = r5;
        r11 = r10;
        r5 = r4;
    L_0x0076:
        r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4);
        r8 = r8 ^ r3;
        if (r8 == 0) goto L_0x00a8;
    L_0x007d:
        r8 = r1 instanceof kotlinx.coroutines.ChildHandleNode;
        if (r8 == 0) goto L_0x009b;
    L_0x0081:
        r8 = r1;
        r8 = (kotlinx.coroutines.ChildHandleNode) r8;
        r9 = r8.childJob;
        r11.L$0 = r7;
        r11.L$1 = r6;
        r11.L$2 = r5;
        r11.L$3 = r4;
        r11.L$4 = r1;
        r11.L$5 = r8;
        r11.label = r2;
        r8 = r7.yield(r9, r11);
        if (r8 != r0) goto L_0x009b;
    L_0x009a:
        return r0;
    L_0x009b:
        r1 = r1.getNextNode();
        goto L_0x0076;
    L_0x00a0:
        r11 = new kotlin.TypeCastException;
        r0 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */";
        r11.<init>(r0);
        throw r11;
    L_0x00a8:
        r11 = kotlin.Unit.INSTANCE;
        return r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport$children$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
