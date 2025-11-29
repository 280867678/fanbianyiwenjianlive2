package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C7397i;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.C7243j;
import kotlinx.coroutines.flow.internal.NopCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Collect.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u001aV\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u000223\b\u0004\u0010\u0005\u001a-\b\u0001\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006H\u0086Hø\u0001\u0000¢\u0006\u0002\u0010\f\u001ak\u0010\r\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00022H\b\u0004\u0010\u0005\u001aB\b\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000eH\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001aT\u0010\u0012\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u000221\u0010\u0005\u001a-\b\u0001\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\f\u001a/\u0010\u0013\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0002H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0016\u001a \u0010\u0017\u001a\u00020\u0018\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00022\u0006\u0010\u0019\u001a\u00020\u001aH\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, m3940d2 = {"collect", "", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ExifInterface.f6164ex, "action", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectIndexed", "Lkotlin/Function3;", "", FirebaseAnalytics.C4375b.f24937Y, "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectLatest", "emitAll", "Lkotlinx/coroutines/flow/FlowCollector;", "flow", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchIn", "Lkotlinx/coroutines/Job;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "kotlinx-coroutines-core"}, m3939k = 5, m3938mv = {1, 1, 15}, m3935xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: kotlinx.coroutines.flow.j */
/* loaded from: classes2.dex */
public final /* synthetic */ class C7243j {
    @Nullable
    /* renamed from: a */
    public static final Object m2686a(@NotNull Flow<?> eVar, @NotNull Continuation<? super Unit> continuation) {
        return eVar.mo2481a(NopCollector.f35774a, continuation);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Collect.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1", m3931f = "Collect.kt", m3930i = {0}, m3929l = {51}, m3928m = "invokeSuspend", m3927n = {"$this$launch"}, m3926s = {"L$0"})
    /* renamed from: kotlinx.coroutines.flow.j$c */
    /* loaded from: classes2.dex */
    public static final class C7246c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow $this_launchIn;
        Object L$0;
        int label;

        /* renamed from: p$ */
        private CoroutineScope f35790p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7246c(Flow eVar, Continuation continuation) {
            super(2, continuation);
            this.$this_launchIn = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C7246c cVar = new C7246c(this.$this_launchIn, completion);
            cVar.f35790p$ = (CoroutineScope) obj;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope apVar, Continuation<? super Unit> continuation) {
            return ((C7246c) create(apVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope apVar = this.f35790p$;
                    Flow eVar = this.$this_launchIn;
                    this.L$0 = apVar;
                    this.label = 1;
                    if (C7191g.m2864a((Flow<?>) eVar, (Continuation<? super Unit>) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    CoroutineScope apVar2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Job m2683a(@NotNull Flow<? extends T> launchIn, @NotNull CoroutineScope scope) {
        Job a;
        Intrinsics.checkParameterIsNotNull(launchIn, "$this$launchIn");
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        a = C7397i.m2466a(scope, null, null, new C7246c(launchIn, null), 3, null);
        return a;
    }

    /* compiled from: Collect.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.j$a */
    /* loaded from: classes2.dex */
    public static final class C7244a implements FlowCollector<T> {

        /* renamed from: a */
        final /* synthetic */ Function2 f35787a;

        public C7244a(Function2 function2) {
            this.f35787a = function2;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        @Nullable
        /* renamed from: a */
        public Object mo2482a(T t, @NotNull Continuation<? super Unit> continuation) {
            return this.f35787a.invoke(t, continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2677b(Object obj, @NotNull final Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__CollectKt$collect$3$emit$1
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj2) {
                    this.result = obj2;
                    this.label |= Integer.MIN_VALUE;
                    return C7243j.C7244a.this.mo2482a(null, this);
                }
            };
            InlineMarker.mark(5);
            return this.f35787a.invoke(obj, continuation);
        }
    }

    @Nullable
    /* renamed from: a */
    public static final <T> Object m2685a(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        return eVar.mo2481a(new C7244a(function2), continuation);
    }

    @Nullable
    /* renamed from: c */
    private static final Object m2678c(@NotNull Flow eVar, @NotNull Function2 function2, @NotNull Continuation continuation) {
        InlineMarker.mark(0);
        Object a = eVar.mo2481a(new C7244a(function2), continuation);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return a;
    }

    /* compiled from: Collect.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collectIndexed$2", "Lkotlinx/coroutines/flow/FlowCollector;", FirebaseAnalytics.C4375b.f24937Y, "", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.j$b */
    /* loaded from: classes2.dex */
    public static final class C7245b implements FlowCollector<T> {

        /* renamed from: a */
        final /* synthetic */ Function3 f35788a;

        /* renamed from: b */
        private int f35789b;

        public C7245b(Function3 function3) {
            this.f35788a = function3;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        @Nullable
        /* renamed from: a */
        public Object mo2482a(T t, @NotNull Continuation<? super Unit> continuation) {
            Function3 function3 = this.f35788a;
            int i = this.f35789b;
            this.f35789b = i + 1;
            if (i >= 0) {
                return function3.invoke(boxing.boxInt(i), t, continuation);
            }
            throw new ArithmeticException("Index overflow has happened");
        }

        @Nullable
        /* renamed from: b */
        public Object m2676b(Object obj, @NotNull final Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__CollectKt$collectIndexed$2$emit$1
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj2) {
                    this.result = obj2;
                    this.label |= Integer.MIN_VALUE;
                    return C7243j.C7245b.this.mo2482a(null, this);
                }
            };
            InlineMarker.mark(5);
            Function3 function3 = this.f35788a;
            int i = this.f35789b;
            this.f35789b = i + 1;
            if (i >= 0) {
                return function3.invoke(Integer.valueOf(i), obj, continuation);
            }
            throw new ArithmeticException("Index overflow has happened");
        }
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: a */
    public static final <T> Object m2684a(@NotNull Flow<? extends T> eVar, @NotNull Function3<? super Integer, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) {
        return eVar.mo2481a(new C7245b(function3), continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: b */
    private static final Object m2680b(@NotNull Flow eVar, @NotNull Function3 function3, @NotNull Continuation continuation) {
        InlineMarker.mark(0);
        Object a = eVar.mo2481a(new C7245b(function3), continuation);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return a;
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: b */
    public static final <T> Object m2681b(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        return C7191g.m2864a((Flow<?>) C7191g.m2883a(C7191g.m2765j(eVar, function2), 0), continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: a */
    public static final <T> Object m2682a(@NotNull FlowCollector<? super T> fVar, @NotNull Flow<? extends T> eVar, @NotNull Continuation<? super Unit> continuation) {
        return eVar.mo2481a(fVar, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: b */
    private static final Object m2679b(@NotNull FlowCollector fVar, @NotNull Flow eVar, @NotNull Continuation continuation) {
        InlineMarker.mark(0);
        Object a = eVar.mo2481a(fVar, continuation);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return a;
    }
}
