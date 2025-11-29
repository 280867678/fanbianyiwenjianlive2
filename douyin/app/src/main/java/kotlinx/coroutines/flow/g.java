package kotlinx.coroutines.flow;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.BuilderInference;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.channels.a0;
import kotlinx.coroutines.channels.c0;
import kotlinx.coroutines.channels.g0;
import kotlinx.coroutines.channels.i;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final String f10064a = "kotlinx.coroutines.flow.defaultConcurrency";

    @NotNull
    public static final <T> e<T> a(@NotNull Iterable<? extends T> iterable) {
        return h.a((Iterable) iterable);
    }

    @FlowPreview
    public static /* synthetic */ void a() {
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> b(@BuilderInference @NotNull Function2<? super a0<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return h.b(function2);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T> Object c(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        return FlowKt__CollectKt.c(eVar, function2, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T> Object d(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @NotNull Continuation<? super Integer> continuation) {
        return m.a(eVar, function2, continuation);
    }

    @Nullable
    public static final <T> Object e(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return FlowKt__ReduceKt.a(eVar, function2, continuation);
    }

    @FlowPreview
    @NotNull
    public static final <T, R> e<R> f(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super e<? extends R>>, ? extends Object> function2) {
        return FlowKt__MergeKt.a(eVar, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> e<R> g(@NotNull e<? extends T> eVar, @BuilderInference @NotNull Function2<? super T, ? super Continuation<? super e<? extends R>>, ? extends Object> function2) {
        return FlowKt__MergeKt.b(eVar, function2);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'forEach' is 'collect'", replaceWith = @ReplaceWith(expression = "collect(block)", imports = {}))
    public static final <T> void h(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        FlowKt__MigrationKt.b((e) eVar, (Function2) function2);
    }

    @NotNull
    public static final <T, R> e<R> i(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return FlowKt__TransformKt.c(eVar, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> e<R> j(@NotNull e<? extends T> eVar, @BuilderInference @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return FlowKt__MergeKt.c(eVar, function2);
    }

    @NotNull
    public static final <T, R> e<R> k(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return FlowKt__TransformKt.d(eVar, function2);
    }

    @NotNull
    public static final <T> e<T> m(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return FlowKt__TransformKt.e(eVar, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> n(@NotNull e<? extends T> eVar, @NotNull Function2<? super f<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return FlowKt__EmittersKt.b(eVar, function2);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use launchIn with onEach, onCompletion and catch operators instead")
    public static final <T> void o(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        FlowKt__MigrationKt.c((e) eVar, (Function2) function2);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogues of 'switchMap' are 'transformLatest', 'flatMapLatest' and 'mapLatest'", replaceWith = @ReplaceWith(expression = "this.flatMapLatest(transform)", imports = {}))
    @NotNull
    public static final <T, R> e<R> p(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super e<? extends R>>, ? extends Object> function2) {
        return FlowKt__MigrationKt.d(eVar, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> q(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return r.b(eVar, function2);
    }

    @NotNull
    public static final <T> e<T> a(@NotNull Iterator<? extends T> it) {
        return h.a((Iterator) it);
    }

    @Nullable
    private static final Object b(@NotNull e eVar, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return FlowKt__CollectKt.a(eVar, function2, continuation);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use 'onStart { delay(timeMillis) }'", replaceWith = @ReplaceWith(expression = "onStart { delay(timeMillis) }", imports = {}))
    @NotNull
    public static final <T> e<T> c(@NotNull e<? extends T> eVar, long j) {
        return FlowKt__MigrationKt.b(eVar, j);
    }

    @NotNull
    public static final <T> e<T> d(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return FlowKt__TransformKt.b(eVar, function2);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue is named flatMapConcat", replaceWith = @ReplaceWith(expression = "flatMapConcat(mapper)", imports = {}))
    @NotNull
    public static final <T, R> e<R> e(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super e<? extends R>>, ? extends Object> function2) {
        return FlowKt__MigrationKt.a((e) eVar, (Function2) function2);
    }

    @FlowPreview
    @NotNull
    public static final <T> e<T> f(@NotNull e<? extends e<? extends T>> eVar) {
        return FlowKt__MergeKt.a(eVar);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'merge' is 'flattenConcat'", replaceWith = @ReplaceWith(expression = "flattenConcat()", imports = {}))
    @NotNull
    public static final <T> e<T> g(@NotNull e<? extends e<? extends T>> eVar) {
        return FlowKt__MigrationKt.b(eVar);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use launchIn with onEach, onCompletion and catch operators instead")
    public static final <T> void h(@NotNull e<? extends T> eVar) {
        FlowKt__MigrationKt.c(eVar);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<IndexedValue<T>> i(@NotNull e<? extends T> eVar) {
        return FlowKt__TransformKt.c(eVar);
    }

    @FlowPreview
    @NotNull
    public static final <T> e<T> a(@NotNull Function0<? extends T> function0) {
        return h.a((Function0) function0);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    private static final Object b(@NotNull e eVar, @NotNull Function3 function3, @NotNull Continuation continuation) {
        return FlowKt__CollectKt.a(eVar, function3, continuation);
    }

    @FlowPreview
    @NotNull
    public static final <T, K> e<T> c(@NotNull e<? extends T> eVar, @NotNull Function1<? super T, ? extends K> function1) {
        return FlowKt__DistinctKt.a(eVar, function1);
    }

    @NotNull
    public static final <T> e<T> d(@NotNull e<? extends T> eVar) {
        return FlowKt__TransformKt.b(eVar);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'flatten' is 'flattenConcat'", replaceWith = @ReplaceWith(expression = "flattenConcat()", imports = {}))
    @NotNull
    public static final <T> e<T> e(@NotNull e<? extends e<? extends T>> eVar) {
        return FlowKt__MigrationKt.a(eVar);
    }

    @PublishedApi
    @NotNull
    public static final <T, R> e<R> f(@NotNull e<? extends T> eVar, @BuilderInference @NotNull Function3<? super f<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return FlowKt__EmittersKt.c(eVar, function3);
    }

    @FlowPreview
    @NotNull
    public static final <T> e<T> a(@NotNull Function1<? super Continuation<? super T>, ? extends Object> function1) {
        return h.a((Function1) function1);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "this.combine(other, transform)", imports = {}))
    @NotNull
    public static final <T1, T2, R> e<R> b(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return FlowKt__MigrationKt.a((e) eVar, (e) eVar2, (Function3) function3);
    }

    @NotNull
    public static final <T> e<T> c(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return FlowKt__TransformKt.a(eVar, function2);
    }

    @FlowPreview
    @NotNull
    public static final <T> e<T> d(@NotNull e<? extends T> eVar, long j) {
        return n.b(eVar, j);
    }

    @Nullable
    public static final <T> Object e(@NotNull e<? extends T> eVar, @NotNull Continuation<? super T> continuation) {
        return FlowKt__ReduceKt.c(eVar, continuation);
    }

    @NotNull
    public static final e<Integer> a(@NotNull IntRange intRange) {
        return h.a(intRange);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "combine(this, other, other2, transform)", imports = {}))
    @NotNull
    public static final <T1, T2, T3, R> e<R> b(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @NotNull e<? extends T3> eVar3, @NotNull Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> function4) {
        return FlowKt__MigrationKt.a(eVar, eVar2, eVar3, function4);
    }

    @Nullable
    public static final <T> Object d(@NotNull e<? extends T> eVar, @NotNull Continuation<? super T> continuation) {
        return FlowKt__ReduceKt.b(eVar, continuation);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> e(@NotNull e<? extends T> eVar, int i) {
        return r.b(eVar, i);
    }

    @NotNull
    public static final e<Long> a(@NotNull LongRange longRange) {
        return h.a(longRange);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    @NotNull
    public static final <T1, T2, T3, T4, R> e<R> b(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @NotNull e<? extends T3> eVar3, @NotNull e<? extends T4> eVar4, @NotNull Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> function5) {
        return FlowKt__MigrationKt.a(eVar, eVar2, eVar3, eVar4, function5);
    }

    @Nullable
    public static final <T> Object c(@NotNull e<? extends T> eVar, @NotNull Continuation<? super T> continuation) {
        return FlowKt__ReduceKt.a(eVar, continuation);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'skip' is 'drop'", replaceWith = @ReplaceWith(expression = "drop(count)", imports = {}))
    @NotNull
    public static final <T> e<T> d(@NotNull e<? extends T> eVar, int i) {
        return FlowKt__MigrationKt.a((e) eVar, i);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> e<R> e(@NotNull e<? extends T> eVar, @BuilderInference @NotNull Function3<? super f<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return FlowKt__MergeKt.a(eVar, function3);
    }

    @NotNull
    public static final <T> e<T> a(@NotNull Sequence<? extends T> sequence) {
        return h.a((Sequence) sequence);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    @NotNull
    public static final <T1, T2, T3, T4, T5, R> e<R> b(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @NotNull e<? extends T3> eVar3, @NotNull e<? extends T4> eVar4, @NotNull e<? extends T5> eVar5, @NotNull Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> function6) {
        return FlowKt__MigrationKt.a(eVar, eVar2, eVar3, eVar4, eVar5, function6);
    }

    @FlowPreview
    @NotNull
    public static final <T> e<T> c(@NotNull e<? extends e<? extends T>> eVar, int i) {
        return FlowKt__MergeKt.a(eVar, i);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emitAll(other) }'", replaceWith = @ReplaceWith(expression = "onStart { emitAll(other) }", imports = {}))
    @NotNull
    public static final <T> e<T> d(@NotNull e<? extends T> eVar, @NotNull e<? extends T> eVar2) {
        return FlowKt__MigrationKt.d(eVar, eVar2);
    }

    @FlowPreview
    @NotNull
    public static final <T> e<T> a(@NotNull i<T> iVar) {
        return i.a(iVar);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatMap' is 'flatMapConcat'", replaceWith = @ReplaceWith(expression = "flatMapConcat(mapper)", imports = {}))
    @NotNull
    public static final <T, R> e<R> b(@NotNull e<? extends T> eVar, @NotNull Function1<? super T, ? extends e<? extends R>> function1) {
        return FlowKt__MigrationKt.b((e) eVar, (Function1) function1);
    }

    @NotNull
    public static final <T> e<T> c(@BuilderInference @NotNull Function2<? super f<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return h.c(function2);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use flowOn instead")
    @NotNull
    public static final <T> e<T> d(@NotNull e<? extends T> eVar, @NotNull CoroutineContext coroutineContext) {
        return FlowKt__MigrationKt.c((e) eVar, coroutineContext);
    }

    @NotNull
    public static final e<Integer> a(@NotNull int[] iArr) {
        return h.a(iArr);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T> Object b(@NotNull e<? extends T> eVar, @NotNull Continuation<? super Integer> continuation) {
        return m.a(eVar, continuation);
    }

    @JvmName(name = "flowCombine")
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, R> e<R> c(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return FlowKt__ZipKt.b(eVar, eVar2, function3);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> e<R> d(@NotNull e<? extends T> eVar, @BuilderInference @NotNull Function3<? super f<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return FlowKt__EmittersKt.b(eVar, function3);
    }

    @NotNull
    public static final e<Long> a(@NotNull long[] jArr) {
        return h.a(jArr);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use 'onEach { delay(timeMillis) }'", replaceWith = @ReplaceWith(expression = "onEach { delay(timeMillis) }", imports = {}))
    @NotNull
    public static final <T> e<T> b(@NotNull e<? extends T> eVar, long j) {
        return FlowKt__MigrationKt.a(eVar, j);
    }

    public static final int c() {
        return FlowKt__MergeKt.b();
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, R> e<R> d(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return FlowKt__ZipKt.c(eVar, eVar2, function3);
    }

    @NotNull
    public static final <T> e<T> a(@NotNull T[] tArr) {
        return h.a((Object[]) tArr);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> b(@NotNull e<? extends T> eVar) {
        return FlowKt__DistinctKt.a(eVar);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @ReplaceWith(expression = "catch { emitAll(fallback) }", imports = {}))
    @NotNull
    public static final <T> e<T> c(@NotNull e<? extends T> eVar, @NotNull e<? extends T> eVar2) {
        return FlowKt__MigrationKt.c((e) eVar, (e) eVar2);
    }

    @FlowPreview
    @NotNull
    public static final <T> i<T> a(@NotNull e<? extends T> eVar, @NotNull p0 p0Var, @NotNull CoroutineStart coroutineStart) {
        return i.a(eVar, p0Var, coroutineStart);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> b(@NotNull e<? extends T> eVar, int i) {
        return r.a(eVar, i);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Collect flow in the desired context instead")
    @NotNull
    public static final <T> e<T> c(@NotNull e<? extends T> eVar, @NotNull CoroutineContext coroutineContext) {
        return FlowKt__MigrationKt.b((e) eVar, coroutineContext);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> b(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return r.a(eVar, function2);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    public static final <S, T extends S> Object c(@NotNull e<? extends T> eVar, @NotNull Function3<? super S, ? super T, ? super Continuation<? super S>, ? extends Object> function3, @NotNull Continuation<? super S> continuation) {
        return FlowKt__ReduceKt.a(eVar, function3, continuation);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> eVar, int i) {
        return l.a(eVar, i);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    private static final Object b(@NotNull f fVar, @NotNull e eVar, @NotNull Continuation continuation) {
        return FlowKt__CollectKt.a(fVar, eVar, continuation);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> c(@NotNull e<? extends T> eVar, @NotNull Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3) {
        return FlowKt__TransformKt.a(eVar, function3);
    }

    @NotNull
    public static final <T> e<T> b() {
        return h.a();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emit(value) }'", replaceWith = @ReplaceWith(expression = "onStart { emit(value) }", imports = {}))
    @NotNull
    public static final <T> e<T> c(@NotNull e<? extends T> eVar, T t) {
        return FlowKt__MigrationKt.c(eVar, t);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> a(@BuilderInference @NotNull Function2<? super a0<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return h.a((Function2) function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> eVar, @NotNull Function3<? super f<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return q.a(eVar, function3);
    }

    @JvmName(name = "flowCombineTransform")
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, R> e<R> b(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @BuilderInference @NotNull Function4<? super f<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> function4) {
        return FlowKt__ZipKt.b(eVar, eVar2, function4);
    }

    @Nullable
    public static final <T> Object a(@NotNull e<? extends T> eVar, @NotNull f<? super T> fVar, @NotNull Continuation<? super Throwable> continuation) {
        return q.a(eVar, fVar, continuation);
    }

    @NotNull
    public static final <T> e<T> b(@NotNull T... tArr) {
        return h.b(tArr);
    }

    @Nullable
    public static final Object a(@NotNull e<?> eVar, @NotNull Continuation<? super Unit> continuation) {
        return FlowKt__CollectKt.a(eVar, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    private static final Object b(@NotNull e eVar, Object obj, @NotNull Function3 function3, @NotNull Continuation continuation) {
        return FlowKt__ReduceKt.a(eVar, obj, function3, continuation);
    }

    @Nullable
    public static final <T> Object a(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        return FlowKt__CollectKt.a(eVar, function2, continuation);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Collect flow in the desired context instead")
    @NotNull
    public static final <T> e<T> b(@NotNull e<? extends T> eVar, @NotNull CoroutineContext coroutineContext) {
        return FlowKt__MigrationKt.a((e) eVar, coroutineContext);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T> Object a(@NotNull e<? extends T> eVar, @NotNull Function3<? super Integer, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) {
        return FlowKt__CollectKt.a(eVar, function3, continuation);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> b(@NotNull e<? extends T> eVar, @NotNull Function3<? super f<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return FlowKt__EmittersKt.a(eVar, function3);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @ReplaceWith(expression = "catch { emitAll(fallback) }", imports = {}))
    @NotNull
    public static final <T> e<T> b(@NotNull e<? extends T> eVar, @NotNull e<? extends T> eVar2) {
        return FlowKt__MigrationKt.b((e) eVar, (e) eVar2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, R> e<R> a(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
        return FlowKt__ZipKt.a(eVar, eVar2, function3);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emit(fallback) }'", replaceWith = @ReplaceWith(expression = "catch { emit(fallback) }", imports = {}))
    @NotNull
    public static final <T> e<T> b(@NotNull e<? extends T> eVar, T t) {
        return FlowKt__MigrationKt.b(eVar, t);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, T3, R> e<R> a(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @NotNull e<? extends T3> eVar3, @BuilderInference @NotNull Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> function4) {
        return FlowKt__ZipKt.a(eVar, eVar2, eVar3, function4);
    }

    @FlowPreview
    @NotNull
    public static final <T> c0<T> b(@NotNull e<? extends T> eVar, @NotNull p0 p0Var) {
        return i.a(eVar, p0Var);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, T3, T4, R> e<R> a(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @NotNull e<? extends T3> eVar3, @NotNull e<? extends T4> eVar4, @NotNull Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> function5) {
        return FlowKt__ZipKt.a(eVar, eVar2, eVar3, eVar4, function5);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow has less verbose 'scan' shortcut", replaceWith = @ReplaceWith(expression = "scan(initial, operation)", imports = {}))
    @NotNull
    public static final <T, R> e<R> b(@NotNull e<? extends T> eVar, R r, @BuilderInference @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return FlowKt__MigrationKt.a(eVar, r, function3);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, T3, T4, T5, R> e<R> a(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @NotNull e<? extends T3> eVar3, @NotNull e<? extends T4> eVar4, @NotNull e<? extends T5> eVar5, @NotNull Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> function6) {
        return FlowKt__ZipKt.a(eVar, eVar2, eVar3, eVar4, eVar5, function6);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, R> e<R> a(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @BuilderInference @NotNull Function4<? super f<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> function4) {
        return FlowKt__ZipKt.a(eVar, eVar2, function4);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, T3, R> e<R> a(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @NotNull e<? extends T3> eVar3, @BuilderInference @NotNull Function5<? super f<? super R>, ? super T1, ? super T2, ? super T3, ? super Continuation<? super Unit>, ? extends Object> function5) {
        return FlowKt__ZipKt.a(eVar, eVar2, eVar3, function5);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, T3, T4, R> e<R> a(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @NotNull e<? extends T3> eVar3, @NotNull e<? extends T4> eVar4, @BuilderInference @NotNull Function6<? super f<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super Unit>, ? extends Object> function6) {
        return FlowKt__ZipKt.a(eVar, eVar2, eVar3, eVar4, function6);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, T3, T4, T5, R> e<R> a(@NotNull e<? extends T1> eVar, @NotNull e<? extends T2> eVar2, @NotNull e<? extends T3> eVar3, @NotNull e<? extends T4> eVar4, @NotNull e<? extends T5> eVar5, @BuilderInference @NotNull Function7<? super f<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super Unit>, ? extends Object> function7) {
        return FlowKt__ZipKt.a(eVar, eVar2, eVar3, eVar4, eVar5, function7);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'compose' is 'let'", replaceWith = @ReplaceWith(expression = "let(transformer)", imports = {}))
    @NotNull
    public static final <T, R> e<R> a(@NotNull e<? extends T> eVar, @NotNull Function1<? super e<? extends T>, ? extends e<? extends R>> function1) {
        return FlowKt__MigrationKt.a((e) eVar, (Function1) function1);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emit(value) }'", replaceWith = @ReplaceWith(expression = "onCompletion { emit(value) }", imports = {}))
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> eVar, T t) {
        return FlowKt__MigrationKt.a(eVar, t);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emitAll(other) }'", replaceWith = @ReplaceWith(expression = "onCompletion { emitAll(other) }", imports = {}))
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> eVar, @NotNull e<? extends T> eVar2) {
        return FlowKt__MigrationKt.a((e) eVar, (e) eVar2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> eVar) {
        return l.a(eVar);
    }

    @FlowPreview
    @NotNull
    public static final <T> e<T> a(@NotNull c0<? extends T> c0Var) {
        return i.a(c0Var);
    }

    @FlowPreview
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> eVar, long j) {
        return n.a(eVar, j);
    }

    @FlowPreview
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super T, Boolean> function2) {
        return FlowKt__DistinctKt.a(eVar, function2);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T> Object a(@NotNull f<? super T> fVar, @NotNull c0<? extends T> c0Var, @NotNull Continuation<? super Unit> continuation) {
        return i.a(fVar, c0Var, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T> Object a(@NotNull f<? super T> fVar, @NotNull e<? extends T> eVar, @NotNull Continuation<? super Unit> continuation) {
        return FlowKt__CollectKt.a(fVar, eVar, continuation);
    }

    @NotNull
    public static final c0<Unit> a(@NotNull p0 p0Var, long j, long j2) {
        return n.a(p0Var, j, j2);
    }

    @FlowPreview
    @NotNull
    public static final <T, R> e<R> a(@NotNull e<? extends T> eVar, int i, @NotNull Function2<? super T, ? super Continuation<? super e<? extends R>>, ? extends Object> function2) {
        return FlowKt__MergeKt.a(eVar, i, function2);
    }

    @NotNull
    public static final <T> e<T> a(T t) {
        return h.a(t);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> eVar, @NotNull CoroutineContext coroutineContext) {
        return l.a(eVar, coroutineContext);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use channelFlow with awaitClose { } instead of flowViaChannel and invokeOnClose { }.")
    @FlowPreview
    @NotNull
    public static final <T> e<T> a(int i, @BuilderInference @NotNull Function2<? super p0, ? super g0<? super T>, Unit> function2) {
        return h.a(i, function2);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "flowWith is deprecated without replacement, please refer to its KDoc for an explanation")
    @FlowPreview
    @NotNull
    public static final <T, R> e<R> a(@NotNull e<? extends T> eVar, @NotNull CoroutineContext coroutineContext, int i, @NotNull Function1<? super e<? extends T>, ? extends e<? extends R>> function1) {
        return l.a(eVar, coroutineContext, i, function1);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T, R> Object a(@NotNull e<? extends T> eVar, R r, @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, @NotNull Continuation<? super R> continuation) {
        return FlowKt__ReduceKt.a(eVar, r, function3, continuation);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> d2 a(@NotNull e<? extends T> eVar, @NotNull p0 p0Var) {
        return FlowKt__CollectKt.a(eVar, p0Var);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use catch { e -> if (predicate(e)) emitAll(fallback) else throw e }", replaceWith = @ReplaceWith(expression = "catch { e -> if (predicate(e)) emitAll(fallback) else throw e }", imports = {}))
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> eVar, @NotNull e<? extends T> eVar2, @NotNull Function1<? super Throwable, Boolean> function1) {
        return q.a(eVar, eVar2, function1);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { e -> if (predicate(e)) emit(fallback) else throw e }'", replaceWith = @ReplaceWith(expression = "catch { e -> if (predicate(e)) emit(fallback) else throw e }", imports = {}))
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> eVar, T t, @NotNull Function1<? super Throwable, Boolean> function1) {
        return FlowKt__MigrationKt.a(eVar, t, function1);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> eVar, long j, @NotNull Function2<? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return q.a(eVar, j, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> e<T> a(@NotNull e<? extends T> eVar, @NotNull Function4<? super f<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> function4) {
        return q.a(eVar, function4);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> e<R> a(@NotNull e<? extends T> eVar, R r, @BuilderInference @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return FlowKt__TransformKt.a(eVar, r, function3);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use launchIn with onEach, onCompletion and catch operators instead")
    public static final <T> void a(@NotNull e<? extends T> eVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function22) {
        FlowKt__MigrationKt.a(eVar, function2, function22);
    }

    @Nullable
    public static final <T, C extends Collection<? super T>> Object a(@NotNull e<? extends T> eVar, @NotNull C c2, @NotNull Continuation<? super C> continuation) {
        return j.a(eVar, c2, continuation);
    }

    @Nullable
    public static final <T> Object a(@NotNull e<? extends T> eVar, @NotNull List<T> list, @NotNull Continuation<? super List<? extends T>> continuation) {
        return j.a((e) eVar, (List) list, (Continuation) continuation);
    }

    @Nullable
    public static final <T> Object a(@NotNull e<? extends T> eVar, @NotNull Set<T> set, @NotNull Continuation<? super Set<? extends T>> continuation) {
        return j.a((e) eVar, (Set) set, (Continuation) continuation);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "withContext in flow body is deprecated, use flowOn instead")
    public static final <T, R> void a(@NotNull f<? super T> fVar, @NotNull CoroutineContext coroutineContext, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1) {
        FlowKt__MigrationKt.a(fVar, coroutineContext, function1);
    }
}
