package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Inference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.Transform;
import kotlinx.coroutines.flow.internal.NullSurrogate;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001aM\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012$\b\u0004\u0010\u0003\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001a\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\u0006\b\u0000\u0010\n\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0001H\u0086\b\u001aM\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012$\b\u0004\u0010\u0003\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001a\"\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0007*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001\u001ab\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u000123\b\u0004\u0010\u000e\u001a-\b\u0001\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001ah\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\n*\u00020\u0007*\b\u0012\u0004\u0012\u0002H\u00020\u000125\b\u0004\u0010\u000e\u001a/\b\u0001\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001aH\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\"\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004ø\u0001\u0000¢\u0006\u0002\u0010\b\u001a~\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0017\u001a\u0002H\n2H\b\u0001\u0010\u0018\u001aB\b\u0001\u0012\u0013\u0012\u0011H\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0019H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001b\u001an\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012F\u0010\u0018\u001aB\b\u0001\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0019H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001d\u001a$\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u001f0\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, m3940d2 = {"filter", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.f6164ex, "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "filterIsInstance", "R", "filterNot", "filterNotNull", "map", "transform", "Lkotlin/ParameterName;", "name", "value", "mapNotNull", "onEach", "action", "", "scan", "initial", "operation", "Lkotlin/Function3;", "accumulator", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "scanReduce", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "withIndex", "Lkotlin/collections/IndexedValue;", "kotlinx-coroutines-core"}, m3939k = 5, m3938mv = {1, 1, 15}, m3935xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: kotlinx.coroutines.flow.t */
/* loaded from: classes2.dex */
public final /* synthetic */ class Transform {

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.t$m */
    /* loaded from: classes2.dex */
    public static final class C7353m implements Flow<IndexedValue<? extends T>> {

        /* renamed from: a */
        final /* synthetic */ Flow f35972a;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$7"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.t$m$a */
        /* loaded from: classes2.dex */
        public static final class C7354a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35973a;

            /* renamed from: b */
            final /* synthetic */ Ref.IntRef f35974b;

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
            public java.lang.Object mo2482a(java.lang.Object r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1$lambda$1$1
                    if (r0 == 0) goto L_0x0014
                    r0 = r8
                    kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1$lambda$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1$lambda$1$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r8 = r0.label
                    int r8 = r8 - r2
                    r0.label = r8
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1$lambda$1$1
                    r0.<init>(r6, r8)
                L_0x0019:
                    java.lang.Object r8 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    switch(r2) {
                        case 0: goto L_0x003c;
                        case 1: goto L_0x002c;
                        default: goto L_0x0024;
                    }
                L_0x0024:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L_0x002c:
                    java.lang.Object r7 = r0.L$3
                    java.lang.Object r7 = r0.L$2
                    kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                    java.lang.Object r7 = r0.L$1
                    java.lang.Object r7 = r0.L$0
                    kotlinx.coroutines.flow.t$m$a r7 = (kotlinx.coroutines.flow.Transform.C7353m.C7354a) r7
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L_0x0065
                L_0x003c:
                    kotlin.ResultKt.throwOnFailure(r8)
                    r8 = r0
                    kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                    kotlinx.coroutines.flow.f r2 = r6.f35973a
                    kotlin.jvm.internal.Ref$IntRef r3 = r6.f35974b
                    int r4 = r3.element
                    int r5 = r4 + 1
                    r3.element = r5
                    if (r4 < 0) goto L_0x0068
                    kotlin.collections.IndexedValue r3 = new kotlin.collections.IndexedValue
                    r3.<init>(r4, r7)
                    r0.L$0 = r6
                    r0.L$1 = r7
                    r0.L$2 = r8
                    r0.L$3 = r7
                    r7 = 1
                    r0.label = r7
                    java.lang.Object r7 = r2.mo2482a(r3, r0)
                    if (r7 != r1) goto L_0x0065
                    return r1
                L_0x0065:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                L_0x0068:
                    java.lang.ArithmeticException r7 = new java.lang.ArithmeticException
                    java.lang.String r8 = "Index overflow has happened"
                    r7.<init>(r8)
                    java.lang.Throwable r7 = (java.lang.Throwable) r7
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Transform.C7353m.C7354a.mo2482a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C7354a(FlowCollector fVar, Ref.IntRef intRef) {
                this.f35973a = fVar;
                this.f35974b = intRef;
            }
        }

        public C7353m(Flow eVar) {
            this.f35972a = eVar;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 0;
            return this.f35972a.mo2481a(new C7354a(fVar, intRef), continuation);
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__MergeKt$unsafeTransform$$inlined$unsafeFlow$1"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.t$a */
    /* loaded from: classes2.dex */
    public static final class C7329a implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35923a;

        /* renamed from: b */
        final /* synthetic */ Function2 f35924b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u007f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__MergeKt$$special$$inlined$collect$1", "kotlinx/coroutines/flow/FlowKt__MergeKt$unsafeTransform$$inlined$unsafeFlow$1$lambda$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.t$a$1 */
        /* loaded from: classes2.dex */
        public static final class C73301 implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35925a;

            /* renamed from: b */
            final /* synthetic */ C7329a f35926b;

            public C73301(FlowCollector fVar, C7329a aVar) {
                this.f35925a = fVar;
                this.f35926b = aVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return this.f35925a.mo2482a(this.f35926b.f35924b.invoke(obj, continuation), continuation);
            }

            @Nullable
            /* renamed from: b */
            public Object m2574b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MergeKt$map$$inlined$unsafeTransform$1$2$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return Transform.C7329a.C73301.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                FlowCollector fVar = this.f35925a;
                Object invoke = this.f35926b.f35924b.invoke(obj, continuation);
                InlineMarker.mark(0);
                Object a = fVar.mo2482a(invoke, continuation);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return a;
            }
        }

        public C7329a(Flow eVar, Function2 function2) {
            this.f35923a = eVar;
            this.f35924b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35923a.mo2481a(new C73301(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2575b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MergeKt$map$$inlined$unsafeTransform$1$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return Transform.C7329a.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35923a.mo2481a(new C73301(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__MergeKt$unsafeTransform$$inlined$unsafeFlow$2"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.t$b */
    /* loaded from: classes2.dex */
    public static final class C7331b implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35927a;

        /* renamed from: b */
        final /* synthetic */ Function2 f35928b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u007f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__MergeKt$$special$$inlined$collect$2", "kotlinx/coroutines/flow/FlowKt__MergeKt$unsafeTransform$$inlined$unsafeFlow$2$lambda$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.t$b$1 */
        /* loaded from: classes2.dex */
        public static final class C73321 implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35929a;

            /* renamed from: b */
            final /* synthetic */ C7331b f35930b;

            public C73321(FlowCollector fVar, C7331b bVar) {
                this.f35929a = fVar;
                this.f35930b = bVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return this.f35929a.mo2482a(this.f35930b.f35928b.invoke(obj, continuation), continuation);
            }

            @Nullable
            /* renamed from: b */
            public Object m2572b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MergeKt$map$$inlined$unsafeTransform$2$2$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return Transform.C7331b.C73321.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                FlowCollector fVar = this.f35929a;
                Object invoke = this.f35930b.f35928b.invoke(obj, continuation);
                InlineMarker.mark(0);
                Object a = fVar.mo2482a(invoke, continuation);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return a;
            }
        }

        public C7331b(Flow eVar, Function2 function2) {
            this.f35927a = eVar;
            this.f35928b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35927a.mo2481a(new C73321(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2573b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MergeKt$map$$inlined$unsafeTransform$2$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return Transform.C7331b.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35927a.mo2481a(new C73321(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$1"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.t$c */
    /* loaded from: classes2.dex */
    public static final class C7333c implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f35931a;

        /* renamed from: b */
        final /* synthetic */ Function2 f35932b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u007f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$1$lambda$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.t$c$1 */
        /* loaded from: classes2.dex */
        public static final class C73341 implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35933a;

            /* renamed from: b */
            final /* synthetic */ C7333c f35934b;

            public C73341(FlowCollector fVar, C7333c cVar) {
                this.f35933a = fVar;
                this.f35934b = cVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return ((Boolean) this.f35934b.f35932b.invoke(obj, continuation)).booleanValue() ? this.f35933a.mo2482a(obj, continuation) : Unit.INSTANCE;
            }

            @Nullable
            /* renamed from: b */
            public Object m2570b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return Transform.C7333c.C73341.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                FlowCollector fVar = this.f35933a;
                if (!((Boolean) this.f35934b.f35932b.invoke(obj, continuation)).booleanValue()) {
                    return Unit.INSTANCE;
                }
                InlineMarker.mark(0);
                Object a = fVar.mo2482a(obj, continuation);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return a;
            }
        }

        public C7333c(Flow eVar, Function2 function2) {
            this.f35931a = eVar;
            this.f35932b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35931a.mo2481a(new C73341(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2571b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return Transform.C7333c.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35931a.mo2481a(new C73341(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$3"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.t$d */
    /* loaded from: classes2.dex */
    public static final class C7335d implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f35935a;

        /* renamed from: b */
        final /* synthetic */ Function2 f35936b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u007f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$3", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$3$lambda$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.t$d$1 */
        /* loaded from: classes2.dex */
        public static final class C73361 implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35937a;

            /* renamed from: b */
            final /* synthetic */ C7335d f35938b;

            public C73361(FlowCollector fVar, C7335d dVar) {
                this.f35937a = fVar;
                this.f35938b = dVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return ((Boolean) this.f35938b.f35936b.invoke(obj, continuation)).booleanValue() ? this.f35937a.mo2482a(obj, continuation) : Unit.INSTANCE;
            }

            @Nullable
            /* renamed from: b */
            public Object m2568b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$filter$$inlined$unsafeTransform$2$2$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return Transform.C7335d.C73361.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                FlowCollector fVar = this.f35937a;
                if (!((Boolean) this.f35938b.f35936b.invoke(obj, continuation)).booleanValue()) {
                    return Unit.INSTANCE;
                }
                InlineMarker.mark(0);
                Object a = fVar.mo2482a(obj, continuation);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return a;
            }
        }

        public C7335d(Flow eVar, Function2 function2) {
            this.f35935a = eVar;
            this.f35936b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35935a.mo2481a(new C73361(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2569b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$filter$$inlined$unsafeTransform$2$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return Transform.C7335d.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35935a.mo2481a(new C73361(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\t"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$3", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$2"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.t$e */
    /* loaded from: classes2.dex */
    public static final class C7337e implements Flow<Object> {

        /* renamed from: a */
        final /* synthetic */ Flow f35939a;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000ó\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\t"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$3", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$3$lambda$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$2$2"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.t$e$1 */
        /* loaded from: classes2.dex */
        public static final class C73381 implements FlowCollector<Object> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35940a;

            /* renamed from: b */
            final /* synthetic */ C7337e f35941b;

            public C73381(FlowCollector fVar, C7337e eVar) {
                this.f35940a = fVar;
                this.f35941b = eVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                FlowCollector fVar = this.f35940a;
                Intrinsics.reifiedOperationMarker(3, "R");
                return boxing.boxBoolean(obj instanceof Object).booleanValue() ? fVar.mo2482a(obj, continuation) : Unit.INSTANCE;
            }

            @Nullable
            /* renamed from: b */
            public Object m2566b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return Transform.C7337e.C73381.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                FlowCollector fVar = this.f35940a;
                Intrinsics.reifiedOperationMarker(3, "R");
                if (!(obj instanceof Object)) {
                    return Unit.INSTANCE;
                }
                InlineMarker.mark(0);
                Object a = fVar.mo2482a(obj, continuation);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return a;
            }
        }

        public C7337e(Flow eVar) {
            this.f35939a = eVar;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector<? super Object> fVar, @NotNull Continuation continuation) {
            Flow eVar = this.f35939a;
            Intrinsics.needClassReification();
            return eVar.mo2481a(new C73381(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2567b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return Transform.C7337e.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            Flow eVar = this.f35939a;
            Intrinsics.needClassReification();
            InlineMarker.mark(0);
            eVar.mo2481a(new C73381(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$2"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.t$f */
    /* loaded from: classes2.dex */
    public static final class C7339f implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f35942a;

        /* renamed from: b */
        final /* synthetic */ Function2 f35943b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u007f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$2", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$2$lambda$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.t$f$1 */
        /* loaded from: classes2.dex */
        public static final class C73401 implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35944a;

            /* renamed from: b */
            final /* synthetic */ C7339f f35945b;

            public C73401(FlowCollector fVar, C7339f fVar2) {
                this.f35944a = fVar;
                this.f35945b = fVar2;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return !((Boolean) this.f35945b.f35943b.invoke(obj, continuation)).booleanValue() ? this.f35944a.mo2482a(obj, continuation) : Unit.INSTANCE;
            }

            @Nullable
            /* renamed from: b */
            public Object m2564b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return Transform.C7339f.C73401.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                FlowCollector fVar = this.f35944a;
                if (((Boolean) this.f35945b.f35943b.invoke(obj, continuation)).booleanValue()) {
                    return Unit.INSTANCE;
                }
                InlineMarker.mark(0);
                Object a = fVar.mo2482a(obj, continuation);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return a;
            }
        }

        public C7339f(Flow eVar, Function2 function2) {
            this.f35942a = eVar;
            this.f35943b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35942a.mo2481a(new C73401(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2565b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return Transform.C7339f.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35942a.mo2481a(new C73401(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$5"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.t$h */
    /* loaded from: classes2.dex */
    public static final class C7343h implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35949a;

        /* renamed from: b */
        final /* synthetic */ Function2 f35950b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u007f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$5", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$5$lambda$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.t$h$1 */
        /* loaded from: classes2.dex */
        public static final class C73441 implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35951a;

            /* renamed from: b */
            final /* synthetic */ C7343h f35952b;

            public C73441(FlowCollector fVar, C7343h hVar) {
                this.f35951a = fVar;
                this.f35952b = hVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return this.f35951a.mo2482a(this.f35952b.f35950b.invoke(obj, continuation), continuation);
            }

            @Nullable
            /* renamed from: b */
            public Object m2562b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return Transform.C7343h.C73441.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                FlowCollector fVar = this.f35951a;
                Object invoke = this.f35952b.f35950b.invoke(obj, continuation);
                InlineMarker.mark(0);
                Object a = fVar.mo2482a(invoke, continuation);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return a;
            }
        }

        public C7343h(Flow eVar, Function2 function2) {
            this.f35949a = eVar;
            this.f35950b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35949a.mo2481a(new C73441(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2563b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$map$$inlined$unsafeTransform$1$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return Transform.C7343h.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35949a.mo2481a(new C73441(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$6"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.t$i */
    /* loaded from: classes2.dex */
    public static final class C7345i implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35953a;

        /* renamed from: b */
        final /* synthetic */ Function2 f35954b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u007f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$6", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$6$lambda$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.t$i$1 */
        /* loaded from: classes2.dex */
        public static final class C73461 implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35955a;

            /* renamed from: b */
            final /* synthetic */ C7345i f35956b;

            public C73461(FlowCollector fVar, C7345i iVar) {
                this.f35955a = fVar;
                this.f35956b = iVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                FlowCollector fVar = this.f35955a;
                Object invoke = this.f35956b.f35954b.invoke(obj, continuation);
                if (invoke != null) {
                    return fVar.mo2482a(invoke, continuation);
                }
                return Unit.INSTANCE;
            }

            @Nullable
            /* renamed from: b */
            public Object m2560b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return Transform.C7345i.C73461.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                FlowCollector fVar = this.f35955a;
                Object invoke = this.f35956b.f35954b.invoke(obj, continuation);
                if (invoke == null) {
                    return Unit.INSTANCE;
                }
                InlineMarker.mark(0);
                Object a = fVar.mo2482a(invoke, continuation);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return a;
            }
        }

        public C7345i(Flow eVar, Function2 function2) {
            this.f35953a = eVar;
            this.f35954b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35953a.mo2481a(new C73461(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2561b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return Transform.C7345i.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35953a.mo2481a(new C73461(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$7"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.t$j */
    /* loaded from: classes2.dex */
    public static final class C7347j implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f35957a;

        /* renamed from: b */
        final /* synthetic */ Function2 f35958b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u007f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$8", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$7$lambda$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.t$j$1 */
        /* loaded from: classes2.dex */
        public static final class C73481 implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35959a;

            /* renamed from: b */
            final /* synthetic */ C7347j f35960b;

            public C73481(FlowCollector fVar, C7347j jVar) {
                this.f35959a = fVar;
                this.f35960b = jVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x00a1 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:21:0x00a2 A[PHI: r10 
              PHI: (r10v2 java.lang.Object) = (r10v4 java.lang.Object), (r10v1 java.lang.Object) binds: [B:19:0x009f, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
            @Override // kotlinx.coroutines.flow.FlowCollector
            @org.jetbrains.annotations.Nullable
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object mo2482a(java.lang.Object r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
                /*
                    r8 = this;
                    boolean r0 = r10 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1
                    if (r0 == 0) goto L_0x0014
                    r0 = r10
                    kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 r0 = (kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r10 = r0.label
                    int r10 = r10 - r2
                    r0.label = r10
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 r0 = new kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1
                    r0.<init>(r8, r10)
                L_0x0019:
                    java.lang.Object r10 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    switch(r2) {
                        case 0: goto L_0x0060;
                        case 1: goto L_0x0046;
                        case 2: goto L_0x002c;
                        default: goto L_0x0024;
                    }
                L_0x0024:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L_0x002c:
                    java.lang.Object r9 = r0.L$6
                    kotlinx.coroutines.flow.f r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                    java.lang.Object r9 = r0.L$5
                    java.lang.Object r9 = r0.L$4
                    kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                    java.lang.Object r9 = r0.L$3
                    java.lang.Object r9 = r0.L$2
                    kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 r9 = (kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1) r9
                    java.lang.Object r9 = r0.L$1
                    java.lang.Object r9 = r0.L$0
                    kotlinx.coroutines.flow.t$j$1 r9 = (kotlinx.coroutines.flow.Transform.C7347j.C73481) r9
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L_0x00a2
                L_0x0046:
                    java.lang.Object r9 = r0.L$6
                    kotlinx.coroutines.flow.f r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                    java.lang.Object r2 = r0.L$5
                    java.lang.Object r3 = r0.L$4
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    java.lang.Object r4 = r0.L$3
                    java.lang.Object r5 = r0.L$2
                    kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 r5 = (kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1) r5
                    java.lang.Object r6 = r0.L$1
                    java.lang.Object r7 = r0.L$0
                    kotlinx.coroutines.flow.t$j$1 r7 = (kotlinx.coroutines.flow.Transform.C7347j.C73481) r7
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L_0x008a
                L_0x0060:
                    kotlin.ResultKt.throwOnFailure(r10)
                    kotlinx.coroutines.flow.f r10 = r8.f35959a
                    r3 = r0
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    kotlinx.coroutines.flow.t$j r2 = r8.f35960b
                    kotlin.jvm.functions.Function2 r2 = r2.f35958b
                    r0.L$0 = r8
                    r0.L$1 = r9
                    r0.L$2 = r0
                    r0.L$3 = r9
                    r0.L$4 = r3
                    r0.L$5 = r9
                    r0.L$6 = r10
                    r4 = 1
                    r0.label = r4
                    java.lang.Object r2 = r2.invoke(r9, r0)
                    if (r2 != r1) goto L_0x0084
                    return r1
                L_0x0084:
                    r7 = r8
                    r2 = r9
                    r4 = r2
                    r6 = r4
                    r9 = r10
                    r5 = r0
                L_0x008a:
                    r0.L$0 = r7
                    r0.L$1 = r6
                    r0.L$2 = r5
                    r0.L$3 = r4
                    r0.L$4 = r3
                    r0.L$5 = r2
                    r0.L$6 = r9
                    r10 = 2
                    r0.label = r10
                    java.lang.Object r10 = r9.mo2482a(r2, r0)
                    if (r10 != r1) goto L_0x00a2
                    return r1
                L_0x00a2:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Transform.C7347j.C73481.mo2482a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C7347j(Flow eVar, Function2 function2) {
            this.f35957a = eVar;
            this.f35958b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35957a.mo2481a(new C73481(fVar, this), continuation);
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.t$k */
    /* loaded from: classes2.dex */
    public static final class C7349k implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35961a;

        /* renamed from: b */
        final /* synthetic */ Object f35962b;

        /* renamed from: c */
        final /* synthetic */ Function3 f35963c;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$9"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.t$k$a */
        /* loaded from: classes2.dex */
        public static final class C7350a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35964a;

            /* renamed from: b */
            final /* synthetic */ Ref.ObjectRef f35965b;

            /* renamed from: c */
            final /* synthetic */ C7349k f35966c;

            public C7350a(FlowCollector fVar, Ref.ObjectRef objectRef, C7349k kVar) {
                this.f35964a = fVar;
                this.f35965b = objectRef;
                this.f35966c = kVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0092 A[RETURN] */
            @Override // kotlinx.coroutines.flow.FlowCollector
            @org.jetbrains.annotations.Nullable
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object mo2482a(java.lang.Object r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$scan$$inlined$unsafeFlow$1$lambda$1$1
                    if (r0 == 0) goto L_0x0014
                    r0 = r8
                    kotlinx.coroutines.flow.FlowKt__TransformKt$scan$$inlined$unsafeFlow$1$lambda$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__TransformKt$scan$$inlined$unsafeFlow$1$lambda$1$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r8 = r0.label
                    int r8 = r8 - r2
                    r0.label = r8
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.FlowKt__TransformKt$scan$$inlined$unsafeFlow$1$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__TransformKt$scan$$inlined$unsafeFlow$1$lambda$1$1
                    r0.<init>(r6, r8)
                L_0x0019:
                    java.lang.Object r8 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    switch(r2) {
                        case 0: goto L_0x0050;
                        case 1: goto L_0x003c;
                        case 2: goto L_0x002c;
                        default: goto L_0x0024;
                    }
                L_0x0024:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L_0x002c:
                    java.lang.Object r7 = r0.L$3
                    java.lang.Object r7 = r0.L$2
                    kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                    java.lang.Object r7 = r0.L$1
                    java.lang.Object r7 = r0.L$0
                    kotlinx.coroutines.flow.t$k$a r7 = (kotlinx.coroutines.flow.Transform.C7349k.C7350a) r7
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L_0x0093
                L_0x003c:
                    java.lang.Object r7 = r0.L$4
                    kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
                    java.lang.Object r2 = r0.L$3
                    java.lang.Object r3 = r0.L$2
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    java.lang.Object r4 = r0.L$1
                    java.lang.Object r5 = r0.L$0
                    kotlinx.coroutines.flow.t$k$a r5 = (kotlinx.coroutines.flow.Transform.C7349k.C7350a) r5
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L_0x0079
                L_0x0050:
                    kotlin.ResultKt.throwOnFailure(r8)
                    r3 = r0
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    kotlin.jvm.internal.Ref$ObjectRef r8 = r6.f35965b
                    kotlinx.coroutines.flow.t$k r2 = r6.f35966c
                    kotlin.jvm.functions.Function3 r2 = r2.f35963c
                    kotlin.jvm.internal.Ref$ObjectRef r4 = r6.f35965b
                    T r4 = r4.element
                    r0.L$0 = r6
                    r0.L$1 = r7
                    r0.L$2 = r3
                    r0.L$3 = r7
                    r0.L$4 = r8
                    r5 = 1
                    r0.label = r5
                    java.lang.Object r2 = r2.invoke(r4, r7, r0)
                    if (r2 != r1) goto L_0x0074
                    return r1
                L_0x0074:
                    r5 = r6
                    r4 = r7
                    r7 = r8
                    r8 = r2
                    r2 = r4
                L_0x0079:
                    r7.element = r8
                    kotlinx.coroutines.flow.f r7 = r5.f35964a
                    kotlin.jvm.internal.Ref$ObjectRef r8 = r5.f35965b
                    T r8 = r8.element
                    r0.L$0 = r5
                    r0.L$1 = r4
                    r0.L$2 = r3
                    r0.L$3 = r2
                    r2 = 2
                    r0.label = r2
                    java.lang.Object r7 = r7.mo2482a(r8, r0)
                    if (r7 != r1) goto L_0x0093
                    return r1
                L_0x0093:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Transform.C7349k.C7350a.mo2482a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00a7 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00a8 A[PHI: r9 
          PHI: (r9v2 java.lang.Object) = (r9v4 java.lang.Object), (r9v1 java.lang.Object) binds: [B:19:0x00a5, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
        /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
        @Override // kotlinx.coroutines.flow.Flow
        @org.jetbrains.annotations.Nullable
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object mo2481a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.FlowCollector r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$scan$$inlined$unsafeFlow$1$1
                if (r0 == 0) goto L_0x0014
                r0 = r9
                kotlinx.coroutines.flow.FlowKt__TransformKt$scan$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__TransformKt$scan$$inlined$unsafeFlow$1$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L_0x0014
                int r9 = r0.label
                int r9 = r9 - r2
                r0.label = r9
                goto L_0x0019
            L_0x0014:
                kotlinx.coroutines.flow.FlowKt__TransformKt$scan$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__TransformKt$scan$$inlined$unsafeFlow$1$1
                r0.<init>(r7, r9)
            L_0x0019:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                switch(r2) {
                    case 0: goto L_0x0062;
                    case 1: goto L_0x0048;
                    case 2: goto L_0x002c;
                    default: goto L_0x0024;
                }
            L_0x0024:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L_0x002c:
                java.lang.Object r8 = r0.L$5
                kotlinx.coroutines.flow.e r8 = (kotlinx.coroutines.flow.Flow) r8
                java.lang.Object r8 = r0.L$4
                kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref.ObjectRef) r8
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.f r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$2
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                java.lang.Object r8 = r0.L$1
                kotlinx.coroutines.flow.f r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$0
                kotlinx.coroutines.flow.t$k r8 = (kotlinx.coroutines.flow.Transform.C7349k) r8
                kotlin.ResultKt.throwOnFailure(r9)
                goto L_0x00a8
            L_0x0048:
                java.lang.Object r8 = r0.L$4
                kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref.ObjectRef) r8
                java.lang.Object r2 = r0.L$3
                kotlinx.coroutines.flow.f r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.Object r3 = r0.L$2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                java.lang.Object r4 = r0.L$1
                kotlinx.coroutines.flow.f r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                java.lang.Object r5 = r0.L$0
                kotlinx.coroutines.flow.t$k r5 = (kotlinx.coroutines.flow.Transform.C7349k) r5
                kotlin.ResultKt.throwOnFailure(r9)
                r9 = r8
                r8 = r2
                goto L_0x0089
            L_0x0062:
                kotlin.ResultKt.throwOnFailure(r9)
                r3 = r0
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
                r9.<init>()
                java.lang.Object r2 = r7.f35962b
                r9.element = r2
                T r2 = r9.element
                r0.L$0 = r7
                r0.L$1 = r8
                r0.L$2 = r3
                r0.L$3 = r8
                r0.L$4 = r9
                r4 = 1
                r0.label = r4
                java.lang.Object r2 = r8.mo2482a(r2, r0)
                if (r2 != r1) goto L_0x0087
                return r1
            L_0x0087:
                r5 = r7
                r4 = r8
            L_0x0089:
                kotlinx.coroutines.flow.e r2 = r5.f35961a
                kotlinx.coroutines.flow.t$k$a r6 = new kotlinx.coroutines.flow.t$k$a
                r6.<init>(r8, r9, r5)
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                r0.L$0 = r5
                r0.L$1 = r4
                r0.L$2 = r3
                r0.L$3 = r8
                r0.L$4 = r9
                r0.L$5 = r2
                r8 = 2
                r0.label = r8
                java.lang.Object r9 = r2.mo2481a(r6, r0)
                if (r9 != r1) goto L_0x00a8
                return r1
            L_0x00a8:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Transform.C7349k.mo2481a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public C7349k(Flow eVar, Object obj, Function3 function3) {
            this.f35961a = eVar;
            this.f35962b = obj;
            this.f35963c = function3;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.t$l */
    /* loaded from: classes2.dex */
    public static final class C7351l implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f35967a;

        /* renamed from: b */
        final /* synthetic */ Function3 f35968b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$10"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.t$l$a */
        /* loaded from: classes2.dex */
        public static final class C7352a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35969a;

            /* renamed from: b */
            final /* synthetic */ Ref.ObjectRef f35970b;

            /* renamed from: c */
            final /* synthetic */ C7351l f35971c;

            public C7352a(FlowCollector fVar, Ref.ObjectRef objectRef, C7351l lVar) {
                this.f35969a = fVar;
                this.f35970b = objectRef;
                this.f35971c = lVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x009f A[RETURN] */
            @Override // kotlinx.coroutines.flow.FlowCollector
            @org.jetbrains.annotations.Nullable
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object mo2482a(java.lang.Object r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1$1
                    if (r0 == 0) goto L_0x0014
                    r0 = r9
                    kotlinx.coroutines.flow.FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r9 = r0.label
                    int r9 = r9 - r2
                    r0.label = r9
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1$1
                    r0.<init>(r7, r9)
                L_0x0019:
                    java.lang.Object r9 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    switch(r2) {
                        case 0: goto L_0x0054;
                        case 1: goto L_0x003d;
                        case 2: goto L_0x002c;
                        default: goto L_0x0024;
                    }
                L_0x0024:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L_0x002c:
                    java.lang.Object r8 = r0.L$3
                    java.lang.Object r8 = r0.L$2
                    kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                    java.lang.Object r8 = r0.L$1
                    java.lang.Object r8 = r0.L$0
                    kotlinx.coroutines.flow.t$l$a r8 = (kotlinx.coroutines.flow.Transform.C7351l.C7352a) r8
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L_0x00a0
                L_0x003d:
                    java.lang.Object r8 = r0.L$4
                    kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref.ObjectRef) r8
                    java.lang.Object r2 = r0.L$3
                    java.lang.Object r3 = r0.L$2
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    java.lang.Object r4 = r0.L$1
                    java.lang.Object r5 = r0.L$0
                    kotlinx.coroutines.flow.t$l$a r5 = (kotlinx.coroutines.flow.Transform.C7351l.C7352a) r5
                    kotlin.ResultKt.throwOnFailure(r9)
                    r6 = r9
                    r9 = r8
                    r8 = r6
                    goto L_0x0086
                L_0x0054:
                    kotlin.ResultKt.throwOnFailure(r9)
                    r3 = r0
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    kotlin.jvm.internal.Ref$ObjectRef r9 = r7.f35970b
                    T r2 = r9.element
                    kotlinx.coroutines.internal.ab r4 = kotlinx.coroutines.flow.internal.NullSurrogate.f35775a
                    if (r2 != r4) goto L_0x0066
                    r5 = r7
                    r2 = r8
                    r4 = r2
                    goto L_0x0086
                L_0x0066:
                    kotlinx.coroutines.flow.t$l r2 = r7.f35971c
                    kotlin.jvm.functions.Function3 r2 = r2.f35968b
                    kotlin.jvm.internal.Ref$ObjectRef r4 = r7.f35970b
                    T r4 = r4.element
                    r0.L$0 = r7
                    r0.L$1 = r8
                    r0.L$2 = r3
                    r0.L$3 = r8
                    r0.L$4 = r9
                    r5 = 1
                    r0.label = r5
                    java.lang.Object r2 = r2.invoke(r4, r8, r0)
                    if (r2 != r1) goto L_0x0082
                    return r1
                L_0x0082:
                    r5 = r7
                    r4 = r8
                    r8 = r2
                    r2 = r4
                L_0x0086:
                    r9.element = r8
                    kotlinx.coroutines.flow.f r8 = r5.f35969a
                    kotlin.jvm.internal.Ref$ObjectRef r9 = r5.f35970b
                    T r9 = r9.element
                    r0.L$0 = r5
                    r0.L$1 = r4
                    r0.L$2 = r3
                    r0.L$3 = r2
                    r2 = 2
                    r0.label = r2
                    java.lang.Object r8 = r8.mo2482a(r9, r0)
                    if (r8 != r1) goto L_0x00a0
                    return r1
                L_0x00a0:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Transform.C7351l.C7352a.mo2482a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C7351l(Flow eVar, Function3 function3) {
            this.f35967a = eVar;
            this.f35968b = function3;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f35775a;
            return this.f35967a.mo2481a(new C7352a(fVar, objectRef, this), continuation);
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$4"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.t$g */
    /* loaded from: classes2.dex */
    public static final class C7341g implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f35946a;

        public C7341g(Flow eVar) {
            this.f35946a = eVar;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull final FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35946a.mo2481a(new FlowCollector<T>() { // from class: kotlinx.coroutines.flow.t.g.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                @Nullable
                /* renamed from: a */
                public Object mo2482a(Object obj, @NotNull Continuation continuation2) {
                    FlowCollector fVar2 = fVar;
                    if (obj != null) {
                        return fVar2.mo2482a(obj, continuation2);
                    }
                    return Unit.INSTANCE;
                }
            }, continuation);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2583a(@NotNull Flow<? extends T> filter, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        Intrinsics.checkParameterIsNotNull(filter, "$this$filter");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        return new C7333c(filter, predicate);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2580b(@NotNull Flow<? extends T> filterNot, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        Intrinsics.checkParameterIsNotNull(filterNot, "$this$filterNot");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        return new C7339f(filterNot, predicate);
    }

    @NotNull
    /* renamed from: a */
    public static final /* synthetic */ <R> Flow<R> m2585a(@NotNull Flow<?> filterIsInstance) {
        Intrinsics.checkParameterIsNotNull(filterIsInstance, "$this$filterIsInstance");
        Intrinsics.needClassReification();
        return new C7337e(filterIsInstance);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2581b(@NotNull Flow<? extends T> filterNotNull) {
        Intrinsics.checkParameterIsNotNull(filterNotNull, "$this$filterNotNull");
        return new C7341g(filterNotNull);
    }

    @NotNull
    /* renamed from: c */
    public static final <T, R> Flow<R> m2578c(@NotNull Flow<? extends T> map, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(map, "$this$map");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return new C7343h(map, transform);
    }

    @NotNull
    /* renamed from: d */
    public static final <T, R> Flow<R> m2577d(@NotNull Flow<? extends T> mapNotNull, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(mapNotNull, "$this$mapNotNull");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return new C7345i(mapNotNull, transform);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: c */
    public static final <T> Flow<IndexedValue<T>> m2579c(@NotNull Flow<? extends T> withIndex) {
        Intrinsics.checkParameterIsNotNull(withIndex, "$this$withIndex");
        return new C7353m(withIndex);
    }

    @NotNull
    /* renamed from: e */
    public static final <T> Flow<T> m2576e(@NotNull Flow<? extends T> onEach, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkParameterIsNotNull(onEach, "$this$onEach");
        Intrinsics.checkParameterIsNotNull(action, "action");
        return new C7347j(onEach, action);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T, R> Flow<R> m2584a(@NotNull Flow<? extends T> scan, R r, @Inference @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> operation) {
        Intrinsics.checkParameterIsNotNull(scan, "$this$scan");
        Intrinsics.checkParameterIsNotNull(operation, "operation");
        return new C7349k(scan, r, operation);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2582a(@NotNull Flow<? extends T> scanReduce, @NotNull Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> operation) {
        Intrinsics.checkParameterIsNotNull(scanReduce, "$this$scanReduce");
        Intrinsics.checkParameterIsNotNull(operation, "operation");
        return new C7351l(scanReduce, operation);
    }
}
