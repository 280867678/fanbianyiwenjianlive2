package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Errors.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aj\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012B\u0010\u0003\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u001a1\u0010\u000f\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a\u0019\u0010\u0012\u001a\u00020\u0013*\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¢\u0006\u0002\b\u0016\u001a\u001b\u0010\u0017\u001a\u00020\u0013*\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\b\u0019\u001aB\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u001dH\u0007\u001a>\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020 2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u001dH\u0007\u001ae\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020!23\b\u0002\u0010\u001c\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\"H\u0007ø\u0001\u0000¢\u0006\u0002\u0010#\u001a\u007f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012W\u0010\u001c\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110!¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\n\u0012\u0006\u0012\u0004\u0018\u00010\f0%¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0002\u0010'*\\\b\u0007\u0010(\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u001d2\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u001dB6\b)\u0012\n\b*\u0012\u0006\b\n0+8,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u001c\b/\u0012\u0018\b\u000bB\u0014\b0\u0012\u0006\b1\u0012\u0002\b\f\u0012\b\b2\u0012\u0004\b\b(3\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064"}, d2 = {"catch", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.d5, "action", "Lkotlin/Function3;", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "catchImpl", "collector", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCancellationCause", "", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "isCancellationCause$FlowKt__ErrorsKt", "isSameExceptionAs", "other", "isSameExceptionAs$FlowKt__ErrorsKt", "onErrorCollect", "fallback", "predicate", "Lkotlin/Function1;", "retry", "retries", "", "", "Lkotlin/Function2;", "(Lkotlinx/coroutines/flow/Flow;JLkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "retryWhen", "Lkotlin/Function4;", "attempt", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/Flow;", "ExceptionPredicate", "Lkotlin/Deprecated;", FirebaseAnalytics.b.q, "Lkotlin/DeprecationLevel;", "ERROR", "message", "Use (Throwable) -> Boolean functional type", "replaceWith", "Lkotlin/ReplaceWith;", "imports", "expression", "(Throwable) -> Boolean", "kotlinx-coroutines-core"}, k = 5, mv = {1, 1, 15}, xs = "kotlinx/coroutines/flow/FlowKt")
/* loaded from: classes2.dex */
public final /* synthetic */ class q {

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class a implements kotlinx.coroutines.flow.e<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.e f10126a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function3 f10127b;

        public a(kotlinx.coroutines.flow.e eVar, Function3 function3) {
            this.f10126a = eVar;
            this.f10127b = function3;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00b8 A[RETURN] */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$1
                if (r0 == 0) goto L_0x0013
                r0 = r10
                kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$1
                r0.<init>(r8, r10)
            L_0x0018:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L_0x0078
                if (r2 == r5) goto L_0x0064
                if (r2 == r4) goto L_0x004c
                if (r2 != r3) goto L_0x0044
                java.lang.Object r9 = r0.L$4
                java.lang.Throwable r9 = (java.lang.Throwable) r9
                java.lang.Object r9 = r0.L$3
                kotlinx.coroutines.flow.f r9 = (kotlinx.coroutines.flow.f) r9
                java.lang.Object r9 = r0.L$2
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                java.lang.Object r9 = r0.L$1
                kotlinx.coroutines.flow.f r9 = (kotlinx.coroutines.flow.f) r9
                java.lang.Object r9 = r0.L$0
                kotlinx.coroutines.flow.q$a r9 = (kotlinx.coroutines.flow.q.a) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto L_0x00b9
            L_0x0044:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L_0x004c:
                java.lang.Object r9 = r0.L$4
                java.lang.Throwable r9 = (java.lang.Throwable) r9
                java.lang.Object r9 = r0.L$3
                kotlinx.coroutines.flow.f r9 = (kotlinx.coroutines.flow.f) r9
                java.lang.Object r9 = r0.L$2
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                java.lang.Object r9 = r0.L$1
                kotlinx.coroutines.flow.f r9 = (kotlinx.coroutines.flow.f) r9
                java.lang.Object r9 = r0.L$0
                kotlinx.coroutines.flow.q$a r9 = (kotlinx.coroutines.flow.q.a) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto L_0x00b6
            L_0x0064:
                java.lang.Object r9 = r0.L$3
                kotlinx.coroutines.flow.f r9 = (kotlinx.coroutines.flow.f) r9
                java.lang.Object r2 = r0.L$2
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r5 = r0.L$1
                kotlinx.coroutines.flow.f r5 = (kotlinx.coroutines.flow.f) r5
                java.lang.Object r6 = r0.L$0
                kotlinx.coroutines.flow.q$a r6 = (kotlinx.coroutines.flow.q.a) r6
                kotlin.ResultKt.throwOnFailure(r10)
                goto L_0x0091
            L_0x0078:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.e r10 = r8.f10126a
                r0.L$0 = r8
                r0.L$1 = r9
                r0.L$2 = r0
                r0.L$3 = r9
                r0.label = r5
                java.lang.Object r10 = kotlinx.coroutines.flow.g.a(r10, r9, r0)
                if (r10 != r1) goto L_0x008e
                return r1
            L_0x008e:
                r6 = r8
                r5 = r9
                r2 = r0
            L_0x0091:
                java.lang.Throwable r10 = (java.lang.Throwable) r10
                if (r10 == 0) goto L_0x00b9
                kotlin.jvm.functions.Function3 r7 = r6.f10127b
                r0.L$0 = r6
                r0.L$1 = r5
                r0.L$2 = r2
                r0.L$3 = r9
                r0.L$4 = r10
                r0.label = r3
                r0.L$0 = r6
                r0.L$1 = r5
                r0.L$2 = r2
                r0.L$3 = r9
                r0.L$4 = r10
                r0.label = r4
                java.lang.Object r10 = r7.invoke(r9, r10, r0)
                if (r10 != r1) goto L_0x00b6
                return r1
            L_0x00b6:
                if (r10 != r1) goto L_0x00b9
                return r1
            L_0x00b9:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.q.a.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: Collect.kt */
    /* loaded from: classes2.dex */
    public static final class b implements kotlinx.coroutines.flow.f<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.f f10128a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f10129b;

        public b(kotlinx.coroutines.flow.f fVar, Ref.ObjectRef objectRef) {
            this.f10128a = fVar;
            this.f10129b = objectRef;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable, T] */
        /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Throwable] */
        /* JADX WARN: Unknown variable types count: 1 */
        @Override // kotlinx.coroutines.flow.f
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$$inlined$collect$1$1
                if (r0 == 0) goto L_0x0013
                r0 = r6
                kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$$inlined$collect$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$$inlined$collect$1$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$$inlined$collect$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$$inlined$collect$1$1
                r0.<init>(r4, r6)
            L_0x0018:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x003f
                if (r2 != r3) goto L_0x0037
                java.lang.Object r5 = r0.L$3
                java.lang.Object r5 = r0.L$2
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                java.lang.Object r5 = r0.L$1
                java.lang.Object r5 = r0.L$0
                kotlinx.coroutines.flow.q$b r5 = (kotlinx.coroutines.flow.q.b) r5
                kotlin.ResultKt.throwOnFailure(r6)     // Catch: all -> 0x0035
                goto L_0x0055
            L_0x0035:
                r6 = move-exception
                goto L_0x005a
            L_0x0037:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L_0x003f:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.f r6 = r4.f10128a     // Catch: all -> 0x0058
                r0.L$0 = r4     // Catch: all -> 0x0058
                r0.L$1 = r5     // Catch: all -> 0x0058
                r0.L$2 = r0     // Catch: all -> 0x0058
                r0.L$3 = r5     // Catch: all -> 0x0058
                r0.label = r3     // Catch: all -> 0x0058
                java.lang.Object r5 = r6.a(r5, r0)     // Catch: all -> 0x0058
                if (r5 != r1) goto L_0x0055
                return r1
            L_0x0055:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L_0x0058:
                r6 = move-exception
                r5 = r4
            L_0x005a:
                kotlin.jvm.internal.Ref$ObjectRef r5 = r5.f10129b
                r5.element = r6
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.q.b.a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Errors.kt */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", i = {0, 0, 0, 0}, l = {232}, m = "catchImpl", n = {"$this$catchImpl", "collector", "fromDownstream", "$this$collect$iv"}, s = {"L$0", "L$1", "L$2", "L$3"})
    /* loaded from: classes2.dex */
    public static final class c extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return kotlinx.coroutines.flow.g.a((kotlinx.coroutines.flow.e) null, (kotlinx.coroutines.flow.f) null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Errors.kt */
    /* loaded from: classes2.dex */
    public static final class d extends Lambda implements Function1<Throwable, Boolean> {
        public static final d o0 = new d();

        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Throwable th) {
            return Boolean.valueOf(invoke2(th));
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final boolean invoke2(@NotNull Throwable it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Errors.kt */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$onErrorCollect$2", f = "Errors.kt", i = {0, 0, 0, 0}, l = {230}, m = "invokeSuspend", n = {"$this$catch", "e", "$this$emitAll$iv", "flow$iv"}, s = {"L$0", "L$1", "L$2", "L$3"})
    /* loaded from: classes2.dex */
    public static final class e extends SuspendLambda implements Function3<kotlinx.coroutines.flow.f<? super T>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ kotlinx.coroutines.flow.e $fallback;
        final /* synthetic */ Function1 $predicate;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        private kotlinx.coroutines.flow.f p$;
        private Throwable p$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Function1 function1, kotlinx.coroutines.flow.e eVar, Continuation continuation) {
            super(3, continuation);
            this.$predicate = function1;
            this.$fallback = eVar;
        }

        @NotNull
        public final Continuation<Unit> a(@NotNull kotlinx.coroutines.flow.f<? super T> create, @NotNull Throwable e, @NotNull Continuation<? super Unit> continuation) {
            Intrinsics.checkParameterIsNotNull(create, "$this$create");
            Intrinsics.checkParameterIsNotNull(e, "e");
            Intrinsics.checkParameterIsNotNull(continuation, "continuation");
            e eVar = new e(this.$predicate, this.$fallback, continuation);
            eVar.p$ = create;
            eVar.p$0 = e;
            return eVar;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Throwable th, Continuation<? super Unit> continuation) {
            return ((e) a((kotlinx.coroutines.flow.f) obj, th, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended;
            coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.f fVar = this.p$;
                Throwable th = this.p$0;
                if (((Boolean) this.$predicate.invoke(th)).booleanValue()) {
                    kotlinx.coroutines.flow.e eVar = this.$fallback;
                    this.L$0 = fVar;
                    this.L$1 = th;
                    this.L$2 = fVar;
                    this.L$3 = eVar;
                    this.label = 1;
                    if (eVar.a(fVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    throw th;
                }
            } else if (i == 1) {
                kotlinx.coroutines.flow.e eVar2 = (kotlinx.coroutines.flow.e) this.L$3;
                kotlinx.coroutines.flow.f fVar2 = (kotlinx.coroutines.flow.f) this.L$2;
                Throwable th2 = (Throwable) this.L$1;
                kotlinx.coroutines.flow.f fVar3 = (kotlinx.coroutines.flow.f) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Errors.kt */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$1", f = "Errors.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes2.dex */
    public static final class f extends SuspendLambda implements Function2<Throwable, Continuation<? super Boolean>, Object> {
        int label;
        private Throwable p$0;

        f(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            f fVar = new f(completion);
            fVar.p$0 = (Throwable) obj;
            return fVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Throwable th, Continuation<? super Boolean> continuation) {
            return ((f) create(th, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(true);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Errors.kt */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$3", f = "Errors.kt", i = {0, 0, 0}, l = {126}, m = "invokeSuspend", n = {"$this$retryWhen", "cause", "attempt"}, s = {"L$0", "L$1", "J$0"})
    /* loaded from: classes2.dex */
    public static final class g extends SuspendLambda implements Function4<kotlinx.coroutines.flow.f<? super T>, Throwable, Long, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function2 $predicate;
        final /* synthetic */ long $retries;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        private kotlinx.coroutines.flow.f p$;
        private Throwable p$0;
        private long p$1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(long j, Function2 function2, Continuation continuation) {
            super(4, continuation);
            this.$retries = j;
            this.$predicate = function2;
        }

        @NotNull
        public final Continuation<Unit> a(@NotNull kotlinx.coroutines.flow.f<? super T> create, @NotNull Throwable cause, long j, @NotNull Continuation<? super Boolean> continuation) {
            Intrinsics.checkParameterIsNotNull(create, "$this$create");
            Intrinsics.checkParameterIsNotNull(cause, "cause");
            Intrinsics.checkParameterIsNotNull(continuation, "continuation");
            g gVar = new g(this.$retries, this.$predicate, continuation);
            gVar.p$ = create;
            gVar.p$0 = cause;
            gVar.p$1 = j;
            return gVar;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Throwable th, Long l, Continuation<? super Boolean> continuation) {
            return ((g) a((kotlinx.coroutines.flow.f) obj, th, l.longValue(), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
            if (((java.lang.Boolean) r9).booleanValue() != false) goto L_0x0049;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 1
                if (r1 == 0) goto L_0x001f
                if (r1 != r2) goto L_0x0017
                java.lang.Object r0 = r8.L$1
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.flow.f r0 = (kotlinx.coroutines.flow.f) r0
                kotlin.ResultKt.throwOnFailure(r9)
                goto L_0x003f
            L_0x0017:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L_0x001f:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.f r9 = r8.p$
                java.lang.Throwable r1 = r8.p$0
                long r3 = r8.p$1
                long r5 = r8.$retries
                int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r7 >= 0) goto L_0x0048
                kotlin.jvm.functions.Function2 r5 = r8.$predicate
                r8.L$0 = r9
                r8.L$1 = r1
                r8.J$0 = r3
                r8.label = r2
                java.lang.Object r9 = r5.invoke(r1, r8)
                if (r9 != r0) goto L_0x003f
                return r0
            L_0x003f:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto L_0x0048
                goto L_0x0049
            L_0x0048:
                r2 = 0
            L_0x0049:
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.q.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Errors.kt */
    /* loaded from: classes2.dex */
    public static final class h extends Lambda implements Function1<Throwable, Boolean> {
        public static final h o0 = new h();

        h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Throwable th) {
            return Boolean.valueOf(invoke2(th));
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final boolean invoke2(@NotNull Throwable it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Errors.kt */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$6", f = "Errors.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes2.dex */
    public static final class i extends SuspendLambda implements Function4<kotlinx.coroutines.flow.f<? super T>, Throwable, Long, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function1 $predicate;
        final /* synthetic */ int $retries;
        int label;
        private kotlinx.coroutines.flow.f p$;
        private Throwable p$0;
        private long p$1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(int i, Function1 function1, Continuation continuation) {
            super(4, continuation);
            this.$retries = i;
            this.$predicate = function1;
        }

        @NotNull
        public final Continuation<Unit> a(@NotNull kotlinx.coroutines.flow.f<? super T> create, @NotNull Throwable cause, long j, @NotNull Continuation<? super Boolean> continuation) {
            Intrinsics.checkParameterIsNotNull(create, "$this$create");
            Intrinsics.checkParameterIsNotNull(cause, "cause");
            Intrinsics.checkParameterIsNotNull(continuation, "continuation");
            i iVar = new i(this.$retries, this.$predicate, continuation);
            iVar.p$ = create;
            iVar.p$0 = cause;
            iVar.p$1 = j;
            return iVar;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Throwable th, Long l, Continuation<? super Boolean> continuation) {
            return ((i) a((kotlinx.coroutines.flow.f) obj, th, l.longValue(), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(((Boolean) this.$predicate.invoke(this.p$0)).booleanValue() && this.p$1 < ((long) this.$retries));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class j implements kotlinx.coroutines.flow.e<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.e f10130a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function4 f10131b;

        public j(kotlinx.coroutines.flow.e eVar, Function4 function4) {
            this.f10130a = eVar;
            this.f10131b = function4;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
            */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00a0 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00a5  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00e4  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a3 -> B:34:0x00e2). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00d1 -> B:30:0x00d4). Please submit an issue!!! */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r15) {
            /*
                Method dump skipped, instructions count: 231
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.q.j.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public static /* synthetic */ kotlinx.coroutines.flow.e a(kotlinx.coroutines.flow.e eVar, kotlinx.coroutines.flow.e eVar2, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = d.o0;
        }
        return kotlinx.coroutines.flow.g.a(eVar, eVar2, (Function1<? super Throwable, Boolean>) function1);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use (Throwable) -> Boolean functional type", replaceWith = @ReplaceWith(expression = "(Throwable) -> Boolean", imports = {}))
    public static /* synthetic */ void a() {
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use catch { e -> if (predicate(e)) emitAll(fallback) else throw e }", replaceWith = @ReplaceWith(expression = "catch { e -> if (predicate(e)) emitAll(fallback) else throw e }", imports = {}))
    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a(@NotNull kotlinx.coroutines.flow.e<? extends T> onErrorCollect, @NotNull kotlinx.coroutines.flow.e<? extends T> fallback, @NotNull Function1<? super Throwable, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(onErrorCollect, "$this$onErrorCollect");
        Intrinsics.checkParameterIsNotNull(fallback, "fallback");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        return kotlinx.coroutines.flow.g.a((kotlinx.coroutines.flow.e) onErrorCollect, (Function3) new e(predicate, fallback, null));
    }

    public static /* synthetic */ kotlinx.coroutines.flow.e a(kotlinx.coroutines.flow.e eVar, long j2, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = Long.MAX_VALUE;
        }
        if ((i2 & 2) != 0) {
            function2 = new f(null);
        }
        return kotlinx.coroutines.flow.g.a(eVar, j2, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a(@NotNull kotlinx.coroutines.flow.e<? extends T> retry, long j2, @NotNull Function2<? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        Intrinsics.checkParameterIsNotNull(retry, "$this$retry");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        if (j2 > 0) {
            return kotlinx.coroutines.flow.g.a((kotlinx.coroutines.flow.e) retry, (Function4) new g(j2, predicate, null));
        }
        throw new IllegalArgumentException(("Expected positive amount of retries, but had " + j2).toString());
    }

    public static /* synthetic */ kotlinx.coroutines.flow.e a(kotlinx.coroutines.flow.e eVar, int i2, Function1 function1, int i3, Object obj) {
        kotlinx.coroutines.flow.e a2;
        if ((i3 & 1) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        if ((i3 & 2) != 0) {
            function1 = h.o0;
        }
        a2 = a(eVar, i2, function1);
        return a2;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "binary compatibility with retries: Int preview version")
    @FlowPreview
    @NotNull
    public static final /* synthetic */ <T> kotlinx.coroutines.flow.e<T> a(@NotNull kotlinx.coroutines.flow.e<? extends T> retry, int i2, @NotNull Function1<? super Throwable, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(retry, "$this$retry");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        if (i2 > 0) {
            return kotlinx.coroutines.flow.g.a((kotlinx.coroutines.flow.e) retry, (Function4) new i(i2, predicate, null));
        }
        throw new IllegalArgumentException(("Expected positive amount of retries, but had " + i2).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.e<? extends T> r5, @org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f<? super T> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Throwable> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.q.c
            if (r0 == 0) goto L_0x0013
            r0 = r7
            kotlinx.coroutines.flow.q$c r0 = (kotlinx.coroutines.flow.q.c) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.q$c r0 = new kotlinx.coroutines.flow.q$c
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 != r4) goto L_0x003d
            java.lang.Object r5 = r0.L$3
            kotlinx.coroutines.flow.e r5 = (kotlinx.coroutines.flow.e) r5
            java.lang.Object r5 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref.ObjectRef) r5
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.f) r6
            java.lang.Object r6 = r0.L$0
            kotlinx.coroutines.flow.e r6 = (kotlinx.coroutines.flow.e) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: all -> 0x003a
            goto L_0x0065
        L_0x003a:
            r6 = move-exception
            r7 = r5
            goto L_0x0067
        L_0x003d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0045:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            r7.element = r3
            kotlinx.coroutines.flow.q$b r2 = new kotlinx.coroutines.flow.q$b     // Catch: all -> 0x0066
            r2.<init>(r6, r7)     // Catch: all -> 0x0066
            r0.L$0 = r5     // Catch: all -> 0x0066
            r0.L$1 = r6     // Catch: all -> 0x0066
            r0.L$2 = r7     // Catch: all -> 0x0066
            r0.L$3 = r5     // Catch: all -> 0x0066
            r0.label = r4     // Catch: all -> 0x0066
            java.lang.Object r5 = r5.a(r2, r0)     // Catch: all -> 0x0066
            if (r5 != r1) goto L_0x0065
            return r1
        L_0x0065:
            return r3
        L_0x0066:
            r6 = move-exception
        L_0x0067:
            T r5 = r7.element
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            boolean r5 = a(r6, r5)
            if (r5 != 0) goto L_0x007c
            kotlin.coroutines.CoroutineContext r5 = r0.getContext()
            boolean r5 = a(r6, r5)
            if (r5 != 0) goto L_0x007c
            return r6
        L_0x007c:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.q.a(kotlinx.coroutines.flow.e, kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final boolean a(@NotNull Throwable th, CoroutineContext coroutineContext) {
        d2 d2Var = (d2) coroutineContext.get(d2.y);
        if (d2Var == null || !d2Var.isCancelled()) {
            return false;
        }
        return a(th, d2Var.T());
    }

    private static final boolean a(@NotNull Throwable th, Throwable th2) {
        return th2 != null && Intrinsics.areEqual(z.d(th2), z.d(th));
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a(@NotNull kotlinx.coroutines.flow.e<? extends T> eVar, @NotNull Function3<? super kotlinx.coroutines.flow.f<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkParameterIsNotNull(eVar, "$this$catch");
        Intrinsics.checkParameterIsNotNull(action, "action");
        return new a(eVar, action);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> kotlinx.coroutines.flow.e<T> a(@NotNull kotlinx.coroutines.flow.e<? extends T> retryWhen, @NotNull Function4<? super kotlinx.coroutines.flow.f<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        Intrinsics.checkParameterIsNotNull(retryWhen, "$this$retryWhen");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        return new j(retryWhen, predicate);
    }
}
