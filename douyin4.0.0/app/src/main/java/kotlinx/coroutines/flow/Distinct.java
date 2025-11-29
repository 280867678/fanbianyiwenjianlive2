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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0007\u001aV\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000126\u0010\u0003\u001a2\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007\u001a8\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u000b0\rH\u0007\u001az\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0014\b\u0004\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u000b0\r28\b\u0004\u0010\u0003\u001a2\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0082\b¢\u0006\u0002\b\u000e¨\u0006\u000f"}, m3940d2 = {"distinctUntilChanged", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.f6164ex, "areEquivalent", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "old", "new", "", "distinctUntilChangedBy", "K", "keySelector", "Lkotlin/Function1;", "distinctUntilChangedBy$FlowKt__DistinctKt", "kotlinx-coroutines-core"}, m3939k = 5, m3938mv = {1, 1, 15}, m3935xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: kotlinx.coroutines.flow.o */
/* loaded from: classes2.dex */
public final /* synthetic */ class Distinct {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Distinct.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m3940d2 = {"<anonymous>", ExifInterface.f6164ex, "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.o$b */
    /* loaded from: classes2.dex */
    public static final class C7269b extends Lambda implements Function1<T, T> {

        /* renamed from: a */
        public static final C7269b f35812a = new C7269b();

        C7269b() {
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
    public static final <T> Flow<T> m2655a(@NotNull Flow<? extends T> distinctUntilChanged) {
        Intrinsics.checkParameterIsNotNull(distinctUntilChanged, "$this$distinctUntilChanged");
        return C7191g.m2797c((Flow) distinctUntilChanged, (Function1) C7269b.f35812a);
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.o$a */
    /* loaded from: classes2.dex */
    public static final class C7267a implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f35807a;

        /* renamed from: b */
        final /* synthetic */ Function2 f35808b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u007f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$$special$$inlined$collect$1", "kotlinx/coroutines/flow/FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.o$a$1 */
        /* loaded from: classes2.dex */
        public static final class C72681 implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35809a;

            /* renamed from: b */
            final /* synthetic */ Ref.ObjectRef f35810b;

            /* renamed from: c */
            final /* synthetic */ C7267a f35811c;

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
            public java.lang.Object mo2482a(java.lang.Object r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r5) {
                /*
                    r3 = this;
                    boolean r0 = r5 instanceof kotlinx.coroutines.flow.C7161xf9c5e1ec
                    if (r0 == 0) goto L_0x0014
                    r0 = r5
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChanged$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1 r0 = (kotlinx.coroutines.flow.C7161xf9c5e1ec) r0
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
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChanged$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1 r4 = (kotlinx.coroutines.flow.C7161xf9c5e1ec) r4
                    java.lang.Object r4 = r0.L$1
                    java.lang.Object r4 = r0.L$0
                    kotlinx.coroutines.flow.o$a$1 r4 = (kotlinx.coroutines.flow.Distinct.C7267a.C72681) r4
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L_0x0077
                L_0x003e:
                    kotlin.ResultKt.throwOnFailure(r5)
                    kotlin.jvm.internal.Ref$ObjectRef r5 = r3.f35810b
                    T r5 = r5.element
                    kotlinx.coroutines.internal.ab r2 = kotlinx.coroutines.flow.internal.NullSurrogate.f35775a
                    if (r5 == r2) goto L_0x005d
                    kotlinx.coroutines.flow.o$a r5 = r3.f35811c
                    kotlin.jvm.functions.Function2 r5 = r5.f35808b
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r3.f35810b
                    T r2 = r2.element
                    java.lang.Object r5 = r5.invoke(r2, r4)
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    if (r5 != 0) goto L_0x0079
                L_0x005d:
                    kotlin.jvm.internal.Ref$ObjectRef r5 = r3.f35810b
                    r5.element = r4
                    kotlinx.coroutines.flow.f r5 = r3.f35809a
                    r0.L$0 = r3
                    r0.L$1 = r4
                    r0.L$2 = r0
                    r0.L$3 = r4
                    r0.L$4 = r4
                    r2 = 1
                    r0.label = r2
                    java.lang.Object r5 = r5.mo2482a(r4, r0)
                    if (r5 != r1) goto L_0x0077
                    return r1
                L_0x0077:
                    kotlin.Unit r5 = (kotlin.Unit) r5
                L_0x0079:
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C7267a.C72681.mo2482a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C72681(FlowCollector fVar, Ref.ObjectRef objectRef, C7267a aVar) {
                this.f35809a = fVar;
                this.f35810b = objectRef;
                this.f35811c = aVar;
            }
        }

        public C7267a(Flow eVar, Function2 function2) {
            this.f35807a = eVar;
            this.f35808b = function2;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f35775a;
            return this.f35807a.mo2481a(new C72681(fVar, objectRef, this), continuation);
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.o$c */
    /* loaded from: classes2.dex */
    public static final class C7270c implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f35813a;

        /* renamed from: b */
        final /* synthetic */ Function1 f35814b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u007f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$$special$$inlined$collect$2", "kotlinx/coroutines/flow/FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2$lambda$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.o$c$1 */
        /* loaded from: classes2.dex */
        public static final class C72711 implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35815a;

            /* renamed from: b */
            final /* synthetic */ Ref.ObjectRef f35816b;

            /* renamed from: c */
            final /* synthetic */ C7270c f35817c;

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
            public java.lang.Object mo2482a(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof kotlinx.coroutines.flow.C7162x3196d7d5
                    if (r0 == 0) goto L_0x0014
                    r0 = r6
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1 r0 = (kotlinx.coroutines.flow.C7162x3196d7d5) r0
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
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1 r5 = (kotlinx.coroutines.flow.C7162x3196d7d5) r5
                    java.lang.Object r5 = r0.L$1
                    java.lang.Object r5 = r0.L$0
                    kotlinx.coroutines.flow.o$c$1 r5 = (kotlinx.coroutines.flow.Distinct.C7270c.C72711) r5
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x007d
                L_0x003e:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlinx.coroutines.flow.o$c r6 = r4.f35817c
                    kotlin.jvm.functions.Function1 r6 = r6.f35814b
                    java.lang.Object r6 = r6.invoke(r5)
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f35816b
                    T r2 = r2.element
                    kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.NullSurrogate.f35775a
                    if (r2 == r3) goto L_0x0063
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f35816b
                    T r2 = r2.element
                    boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
                    java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.boxing.boxBoolean(r2)
                    boolean r2 = r2.booleanValue()
                    if (r2 != 0) goto L_0x007f
                L_0x0063:
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f35816b
                    r2.element = r6
                    kotlinx.coroutines.flow.f r2 = r4.f35815a
                    r0.L$0 = r4
                    r0.L$1 = r5
                    r0.L$2 = r0
                    r0.L$3 = r5
                    r0.L$4 = r6
                    r6 = 1
                    r0.label = r6
                    java.lang.Object r6 = r2.mo2482a(r5, r0)
                    if (r6 != r1) goto L_0x007d
                    return r1
                L_0x007d:
                    kotlin.Unit r6 = (kotlin.Unit) r6
                L_0x007f:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C7270c.C72711.mo2482a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C72711(FlowCollector fVar, Ref.ObjectRef objectRef, C7270c cVar) {
                this.f35815a = fVar;
                this.f35816b = objectRef;
                this.f35817c = cVar;
            }
        }

        public C7270c(Flow eVar, Function1 function1) {
            this.f35813a = eVar;
            this.f35814b = function1;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f35775a;
            return this.f35813a.mo2481a(new C72711(fVar, objectRef, this), continuation);
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.o$d */
    /* loaded from: classes2.dex */
    public static final class C7272d implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f35818a;

        /* renamed from: b */
        final /* synthetic */ Function1 f35819b;

        /* renamed from: c */
        final /* synthetic */ Function2 f35820c;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$$special$$inlined$collect$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.o$d$a */
        /* loaded from: classes2.dex */
        public static final class C7273a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35821a;

            /* renamed from: b */
            final /* synthetic */ Ref.ObjectRef f35822b;

            /* renamed from: c */
            final /* synthetic */ C7272d f35823c;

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
            public java.lang.Object mo2482a(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof kotlinx.coroutines.flow.C7164x2c924a3a
                    if (r0 == 0) goto L_0x0014
                    r0 = r6
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1$1 r0 = (kotlinx.coroutines.flow.C7164x2c924a3a) r0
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
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1$1 r5 = (kotlinx.coroutines.flow.C7164x2c924a3a) r5
                    java.lang.Object r5 = r0.L$1
                    java.lang.Object r5 = r0.L$0
                    kotlinx.coroutines.flow.o$d$a r5 = (kotlinx.coroutines.flow.Distinct.C7272d.C7273a) r5
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x007f
                L_0x003e:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlinx.coroutines.flow.o$d r6 = r4.f35823c
                    kotlin.jvm.functions.Function1 r6 = r6.f35819b
                    java.lang.Object r6 = r6.invoke(r5)
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f35822b
                    T r2 = r2.element
                    kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.NullSurrogate.f35775a
                    if (r2 == r3) goto L_0x0065
                    kotlinx.coroutines.flow.o$d r2 = r4.f35823c
                    kotlin.jvm.functions.Function2 r2 = r2.f35820c
                    kotlin.jvm.internal.Ref$ObjectRef r3 = r4.f35822b
                    T r3 = r3.element
                    java.lang.Object r2 = r2.invoke(r3, r6)
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r2 = r2.booleanValue()
                    if (r2 != 0) goto L_0x0081
                L_0x0065:
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f35822b
                    r2.element = r6
                    kotlinx.coroutines.flow.f r2 = r4.f35821a
                    r0.L$0 = r4
                    r0.L$1 = r5
                    r0.L$2 = r0
                    r0.L$3 = r5
                    r0.L$4 = r6
                    r6 = 1
                    r0.label = r6
                    java.lang.Object r6 = r2.mo2482a(r5, r0)
                    if (r6 != r1) goto L_0x007f
                    return r1
                L_0x007f:
                    kotlin.Unit r6 = (kotlin.Unit) r6
                L_0x0081:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C7272d.C7273a.mo2482a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C7273a(FlowCollector fVar, Ref.ObjectRef objectRef, C7272d dVar) {
                this.f35821a = fVar;
                this.f35822b = objectRef;
                this.f35823c = dVar;
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
            @org.jetbrains.annotations.Nullable
            /* renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object m2650b(java.lang.Object r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r5) {
                /*
                    r3 = this;
                    r0 = 4
                    kotlin.jvm.internal.InlineMarker.mark(r0)
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1$1
                    r0.<init>(r3, r5)
                    r0 = 5
                    kotlin.jvm.internal.InlineMarker.mark(r0)
                    kotlinx.coroutines.flow.o$d r0 = r3.f35823c
                    kotlin.jvm.functions.Function1 r0 = r0.f35819b
                    java.lang.Object r0 = r0.invoke(r4)
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r3.f35822b
                    T r1 = r1.element
                    kotlinx.coroutines.internal.ab r2 = kotlinx.coroutines.flow.internal.NullSurrogate.f35775a
                    if (r1 == r2) goto L_0x0031
                    kotlinx.coroutines.flow.o$d r1 = r3.f35823c
                    kotlin.jvm.functions.Function2 r1 = r1.f35820c
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r3.f35822b
                    T r2 = r2.element
                    java.lang.Object r1 = r1.invoke(r2, r0)
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    if (r1 != 0) goto L_0x0049
                L_0x0031:
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r3.f35822b
                    r1.element = r0
                    kotlinx.coroutines.flow.f r0 = r3.f35821a
                    r1 = 0
                    kotlin.jvm.internal.InlineMarker.mark(r1)
                    java.lang.Object r4 = r0.mo2482a(r4, r5)
                    r5 = 2
                    kotlin.jvm.internal.InlineMarker.mark(r5)
                    r5 = 1
                    kotlin.jvm.internal.InlineMarker.mark(r5)
                    kotlin.Unit r4 = (kotlin.Unit) r4
                L_0x0049:
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C7272d.C7273a.m2650b(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C7272d(Flow eVar, Function1 function1, Function2 function2) {
            this.f35818a = eVar;
            this.f35819b = function1;
            this.f35820c = function2;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f35775a;
            return this.f35818a.mo2481a(new C7273a(fVar, objectRef, this), continuation);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Nullable
        /* renamed from: b */
        public Object m2651b(@NotNull FlowCollector fVar, @NotNull final Continuation continuation) {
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
                    return Distinct.C7272d.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f35775a;
            InlineMarker.mark(0);
            this.f35818a.mo2481a(new C7273a(fVar, objectRef, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.o$e */
    /* loaded from: classes2.dex */
    public static final class C7274e implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f35824a;

        /* renamed from: b */
        final /* synthetic */ Function1 f35825b;

        /* renamed from: c */
        final /* synthetic */ Function2 f35826c;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$$special$$inlined$collect$2"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.o$e$a */
        /* loaded from: classes2.dex */
        public static final class C7275a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35827a;

            /* renamed from: b */
            final /* synthetic */ Ref.ObjectRef f35828b;

            /* renamed from: c */
            final /* synthetic */ C7274e f35829c;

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
            public java.lang.Object mo2482a(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof kotlinx.coroutines.flow.C7166x3443ef99
                    if (r0 == 0) goto L_0x0014
                    r0 = r6
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2$lambda$1$1 r0 = (kotlinx.coroutines.flow.C7166x3443ef99) r0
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
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2$lambda$1$1 r5 = (kotlinx.coroutines.flow.C7166x3443ef99) r5
                    java.lang.Object r5 = r0.L$1
                    java.lang.Object r5 = r0.L$0
                    kotlinx.coroutines.flow.o$e$a r5 = (kotlinx.coroutines.flow.Distinct.C7274e.C7275a) r5
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x007f
                L_0x003e:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlinx.coroutines.flow.o$e r6 = r4.f35829c
                    kotlin.jvm.functions.Function1 r6 = r6.f35825b
                    java.lang.Object r6 = r6.invoke(r5)
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f35828b
                    T r2 = r2.element
                    kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.NullSurrogate.f35775a
                    if (r2 == r3) goto L_0x0065
                    kotlinx.coroutines.flow.o$e r2 = r4.f35829c
                    kotlin.jvm.functions.Function2 r2 = r2.f35826c
                    kotlin.jvm.internal.Ref$ObjectRef r3 = r4.f35828b
                    T r3 = r3.element
                    java.lang.Object r2 = r2.invoke(r3, r6)
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r2 = r2.booleanValue()
                    if (r2 != 0) goto L_0x0081
                L_0x0065:
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f35828b
                    r2.element = r6
                    kotlinx.coroutines.flow.f r2 = r4.f35827a
                    r0.L$0 = r4
                    r0.L$1 = r5
                    r0.L$2 = r0
                    r0.L$3 = r5
                    r0.L$4 = r6
                    r6 = 1
                    r0.label = r6
                    java.lang.Object r6 = r2.mo2482a(r5, r0)
                    if (r6 != r1) goto L_0x007f
                    return r1
                L_0x007f:
                    kotlin.Unit r6 = (kotlin.Unit) r6
                L_0x0081:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C7274e.C7275a.mo2482a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C7275a(FlowCollector fVar, Ref.ObjectRef objectRef, C7274e eVar) {
                this.f35827a = fVar;
                this.f35828b = objectRef;
                this.f35829c = eVar;
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
            @org.jetbrains.annotations.Nullable
            /* renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object m2648b(java.lang.Object r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r5) {
                /*
                    r3 = this;
                    r0 = 4
                    kotlin.jvm.internal.InlineMarker.mark(r0)
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$2$lambda$1$1
                    r0.<init>(r3, r5)
                    r0 = 5
                    kotlin.jvm.internal.InlineMarker.mark(r0)
                    kotlinx.coroutines.flow.o$e r0 = r3.f35829c
                    kotlin.jvm.functions.Function1 r0 = r0.f35825b
                    java.lang.Object r0 = r0.invoke(r4)
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r3.f35828b
                    T r1 = r1.element
                    kotlinx.coroutines.internal.ab r2 = kotlinx.coroutines.flow.internal.NullSurrogate.f35775a
                    if (r1 == r2) goto L_0x0031
                    kotlinx.coroutines.flow.o$e r1 = r3.f35829c
                    kotlin.jvm.functions.Function2 r1 = r1.f35826c
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r3.f35828b
                    T r2 = r2.element
                    java.lang.Object r1 = r1.invoke(r2, r0)
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    if (r1 != 0) goto L_0x0049
                L_0x0031:
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r3.f35828b
                    r1.element = r0
                    kotlinx.coroutines.flow.f r0 = r3.f35827a
                    r1 = 0
                    kotlin.jvm.internal.InlineMarker.mark(r1)
                    java.lang.Object r4 = r0.mo2482a(r4, r5)
                    r5 = 2
                    kotlin.jvm.internal.InlineMarker.mark(r5)
                    r5 = 1
                    kotlin.jvm.internal.InlineMarker.mark(r5)
                    kotlin.Unit r4 = (kotlin.Unit) r4
                L_0x0049:
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C7274e.C7275a.m2648b(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C7274e(Flow eVar, Function1 function1, Function2 function2) {
            this.f35824a = eVar;
            this.f35825b = function1;
            this.f35826c = function2;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f35775a;
            return this.f35824a.mo2481a(new C7275a(fVar, objectRef, this), continuation);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Nullable
        /* renamed from: b */
        public Object m2649b(@NotNull FlowCollector fVar, @NotNull final Continuation continuation) {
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
                    return Distinct.C7274e.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f35775a;
            InlineMarker.mark(0);
            this.f35824a.mo2481a(new C7275a(fVar, objectRef, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.o$f */
    /* loaded from: classes2.dex */
    public static final class C7276f implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f35830a;

        /* renamed from: b */
        final /* synthetic */ Function1 f35831b;

        /* renamed from: c */
        final /* synthetic */ Function2 f35832c;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$$special$$inlined$collect$3"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.o$f$a */
        /* loaded from: classes2.dex */
        public static final class C7277a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35833a;

            /* renamed from: b */
            final /* synthetic */ Ref.ObjectRef f35834b;

            /* renamed from: c */
            final /* synthetic */ C7276f f35835c;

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
            public java.lang.Object mo2482a(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof kotlinx.coroutines.flow.C7168x3bf594f8
                    if (r0 == 0) goto L_0x0014
                    r0 = r6
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$3$lambda$1$1 r0 = (kotlinx.coroutines.flow.C7168x3bf594f8) r0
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
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$3$lambda$1$1 r5 = (kotlinx.coroutines.flow.C7168x3bf594f8) r5
                    java.lang.Object r5 = r0.L$1
                    java.lang.Object r5 = r0.L$0
                    kotlinx.coroutines.flow.o$f$a r5 = (kotlinx.coroutines.flow.Distinct.C7276f.C7277a) r5
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x007f
                L_0x003e:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlinx.coroutines.flow.o$f r6 = r4.f35835c
                    kotlin.jvm.functions.Function1 r6 = r6.f35831b
                    java.lang.Object r6 = r6.invoke(r5)
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f35834b
                    T r2 = r2.element
                    kotlinx.coroutines.internal.ab r3 = kotlinx.coroutines.flow.internal.NullSurrogate.f35775a
                    if (r2 == r3) goto L_0x0065
                    kotlinx.coroutines.flow.o$f r2 = r4.f35835c
                    kotlin.jvm.functions.Function2 r2 = r2.f35832c
                    kotlin.jvm.internal.Ref$ObjectRef r3 = r4.f35834b
                    T r3 = r3.element
                    java.lang.Object r2 = r2.invoke(r3, r6)
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r2 = r2.booleanValue()
                    if (r2 != 0) goto L_0x0081
                L_0x0065:
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r4.f35834b
                    r2.element = r6
                    kotlinx.coroutines.flow.f r2 = r4.f35833a
                    r0.L$0 = r4
                    r0.L$1 = r5
                    r0.L$2 = r0
                    r0.L$3 = r5
                    r0.L$4 = r6
                    r6 = 1
                    r0.label = r6
                    java.lang.Object r6 = r2.mo2482a(r5, r0)
                    if (r6 != r1) goto L_0x007f
                    return r1
                L_0x007f:
                    kotlin.Unit r6 = (kotlin.Unit) r6
                L_0x0081:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C7276f.C7277a.mo2482a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public C7277a(FlowCollector fVar, Ref.ObjectRef objectRef, C7276f fVar2) {
                this.f35833a = fVar;
                this.f35834b = objectRef;
                this.f35835c = fVar2;
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
            /* JADX WARN: Unknown variable types count: 1 */
            @org.jetbrains.annotations.Nullable
            /* renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object m2646b(java.lang.Object r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r5) {
                /*
                    r3 = this;
                    r0 = 4
                    kotlin.jvm.internal.InlineMarker.mark(r0)
                    kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$3$lambda$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$3$lambda$1$1
                    r0.<init>(r3, r5)
                    r0 = 5
                    kotlin.jvm.internal.InlineMarker.mark(r0)
                    kotlinx.coroutines.flow.o$f r0 = r3.f35835c
                    kotlin.jvm.functions.Function1 r0 = r0.f35831b
                    java.lang.Object r0 = r0.invoke(r4)
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r3.f35834b
                    T r1 = r1.element
                    kotlinx.coroutines.internal.ab r2 = kotlinx.coroutines.flow.internal.NullSurrogate.f35775a
                    if (r1 == r2) goto L_0x0031
                    kotlinx.coroutines.flow.o$f r1 = r3.f35835c
                    kotlin.jvm.functions.Function2 r1 = r1.f35832c
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r3.f35834b
                    T r2 = r2.element
                    java.lang.Object r1 = r1.invoke(r2, r0)
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    if (r1 != 0) goto L_0x0049
                L_0x0031:
                    kotlin.jvm.internal.Ref$ObjectRef r1 = r3.f35834b
                    r1.element = r0
                    kotlinx.coroutines.flow.f r0 = r3.f35833a
                    r1 = 0
                    kotlin.jvm.internal.InlineMarker.mark(r1)
                    java.lang.Object r4 = r0.mo2482a(r4, r5)
                    r5 = 2
                    kotlin.jvm.internal.InlineMarker.mark(r5)
                    r5 = 1
                    kotlin.jvm.internal.InlineMarker.mark(r5)
                    kotlin.Unit r4 = (kotlin.Unit) r4
                L_0x0049:
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Distinct.C7276f.C7277a.m2646b(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C7276f(Flow eVar, Function1 function1, Function2 function2) {
            this.f35830a = eVar;
            this.f35831b = function1;
            this.f35832c = function2;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f35775a;
            return this.f35830a.mo2481a(new C7277a(fVar, objectRef, this), continuation);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.ab] */
        @Nullable
        /* renamed from: b */
        public Object m2647b(@NotNull FlowCollector fVar, @NotNull final Continuation continuation) {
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
                    return Distinct.C7276f.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = NullSurrogate.f35775a;
            InlineMarker.mark(0);
            this.f35830a.mo2481a(new C7277a(fVar, objectRef, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2652a(@NotNull Flow<? extends T> distinctUntilChanged, @NotNull Function2<? super T, ? super T, Boolean> areEquivalent) {
        Intrinsics.checkParameterIsNotNull(distinctUntilChanged, "$this$distinctUntilChanged");
        Intrinsics.checkParameterIsNotNull(areEquivalent, "areEquivalent");
        return new C7267a(distinctUntilChanged, areEquivalent);
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T, K> Flow<T> m2654a(@NotNull Flow<? extends T> distinctUntilChangedBy, @NotNull Function1<? super T, ? extends K> keySelector) {
        Intrinsics.checkParameterIsNotNull(distinctUntilChangedBy, "$this$distinctUntilChangedBy");
        Intrinsics.checkParameterIsNotNull(keySelector, "keySelector");
        return new C7270c(distinctUntilChangedBy, keySelector);
    }

    /* renamed from: a */
    private static final <T, K> Flow<T> m2653a(@NotNull Flow<? extends T> eVar, Function1<? super T, ? extends K> function1, Function2<? super K, ? super K, Boolean> function2) {
        return new C7276f(eVar, function1, function2);
    }
}
