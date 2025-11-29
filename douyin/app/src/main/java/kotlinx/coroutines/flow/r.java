package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Limit.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a&\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007\u001aJ\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a&\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007\u001aJ\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"drop", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.d5, "count", "", "dropWhile", "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "take", "takeWhile", "kotlinx-coroutines-core"}, k = 5, mv = {1, 1, 15}, xs = "kotlinx/coroutines/flow/FlowKt")
/* loaded from: classes2.dex */
final /* synthetic */ class r {

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class a implements e<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f10132a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f10133b;

        public a(e eVar, int i) {
            this.f10132a = eVar;
            this.f10133b = i;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public Object a(@NotNull f fVar, @NotNull Continuation continuation) {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 0;
            return this.f10132a.a(new FlowKt__LimitKt$drop$$inlined$unsafeFlow$1$lambda$1(fVar, intRef, this), continuation);
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class b implements e<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f10134a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function2 f10135b;

        public b(e eVar, Function2 function2) {
            this.f10134a = eVar;
            this.f10135b = function2;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public Object a(@NotNull f fVar, @NotNull Continuation continuation) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            return this.f10134a.a(new FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1(fVar, booleanRef, this), continuation);
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class c implements e<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f10136a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f10137b;

        public c(e eVar, int i) {
            this.f10136a = eVar;
            this.f10137b = i;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(9:2|(2:4|(7:6|8|23|(1:(2:11|12)(2:13|14))(3:15|16|(1:18))|22|19|20))|7|8|23|(0)(0)|22|19|20) */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1
                if (r0 == 0) goto L_0x0013
                r0 = r7
                kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1
                r0.<init>(r5, r7)
            L_0x0018:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x0049
                if (r2 != r3) goto L_0x0041
                java.lang.Object r6 = r0.L$5
                kotlinx.coroutines.flow.e r6 = (kotlinx.coroutines.flow.e) r6
                java.lang.Object r6 = r0.L$4
                kotlin.jvm.internal.Ref$IntRef r6 = (kotlin.jvm.internal.Ref.IntRef) r6
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.f) r6
                java.lang.Object r6 = r0.L$2
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                java.lang.Object r6 = r0.L$1
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.f) r6
                java.lang.Object r6 = r0.L$0
                kotlinx.coroutines.flow.r$c r6 = (kotlinx.coroutines.flow.r.c) r6
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: AbortFlowException -> 0x0070
                goto L_0x0070
            L_0x0041:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x0049:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.jvm.internal.Ref$IntRef r7 = new kotlin.jvm.internal.Ref$IntRef
                r7.<init>()
                r2 = 0
                r7.element = r2
                kotlinx.coroutines.flow.e r2 = r5.f10136a     // Catch: AbortFlowException -> 0x0070
                kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$lambda$1 r4 = new kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$lambda$1     // Catch: AbortFlowException -> 0x0070
                r4.<init>(r6, r7, r5)     // Catch: AbortFlowException -> 0x0070
                r0.L$0 = r5     // Catch: AbortFlowException -> 0x0070
                r0.L$1 = r6     // Catch: AbortFlowException -> 0x0070
                r0.L$2 = r0     // Catch: AbortFlowException -> 0x0070
                r0.L$3 = r6     // Catch: AbortFlowException -> 0x0070
                r0.L$4 = r7     // Catch: AbortFlowException -> 0x0070
                r0.L$5 = r2     // Catch: AbortFlowException -> 0x0070
                r0.label = r3     // Catch: AbortFlowException -> 0x0070
                java.lang.Object r6 = r2.a(r4, r0)     // Catch: AbortFlowException -> 0x0070
                if (r6 != r1) goto L_0x0070
                return r1
            L_0x0070:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.r.c.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: SafeCollector.kt */
    /* loaded from: classes2.dex */
    public static final class d implements e<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f10138a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function2 f10139b;

        public d(e eVar, Function2 function2) {
            this.f10138a = eVar;
            this.f10139b = function2;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(9:2|(2:4|(7:6|8|23|(1:(2:11|12)(2:13|14))(3:15|16|(1:18))|22|19|20))|7|8|23|(0)(0)|22|19|20) */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
        @Override // kotlinx.coroutines.flow.e
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.f r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1
                if (r0 == 0) goto L_0x0013
                r0 = r6
                kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1
                r0.<init>(r4, r6)
            L_0x0018:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x0045
                if (r2 != r3) goto L_0x003d
                java.lang.Object r5 = r0.L$4
                kotlinx.coroutines.flow.e r5 = (kotlinx.coroutines.flow.e) r5
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.f r5 = (kotlinx.coroutines.flow.f) r5
                java.lang.Object r5 = r0.L$2
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                java.lang.Object r5 = r0.L$1
                kotlinx.coroutines.flow.f r5 = (kotlinx.coroutines.flow.f) r5
                java.lang.Object r5 = r0.L$0
                kotlinx.coroutines.flow.r$d r5 = (kotlinx.coroutines.flow.r.d) r5
                kotlin.ResultKt.throwOnFailure(r6)     // Catch: AbortFlowException -> 0x0062
                goto L_0x0062
            L_0x003d:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L_0x0045:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.e r6 = r4.f10138a     // Catch: AbortFlowException -> 0x0062
                kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1 r2 = new kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1     // Catch: AbortFlowException -> 0x0062
                r2.<init>(r5, r4)     // Catch: AbortFlowException -> 0x0062
                r0.L$0 = r4     // Catch: AbortFlowException -> 0x0062
                r0.L$1 = r5     // Catch: AbortFlowException -> 0x0062
                r0.L$2 = r0     // Catch: AbortFlowException -> 0x0062
                r0.L$3 = r5     // Catch: AbortFlowException -> 0x0062
                r0.L$4 = r6     // Catch: AbortFlowException -> 0x0062
                r0.label = r3     // Catch: AbortFlowException -> 0x0062
                java.lang.Object r5 = r6.a(r2, r0)     // Catch: AbortFlowException -> 0x0062
                if (r5 != r1) goto L_0x0062
                return r1
            L_0x0062:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.r.d.a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> drop, int i) {
        Intrinsics.checkParameterIsNotNull(drop, "$this$drop");
        if (i >= 0) {
            return new a(drop, i);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i).toString());
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> b(@NotNull e<? extends T> take, int i) {
        Intrinsics.checkParameterIsNotNull(take, "$this$take");
        if (i > 0) {
            return new c(take, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " should be positive").toString());
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> dropWhile, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        Intrinsics.checkParameterIsNotNull(dropWhile, "$this$dropWhile");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        return new b(dropWhile, predicate);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> b(@NotNull e<? extends T> takeWhile, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        Intrinsics.checkParameterIsNotNull(takeWhile, "$this$takeWhile");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        return new d(takeWhile, predicate);
    }
}
