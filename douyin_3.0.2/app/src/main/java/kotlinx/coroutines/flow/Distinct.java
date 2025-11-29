package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.flow.Distinct;
import kotlinx.coroutines.flow.internal.NullSurrogate;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0007\u001aV\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000126\u0010\u0003\u001a2\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007\u001a8\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u000b0\rH\u0007\u001az\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0014\b\u0004\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u000b0\r28\b\u0004\u0010\u0003\u001a2\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0082\b¢\u0006\u0002\b\u000e¨\u0006\u000f"}, m3936d2 = {"distinctUntilChanged", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.f4753er, "areEquivalent", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "old", "new", "", "distinctUntilChangedBy", "K", "keySelector", "Lkotlin/Function1;", "distinctUntilChangedBy$FlowKt__DistinctKt", "kotlinx-coroutines-core"}, m3935k = 5, m3934mv = {1, 1, 15}, m3931xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: kotlinx.coroutines.flow.o */
/* loaded from: classes2.dex */
public final /* synthetic */ class Distinct {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Distinct.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m3936d2 = {"<anonymous>", ExifInterface.f4753er, "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m3935k = 3, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.o$b */
    /* loaded from: classes2.dex */
    public static final class C6201b extends Lambda implements Function1<T, T> {

        /* renamed from: a */
        public static final C6201b f32294a = new C6201b();

        C6201b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final T invoke(T t) {
            return t;
        }
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2656a(@NotNull Flow<? extends T> distinctUntilChanged) {
        Intrinsics.checkParameterIsNotNull(distinctUntilChanged, "$this$distinctUntilChanged");
        return C6123g.m2798c((Flow) distinctUntilChanged, (Function1) C6201b.f32294a);
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3936d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.o$a */
    /* loaded from: classes2.dex */
    public static final class C6199a implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f32289a;

        /* renamed from: b */
        final /* synthetic */ Function2 f32290b;

        /* compiled from: Collect.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u007f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\b"}, m3936d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$$special$$inlined$collect$1", "kotlinx/coroutines/flow/FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1"}, m3935k = 1, m3934mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.o$a$1 */
        /* loaded from: classes2.dex */
        public static final class C62001 implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f32291a;

            /* renamed from: b */
            final /* synthetic */ Ref.ObjectRef f32292b;

            /* renamed from: c */
            final /* synthetic */ C6199a f32293c;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            @org.jetbrains.annotations.Nullable
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object mo2483a(java.lang.Object r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r5) {
                /*
                    r3 = this;
                    boolean r0 = r5 instanceof kotlinx.coroutines.flow.C6093xf9c5e1ec
                    if (r0 == 0) goto L_0x0014
                    r0 = r5
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChanged$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1 r0 = (kotlinx.coroutines.flow.C6093xf9c5e1ec) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r5 = r0.label
                    int r5 = r5 - r2
                    r0.label = r5
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChanged$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1 r0 = new kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChanged$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1
                    r0.<init>(r3, r5)
                L_0x0019:
                    java.lang.Object r5 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    switch(r2) {
                        case 0: goto L_0x003e;
                        case 1: goto L_0x002c;
                        default: goto L_0x0024;
                    }
                L_0x0024:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L_0x002c:
                    java.lang.Object r4 = r0.L$4
                    java.lang.Object r4 = r0.L$3
                    java.lang.Object r4 = r0.L$2
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChanged$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1 r4 = (kotlinx.coroutines.flow.C6093xf9c5e1ec) r4
                    java.lang.Object r4 = r0.L$1
                    java.lang.Object r4 = r0.L$0
                    kotlinx.coroutines.flow.o$a$1 r4 = (kotlinx.coroutines.flow.Distinct.C6199a.C62001) r4
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L_0x0077
                L_0x003e:
                    kotlin.ResultKt.throwOnFailure(r5)
                    kotlin.jvm.internal.Ref$ObjectRef r5 = r3.f32292b
                    T r5 = r5.element
                    kotlinx.coroutines.internal.ab r2 = kotlinx.coroutines.flow.internal.NullSurrogate.f32257a
                    if (r5 == r2) goto L_0x005d
                    kotlinx.coroutines.flow.o$a r5 = r3.f32293c
                    kotlin.jvm.functions.Function2 r5 = r5.f32290b
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r3.f32292b
                    T r2 = r2.element
                    java.lang.Object r5 = r5.invoke(r2, r4)
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    if (r5 != 0) goto L_0x0079
                L_0x005d:
                    kotlin.jvm.internal.Ref$ObjectRef r5 = r3.f32292b
                    r5.element = r4
                    kotlinx.coroutines.flow.f r5 = r3.f32291a
                    r0.L$0 = r3
                    r0.L$1 = r4
                    r0.L$2 = r0
                    r0.L$3 = r4
                    r0.L$4 = r4
                    r2 = 1
                    r0.label = r2
                    java.lang.Object r5 = r5.mo2483a(r4, r0)
                    if (r5 != r1) goto L_0x0077
                    return r1
                L_0x0077:
                    kotlin.Unit r5 = (kotlin.Unit) r5
                L_0x0079:
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C6199a.C62001.mo2483a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C62001(FlowCollector fVar, Ref.ObjectRef objectRef, C6199a aVar) {
                this.f32291a = fVar;
                this.f32292b = objectRef;
                this.f32293c = aVar;
            }
        }

        public C6199a(Flow eVar, Function2 function2) {
            this.f32289a = eVar;
            this.f32290b = function2;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2482a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f32257a;
            return this.f32289a.mo2482a(new C62001(fVar, objectRef, this), continuation);
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3936d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.o$c */
    /* loaded from: classes2.dex */
    public static final class C6202c implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f32295a;

        /* renamed from: b */
        final /* synthetic */ Function1 f32296b;

        /* compiled from: Collect.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u007f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\b"}, m3936d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$$special$$inlined$collect$2", "kotlinx/coroutines/flow/FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2$lambda$1"}, m3935k = 1, m3934mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.o$c$1 */
        /* loaded from: classes2.dex */
        public static final class C62031 implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f32297a;

            /* renamed from: b */
            final /* synthetic */ Ref.ObjectRef f32298b;

            /* renamed from: c */
            final /* synthetic */ C6202c f32299c;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
            /* JADX WARN: Type inference failed for: r6v6, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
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
                    boolean r0 = r6 instanceof kotlinx.coroutines.flow.C6094x3196d7d5
                    if (r0 == 0) goto L_0x0014
                    r0 = r6
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1 r0 = (kotlinx.coroutines.flow.C6094x3196d7d5) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r6 = r0.label
                    int r6 = r6 - r2
                    r0.label = r6
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1 r0 = new kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1
                    r0.<init>(r4, r6)
                L_0x0019:
                    java.lang.Object r6 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    switch(r2) {
                        case 0: goto L_0x003e;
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
                    java.lang.Object r5 = r0.L$3
                    java.lang.Object r5 = r0.L$2
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1 r5 = (kotlinx.coroutines.flow.C6094x3196d7d5) r5
                    java.lang.Object r5 = r0.L$1
                    java.lang.Object r5 = r0.L$0
                    kotlinx.coroutines.flow.o$c$1 r5 = (kotlinx.coroutines.flow.Distinct.C6202c.C62031) r5
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x007d
                L_0x003e:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlinx.coroutines.flow.o$c r6 = r4.f32299c
                    kotlin.jvm.functions.Function1 r6 = r6.f32296b
                    java.lang.Object r6 = r6.invoke(r5)
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f32298b
                    T r2 = r2.element
                    kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.NullSurrogate.f32257a
                    if (r2 == r3) goto L_0x0063
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f32298b
                    T r2 = r2.element
                    boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
                    java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.boxing.boxBoolean(r2)
                    boolean r2 = r2.booleanValue()
                    if (r2 != 0) goto L_0x007f
                L_0x0063:
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f32298b
                    r2.element = r6
                    kotlinx.coroutines.flow.f r2 = r4.f32297a
                    r0.L$0 = r4
                    r0.L$1 = r5
                    r0.L$2 = r0
                    r0.L$3 = r5
                    r0.L$4 = r6
                    r6 = 1
                    r0.label = r6
                    java.lang.Object r6 = r2.mo2483a(r5, r0)
                    if (r6 != r1) goto L_0x007d
                    return r1
                L_0x007d:
                    kotlin.Unit r6 = (kotlin.Unit) r6
                L_0x007f:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C6202c.C62031.mo2483a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C62031(FlowCollector fVar, Ref.ObjectRef objectRef, C6202c cVar) {
                this.f32297a = fVar;
                this.f32298b = objectRef;
                this.f32299c = cVar;
            }
        }

        public C6202c(Flow eVar, Function1 function1) {
            this.f32295a = eVar;
            this.f32296b = function1;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2482a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f32257a;
            return this.f32295a.mo2482a(new C62031(fVar, objectRef, this), continuation);
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3936d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.o$d */
    /* loaded from: classes2.dex */
    public static final class C6204d implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f32300a;

        /* renamed from: b */
        final /* synthetic */ Function1 f32301b;

        /* renamed from: c */
        final /* synthetic */ Function2 f32302c;

        /* compiled from: Collect.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3936d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$$special$$inlined$collect$1"}, m3935k = 1, m3934mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.o$d$a */
        /* loaded from: classes2.dex */
        public static final class C6205a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f32303a;

            /* renamed from: b */
            final /* synthetic */ Ref.ObjectRef f32304b;

            /* renamed from: c */
            final /* synthetic */ C6204d f32305c;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
            /* JADX WARN: Type inference failed for: r6v6, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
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
                    boolean r0 = r6 instanceof kotlinx.coroutines.flow.C6096x2c924a3a
                    if (r0 == 0) goto L_0x0014
                    r0 = r6
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1$1 r0 = (kotlinx.coroutines.flow.C6096x2c924a3a) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r6 = r0.label
                    int r6 = r6 - r2
                    r0.label = r6
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1$1
                    r0.<init>(r4, r6)
                L_0x0019:
                    java.lang.Object r6 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    switch(r2) {
                        case 0: goto L_0x003e;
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
                    java.lang.Object r5 = r0.L$3
                    java.lang.Object r5 = r0.L$2
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1$1 r5 = (kotlinx.coroutines.flow.C6096x2c924a3a) r5
                    java.lang.Object r5 = r0.L$1
                    java.lang.Object r5 = r0.L$0
                    kotlinx.coroutines.flow.o$d$a r5 = (kotlinx.coroutines.flow.Distinct.C6204d.C6205a) r5
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x007f
                L_0x003e:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlinx.coroutines.flow.o$d r6 = r4.f32305c
                    kotlin.jvm.functions.Function1 r6 = r6.f32301b
                    java.lang.Object r6 = r6.invoke(r5)
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f32304b
                    T r2 = r2.element
                    kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.NullSurrogate.f32257a
                    if (r2 == r3) goto L_0x0065
                    kotlinx.coroutines.flow.o$d r2 = r4.f32305c
                    kotlin.jvm.functions.Function2 r2 = r2.f32302c
                    kotlin.jvm.internal.Ref$ObjectRef r3 = r4.f32304b
                    T r3 = r3.element
                    java.lang.Object r2 = r2.invoke(r3, r6)
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r2 = r2.booleanValue()
                    if (r2 != 0) goto L_0x0081
                L_0x0065:
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f32304b
                    r2.element = r6
                    kotlinx.coroutines.flow.f r2 = r4.f32303a
                    r0.L$0 = r4
                    r0.L$1 = r5
                    r0.L$2 = r0
                    r0.L$3 = r5
                    r0.L$4 = r6
                    r6 = 1
                    r0.label = r6
                    java.lang.Object r6 = r2.mo2483a(r5, r0)
                    if (r6 != r1) goto L_0x007f
                    return r1
                L_0x007f:
                    kotlin.Unit r6 = (kotlin.Unit) r6
                L_0x0081:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C6204d.C6205a.mo2483a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C6205a(FlowCollector fVar, Ref.ObjectRef objectRef, C6204d dVar) {
                this.f32303a = fVar;
                this.f32304b = objectRef;
                this.f32305c = dVar;
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
            @org.jetbrains.annotations.Nullable
            /* renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object m2651b(java.lang.Object r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r5) {
                /*
                    r3 = this;
                    r0 = 4
                    kotlin.jvm.internal.InlineMarker.mark(r0)
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1$1
                    r0.<init>(r3, r5)
                    r0 = 5
                    kotlin.jvm.internal.InlineMarker.mark(r0)
                    kotlinx.coroutines.flow.o$d r0 = r3.f32305c
                    kotlin.jvm.functions.Function1 r0 = r0.f32301b
                    java.lang.Object r0 = r0.invoke(r4)
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r3.f32304b
                    T r1 = r1.element
                    kotlinx.coroutines.internal.ab r2 = kotlinx.coroutines.flow.internal.NullSurrogate.f32257a
                    if (r1 == r2) goto L_0x0031
                    kotlinx.coroutines.flow.o$d r1 = r3.f32305c
                    kotlin.jvm.functions.Function2 r1 = r1.f32302c
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r3.f32304b
                    T r2 = r2.element
                    java.lang.Object r1 = r1.invoke(r2, r0)
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    if (r1 != 0) goto L_0x0049
                L_0x0031:
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r3.f32304b
                    r1.element = r0
                    kotlinx.coroutines.flow.f r0 = r3.f32303a
                    r1 = 0
                    kotlin.jvm.internal.InlineMarker.mark(r1)
                    java.lang.Object r4 = r0.mo2483a(r4, r5)
                    r5 = 2
                    kotlin.jvm.internal.InlineMarker.mark(r5)
                    r5 = 1
                    kotlin.jvm.internal.InlineMarker.mark(r5)
                    kotlin.Unit r4 = (kotlin.Unit) r4
                L_0x0049:
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C6204d.C6205a.m2651b(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C6204d(Flow eVar, Function1 function1, Function2 function2) {
            this.f32300a = eVar;
            this.f32301b = function1;
            this.f32302c = function2;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2482a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f32257a;
            return this.f32300a.mo2482a(new C6205a(fVar, objectRef, this), continuation);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Nullable
        /* renamed from: b */
        public Object m2652b(@NotNull FlowCollector fVar, @NotNull final Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return Distinct.C6204d.this.mo2482a(null, this);
                }
            };
            InlineMarker.mark(5);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f32257a;
            InlineMarker.mark(0);
            this.f32300a.mo2482a(new C6205a(fVar, objectRef, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3936d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.o$e */
    /* loaded from: classes2.dex */
    public static final class C6206e implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f32306a;

        /* renamed from: b */
        final /* synthetic */ Function1 f32307b;

        /* renamed from: c */
        final /* synthetic */ Function2 f32308c;

        /* compiled from: Collect.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3936d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$$special$$inlined$collect$2"}, m3935k = 1, m3934mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.o$e$a */
        /* loaded from: classes2.dex */
        public static final class C6207a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f32309a;

            /* renamed from: b */
            final /* synthetic */ Ref.ObjectRef f32310b;

            /* renamed from: c */
            final /* synthetic */ C6206e f32311c;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
            /* JADX WARN: Type inference failed for: r6v6, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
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
                    boolean r0 = r6 instanceof kotlinx.coroutines.flow.C6098x3443ef99
                    if (r0 == 0) goto L_0x0014
                    r0 = r6
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2$lambda$1$1 r0 = (kotlinx.coroutines.flow.C6098x3443ef99) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r6 = r0.label
                    int r6 = r6 - r2
                    r0.label = r6
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2$lambda$1$1
                    r0.<init>(r4, r6)
                L_0x0019:
                    java.lang.Object r6 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    switch(r2) {
                        case 0: goto L_0x003e;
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
                    java.lang.Object r5 = r0.L$3
                    java.lang.Object r5 = r0.L$2
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2$lambda$1$1 r5 = (kotlinx.coroutines.flow.C6098x3443ef99) r5
                    java.lang.Object r5 = r0.L$1
                    java.lang.Object r5 = r0.L$0
                    kotlinx.coroutines.flow.o$e$a r5 = (kotlinx.coroutines.flow.Distinct.C6206e.C6207a) r5
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x007f
                L_0x003e:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlinx.coroutines.flow.o$e r6 = r4.f32311c
                    kotlin.jvm.functions.Function1 r6 = r6.f32307b
                    java.lang.Object r6 = r6.invoke(r5)
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f32310b
                    T r2 = r2.element
                    kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.NullSurrogate.f32257a
                    if (r2 == r3) goto L_0x0065
                    kotlinx.coroutines.flow.o$e r2 = r4.f32311c
                    kotlin.jvm.functions.Function2 r2 = r2.f32308c
                    kotlin.jvm.internal.Ref$ObjectRef r3 = r4.f32310b
                    T r3 = r3.element
                    java.lang.Object r2 = r2.invoke(r3, r6)
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r2 = r2.booleanValue()
                    if (r2 != 0) goto L_0x0081
                L_0x0065:
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f32310b
                    r2.element = r6
                    kotlinx.coroutines.flow.f r2 = r4.f32309a
                    r0.L$0 = r4
                    r0.L$1 = r5
                    r0.L$2 = r0
                    r0.L$3 = r5
                    r0.L$4 = r6
                    r6 = 1
                    r0.label = r6
                    java.lang.Object r6 = r2.mo2483a(r5, r0)
                    if (r6 != r1) goto L_0x007f
                    return r1
                L_0x007f:
                    kotlin.Unit r6 = (kotlin.Unit) r6
                L_0x0081:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C6206e.C6207a.mo2483a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C6207a(FlowCollector fVar, Ref.ObjectRef objectRef, C6206e eVar) {
                this.f32309a = fVar;
                this.f32310b = objectRef;
                this.f32311c = eVar;
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
            @org.jetbrains.annotations.Nullable
            /* renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object m2649b(java.lang.Object r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r5) {
                /*
                    r3 = this;
                    r0 = 4
                    kotlin.jvm.internal.InlineMarker.mark(r0)
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2$lambda$1$1
                    r0.<init>(r3, r5)
                    r0 = 5
                    kotlin.jvm.internal.InlineMarker.mark(r0)
                    kotlinx.coroutines.flow.o$e r0 = r3.f32311c
                    kotlin.jvm.functions.Function1 r0 = r0.f32307b
                    java.lang.Object r0 = r0.invoke(r4)
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r3.f32310b
                    T r1 = r1.element
                    kotlinx.coroutines.internal.ab r2 = kotlinx.coroutines.flow.internal.NullSurrogate.f32257a
                    if (r1 == r2) goto L_0x0031
                    kotlinx.coroutines.flow.o$e r1 = r3.f32311c
                    kotlin.jvm.functions.Function2 r1 = r1.f32308c
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r3.f32310b
                    T r2 = r2.element
                    java.lang.Object r1 = r1.invoke(r2, r0)
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    if (r1 != 0) goto L_0x0049
                L_0x0031:
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r3.f32310b
                    r1.element = r0
                    kotlinx.coroutines.flow.f r0 = r3.f32309a
                    r1 = 0
                    kotlin.jvm.internal.InlineMarker.mark(r1)
                    java.lang.Object r4 = r0.mo2483a(r4, r5)
                    r5 = 2
                    kotlin.jvm.internal.InlineMarker.mark(r5)
                    r5 = 1
                    kotlin.jvm.internal.InlineMarker.mark(r5)
                    kotlin.Unit r4 = (kotlin.Unit) r4
                L_0x0049:
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C6206e.C6207a.m2649b(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C6206e(Flow eVar, Function1 function1, Function2 function2) {
            this.f32306a = eVar;
            this.f32307b = function1;
            this.f32308c = function2;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2482a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f32257a;
            return this.f32306a.mo2482a(new C6207a(fVar, objectRef, this), continuation);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Nullable
        /* renamed from: b */
        public Object m2650b(@NotNull FlowCollector fVar, @NotNull final Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return Distinct.C6206e.this.mo2482a(null, this);
                }
            };
            InlineMarker.mark(5);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f32257a;
            InlineMarker.mark(0);
            this.f32306a.mo2482a(new C6207a(fVar, objectRef, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3936d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.o$f */
    /* loaded from: classes2.dex */
    public static final class C6208f implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f32312a;

        /* renamed from: b */
        final /* synthetic */ Function1 f32313b;

        /* renamed from: c */
        final /* synthetic */ Function2 f32314c;

        /* compiled from: Collect.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3936d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$$special$$inlined$collect$3"}, m3935k = 1, m3934mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.o$f$a */
        /* loaded from: classes2.dex */
        public static final class C6209a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f32315a;

            /* renamed from: b */
            final /* synthetic */ Ref.ObjectRef f32316b;

            /* renamed from: c */
            final /* synthetic */ C6208f f32317c;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
            /* JADX WARN: Type inference failed for: r6v6, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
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
                    boolean r0 = r6 instanceof kotlinx.coroutines.flow.C6100x3bf594f8
                    if (r0 == 0) goto L_0x0014
                    r0 = r6
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$3$lambda$1$1 r0 = (kotlinx.coroutines.flow.C6100x3bf594f8) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L_0x0014
                    int r6 = r0.label
                    int r6 = r6 - r2
                    r0.label = r6
                    goto L_0x0019
                L_0x0014:
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$3$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$3$lambda$1$1
                    r0.<init>(r4, r6)
                L_0x0019:
                    java.lang.Object r6 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    switch(r2) {
                        case 0: goto L_0x003e;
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
                    java.lang.Object r5 = r0.L$3
                    java.lang.Object r5 = r0.L$2
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$3$lambda$1$1 r5 = (kotlinx.coroutines.flow.C6100x3bf594f8) r5
                    java.lang.Object r5 = r0.L$1
                    java.lang.Object r5 = r0.L$0
                    kotlinx.coroutines.flow.o$f$a r5 = (kotlinx.coroutines.flow.Distinct.C6208f.C6209a) r5
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x007f
                L_0x003e:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlinx.coroutines.flow.o$f r6 = r4.f32317c
                    kotlin.jvm.functions.Function1 r6 = r6.f32313b
                    java.lang.Object r6 = r6.invoke(r5)
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f32316b
                    T r2 = r2.element
                    kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.NullSurrogate.f32257a
                    if (r2 == r3) goto L_0x0065
                    kotlinx.coroutines.flow.o$f r2 = r4.f32317c
                    kotlin.jvm.functions.Function2 r2 = r2.f32314c
                    kotlin.jvm.internal.Ref$ObjectRef r3 = r4.f32316b
                    T r3 = r3.element
                    java.lang.Object r2 = r2.invoke(r3, r6)
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r2 = r2.booleanValue()
                    if (r2 != 0) goto L_0x0081
                L_0x0065:
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f32316b
                    r2.element = r6
                    kotlinx.coroutines.flow.f r2 = r4.f32315a
                    r0.L$0 = r4
                    r0.L$1 = r5
                    r0.L$2 = r0
                    r0.L$3 = r5
                    r0.L$4 = r6
                    r6 = 1
                    r0.label = r6
                    java.lang.Object r6 = r2.mo2483a(r5, r0)
                    if (r6 != r1) goto L_0x007f
                    return r1
                L_0x007f:
                    kotlin.Unit r6 = (kotlin.Unit) r6
                L_0x0081:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C6208f.C6209a.mo2483a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C6209a(FlowCollector fVar, Ref.ObjectRef objectRef, C6208f fVar2) {
                this.f32315a = fVar;
                this.f32316b = objectRef;
                this.f32317c = fVar2;
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
            @org.jetbrains.annotations.Nullable
            /* renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object m2647b(java.lang.Object r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r5) {
                /*
                    r3 = this;
                    r0 = 4
                    kotlin.jvm.internal.InlineMarker.mark(r0)
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$3$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$3$lambda$1$1
                    r0.<init>(r3, r5)
                    r0 = 5
                    kotlin.jvm.internal.InlineMarker.mark(r0)
                    kotlinx.coroutines.flow.o$f r0 = r3.f32317c
                    kotlin.jvm.functions.Function1 r0 = r0.f32313b
                    java.lang.Object r0 = r0.invoke(r4)
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r3.f32316b
                    T r1 = r1.element
                    kotlinx.coroutines.internal.ab r2 = kotlinx.coroutines.flow.internal.NullSurrogate.f32257a
                    if (r1 == r2) goto L_0x0031
                    kotlinx.coroutines.flow.o$f r1 = r3.f32317c
                    kotlin.jvm.functions.Function2 r1 = r1.f32314c
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r3.f32316b
                    T r2 = r2.element
                    java.lang.Object r1 = r1.invoke(r2, r0)
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    if (r1 != 0) goto L_0x0049
                L_0x0031:
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r3.f32316b
                    r1.element = r0
                    kotlinx.coroutines.flow.f r0 = r3.f32315a
                    r1 = 0
                    kotlin.jvm.internal.InlineMarker.mark(r1)
                    java.lang.Object r4 = r0.mo2483a(r4, r5)
                    r5 = 2
                    kotlin.jvm.internal.InlineMarker.mark(r5)
                    r5 = 1
                    kotlin.jvm.internal.InlineMarker.mark(r5)
                    kotlin.Unit r4 = (kotlin.Unit) r4
                L_0x0049:
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C6208f.C6209a.m2647b(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C6208f(Flow eVar, Function1 function1, Function2 function2) {
            this.f32312a = eVar;
            this.f32313b = function1;
            this.f32314c = function2;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2482a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f32257a;
            return this.f32312a.mo2482a(new C6209a(fVar, objectRef, this), continuation);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Nullable
        /* renamed from: b */
        public Object m2648b(@NotNull FlowCollector fVar, @NotNull final Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$3$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return Distinct.C6208f.this.mo2482a(null, this);
                }
            };
            InlineMarker.mark(5);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f32257a;
            InlineMarker.mark(0);
            this.f32312a.mo2482a(new C6209a(fVar, objectRef, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2653a(@NotNull Flow<? extends T> distinctUntilChanged, @NotNull Function2<? super T, ? super T, Boolean> areEquivalent) {
        Intrinsics.checkParameterIsNotNull(distinctUntilChanged, "$this$distinctUntilChanged");
        Intrinsics.checkParameterIsNotNull(areEquivalent, "areEquivalent");
        return new C6199a(distinctUntilChanged, areEquivalent);
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T, K> Flow<T> m2655a(@NotNull Flow<? extends T> distinctUntilChangedBy, @NotNull Function1<? super T, ? extends K> keySelector) {
        Intrinsics.checkParameterIsNotNull(distinctUntilChangedBy, "$this$distinctUntilChangedBy");
        Intrinsics.checkParameterIsNotNull(keySelector, "keySelector");
        return new C6202c(distinctUntilChangedBy, keySelector);
    }

    /* renamed from: a */
    private static final <T, K> Flow<T> m2654a(@NotNull Flow<? extends T> eVar, Function1<? super T, ? extends K> function1, Function2<? super K, ? super K, Boolean> function2) {
        return new C6208f(eVar, function1, function2);
    }
}
