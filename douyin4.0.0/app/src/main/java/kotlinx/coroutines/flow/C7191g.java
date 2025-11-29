package kotlinx.coroutines.flow;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Annotations;
import kotlin.DeprecationLevel;
import kotlin.Inference;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Functions;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"kotlinx/coroutines/flow/FlowKt__BuildersKt", "kotlinx/coroutines/flow/FlowKt__ChannelsKt", "kotlinx/coroutines/flow/FlowKt__CollectKt", "kotlinx/coroutines/flow/FlowKt__CollectionKt", "kotlinx/coroutines/flow/FlowKt__ContextKt", "kotlinx/coroutines/flow/FlowKt__CountKt", "kotlinx/coroutines/flow/FlowKt__DelayKt", "kotlinx/coroutines/flow/FlowKt__DistinctKt", "kotlinx/coroutines/flow/FlowKt__EmittersKt", "kotlinx/coroutines/flow/FlowKt__ErrorsKt", "kotlinx/coroutines/flow/FlowKt__LimitKt", "kotlinx/coroutines/flow/FlowKt__MergeKt", "kotlinx/coroutines/flow/FlowKt__MigrationKt", "kotlinx/coroutines/flow/FlowKt__ReduceKt", "kotlinx/coroutines/flow/FlowKt__TransformKt", "kotlinx/coroutines/flow/FlowKt__ZipKt"}, m3939k = 4, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.flow.g */
/* loaded from: classes2.dex */
public final class C7191g {
    @NotNull

    /* renamed from: a */
    public static final String f35723a = "kotlinx.coroutines.flow.defaultConcurrency";

