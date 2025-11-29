package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a2\u0010\u0000\u001a\u00020\u00012\u001f\b\u0004\u0010\u0002\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0006HHø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"whileSelect", "", "builder", "Lkotlin/Function1;", "Lkotlinx/coroutines/selects/SelectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
public final class WhileSelectKt {
    @org.jetbrains.annotations.Nullable
    @kotlinx.coroutines.ExperimentalCoroutinesApi
    public static final java.lang.Object whileSelect(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlinx.coroutines.selects.SelectBuilder<? super java.lang.Boolean>, kotlin.Unit> r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r5 instanceof kotlinx.coroutines.selects.WhileSelectKt$whileSelect$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r5;
        r0 = (kotlinx.coroutines.selects.WhileSelectKt$whileSelect$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.selects.WhileSelectKt$whileSelect$1;
        r0.<init>(r5);
    L_0x0018:
        r5 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0035;
    L_0x0023:
        if (r2 != r3) goto L_0x002d;
    L_0x0025:
        r4 = r0.L$0;
        r4 = (kotlin.jvm.functions.Function1) r4;
        kotlin.ResultKt.throwOnFailure(r5);
        goto L_0x0059;
    L_0x002d:
        r4 = new java.lang.IllegalStateException;
        r5 = "call to 'resume' before 'invoke' with coroutine";
        r4.<init>(r5);
        throw r4;
    L_0x0035:
        kotlin.ResultKt.throwOnFailure(r5);
    L_0x0038:
        r0.L$0 = r4;
        r0.label = r3;
        r5 = new kotlinx.coroutines.selects.SelectBuilderImpl;
        r5.<init>(r0);
        r4.invoke(r5);	 Catch:{ all -> 0x0045 }
        goto L_0x0049;
    L_0x0045:
        r2 = move-exception;
        r5.handleBuilderException(r2);
    L_0x0049:
        r5 = r5.getResult();
        r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (r5 != r2) goto L_0x0056;
    L_0x0053:
        kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0);
    L_0x0056:
        if (r5 != r1) goto L_0x0059;
    L_0x0058:
        return r1;
    L_0x0059:
        r5 = (java.lang.Boolean) r5;
        r5 = r5.booleanValue();
        if (r5 == 0) goto L_0x0062;
    L_0x0061:
        goto L_0x0038;
    L_0x0062:
        r4 = kotlin.Unit.INSTANCE;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.WhileSelectKt.whileSelect(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    @ExperimentalCoroutinesApi
    private static final Object whileSelect$$forInline(@NotNull Function1 function1, @NotNull Continuation continuation) {
        while (true) {
            InlineMarker.mark(0);
            SelectBuilderImpl selectBuilderImpl = new SelectBuilderImpl(continuation);
            try {
                function1.invoke(selectBuilderImpl);
            } catch (Throwable th) {
                selectBuilderImpl.handleBuilderException(th);
            }
            Object result = selectBuilderImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            InlineMarker.mark(1);
            if (!((Boolean) result).booleanValue()) {
                return Unit.INSTANCE;
            }
        }
    }
}
