package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Annotations;
import kotlin.DeprecationLevel;
import kotlin.Inference;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.C7278p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Emitters.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001as\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032D\u0010\u0004\u001a@\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0003\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005¢\u0006\u0002\b\f2\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a[\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0010\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u001023\u0010\u0004\u001a/\b\u0001\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0011H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001al\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0010\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102D\u0010\u0004\u001a@\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0003\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005¢\u0006\u0002\b\fH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0013\u001aU\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0010\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102-\u0010\u0004\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0011¢\u0006\u0002\b\fH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001as\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0010\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0016*\b\u0012\u0004\u0012\u0002H\u00020\u00102D\b\u0005\u0010\u0015\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u0003\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005¢\u0006\u0002\b\fH\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0013\u001as\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0010\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0016*\b\u0012\u0004\u0012\u0002H\u00020\u00102D\b\u0005\u0010\u0015\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u0003\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005¢\u0006\u0002\b\fH\u0081\bø\u0001\u0000¢\u0006\u0002\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m3940d2 = {"invokeSafely", "", ExifInterface.f6164ex, "Lkotlinx/coroutines/flow/FlowCollector;", "action", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "invokeSafely$FlowKt__EmittersKt", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/jvm/functions/Function3;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCompletion", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function2;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "onStart", "transform", "R", "value", "unsafeTransform", "kotlinx-coroutines-core"}, m3939k = 5, m3938mv = {1, 1, 15}, m3935xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: kotlinx.coroutines.flow.p */
/* loaded from: classes2.dex */
public final /* synthetic */ class C7278p {

    /* compiled from: Emitters.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032D\u0010\u0004\u001a@\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0003\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0002\b\f2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082@"}, m3940d2 = {"invokeSafely", "", ExifInterface.f6164ex, "Lkotlinx/coroutines/flow/FlowCollector;", "action", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "continuation"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", m3931f = "Emitters.kt", m3930i = {0, 0, 0}, m3929l = {152}, m3928m = "invokeSafely$FlowKt__EmittersKt", m3927n = {"$this$invokeSafely", "action", "cause"}, m3926s = {"L$0", "L$1", "L$2"})
    /* renamed from: kotlinx.coroutines.flow.p$a */
    /* loaded from: classes2.dex */
    public static final class C7279a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C7279a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return C7278p.m2643a(null, null, null, this);
        }
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T, R> Flow<R> m2644a(@NotNull Flow<? extends T> transform, @Inference @NotNull Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> transform2) {
        Intrinsics.checkParameterIsNotNull(transform, "$this$transform");
        Intrinsics.checkParameterIsNotNull(transform2, "transform");
        return C7191g.m2804c(new Emitters(transform, transform2, null));
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.p$e */
    /* loaded from: classes2.dex */
    public static final class C7283e implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35841a;

        /* renamed from: b */
        final /* synthetic */ Function3 f35842b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$$special$$inlined$collect$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.p$e$a */
        /* loaded from: classes2.dex */
        public static final class C7284a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35843a;

            /* renamed from: b */
            final /* synthetic */ C7283e f35844b;

            public C7284a(FlowCollector fVar, C7283e eVar) {
                this.f35843a = fVar;
                this.f35844b = eVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return this.f35844b.f35842b.invoke(this.f35843a, obj, continuation);
            }

            @Nullable
            /* renamed from: b */
            public Object m2637b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1$lambda$1$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return C7278p.C7283e.C7284a.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                return this.f35844b.f35842b.invoke(this.f35843a, obj, continuation);
            }
        }

        public C7283e(Flow eVar, Function3 function3) {
            this.f35841a = eVar;
            this.f35842b = function3;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35841a.mo2481a(new C7284a(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2638b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7278p.C7283e.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35841a.mo2481a(new C7284a(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.p$f */
    /* loaded from: classes2.dex */
    public static final class C7285f implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35845a;

        /* renamed from: b */
        final /* synthetic */ Function3 f35846b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__MergeKt$$special$$inlined$collect$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.p$f$a */
        /* loaded from: classes2.dex */
        public static final class C7286a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35847a;

            /* renamed from: b */
            final /* synthetic */ C7285f f35848b;

            public C7286a(FlowCollector fVar, C7285f fVar2) {
                this.f35847a = fVar;
                this.f35848b = fVar2;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return this.f35848b.f35846b.invoke(this.f35847a, obj, continuation);
            }

            @Nullable
            /* renamed from: b */
            public Object m2635b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MergeKt$unsafeTransform$$inlined$unsafeFlow$1$lambda$1$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return C7278p.C7285f.C7286a.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                return this.f35848b.f35846b.invoke(this.f35847a, obj, continuation);
            }
        }

        public C7285f(Flow eVar, Function3 function3) {
            this.f35845a = eVar;
            this.f35846b = function3;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35845a.mo2481a(new C7286a(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2636b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MergeKt$unsafeTransform$$inlined$unsafeFlow$1$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7278p.C7285f.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35845a.mo2481a(new C7286a(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.p$g */
    /* loaded from: classes2.dex */
    public static final class C7287g implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35849a;

        /* renamed from: b */
        final /* synthetic */ Function3 f35850b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__MergeKt$$special$$inlined$collect$2"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.p$g$a */
        /* loaded from: classes2.dex */
        public static final class C7288a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35851a;

            /* renamed from: b */
            final /* synthetic */ C7287g f35852b;

            public C7288a(FlowCollector fVar, C7287g gVar) {
                this.f35851a = fVar;
                this.f35852b = gVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return this.f35852b.f35850b.invoke(this.f35851a, obj, continuation);
            }

            @Nullable
            /* renamed from: b */
            public Object m2633b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MergeKt$unsafeTransform$$inlined$unsafeFlow$2$lambda$1$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return C7278p.C7287g.C7288a.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                return this.f35852b.f35850b.invoke(this.f35851a, obj, continuation);
            }
        }

        public C7287g(Flow eVar, Function3 function3) {
            this.f35849a = eVar;
            this.f35850b = function3;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35849a.mo2481a(new C7288a(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2634b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MergeKt$unsafeTransform$$inlined$unsafeFlow$2$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7278p.C7287g.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35849a.mo2481a(new C7288a(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.p$h */
    /* loaded from: classes2.dex */
    public static final class C7289h implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35853a;

        /* renamed from: b */
        final /* synthetic */ Function3 f35854b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$1"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.p$h$a */
        /* loaded from: classes2.dex */
        public static final class C7290a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35855a;

            /* renamed from: b */
            final /* synthetic */ C7289h f35856b;

            public C7290a(FlowCollector fVar, C7289h hVar) {
                this.f35855a = fVar;
                this.f35856b = hVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return this.f35856b.f35854b.invoke(this.f35855a, obj, continuation);
            }

            @Nullable
            /* renamed from: b */
            public Object m2631b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$1$lambda$1$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return C7278p.C7289h.C7290a.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                return this.f35856b.f35854b.invoke(this.f35855a, obj, continuation);
            }
        }

        public C7289h(Flow eVar, Function3 function3) {
            this.f35853a = eVar;
            this.f35854b = function3;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35853a.mo2481a(new C7290a(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2632b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$1$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7278p.C7289h.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35853a.mo2481a(new C7290a(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.p$i */
    /* loaded from: classes2.dex */
    public static final class C7291i implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35857a;

        /* renamed from: b */
        final /* synthetic */ Function3 f35858b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$2"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.p$i$a */
        /* loaded from: classes2.dex */
        public static final class C7292a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35859a;

            /* renamed from: b */
            final /* synthetic */ C7291i f35860b;

            public C7292a(FlowCollector fVar, C7291i iVar) {
                this.f35859a = fVar;
                this.f35860b = iVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return this.f35860b.f35858b.invoke(this.f35859a, obj, continuation);
            }

            @Nullable
            /* renamed from: b */
            public Object m2629b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$2$lambda$1$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return C7278p.C7291i.C7292a.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                return this.f35860b.f35858b.invoke(this.f35859a, obj, continuation);
            }
        }

        public C7291i(Flow eVar, Function3 function3) {
            this.f35857a = eVar;
            this.f35858b = function3;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35857a.mo2481a(new C7292a(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2630b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$2$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7278p.C7291i.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35857a.mo2481a(new C7292a(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.p$j */
    /* loaded from: classes2.dex */
    public static final class C7293j implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35861a;

        /* renamed from: b */
        final /* synthetic */ Function3 f35862b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$3"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.p$j$a */
        /* loaded from: classes2.dex */
        public static final class C7294a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35863a;

            /* renamed from: b */
            final /* synthetic */ C7293j f35864b;

            public C7294a(FlowCollector fVar, C7293j jVar) {
                this.f35863a = fVar;
                this.f35864b = jVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return this.f35864b.f35862b.invoke(this.f35863a, obj, continuation);
            }

            @Nullable
            /* renamed from: b */
            public Object m2627b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$3$lambda$1$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return C7278p.C7293j.C7294a.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                return this.f35864b.f35862b.invoke(this.f35863a, obj, continuation);
            }
        }

        public C7293j(Flow eVar, Function3 function3) {
            this.f35861a = eVar;
            this.f35862b = function3;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35861a.mo2481a(new C7294a(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2628b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$3$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7278p.C7293j.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35861a.mo2481a(new C7294a(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.p$k */
    /* loaded from: classes2.dex */
    public static final class C7295k implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35865a;

        /* renamed from: b */
        final /* synthetic */ Function3 f35866b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$4"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.p$k$a */
        /* loaded from: classes2.dex */
        public static final class C7296a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35867a;

            /* renamed from: b */
            final /* synthetic */ C7295k f35868b;

            public C7296a(FlowCollector fVar, C7295k kVar) {
                this.f35867a = fVar;
                this.f35868b = kVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return this.f35868b.f35866b.invoke(this.f35867a, obj, continuation);
            }

            @Nullable
            /* renamed from: b */
            public Object m2625b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$4$lambda$1$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return C7278p.C7295k.C7296a.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                return this.f35868b.f35866b.invoke(this.f35867a, obj, continuation);
            }
        }

        public C7295k(Flow eVar, Function3 function3) {
            this.f35865a = eVar;
            this.f35866b = function3;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35865a.mo2481a(new C7296a(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2626b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$4$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7278p.C7295k.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35865a.mo2481a(new C7296a(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.p$l */
    /* loaded from: classes2.dex */
    public static final class C7297l implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35869a;

        /* renamed from: b */
        final /* synthetic */ Function3 f35870b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$5"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.p$l$a */
        /* loaded from: classes2.dex */
        public static final class C7298a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35871a;

            /* renamed from: b */
            final /* synthetic */ C7297l f35872b;

            public C7298a(FlowCollector fVar, C7297l lVar) {
                this.f35871a = fVar;
                this.f35872b = lVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return this.f35872b.f35870b.invoke(this.f35871a, obj, continuation);
            }

            @Nullable
            /* renamed from: b */
            public Object m2623b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$5$lambda$1$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return C7278p.C7297l.C7298a.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                return this.f35872b.f35870b.invoke(this.f35871a, obj, continuation);
            }
        }

        public C7297l(Flow eVar, Function3 function3) {
            this.f35869a = eVar;
            this.f35870b = function3;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35869a.mo2481a(new C7298a(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2624b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$5$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7278p.C7297l.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35869a.mo2481a(new C7298a(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.p$m */
    /* loaded from: classes2.dex */
    public static final class C7299m implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35873a;

        /* renamed from: b */
        final /* synthetic */ Function3 f35874b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$6"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.p$m$a */
        /* loaded from: classes2.dex */
        public static final class C7300a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35875a;

            /* renamed from: b */
            final /* synthetic */ C7299m f35876b;

            public C7300a(FlowCollector fVar, C7299m mVar) {
                this.f35875a = fVar;
                this.f35876b = mVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return this.f35876b.f35874b.invoke(this.f35875a, obj, continuation);
            }

            @Nullable
            /* renamed from: b */
            public Object m2621b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$6$lambda$1$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return C7278p.C7299m.C7300a.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                return this.f35876b.f35874b.invoke(this.f35875a, obj, continuation);
            }
        }

        public C7299m(Flow eVar, Function3 function3) {
            this.f35873a = eVar;
            this.f35874b = function3;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35873a.mo2481a(new C7300a(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2622b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$6$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7278p.C7299m.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35873a.mo2481a(new C7300a(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.p$n */
    /* loaded from: classes2.dex */
    public static final class C7301n implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f35877a;

        /* renamed from: b */
        final /* synthetic */ Function3 f35878b;

        /* compiled from: Collect.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$8"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.p$n$a */
        /* loaded from: classes2.dex */
        public static final class C7302a implements FlowCollector<T> {

            /* renamed from: a */
            final /* synthetic */ FlowCollector f35879a;

            /* renamed from: b */
            final /* synthetic */ C7301n f35880b;

            public C7302a(FlowCollector fVar, C7301n nVar) {
                this.f35879a = fVar;
                this.f35880b = nVar;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            @Nullable
            /* renamed from: a */
            public Object mo2482a(Object obj, @NotNull Continuation continuation) {
                return this.f35880b.f35878b.invoke(this.f35879a, obj, continuation);
            }

            @Nullable
            /* renamed from: b */
            public Object m2619b(Object obj, @NotNull Continuation continuation) {
                InlineMarker.mark(4);
                new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$7$lambda$1$1
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj2) {
                        this.result = obj2;
                        this.label |= Integer.MIN_VALUE;
                        return C7278p.C7301n.C7302a.this.mo2482a(null, this);
                    }
                };
                InlineMarker.mark(5);
                return this.f35880b.f35878b.invoke(this.f35879a, obj, continuation);
            }
        }

        public C7301n(Flow eVar, Function3 function3) {
            this.f35877a = eVar;
            this.f35878b = function3;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return this.f35877a.mo2481a(new C7302a(fVar, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2620b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$unsafeTransform$$inlined$unsafeFlow$7$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7278p.C7301n.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            this.f35877a.mo2481a(new C7302a(fVar, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.p$d */
    /* loaded from: classes2.dex */
    public static final class C7282d implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f35839a;

        /* renamed from: b */
        final /* synthetic */ Function2 f35840b;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x008c A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x008d A[PHI: r7 
          PHI: (r7v2 java.lang.Object) = (r7v4 java.lang.Object), (r7v1 java.lang.Object) binds: [B:19:0x008a, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
        @Override // kotlinx.coroutines.flow.Flow
        @org.jetbrains.annotations.Nullable
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object mo2481a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.FlowCollector r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1
                if (r0 == 0) goto L_0x0014
                r0 = r7
                kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L_0x0014
                int r7 = r0.label
                int r7 = r7 - r2
                r0.label = r7
                goto L_0x0019
            L_0x0014:
                kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1
                r0.<init>(r5, r7)
            L_0x0019:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                switch(r2) {
                    case 0: goto L_0x0054;
                    case 1: goto L_0x0040;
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
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$2
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                java.lang.Object r6 = r0.L$1
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$0
                kotlinx.coroutines.flow.p$d r6 = (kotlinx.coroutines.flow.C7278p.C7282d) r6
                kotlin.ResultKt.throwOnFailure(r7)
                goto L_0x008d
            L_0x0040:
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r2 = r0.L$2
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r3 = r0.L$1
                kotlinx.coroutines.flow.f r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                java.lang.Object r4 = r0.L$0
                kotlinx.coroutines.flow.p$d r4 = (kotlinx.coroutines.flow.C7278p.C7282d) r4
                kotlin.ResultKt.throwOnFailure(r7)
                goto L_0x0079
            L_0x0054:
                kotlin.ResultKt.throwOnFailure(r7)
                r2 = r0
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.jvm.functions.Function2 r7 = r5.f35840b
                kotlin.coroutines.CoroutineContext r3 = r0.getContext()
                kotlinx.coroutines.flow.internal.n r4 = new kotlinx.coroutines.flow.internal.n
                r4.<init>(r6, r3)
                r0.L$0 = r5
                r0.L$1 = r6
                r0.L$2 = r2
                r0.L$3 = r6
                r3 = 1
                r0.label = r3
                java.lang.Object r7 = r7.invoke(r4, r0)
                if (r7 != r1) goto L_0x0077
                return r1
            L_0x0077:
                r4 = r5
                r3 = r6
            L_0x0079:
                kotlinx.coroutines.flow.e r7 = r4.f35839a
                r0.L$0 = r4
                r0.L$1 = r3
                r0.L$2 = r2
                r0.L$3 = r6
                r2 = 2
                r0.label = r2
                java.lang.Object r7 = r7.mo2481a(r6, r0)
                if (r7 != r1) goto L_0x008d
                return r1
            L_0x008d:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7278p.C7282d.mo2481a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public C7282d(Flow eVar, Function2 function2) {
            this.f35839a = eVar;
            this.f35840b = function2;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.p$b */
    /* loaded from: classes2.dex */
    public static final class C7280b implements Flow<T> {

        /* renamed from: a */
        final /* synthetic */ Flow f35836a;

        /* renamed from: b */
        final /* synthetic */ Function3 f35837b;

        public C7280b(Flow eVar, Function3 function3) {
            this.f35836a = eVar;
            this.f35837b = function3;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00c9 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00ca  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00fe A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0101  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0102  */
        @Override // kotlinx.coroutines.flow.Flow
        @org.jetbrains.annotations.Nullable
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object mo2481a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.FlowCollector r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r11) {
            /*
                Method dump skipped, instructions count: 272
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7278p.C7280b.mo2481a(kotlinx.coroutines.flow.f, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: Emitters.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$2", m3931f = "Emitters.kt", m3930i = {0, 0}, m3929l = {145}, m3928m = "invokeSuspend", m3927n = {"$this$onCompletion", "it"}, m3926s = {"L$0", "L$1"})
    /* renamed from: kotlinx.coroutines.flow.p$c */
    /* loaded from: classes2.dex */
    public static final class C7281c extends SuspendLambda implements Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2 $action;
        Object L$0;
        Object L$1;
        int label;

        /* renamed from: p$ */
        private FlowCollector f35838p$;
        private Throwable p$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7281c(Function2 function2, Continuation continuation) {
            super(3, continuation);
            this.$action = function2;
        }

        @NotNull
        /* renamed from: a */
        public final Continuation<Unit> m2639a(@NotNull FlowCollector<? super T> create, @Nullable Throwable th, @NotNull Continuation<? super Unit> continuation) {
            Intrinsics.checkParameterIsNotNull(create, "$this$create");
            Intrinsics.checkParameterIsNotNull(continuation, "continuation");
            C7281c cVar = new C7281c(this.$action, continuation);
            cVar.f35838p$ = create;
            cVar.p$0 = th;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Throwable th, Continuation<? super Unit> continuation) {
            return ((C7281c) m2639a((FlowCollector) obj, th, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    FlowCollector fVar = this.f35838p$;
                    Throwable th = this.p$0;
                    Function2 function2 = this.$action;
                    this.L$0 = fVar;
                    this.L$1 = th;
                    this.label = 1;
                    if (function2.invoke(th, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    Throwable th2 = (Throwable) this.L$1;
                    FlowCollector fVar2 = (FlowCollector) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    @Annotations(level = DeprecationLevel.HIDDEN, message = "binary compatibility with a version w/o FlowCollector receiver")
    @NotNull
    /* renamed from: b */
    public static final /* synthetic */ <T> Flow<T> m2642b(@NotNull Flow<? extends T> onCompletion, @NotNull Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkParameterIsNotNull(onCompletion, "$this$onCompletion");
        Intrinsics.checkParameterIsNotNull(action, "action");
        return C7191g.m2816b((Flow) onCompletion, (Function3) new C7281c(action, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    @org.jetbrains.annotations.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static final /* synthetic */ <T> java.lang.Object m2643a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.FlowCollector<? super T> r3, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super kotlinx.coroutines.flow.FlowCollector<? super T>, ? super java.lang.Throwable, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, @org.jetbrains.annotations.Nullable java.lang.Throwable r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.C7278p.C7279a
            if (r0 == 0) goto L_0x0014
            r0 = r6
            kotlinx.coroutines.flow.p$a r0 = (kotlinx.coroutines.flow.C7278p.C7279a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L_0x0014
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L_0x0019
        L_0x0014:
            kotlinx.coroutines.flow.p$a r0 = new kotlinx.coroutines.flow.p$a
            r0.<init>(r6)
        L_0x0019:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            switch(r2) {
                case 0: goto L_0x003d;
                case 1: goto L_0x002c;
                default: goto L_0x0024;
            }
        L_0x0024:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L_0x002c:
            java.lang.Object r3 = r0.L$2
            r5 = r3
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.lang.Object r3 = r0.L$1
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            java.lang.Object r3 = r0.L$0
            kotlinx.coroutines.flow.f r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: Throwable -> 0x0053
            goto L_0x0050
        L_0x003d:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r3     // Catch: Throwable -> 0x0053
            r0.L$1 = r4     // Catch: Throwable -> 0x0053
            r0.L$2 = r5     // Catch: Throwable -> 0x0053
            r6 = 1
            r0.label = r6     // Catch: Throwable -> 0x0053
            java.lang.Object r3 = r4.invoke(r3, r5, r0)     // Catch: Throwable -> 0x0053
            if (r3 != r1) goto L_0x0050
            return r1
        L_0x0050:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L_0x0053:
            r3 = move-exception
            if (r5 == 0) goto L_0x0059
            kotlin.Exceptions.addSuppressed(r3, r5)
        L_0x0059:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7278p.m2643a(kotlinx.coroutines.flow.f, kotlin.jvm.functions.Function3, java.lang.Throwable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @PublishedApi
    @NotNull
    /* renamed from: b */
    public static final <T, R> Flow<R> m2641b(@NotNull Flow<? extends T> unsafeTransform, @Inference @NotNull Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(unsafeTransform, "$this$unsafeTransform");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return new C7283e(unsafeTransform, transform);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2645a(@NotNull Flow<? extends T> onStart, @NotNull Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkParameterIsNotNull(onStart, "$this$onStart");
        Intrinsics.checkParameterIsNotNull(action, "action");
        return new C7282d(onStart, action);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: c */
    public static final <T> Flow<T> m2640c(@NotNull Flow<? extends T> onCompletion, @NotNull Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkParameterIsNotNull(onCompletion, "$this$onCompletion");
        Intrinsics.checkParameterIsNotNull(action, "action");
        return new C7280b(onCompletion, action);
    }
}