    /* renamed from: a */
    public static final int m2902a() {
        return C7321s.m2589b();
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: a */
    public static final <T, R> Object m2870a(@NotNull Flow<? extends T> eVar, R r, @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, @NotNull Continuation<? super R> continuation) {
        return C7382w.m2491a(eVar, r, function3, continuation);
    }

    @Nullable
    /* renamed from: a */
    public static final <T, C extends Collection<? super T>> Object m2869a(@NotNull Flow<? extends T> eVar, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        return Collection.m2675a(eVar, c, continuation);
    }

    @Nullable
    /* renamed from: a */
    public static final <T> Object m2868a(@NotNull Flow<? extends T> eVar, @NotNull List<T> list, @NotNull Continuation<? super List<? extends T>> continuation) {
        return Collection.m2674a((Flow) eVar, (List) list, (Continuation) continuation);
    }

    @Nullable
    /* renamed from: a */
    public static final <T> Object m2866a(@NotNull Flow<? extends T> eVar, @NotNull Set<T> set, @NotNull Continuation<? super Set<? extends T>> continuation) {
        return Collection.m2672a((Flow) eVar, (Set) set, (Continuation) continuation);
    }

    @Nullable
    /* renamed from: a */
    public static final Object m2864a(@NotNull Flow<?> eVar, @NotNull Continuation<? super Unit> continuation) {
        return C7243j.m2686a(eVar, continuation);
    }

    @Nullable
    /* renamed from: a */
    public static final <T> Object m2858a(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        return C7243j.m2685a(eVar, function2, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: a */
    public static final <T> Object m2855a(@NotNull Flow<? extends T> eVar, @NotNull Function3<? super Integer, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) {
        return C7243j.m2684a(eVar, function3, continuation);
    }

    @Nullable
    /* renamed from: a */
    public static final <T> Object m2839a(@NotNull Flow<? extends T> eVar, @NotNull FlowCollector<? super T> fVar, @NotNull Continuation<? super Throwable> continuation) {
        return Errors.m2607a(eVar, fVar, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: a */
    public static final <T> Object m2837a(@NotNull FlowCollector<? super T> fVar, @NotNull ReceiveChannel<? extends T> adVar, @NotNull Continuation<? super Unit> continuation) {
        return C7205i.m2734a(fVar, adVar, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: a */
    public static final <T> Object m2836a(@NotNull FlowCollector<? super T> fVar, @NotNull Flow<? extends T> eVar, @NotNull Continuation<? super Unit> continuation) {
        return C7243j.m2682a(fVar, eVar, continuation);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Job m2853a(@NotNull Flow<? extends T> eVar, @NotNull CoroutineScope apVar) {
        return C7243j.m2683a(eVar, apVar);
    }

    @NotNull
    /* renamed from: a */
    public static final ReceiveChannel<Unit> m2888a(@NotNull CoroutineScope apVar, long j, long j2) {
        return C7255n.m2661a(apVar, j, j2);
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> BroadcastChannel<T> m2852a(@NotNull Flow<? extends T> eVar, @NotNull CoroutineScope apVar, @NotNull CoroutineStart coroutineStart) {
        return C7205i.m2736a(eVar, apVar, coroutineStart);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Use channelFlow with awaitClose { } instead of flowViaChannel and invokeOnClose { }.")
    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2901a(int i, @Inference @NotNull Function2<? super CoroutineScope, ? super SendChannel<? super T>, Unit> function2) {
        return Builders.m2756a(i, function2);
    }

    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2899a(@NotNull Iterable<? extends T> iterable) {
        return Builders.m2754a((Iterable) iterable);
    }

    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2896a(T t) {
        return Builders.m2753a(t);
    }

    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2895a(@NotNull Iterator<? extends T> it) {
        return Builders.m2752a((Iterator) it);
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2894a(@NotNull Functions<? extends T> function0) {
        return Builders.m2751a((Functions) function0);
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2893a(@NotNull Function1<? super Continuation<? super T>, ? extends Object> function1) {
        return Builders.m2750a((Function1) function1);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2892a(@Inference @NotNull Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return Builders.m2740c(function2);
    }

    @NotNull
    /* renamed from: a */
    public static final Flow<Integer> m2891a(@NotNull IntRange intRange) {
        return Builders.m2748a(intRange);
    }

    @NotNull
    /* renamed from: a */
    public static final Flow<Long> m2890a(@NotNull LongRange longRange) {
        return Builders.m2747a(longRange);
    }

    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2889a(@NotNull Sequence<? extends T> sequence) {
        return Builders.m2746a((Sequence) sequence);
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2886a(@NotNull ReceiveChannel<? extends T> adVar) {
        return C7205i.m2739a(adVar);
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2885a(@NotNull BroadcastChannel<T> iVar) {
        return C7205i.m2738a(iVar);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2884a(@NotNull Flow<? extends T> eVar) {
        return Context.m2669a(eVar);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2883a(@NotNull Flow<? extends T> eVar, int i) {
        return Context.m2668a(eVar, i);
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T, R> Flow<R> m2879a(@NotNull Flow<? extends T> eVar, int i, @NotNull Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> function2) {
        return C7321s.m2593a(eVar, i, function2);
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2877a(@NotNull Flow<? extends T> eVar, long j) {
        return C7255n.m2659a(eVar, j);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2876a(@NotNull Flow<? extends T> eVar, long j, @NotNull Function2<? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return Errors.m2613a(eVar, j, function2);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emit(value) }'", replaceWith = @ReplaceWith(expression = "onCompletion { emit(value) }", imports = {}))
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2874a(@NotNull Flow<? extends T> eVar, T t) {
        return C7355u.m2533c(eVar, t);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { e -> if (predicate(e)) emit(fallback) else throw e }'", replaceWith = @ReplaceWith(expression = "catch { e -> if (predicate(e)) emit(fallback) else throw e }", imports = {}))
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2873a(@NotNull Flow<? extends T> eVar, T t, @NotNull Function1<? super Throwable, Boolean> function1) {
        return C7355u.m2554a(eVar, t, function1);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T, R> Flow<R> m2871a(@NotNull Flow<? extends T> eVar, R r, @Inference @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return Transform.m2584a(eVar, r, function3);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2863a(@NotNull Flow<? extends T> eVar, @NotNull CoroutineContext coroutineContext) {
        return Context.m2666a(eVar, coroutineContext);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "flowWith is deprecated without replacement, please refer to its KDoc for an explanation")
    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T, R> Flow<R> m2862a(@NotNull Flow<? extends T> eVar, @NotNull CoroutineContext coroutineContext, int i, @NotNull Function1<? super Flow<? extends T>, ? extends Flow<? extends R>> function1) {
        return Context.m2665a(eVar, coroutineContext, i, function1);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'compose' is 'let'", replaceWith = @ReplaceWith(expression = "let(transformer)", imports = {}))
    @NotNull
    /* renamed from: a */
    public static final <T, R> Flow<R> m2860a(@NotNull Flow<? extends T> eVar, @NotNull Function1<? super Flow<? extends T>, ? extends Flow<? extends R>> function1) {
        return C7355u.m2537b((Flow) eVar, (Function1) function1);
    }

    @FlowPreview
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2859a(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super T, Boolean> function2) {
        return Distinct.m2652a(eVar, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2856a(@NotNull Flow<? extends T> eVar, @NotNull Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return Errors.m2611a(eVar, function3);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2854a(@NotNull Flow<? extends T> eVar, @NotNull Function4<? super FlowCollector<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> function4) {
        return Errors.m2610a(eVar, function4);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emitAll(other) }'", replaceWith = @ReplaceWith(expression = "onCompletion { emitAll(other) }", imports = {}))
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2850a(@NotNull Flow<? extends T> eVar, @NotNull Flow<? extends T> eVar2) {
        return C7355u.m2528d(eVar, eVar2);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Use catch { e -> if (predicate(e)) emitAll(fallback) else throw e }", replaceWith = @ReplaceWith(expression = "catch { e -> if (predicate(e)) emitAll(fallback) else throw e }", imports = {}))
    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2849a(@NotNull Flow<? extends T> eVar, @NotNull Flow<? extends T> eVar2, @NotNull Function1<? super Throwable, Boolean> function1) {
        return Errors.m2609a(eVar, eVar2, function1);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, R> Flow<R> m2847a(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return C7363v.m2510b(eVar, eVar2, function3);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, R> Flow<R> m2846a(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @Inference @NotNull Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> function4) {
        return C7363v.m2509b(eVar, eVar2, function4);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, T3, R> Flow<R> m2845a(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Flow<? extends T3> eVar3, @Inference @NotNull Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> function4) {
        return C7363v.m2518a(eVar, eVar2, eVar3, function4);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, T3, R> Flow<R> m2844a(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Flow<? extends T3> eVar3, @Inference @NotNull Function5<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super Continuation<? super Unit>, ? extends Object> function5) {
        return C7363v.m2517a(eVar, eVar2, eVar3, function5);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, T3, T4, R> Flow<R> m2843a(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Flow<? extends T3> eVar3, @NotNull Flow<? extends T4> eVar4, @NotNull Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> function5) {
        return C7363v.m2516a(eVar, eVar2, eVar3, eVar4, function5);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, T3, T4, R> Flow<R> m2842a(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Flow<? extends T3> eVar3, @NotNull Flow<? extends T4> eVar4, @Inference @NotNull Function6<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super Unit>, ? extends Object> function6) {
        return C7363v.m2515a(eVar, eVar2, eVar3, eVar4, function6);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, T3, T4, T5, R> Flow<R> m2841a(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Flow<? extends T3> eVar3, @NotNull Flow<? extends T4> eVar4, @NotNull Flow<? extends T5> eVar5, @NotNull Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> function6) {
        return C7363v.m2514a(eVar, eVar2, eVar3, eVar4, eVar5, function6);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, T3, T4, T5, R> Flow<R> m2840a(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Flow<? extends T3> eVar3, @NotNull Flow<? extends T4> eVar4, @NotNull Flow<? extends T5> eVar5, @Inference @NotNull Function7<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super Unit>, ? extends Object> function7) {
        return C7363v.m2513a(eVar, eVar2, eVar3, eVar4, eVar5, function7);
    }

    @NotNull
    /* renamed from: a */
    public static final Flow<Integer> m2835a(@NotNull int[] iArr) {
        return Builders.m2745a(iArr);
    }

    @NotNull
    /* renamed from: a */
    public static final Flow<Long> m2834a(@NotNull long[] jArr) {
        return Builders.m2744a(jArr);
    }

    @NotNull
    /* renamed from: a */
    public static final <T> Flow<T> m2833a(@NotNull T... tArr) {
        return Builders.m2743a((Object[]) tArr);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Use launchIn with onEach, onCompletion and catch operators instead")
    /* renamed from: a */
    public static final <T> void m2857a(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function22) {
        C7355u.m2548a(eVar, function2, function22);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "withContext in flow body is deprecated, use flowOn instead")
    /* renamed from: a */
    public static final <T, R> void m2838a(@NotNull FlowCollector<? super T> fVar, @NotNull CoroutineContext coroutineContext, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1) {
        C7355u.m2542a(fVar, coroutineContext, function1);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: b */
    private static final Object m2822b(@NotNull Flow eVar, Object obj, @NotNull Function3 function3, @NotNull Continuation continuation) {
        return C7382w.m2491a(eVar, obj, function3, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: b */
    public static final <T> Object m2821b(@NotNull Flow<? extends T> eVar, @NotNull Continuation<? super Integer> continuation) {
        return Count.m2663a(eVar, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: b */
    public static final <T> Object m2817b(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        return C7243j.m2681b(eVar, function2, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: b */
    public static final <S, T extends S> Object m2815b(@NotNull Flow<? extends T> eVar, @NotNull Function3<? super S, ? super T, ? super Continuation<? super S>, ? extends Object> function3, @NotNull Continuation<? super S> continuation) {
        return C7382w.m2488a(eVar, function3, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: b */
    private static final Object m2807b(@NotNull FlowCollector fVar, @NotNull Flow eVar, @NotNull Continuation continuation) {
        return C7243j.m2682a(fVar, eVar, continuation);
    }

    @FlowPreview
    @NotNull
    /* renamed from: b */
    public static final <T> ReceiveChannel<T> m2814b(@NotNull Flow<? extends T> eVar, @NotNull CoroutineScope apVar) {
        return C7205i.m2737a(eVar, apVar);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2829b(@Inference @NotNull Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return Builders.m2742b(function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2828b(@NotNull Flow<? extends T> eVar) {
        return Distinct.m2655a(eVar);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2827b(@NotNull Flow<? extends T> eVar, int i) {
        return Limit.m2601a(eVar, i);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Use 'onEach { delay(timeMillis) }'", replaceWith = @ReplaceWith(expression = "onEach { delay(timeMillis) }", imports = {}))
    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2825b(@NotNull Flow<? extends T> eVar, long j) {
        return C7355u.m2540b(eVar, j);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emit(fallback) }'", replaceWith = @ReplaceWith(expression = "catch { emit(fallback) }", imports = {}))
    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2824b(@NotNull Flow<? extends T> eVar, T t) {
        return C7355u.m2555a(eVar, t);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow has less verbose 'scan' shortcut", replaceWith = @ReplaceWith(expression = "scan(initial, operation)", imports = {}))
    @NotNull
    /* renamed from: b */
    public static final <T, R> Flow<R> m2823b(@NotNull Flow<? extends T> eVar, R r, @Inference @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return C7355u.m2552a(eVar, r, function3);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Collect flow in the desired context instead")
    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2820b(@NotNull Flow<? extends T> eVar, @NotNull CoroutineContext coroutineContext) {
        return C7355u.m2551a((Flow) eVar, coroutineContext);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatMap' is 'flatMapConcat'", replaceWith = @ReplaceWith(expression = "flatMapConcat(mapper)", imports = {}))
    @NotNull
    /* renamed from: b */
    public static final <T, R> Flow<R> m2819b(@NotNull Flow<? extends T> eVar, @NotNull Function1<? super T, ? extends Flow<? extends R>> function1) {
        return C7355u.m2550a((Flow) eVar, (Function1) function1);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2818b(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return Limit.m2600a(eVar, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2816b(@NotNull Flow<? extends T> eVar, @NotNull Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return C7278p.m2640c(eVar, function3);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @ReplaceWith(expression = "catch { emitAll(fallback) }", imports = {}))
    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2813b(@NotNull Flow<? extends T> eVar, @NotNull Flow<? extends T> eVar2) {
        return C7355u.m2547a((Flow) eVar, (Flow) eVar2);
    }

    @JvmName(name = "flowCombine")
    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: b */
    public static final <T1, T2, R> Flow<R> m2812b(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return C7363v.m2520a(eVar, eVar2, function3);
    }

    @JvmName(name = "flowCombineTransform")
    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: b */
    public static final <T1, T2, R> Flow<R> m2811b(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @Inference @NotNull Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> function4) {
        return C7363v.m2519a(eVar, eVar2, function4);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "combine(this, other, other2, transform)", imports = {}))
    @NotNull
    /* renamed from: b */
    public static final <T1, T2, T3, R> Flow<R> m2810b(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Flow<? extends T3> eVar3, @NotNull Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> function4) {
        return C7355u.m2545a(eVar, eVar2, eVar3, function4);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    @NotNull
    /* renamed from: b */
    public static final <T1, T2, T3, T4, R> Flow<R> m2809b(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Flow<? extends T3> eVar3, @NotNull Flow<? extends T4> eVar4, @NotNull Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> function5) {
        return C7355u.m2544a(eVar, eVar2, eVar3, eVar4, function5);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    @NotNull
    /* renamed from: b */
    public static final <T1, T2, T3, T4, T5, R> Flow<R> m2808b(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Flow<? extends T3> eVar3, @NotNull Flow<? extends T4> eVar4, @NotNull Flow<? extends T5> eVar5, @NotNull Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> function6) {
        return C7355u.m2543a(eVar, eVar2, eVar3, eVar4, eVar5, function6);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> Flow<T> m2806b(@NotNull T[] tArr) {
        return Builders.m2741b(tArr);
    }

    @FlowPreview
    /* renamed from: b */
    public static /* synthetic */ void m2830b() {
    }

    @Nullable
    /* renamed from: c */
    public static final <T> Object m2799c(@NotNull Flow<? extends T> eVar, @NotNull Continuation<? super T> continuation) {
        return C7382w.m2485c(eVar, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: c */
    public static final <T> Object m2795c(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @NotNull Continuation<? super Integer> continuation) {
        return Count.m2662a(eVar, function2, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: c */
    private static final Object m2793c(@NotNull Flow eVar, @NotNull Function3 function3, @NotNull Continuation continuation) {
        return C7243j.m2684a(eVar, function3, continuation);
    }

    @NotNull
    /* renamed from: c */
    public static final <T> Flow<T> m2805c() {
        return Builders.m2757a();
    }

    @NotNull
    /* renamed from: c */
    public static final <T> Flow<T> m2804c(@Inference @NotNull Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return Builders.m2749a((Function2) function2);
    }

    @FlowPreview
    @NotNull
    /* renamed from: c */
    public static final <T> Flow<T> m2802c(@NotNull Flow<? extends Flow<? extends T>> eVar, int i) {
        return C7321s.m2595a(eVar, i);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Use 'onStart { delay(timeMillis) }'", replaceWith = @ReplaceWith(expression = "onStart { delay(timeMillis) }", imports = {}))
    @NotNull
    /* renamed from: c */
    public static final <T> Flow<T> m2801c(@NotNull Flow<? extends T> eVar, long j) {
        return C7355u.m2556a(eVar, j);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emit(value) }'", replaceWith = @ReplaceWith(expression = "onStart { emit(value) }", imports = {}))
    @NotNull
    /* renamed from: c */
    public static final <T> Flow<T> m2800c(@NotNull Flow<? extends T> eVar, T t) {
        return C7355u.m2539b(eVar, t);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Collect flow in the desired context instead")
    @NotNull
    /* renamed from: c */
    public static final <T> Flow<T> m2798c(@NotNull Flow<? extends T> eVar, @NotNull CoroutineContext coroutineContext) {
        return C7355u.m2538b((Flow) eVar, coroutineContext);
    }

    @FlowPreview
    @NotNull
    /* renamed from: c */
    public static final <T, K> Flow<T> m2797c(@NotNull Flow<? extends T> eVar, @NotNull Function1<? super T, ? extends K> function1) {
        return Distinct.m2654a(eVar, function1);
    }

    @NotNull
    /* renamed from: c */
    public static final <T> Flow<T> m2796c(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return Transform.m2583a(eVar, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: c */
    public static final <T> Flow<T> m2794c(@NotNull Flow<? extends T> eVar, @NotNull Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3) {
        return Transform.m2582a(eVar, function3);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @ReplaceWith(expression = "catch { emitAll(fallback) }", imports = {}))
    @NotNull
    /* renamed from: c */
    public static final <T> Flow<T> m2792c(@NotNull Flow<? extends T> eVar, @NotNull Flow<? extends T> eVar2) {
        return C7355u.m2535b((Flow) eVar, (Flow) eVar2);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "this.combine(other, transform)", imports = {}))
    @NotNull
    /* renamed from: c */
    public static final <T1, T2, R> Flow<R> m2791c(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return C7355u.m2546a((Flow) eVar, (Flow) eVar2, (Function3) function3);
    }

    @Nullable
    /* renamed from: d */
    public static final <T> Object m2787d(@NotNull Flow<? extends T> eVar, @NotNull Continuation<? super T> continuation) {
        return C7382w.m2490a(eVar, continuation);
    }

    @Nullable
    /* renamed from: d */
    public static final <T> Object m2784d(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return C7382w.m2489a(eVar, function2, continuation);
    }

    @NotNull
    /* renamed from: d */
    public static final <T> Flow<T> m2790d(@NotNull Flow<? extends T> eVar) {
        return Transform.m2581b(eVar);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'skip' is 'drop'", replaceWith = @ReplaceWith(expression = "drop(count)", imports = {}))
    @NotNull
    /* renamed from: d */
    public static final <T> Flow<T> m2789d(@NotNull Flow<? extends T> eVar, int i) {
        return C7355u.m2557a((Flow) eVar, i);
    }

    @FlowPreview
    @NotNull
    /* renamed from: d */
    public static final <T> Flow<T> m2788d(@NotNull Flow<? extends T> eVar, long j) {
        return C7255n.m2658b(eVar, j);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Use flowOn instead")
    @NotNull
    /* renamed from: d */
    public static final <T> Flow<T> m2786d(@NotNull Flow<? extends T> eVar, @NotNull CoroutineContext coroutineContext) {
        return C7355u.m2532c((Flow) eVar, coroutineContext);
    }

    @NotNull
    /* renamed from: d */
    public static final <T> Flow<T> m2785d(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return Transform.m2580b(eVar, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: d */
    public static final <T, R> Flow<R> m2783d(@NotNull Flow<? extends T> eVar, @Inference @NotNull Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return C7278p.m2644a(eVar, function3);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emitAll(other) }'", replaceWith = @ReplaceWith(expression = "onStart { emitAll(other) }", imports = {}))
    @NotNull
    /* renamed from: d */
    public static final <T> Flow<T> m2782d(@NotNull Flow<? extends T> eVar, @NotNull Flow<? extends T> eVar2) {
        return C7355u.m2530c((Flow) eVar, (Flow) eVar2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: d */
    public static final <T1, T2, R> Flow<R> m2781d(@NotNull Flow<? extends T1> eVar, @NotNull Flow<? extends T2> eVar2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return C7363v.m2508c(eVar, eVar2, function3);
    }

    @Nullable
    /* renamed from: e */
    public static final <T> Object m2778e(@NotNull Flow<? extends T> eVar, @NotNull Continuation<? super T> continuation) {
        return C7382w.m2486b(eVar, continuation);
    }

    @Nullable
    /* renamed from: e */
    private static final Object m2776e(@NotNull Flow eVar, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C7243j.m2685a(eVar, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'flatten' is 'flattenConcat'", replaceWith = @ReplaceWith(expression = "flattenConcat()", imports = {}))
    @NotNull
    /* renamed from: e */
    public static final <T> Flow<T> m2780e(@NotNull Flow<? extends Flow<? extends T>> eVar) {
        return C7355u.m2534c(eVar);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: e */
    public static final <T> Flow<T> m2779e(@NotNull Flow<? extends T> eVar, int i) {
        return Limit.m2599b(eVar, i);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue is named flatMapConcat", replaceWith = @ReplaceWith(expression = "flatMapConcat(mapper)", imports = {}))
    @NotNull
    /* renamed from: e */
    public static final <T, R> Flow<R> m2777e(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> function2) {
        return C7355u.m2536b((Flow) eVar, (Function2) function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: e */
    public static final <T, R> Flow<R> m2775e(@NotNull Flow<? extends T> eVar, @Inference @NotNull Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return C7321s.m2590a(eVar, function3);
    }

    @FlowPreview
    @NotNull
    /* renamed from: f */
    public static final <T> Flow<T> m2774f(@NotNull Flow<? extends Flow<? extends T>> eVar) {
        return C7321s.m2596a(eVar);
    }

    @FlowPreview
    @NotNull
    /* renamed from: f */
    public static final <T, R> Flow<R> m2773f(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> function2) {
        return C7321s.m2591a(eVar, function2);
    }

    @PublishedApi
    @NotNull
    /* renamed from: f */
    public static final <T, R> Flow<R> m2772f(@NotNull Flow<? extends T> eVar, @Inference @NotNull Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return C7278p.m2641b(eVar, function3);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'merge' is 'flattenConcat'", replaceWith = @ReplaceWith(expression = "flattenConcat()", imports = {}))
    @NotNull
    /* renamed from: g */
    public static final <T> Flow<T> m2771g(@NotNull Flow<? extends Flow<? extends T>> eVar) {
        return C7355u.m2541b(eVar);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: g */
    public static final <T, R> Flow<R> m2770g(@NotNull Flow<? extends T> eVar, @Inference @NotNull Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> function2) {
        return C7321s.m2588b(eVar, function2);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Use launchIn with onEach, onCompletion and catch operators instead")
    /* renamed from: h */
    public static final <T> void m2769h(@NotNull Flow<? extends T> eVar) {
        C7355u.m2558a(eVar);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogue of 'forEach' is 'collect'", replaceWith = @ReplaceWith(expression = "collect(block)", imports = {}))
    /* renamed from: h */
    public static final <T> void m2768h(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        C7355u.m2531c((Flow) eVar, (Function2) function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: i */
    public static final <T> Flow<IndexedValue<T>> m2767i(@NotNull Flow<? extends T> eVar) {
        return Transform.m2579c(eVar);
    }

    @NotNull
    /* renamed from: i */
    public static final <T, R> Flow<R> m2766i(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return Transform.m2578c(eVar, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: j */
    public static final <T, R> Flow<R> m2765j(@NotNull Flow<? extends T> eVar, @Inference @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return C7321s.m2587c(eVar, function2);
    }

    @NotNull
    /* renamed from: k */
    public static final <T, R> Flow<R> m2764k(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return Transform.m2577d(eVar, function2);
    }

    @NotNull
    /* renamed from: m */
    public static final <T> Flow<T> m2762m(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return Transform.m2576e(eVar, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: n */
    public static final <T> Flow<T> m2761n(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return C7278p.m2645a(eVar, function2);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Use launchIn with onEach, onCompletion and catch operators instead")
    /* renamed from: o */
    public static final <T> void m2760o(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        C7355u.m2549a((Flow) eVar, (Function2) function2);
    }

    @Annotations(level = DeprecationLevel.ERROR, message = "Flow analogues of 'switchMap' are 'transformLatest', 'flatMapLatest' and 'mapLatest'", replaceWith = @ReplaceWith(expression = "this.flatMapLatest(transform)", imports = {}))
    @NotNull
    /* renamed from: p */
    public static final <T, R> Flow<R> m2759p(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> function2) {
        return C7355u.m2529d(eVar, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: q */
    public static final <T> Flow<T> m2758q(@NotNull Flow<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return Limit.m2598b(eVar, function2);
    }
}
