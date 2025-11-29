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

@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a&\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007\u001aJ\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a&\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0007\u001aJ\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m3936d2 = {"drop", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.f4753er, "count", "", "dropWhile", "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "take", "takeWhile", "kotlinx-coroutines-core"}, m3935k = 5, m3934mv = {1, 1, 15}, m3931xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: kotlinx.coroutines.flow.r */
/* loaded from: classes2.dex */
final /* synthetic */ class Limit {

    /* compiled from: SafeCollector.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3936d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.r$a */
    /* loaded from: classes2.dex */
    public static final class C6245a implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f32374a;

        /* renamed from: b */
        final /* synthetic */ int f32375b;

        /* compiled from: Collect.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3936d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__LimitKt$$special$$inlined$collect$1"}, m3935k = 1, m3934mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.r$a$a */
        /* loaded from: classes2.dex */
        public static final class C6246a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f32376a;

            /* renamed from: b */
            final /* synthetic */ Ref.IntRef f32377b;

            /* renamed from: c */
            final /* synthetic */ C6245a f32378c;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            @org.jetbrains.annotations.Nullable
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object mo2483a(java.lang.Object r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1$lambda$1$1
                    if (r0 == 0) goto L_0x0014
                    r0 = r7
                    kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1$lambda$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1$lambda$1$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r7 = r0.label
                    int r7 = r7 - r2
                    r0.label = r7
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1$lambda$1$1
                    r0.<init>(r5, r7)
                L_0x0019:
                    java.lang.Object r7 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    switch(r2) {
                        case 0: goto L_0x003c;
                        case 1: goto L_0x002c;
                        default: goto L_0x0024;
                    }
                L_0x0024:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L_0x002c:
                    java.lang.Object r6 = r0.L$3
                    java.lang.Object r6 = r0.L$2
                    kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                    java.lang.Object r6 = r0.L$1
                    java.lang.Object r6 = r0.L$0
                    kotlinx.coroutines.flow.r$a$a r6 = (kotlinx.coroutines.flow.Limit.C6245a.C6246a) r6
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L_0x0069
                L_0x003c:
                    kotlin.ResultKt.throwOnFailure(r7)
                    r7 = r0
                    kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                    kotlin.jvm.internal.Ref$IntRef r2 = r5.f32377b
                    int r2 = r2.element
                    kotlinx.coroutines.flow.r$a r3 = r5.f32378c
                    int r3 = r3.f32375b
                    r4 = 1
                    if (r2 < r3) goto L_0x0060
                    kotlinx.coroutines.flow.f r2 = r5.f32376a
                    r0.L$0 = r5
                    r0.L$1 = r6
                    r0.L$2 = r7
                    r0.L$3 = r6
                    r0.label = r4
                    java.lang.Object r6 = r2.mo2483a(r6, r0)
                    if (r6 != r1) goto L_0x0069
                    return r1
                L_0x0060:
                    kotlin.jvm.internal.Ref$IntRef r6 = r5.f32377b
                    int r7 = r6.element
                    int r7 = r7 + r4
                    r6.element = r7
                    int r6 = r6.element
                L_0x0069:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Limit.C6245a.C6246a.mo2483a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C6246a(FlowCollector fVar, Ref.IntRef intRef, C6245a aVar) {
                this.f32376a = fVar;
                this.f32377b = intRef;
                this.f32378c = aVar;
            }
        }

        public C6245a(Flow eVar, int i) {
            this.f32374a = eVar;
            this.f32375b = i;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2482a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 0;
            return this.f32374a.mo2482a(new C6246a(fVar, intRef, this), continuation);
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3936d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.r$b */
    /* loaded from: classes2.dex */
    public static final class C6247b implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f32379a;

        /* renamed from: b */
        final /* synthetic */ Function2 f32380b;

        /* compiled from: Collect.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3936d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__LimitKt$$special$$inlined$collect$2"}, m3935k = 1, m3934mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.r$b$a */
        /* loaded from: classes2.dex */
        public static final class C6248a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f32381a;

            /* renamed from: b */
            final /* synthetic */ Ref.BooleanRef f32382b;

            /* renamed from: c */
            final /* synthetic */ C6247b f32383c;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            @org.jetbrains.annotations.Nullable
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object mo2483a(java.lang.Object r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1$1
                    if (r0 == 0) goto L_0x0014
                    r0 = r8
                    kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r8 = r0.label
                    int r8 = r8 - r2
                    r0.label = r8
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1$1
                    r0.<init>(r6, r8)
                L_0x0019:
                    java.lang.Object r8 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 1
                    switch(r2) {
                        case 0: goto L_0x004d;
                        case 1: goto L_0x003d;
                        case 2: goto L_0x002d;
                        case 3: goto L_0x003d;
                        default: goto L_0x0025;
                    }
                L_0x0025:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L_0x002d:
                    java.lang.Object r7 = r0.L$3
                    java.lang.Object r2 = r0.L$2
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Object r4 = r0.L$1
                    java.lang.Object r5 = r0.L$0
                    kotlinx.coroutines.flow.r$b$a r5 = (kotlinx.coroutines.flow.Limit.C6247b.C6248a) r5
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L_0x0084
                L_0x003d:
                    java.lang.Object r7 = r0.L$3
                    java.lang.Object r7 = r0.L$2
                    kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                    java.lang.Object r7 = r0.L$1
                    java.lang.Object r7 = r0.L$0
                    kotlinx.coroutines.flow.r$b$a r7 = (kotlinx.coroutines.flow.Limit.C6247b.C6248a) r7
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L_0x00a4
                L_0x004d:
                    kotlin.ResultKt.throwOnFailure(r8)
                    r2 = r0
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.jvm.internal.Ref$BooleanRef r8 = r6.f32382b
                    boolean r8 = r8.element
                    if (r8 == 0) goto L_0x006c
                    kotlinx.coroutines.flow.f r8 = r6.f32381a
                    r0.L$0 = r6
                    r0.L$1 = r7
                    r0.L$2 = r2
                    r0.L$3 = r7
                    r0.label = r3
                    java.lang.Object r7 = r8.mo2483a(r7, r0)
                    if (r7 != r1) goto L_0x00a4
                    return r1
                L_0x006c:
                    kotlinx.coroutines.flow.r$b r8 = r6.f32383c
                    kotlin.jvm.functions.Function2 r8 = r8.f32380b
                    r0.L$0 = r6
                    r0.L$1 = r7
                    r0.L$2 = r2
                    r0.L$3 = r7
                    r4 = 2
                    r0.label = r4
                    java.lang.Object r8 = r8.invoke(r7, r0)
                    if (r8 != r1) goto L_0x0082
                    return r1
                L_0x0082:
                    r5 = r6
                    r4 = r7
                L_0x0084:
                    java.lang.Boolean r8 = (java.lang.Boolean) r8
                    boolean r8 = r8.booleanValue()
                    if (r8 != 0) goto L_0x00a4
                    kotlin.jvm.internal.Ref$BooleanRef r8 = r5.f32382b
                    r8.element = r3
                    kotlinx.coroutines.flow.f r8 = r5.f32381a
                    r0.L$0 = r5
                    r0.L$1 = r4
                    r0.L$2 = r2
                    r0.L$3 = r7
                    r2 = 3
                    r0.label = r2
                    java.lang.Object r7 = r8.mo2483a(r7, r0)
                    if (r7 != r1) goto L_0x00a4
                    return r1
                L_0x00a4:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Limit.C6247b.C6248a.mo2483a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C6248a(FlowCollector fVar, Ref.BooleanRef booleanRef, C6247b bVar) {
                this.f32381a = fVar;
                this.f32382b = booleanRef;
                this.f32383c = bVar;
            }
        }

        public C6247b(Flow eVar, Function2 function2) {
            this.f32379a = eVar;
            this.f32380b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2482a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            return this.f32379a.mo2482a(new C6248a(fVar, booleanRef, this), continuation);
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3936d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.r$c */
    /* loaded from: classes2.dex */
    public static final class C6249c implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f32384a;

        /* renamed from: b */
        final /* synthetic */ int f32385b;

        /* JADX WARN: Can't wrap try/catch for region: R(9:2|(2:4|(7:6|8|22|9|21|18|19))|7|8|22|9|21|18|19) */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
        @Override // kotlinx.coroutines.flow.Flow
        @org.jetbrains.annotations.Nullable
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object mo2482a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.FlowCollector r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1
                if (r0 == 0) goto L_0x0014
                r0 = r7
                kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L_0x0014
                int r7 = r0.label
                int r7 = r7 - r2
                r0.label = r7
                goto L_0x0019
            L_0x0014:
                kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1
                r0.<init>(r5, r7)
            L_0x0019:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                switch(r2) {
                    case 0: goto L_0x0048;
                    case 1: goto L_0x002c;
                    default: goto L_0x0024;
                }
            L_0x0024:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L_0x002c:
                java.lang.Object r6 = r0.L$5
                kotlinx.coroutines.flow.e r6 = (kotlinx.coroutines.flow.Flow) r6
                java.lang.Object r6 = r0.L$4
                kotlin.jvm.internal.Ref$IntRef r6 = (kotlin.jvm.internal.Ref.IntRef) r6
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$2
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                java.lang.Object r6 = r0.L$1
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$0
                kotlinx.coroutines.flow.r$c r6 = (kotlinx.coroutines.flow.Limit.C6249c) r6
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: AbortFlowException -> 0x0075
                goto L_0x0075
            L_0x0048:
                kotlin.ResultKt.throwOnFailure(r7)
                r7 = r0
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                kotlin.jvm.internal.Ref$IntRef r2 = new kotlin.jvm.internal.Ref$IntRef
                r2.<init>()
                r3 = 0
                r2.element = r3
                kotlinx.coroutines.flow.e r3 = r5.f32384a     // Catch: AbortFlowException -> 0x0075
                kotlinx.coroutines.flow.r$c$a r4 = new kotlinx.coroutines.flow.r$c$a     // Catch: AbortFlowException -> 0x0075
                r4.<init>(r6, r2, r5)     // Catch: AbortFlowException -> 0x0075
                kotlinx.coroutines.flow.f r4 = (kotlinx.coroutines.flow.FlowCollector) r4     // Catch: AbortFlowException -> 0x0075
                r0.L$0 = r5     // Catch: AbortFlowException -> 0x0075
                r0.L$1 = r6     // Catch: AbortFlowException -> 0x0075
                r0.L$2 = r7     // Catch: AbortFlowException -> 0x0075
                r0.L$3 = r6     // Catch: AbortFlowException -> 0x0075
                r0.L$4 = r2     // Catch: AbortFlowException -> 0x0075
                r0.L$5 = r3     // Catch: AbortFlowException -> 0x0075
                r6 = 1
                r0.label = r6     // Catch: AbortFlowException -> 0x0075
                java.lang.Object r6 = r3.mo2482a(r4, r0)     // Catch: AbortFlowException -> 0x0075
                if (r6 != r1) goto L_0x0075
                return r1
            L_0x0075:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Limit.C6249c.mo2482a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* compiled from: Collect.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3936d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__LimitKt$$special$$inlined$collect$3"}, m3935k = 1, m3934mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.r$c$a */
        /* loaded from: classes2.dex */
        public static final class C6250a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f32386a;

            /* renamed from: b */
            final /* synthetic */ Ref.IntRef f32387b;

            /* renamed from: c */
            final /* synthetic */ C6249c f32388c;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            @org.jetbrains.annotations.Nullable
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object mo2483a(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$lambda$1$1
                    if (r0 == 0) goto L_0x0014
                    r0 = r6
                    kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$lambda$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$lambda$1$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r6 = r0.label
                    int r6 = r6 - r2
                    r0.label = r6
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$lambda$1$1
                    r0.<init>(r4, r6)
                L_0x0019:
                    java.lang.Object r6 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 1
                    switch(r2) {
                        case 0: goto L_0x003d;
                        case 1: goto L_0x002d;
                        default: goto L_0x0025;
                    }
                L_0x0025:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L_0x002d:
                    java.lang.Object r5 = r0.L$3
                    java.lang.Object r5 = r0.L$2
                    kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                    java.lang.Object r5 = r0.L$1
                    java.lang.Object r5 = r0.L$0
                    kotlinx.coroutines.flow.r$c$a r5 = (kotlinx.coroutines.flow.Limit.C6249c.C6250a) r5
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x0057
                L_0x003d:
                    kotlin.ResultKt.throwOnFailure(r6)
                    r6 = r0
                    kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                    kotlinx.coroutines.flow.f r2 = r4.f32386a
                    r0.L$0 = r4
                    r0.L$1 = r5
                    r0.L$2 = r6
                    r0.L$3 = r5
                    r0.label = r3
                    java.lang.Object r5 = r2.mo2483a(r5, r0)
                    if (r5 != r1) goto L_0x0056
                    return r1
                L_0x0056:
                    r5 = r4
                L_0x0057:
                    kotlin.jvm.internal.Ref$IntRef r6 = r5.f32387b
                    int r0 = r6.element
                    int r0 = r0 + r3
                    r6.element = r0
                    int r6 = r6.element
                    kotlinx.coroutines.flow.r$c r5 = r5.f32388c
                    int r5 = r5.f32385b
                    if (r6 == r5) goto L_0x0069
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                L_0x0069:
                    kotlinx.coroutines.flow.internal.AbortFlowException r5 = new kotlinx.coroutines.flow.internal.AbortFlowException
                    r5.<init>()
                    java.lang.Throwable r5 = (java.lang.Throwable) r5
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Limit.C6249c.C6250a.mo2483a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C6250a(FlowCollector fVar, Ref.IntRef intRef, C6249c cVar) {
                this.f32386a = fVar;
                this.f32387b = intRef;
                this.f32388c = cVar;
            }
        }

        public C6249c(Flow eVar, int i) {
            this.f32384a = eVar;
            this.f32385b = i;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3936d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.r$d */
    /* loaded from: classes2.dex */
    public static final class C6251d implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f32389a;

        /* renamed from: b */
        final /* synthetic */ Function2 f32390b;

        /* compiled from: Collect.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3936d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__LimitKt$$special$$inlined$collect$4"}, m3935k = 1, m3934mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.r$d$a */
        /* loaded from: classes2.dex */
        public static final class C6252a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f32391a;

            /* renamed from: b */
            final /* synthetic */ C6251d f32392b;

            public C6252a(FlowCollector fVar, C6251d dVar) {
                this.f32391a = fVar;
                this.f32392b = dVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            @org.jetbrains.annotations.Nullable
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object mo2483a(java.lang.Object r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1$1
                    if (r0 == 0) goto L_0x0014
                    r0 = r7
                    kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r7 = r0.label
                    int r7 = r7 - r2
                    r0.label = r7
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1$1
                    r0.<init>(r5, r7)
                L_0x0019:
                    java.lang.Object r7 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    switch(r2) {
                        case 0: goto L_0x004c;
                        case 1: goto L_0x003c;
                        case 2: goto L_0x002c;
                        default: goto L_0x0024;
                    }
                L_0x0024:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L_0x002c:
                    java.lang.Object r6 = r0.L$3
                    java.lang.Object r6 = r0.L$2
                    kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                    java.lang.Object r6 = r0.L$1
                    java.lang.Object r6 = r0.L$0
                    kotlinx.coroutines.flow.r$d$a r6 = (kotlinx.coroutines.flow.Limit.C6251d.C6252a) r6
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L_0x0086
                L_0x003c:
                    java.lang.Object r6 = r0.L$3
                    java.lang.Object r2 = r0.L$2
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Object r3 = r0.L$1
                    java.lang.Object r4 = r0.L$0
                    kotlinx.coroutines.flow.r$d$a r4 = (kotlinx.coroutines.flow.Limit.C6251d.C6252a) r4
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L_0x006a
                L_0x004c:
                    kotlin.ResultKt.throwOnFailure(r7)
                    r2 = r0
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlinx.coroutines.flow.r$d r7 = r5.f32392b
                    kotlin.jvm.functions.Function2 r7 = r7.f32390b
                    r0.L$0 = r5
                    r0.L$1 = r6
                    r0.L$2 = r2
                    r0.L$3 = r6
                    r3 = 1
                    r0.label = r3
                    java.lang.Object r7 = r7.invoke(r6, r0)
                    if (r7 != r1) goto L_0x0068
                    return r1
                L_0x0068:
                    r4 = r5
                    r3 = r6
                L_0x006a:
                    java.lang.Boolean r7 = (java.lang.Boolean) r7
                    boolean r7 = r7.booleanValue()
                    if (r7 == 0) goto L_0x0089
                    kotlinx.coroutines.flow.f r7 = r4.f32391a
                    r0.L$0 = r4
                    r0.L$1 = r3
                    r0.L$2 = r2
                    r0.L$3 = r6
                    r2 = 2
                    r0.label = r2
                    java.lang.Object r6 = r7.mo2483a(r6, r0)
                    if (r6 != r1) goto L_0x0086
                    return r1
                L_0x0086:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                L_0x0089:
                    kotlinx.coroutines.flow.internal.AbortFlowException r6 = new kotlinx.coroutines.flow.internal.AbortFlowException
                    r6.<init>()
                    java.lang.Throwable r6 = (java.lang.Throwable) r6
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Limit.C6251d.C6252a.mo2483a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(9:2|(2:4|(7:6|8|22|9|21|18|19))|7|8|22|9|21|18|19) */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
        @Override // kotlinx.coroutines.flow.Flow
        @org.jetbrains.annotations.Nullable
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object mo2482a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.FlowCollector r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1
                if (r0 == 0) goto L_0x0014
                r0 = r6
                kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L_0x0014
                int r6 = r0.label
                int r6 = r6 - r2
                r0.label = r6
                goto L_0x0019
            L_0x0014:
                kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1
                r0.<init>(r4, r6)
            L_0x0019:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                switch(r2) {
                    case 0: goto L_0x0044;
                    case 1: goto L_0x002c;
                    default: goto L_0x0024;
                }
            L_0x0024:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L_0x002c:
                java.lang.Object r5 = r0.L$4
                kotlinx.coroutines.flow.e r5 = (kotlinx.coroutines.flow.Flow) r5
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.f r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$2
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                java.lang.Object r5 = r0.L$1
                kotlinx.coroutines.flow.f r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$0
                kotlinx.coroutines.flow.r$d r5 = (kotlinx.coroutines.flow.Limit.C6251d) r5
                kotlin.ResultKt.throwOnFailure(r6)     // Catch: AbortFlowException -> 0x0067
                goto L_0x0067
            L_0x0044:
                kotlin.ResultKt.throwOnFailure(r6)
                r6 = r0
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                kotlinx.coroutines.flow.e r2 = r4.f32389a     // Catch: AbortFlowException -> 0x0067
                kotlinx.coroutines.flow.r$d$a r3 = new kotlinx.coroutines.flow.r$d$a     // Catch: AbortFlowException -> 0x0067
                r3.<init>(r5, r4)     // Catch: AbortFlowException -> 0x0067
                kotlinx.coroutines.flow.f r3 = (kotlinx.coroutines.flow.FlowCollector) r3     // Catch: AbortFlowException -> 0x0067
                r0.L$0 = r4     // Catch: AbortFlowException -> 0x0067
                r0.L$1 = r5     // Catch: AbortFlowException -> 0x0067
                r0.L$2 = r6     // Catch: AbortFlowException -> 0x0067
                r0.L$3 = r5     // Catch: AbortFlowException -> 0x0067
                r0.L$4 = r2     // Catch: AbortFlowException -> 0x0067
                r5 = 1
                r0.label = r5     // Catch: AbortFlowException -> 0x0067
                java.lang.Object r5 = r2.mo2482a(r3, r0)     // Catch: AbortFlowException -> 0x0067
                if (r5 != r1) goto L_0x0067
                return r1
            L_0x0067:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Limit.C6251d.mo2482a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public C6251d(Flow eVar, Function2 function2) {
            this.f32389a = eVar;
            this.f32390b = function2;
        }
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2602a(@NotNull Flow<? extends T> drop, int i) {
        Intrinsics.checkParameterIsNotNull(drop, "$this$drop");
        if (i >= 0) {
            return new C6245a(drop, i);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i).toString());
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2601a(@NotNull Flow<? extends T> dropWhile, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        Intrinsics.checkParameterIsNotNull(dropWhile, "$this$dropWhile");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        return new C6247b(dropWhile, predicate);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2600b(@NotNull Flow<? extends T> take, int i) {
        Intrinsics.checkParameterIsNotNull(take, "$this$take");
        if (i > 0) {
            return new C6249c(take, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " should be positive").toString());
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2599b(@NotNull Flow<? extends T> takeWhile, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        Intrinsics.checkParameterIsNotNull(takeWhile, "$this$takeWhile");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        return new C6251d(takeWhile, predicate);
    }
}
