package kotlinx.coroutines.channels;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Annotations;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Tuples;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.ObsoleteCoroutinesApi;
import kotlinx.coroutines.selects.SelectClause1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"kotlinx/coroutines/channels/ChannelsKt__ChannelsKt", "kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt"}, m3939k = 4, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.q */
/* loaded from: classes2.dex */
public final class C7088q {
    @NotNull

    /* renamed from: a */
    public static final String f35595a = "Channel was closed";

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: A */
    private static final Object m3494A(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3172m(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: B */
    private static final Object m3493B(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3170n(adVar, function1, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: C */
    private static final Object m3492C(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3278a(adVar, function1, (Continuation<? super Unit>) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: D */
    private static final Object m3491D(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3246b(adVar, function1, (Continuation<? super Unit>) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: E */
    private static final Object m3490E(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3165r(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: F */
    private static final Object m3489F(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3228c(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: G */
    private static final Object m3488G(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3216d(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: H */
    private static final Object m3487H(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3205e(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: I */
    private static final Object m3486I(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3196f(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: J */
    private static final Object m3485J(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3168o(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: K */
    private static final Object m3484K(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3189g(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: L */
    private static final Object m3483L(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3183h(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: M */
    private static final Object m3482M(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3180i(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: N */
    private static final Object m3481N(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3178j(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: O */
    private static final Object m3480O(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3164s(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: P */
    private static final Object m3479P(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3163t(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: Q */
    private static final Object m3478Q(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3162u(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: R */
    private static final Object m3477R(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3159x(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: S */
    private static final Object m3476S(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3176k(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: T */
    private static final Object m3475T(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3174l(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: U */
    private static final Object m3474U(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3161v(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: V */
    private static final Object m3473V(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3160w(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3471a(@NotNull ReceiveChannel<? extends E> adVar, int i, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3301a(adVar, i, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3468a(@NotNull ReceiveChannel<? extends E> adVar, int i, @NotNull Function1<? super Integer, ? extends E> function1, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3298a(adVar, i, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3467a(@NotNull ReceiveChannel<? extends E> adVar, E e, @NotNull Continuation<? super Integer> continuation) {
        return C7090s.m3297a(adVar, e, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, R> Object m3466a(@NotNull ReceiveChannel<? extends E> adVar, R r, @NotNull Function2<? super R, ? super E, ? extends R> function2, @NotNull Continuation<? super R> continuation) {
        return C7090s.m3296a(adVar, r, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, R> Object m3465a(@NotNull ReceiveChannel<? extends E> adVar, R r, @NotNull Function3<? super Integer, ? super R, ? super E, ? extends R> function3, @NotNull Continuation<? super R> continuation) {
        return C7090s.m3295a(adVar, r, function3, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, C extends Collection<? super E>> Object m3463a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3293a(adVar, c, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, C extends Collection<? super E>> Object m3462a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3292a(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, C extends Collection<? super E>> Object m3461a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function2<? super Integer, ? super E, Boolean> function2, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3291a((ReceiveChannel) adVar, (Collection) c, (Function2) function2, (Continuation) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3460a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Comparator<? super E> comparator, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3290a(adVar, comparator, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <K, V, M extends Map<? super K, ? super V>> Object m3459a(@NotNull ReceiveChannel<? extends Tuples<? extends K, ? extends V>> adVar, @NotNull M m, @NotNull Continuation<? super M> continuation) {
        return C7090s.m3289a(adVar, m, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, K, M extends Map<? super K, ? super E>> Object m3458a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull M m, @NotNull Function1<? super E, ? extends K> function1, @NotNull Continuation<? super M> continuation) {
        return C7090s.m3288a(adVar, m, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, K, V, M extends Map<? super K, ? super V>> Object m3457a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull M m, @NotNull Function1<? super E, ? extends K> function1, @NotNull Function1<? super E, ? extends V> function12, @NotNull Continuation<? super M> continuation) {
        return C7090s.m3287a(adVar, m, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3456a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super Boolean> continuation) {
        return C7090s.m3173m(adVar, continuation);
    }

    @ExperimentalCoroutinesApi
    /* renamed from: a */
    public static final <E, R> R m3449a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super ReceiveChannel<? extends E>, ? extends R> function1) {
        return (R) C7090s.m3279a(adVar, function1);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3448a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Boolean> continuation) {
        return C7090s.m3167p(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, K, V> Object m3447a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends K> function1, @NotNull Function1<? super E, ? extends V> function12, @NotNull Continuation<? super Map<K, ? extends V>> continuation) {
        return C7090s.m3277a(adVar, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <S, E extends S> Object m3446a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function2<? super S, ? super E, ? extends S> function2, @NotNull Continuation<? super S> continuation) {
        return C7090s.m3276a(adVar, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <S, E extends S> Object m3445a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function3<? super Integer, ? super S, ? super E, ? extends S> function3, @NotNull Continuation<? super S> continuation) {
        return C7090s.m3275a(adVar, function3, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, C extends SendChannel<? super E>> Object m3441a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3271a(adVar, c, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, C extends SendChannel<? super E>> Object m3440a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3270a(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, C extends SendChannel<? super E>> Object m3439a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function2<? super Integer, ? super E, Boolean> function2, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3269a((ReceiveChannel) adVar, (SendChannel) c, (Function2) function2, (Continuation) continuation);
    }

    @ObsoleteCoroutinesApi
    /* renamed from: a */
    public static final <E, R> R m3437a(@NotNull BroadcastChannel<E> iVar, @NotNull Function1<? super ReceiveChannel<? extends E>, ? extends R> function1) {
        return (R) C7090s.m3268a(iVar, function1);
    }

    @ObsoleteCoroutinesApi
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3436a(@NotNull BroadcastChannel<E> iVar, @NotNull Function1<? super E, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        return C7090s.m3267a(iVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final Function1<Throwable, Unit> m3472a(@NotNull ReceiveChannel<?> adVar) {
        return C7090s.m3265b(adVar);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final Function1<Throwable, Unit> m3435a(@NotNull ReceiveChannel<?>... adVarArr) {
        return C7090s.m3266a(adVarArr);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final <E> ReceiveChannel<E> m3470a(@NotNull ReceiveChannel<? extends E> adVar, int i, @NotNull CoroutineContext coroutineContext) {
        return C7090s.m3300a(adVar, i, coroutineContext);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final <E> ReceiveChannel<IndexedValue<E>> m3455a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext) {
        return C7090s.m3285a(adVar, coroutineContext);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final <E, K> ReceiveChannel<E> m3453a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super K>, ? extends Object> function2) {
        return C7090s.m3185h(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final <E> ReceiveChannel<E> m3451a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function3<? super Integer, ? super E, ? super Continuation<? super Boolean>, ? extends Object> function3) {
        return C7090s.m3281a(adVar, coroutineContext, function3);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final <E, R> ReceiveChannel<Tuples<E, R>> m3444a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull ReceiveChannel<? extends R> adVar2) {
        return C7090s.m3274a(adVar, adVar2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final <E, R, V> ReceiveChannel<V> m3443a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull ReceiveChannel<? extends R> adVar2, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super R, ? extends V> function2) {
        return C7090s.m3273a(adVar, adVar2, coroutineContext, function2);
    }

    @PublishedApi
    /* renamed from: a */
    public static final void m3464a(@NotNull ReceiveChannel<?> adVar, @Nullable Throwable th) {
        C7090s.m3294a(adVar, th);
    }

    /* renamed from: a */
    public static final <E> void m3438a(@NotNull SendChannel<? super E> ahVar, E e) {
        Channels.m3325a(ahVar, e);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E> Object m3433b(@NotNull ReceiveChannel<? extends E> adVar, int i, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3264b(adVar, i, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    private static final Object m3430b(@NotNull ReceiveChannel adVar, int i, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3298a(adVar, i, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E> Object m3429b(@NotNull ReceiveChannel<? extends E> adVar, E e, @NotNull Continuation<? super Integer> continuation) {
        return C7090s.m3260b(adVar, e, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    private static final Object m3428b(@NotNull ReceiveChannel adVar, Object obj, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C7090s.m3296a(adVar, obj, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    private static final Object m3427b(@NotNull ReceiveChannel adVar, Object obj, @NotNull Function3 function3, @NotNull Continuation continuation) {
        return C7090s.m3295a(adVar, obj, function3, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, C extends Collection<? super E>> Object m3426b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3257b(adVar, c, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, C extends Collection<? super E>> Object m3425b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3256b(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, R, C extends Collection<? super R>> Object m3424b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function2<? super Integer, ? super E, ? extends R> function2, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3255b((ReceiveChannel) adVar, (Collection) c, (Function2) function2, (Continuation) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E> Object m3423b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Comparator<? super E> comparator, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3254b(adVar, comparator, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, K, V, M extends Map<? super K, ? super V>> Object m3422b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull M m, @NotNull Function1<? super E, ? extends Tuples<? extends K, ? extends V>> function1, @NotNull Continuation<? super M> continuation) {
        return C7090s.m3253b(adVar, m, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, K, V, M extends Map<? super K, List<V>>> Object m3421b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull M m, @NotNull Function1<? super E, ? extends K> function1, @NotNull Function1<? super E, ? extends V> function12, @NotNull Continuation<? super M> continuation) {
        return C7090s.m3252b(adVar, m, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E> Object m3420b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super Integer> continuation) {
        return C7090s.m3171n(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E> Object m3415b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Boolean> continuation) {
        return C7090s.m3166q(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, K, V> Object m3414b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends K> function1, @NotNull Function1<? super E, ? extends V> function12, @NotNull Continuation<? super Map<K, ? extends List<? extends V>>> continuation) {
        return C7090s.m3245b(adVar, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    private static final Object m3413b(@NotNull ReceiveChannel adVar, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C7090s.m3276a(adVar, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    private static final Object m3412b(@NotNull ReceiveChannel adVar, @NotNull Function3 function3, @NotNull Continuation continuation) {
        return C7090s.m3275a(adVar, function3, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, C extends SendChannel<? super E>> Object m3411b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3242b(adVar, c, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, C extends SendChannel<? super E>> Object m3410b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3241b(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, R, C extends SendChannel<? super R>> Object m3409b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function2<? super Integer, ? super E, ? extends R> function2, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3240b((ReceiveChannel) adVar, (SendChannel) c, (Function2) function2, (Continuation) continuation);
    }

    @ObsoleteCoroutinesApi
    @Nullable
    /* renamed from: b */
    private static final Object m3408b(@NotNull BroadcastChannel iVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3267a(iVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: b */
    public static final <E> ReceiveChannel<E> m3434b(@NotNull ReceiveChannel<? extends E> adVar) {
        return C7090s.m3224d(adVar);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: b */
    public static final <E> ReceiveChannel<E> m3432b(@NotNull ReceiveChannel<? extends E> adVar, int i, @NotNull CoroutineContext coroutineContext) {
        return C7090s.m3263b(adVar, i, coroutineContext);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: b */
    public static final <E> ReceiveChannel<E> m3419b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return C7090s.m3283a(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: b */
    public static final <E, R> ReceiveChannel<R> m3417b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> function3) {
        return C7090s.m3248b(adVar, coroutineContext, function3);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E, R, C extends Collection<? super R>> Object m3406c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3237c(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E, R, C extends Collection<? super R>> Object m3405c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function2<? super Integer, ? super E, ? extends R> function2, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3236c(adVar, c, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E, K, M extends Map<? super K, List<E>>> Object m3404c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull M m, @NotNull Function1<? super E, ? extends K> function1, @NotNull Continuation<? super M> continuation) {
        return C7090s.m3235c(adVar, m, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    private static final Object m3403c(@NotNull ReceiveChannel adVar, @NotNull Map map, @NotNull Function1 function1, @NotNull Function1 function12, @NotNull Continuation continuation) {
        return C7090s.m3287a(adVar, map, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E> Object m3402c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3251b(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E, K, V> Object m3397c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends Tuples<? extends K, ? extends V>> function1, @NotNull Continuation<? super Map<K, ? extends V>> continuation) {
        return C7090s.m3172m(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    private static final Object m3396c(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Function1 function12, @NotNull Continuation continuation) {
        return C7090s.m3277a(adVar, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E, R, C extends SendChannel<? super R>> Object m3395c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3226c(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E, R, C extends SendChannel<? super R>> Object m3394c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function2<? super Integer, ? super E, ? extends R> function2, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3225c(adVar, c, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: c */
    public static final <E> ReceiveChannel<E> m3407c(@NotNull ReceiveChannel<? extends E> adVar) {
        return C7090s.m3238c(adVar);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: c */
    public static final <E> ReceiveChannel<E> m3401c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return C7090s.m3250b(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: c */
    public static final <E, R> ReceiveChannel<R> m3399c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> function3) {
        return C7090s.m3230c(adVar, coroutineContext, function3);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    public static final <E, R, C extends Collection<? super R>> Object m3392d(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3223d(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    private static final Object m3391d(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C7090s.m3291a(adVar, collection, function2, (Continuation<? super Collection>) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    private static final Object m3390d(@NotNull ReceiveChannel adVar, @NotNull Map map, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3288a(adVar, map, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    private static final Object m3389d(@NotNull ReceiveChannel adVar, @NotNull Map map, @NotNull Function1 function1, @NotNull Function1 function12, @NotNull Continuation continuation) {
        return C7090s.m3252b(adVar, map, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    public static final <E> Object m3388d(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3233c(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    public static final <E, K> Object m3385d(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends K> function1, @NotNull Continuation<? super Map<K, ? extends E>> continuation) {
        return C7090s.m3170n(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    private static final Object m3384d(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Function1 function12, @NotNull Continuation continuation) {
        return C7090s.m3245b(adVar, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    public static final <E, R, C extends SendChannel<? super R>> Object m3383d(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super C> continuation) {
        return C7090s.m3214d(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    private static final Object m3382d(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C7090s.m3269a(adVar, ahVar, function2, (Continuation<? super SendChannel>) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: d */
    public static final <E> ReceiveChannel<E> m3387d(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return C7090s.m3232c(adVar, coroutineContext, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: d */
    public static final <E> SelectClause1<E> m3393d(@NotNull ReceiveChannel<? extends E> adVar) {
        return C7090s.m3302a(adVar);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: e */
    private static final Object m3380e(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3292a(adVar, collection, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: e */
    private static final Object m3379e(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C7090s.m3255b(adVar, collection, function2, (Continuation<? super Collection>) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: e */
    private static final Object m3378e(@NotNull ReceiveChannel adVar, @NotNull Map map, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3253b(adVar, map, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: e */
    public static final <E> Object m3377e(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3219d(adVar, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: e */
    public static final <E> Object m3374e(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        return C7090s.m3278a(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: e */
    private static final Object m3373e(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3270a(adVar, ahVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: e */
    private static final Object m3372e(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C7090s.m3240b(adVar, ahVar, function2, (Continuation<? super SendChannel>) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: e */
    public static final <E> ReceiveChannel<E> m3381e(@NotNull ReceiveChannel<? extends E> adVar) {
        return C7090s.m3212e(adVar);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: e */
    public static final <E, R> ReceiveChannel<R> m3376e(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super ReceiveChannel<? extends R>>, ? extends Object> function2) {
        return C7090s.m3207e(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    private static final Object m3371f(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3256b(adVar, collection, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    private static final Object m3370f(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C7090s.m3236c(adVar, collection, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    private static final Object m3369f(@NotNull ReceiveChannel adVar, @NotNull Map map, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3235c(adVar, map, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    public static final <E> Object m3368f(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3208e(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    public static final <E> Object m3365f(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super IndexedValue<? extends E>, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        return C7090s.m3246b(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    private static final Object m3364f(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3241b(adVar, ahVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    private static final Object m3363f(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C7090s.m3225c(adVar, ahVar, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: f */
    public static final <E, R> ReceiveChannel<R> m3367f(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        return C7090s.m3198f(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: g */
    private static final Object m3362g(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3237c(adVar, collection, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: g */
    public static final <E> Object m3361g(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super Boolean> continuation) {
        return C7090s.m3169o(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: g */
    public static final <E> Object m3358g(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Integer> continuation) {
        return C7090s.m3165r(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: g */
    private static final Object m3357g(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3226c(adVar, ahVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: g */
    public static final <E, R> ReceiveChannel<R> m3360g(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        return C7090s.m3191g(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: h */
    private static final Object m3356h(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3223d(adVar, collection, function1, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: h */
    public static final <E> Object m3355h(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3286a(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: h */
    public static final <E> Object m3352h(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3228c(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: h */
    private static final Object m3351h(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3214d(adVar, ahVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: h */
    public static final <E> ReceiveChannel<E> m3354h(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return C7090s.m3218d(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: i */
    public static final <E> Object m3350i(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3199f(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: i */
    public static final <E> Object m3349i(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3216d(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: j */
    public static final <E> Object m3348j(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3192g(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: j */
    public static final <E> Object m3347j(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3205e(adVar, function1, continuation);
    }

    @Nullable
    /* renamed from: k */
    public static final <E> Object m3346k(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super List<? extends E>> continuation) {
        return C7090s.m3186h(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: k */
    public static final <E> Object m3345k(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3196f(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: l */
    public static final <K, V> Object m3344l(@NotNull ReceiveChannel<? extends Tuples<? extends K, ? extends V>> adVar, @NotNull Continuation<? super Map<K, ? extends V>> continuation) {
        return C7090s.m3181i(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: l */
    public static final <E, K> Object m3343l(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends K> function1, @NotNull Continuation<? super Map<K, ? extends List<? extends E>>> continuation) {
        return C7090s.m3168o(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: m */
    public static final <E> Object m3342m(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super List<E>> continuation) {
        return C7090s.m3179j(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: m */
    public static final <E> Object m3341m(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Integer> continuation) {
        return C7090s.m3189g(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: n */
    public static final <E> Object m3340n(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super Set<E>> continuation) {
        return C7090s.m3175l(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: n */
    public static final <E> Object m3339n(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Integer> continuation) {
        return C7090s.m3183h(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: o */
    public static final <E> Object m3338o(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super Set<? extends E>> continuation) {
        return C7090s.m3177k(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: o */
    public static final <E> Object m3337o(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3180i(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: p */
    public static final <E> Object m3336p(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3178j(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: q */
    public static final <E, R extends Comparable<? super R>> Object m3335q(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3164s(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: r */
    public static final <E, R extends Comparable<? super R>> Object m3334r(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3163t(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: s */
    public static final <E> Object m3333s(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Boolean> continuation) {
        return C7090s.m3162u(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: t */
    public static final <E> Object m3332t(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Tuples<? extends List<? extends E>, ? extends List<? extends E>>> continuation) {
        return C7090s.m3159x(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: u */
    public static final <E> Object m3331u(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3176k(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: v */
    public static final <E> Object m3330v(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C7090s.m3174l(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: w */
    public static final <E> Object m3329w(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Integer> function1, @NotNull Continuation<? super Integer> continuation) {
        return C7090s.m3161v(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: x */
    public static final <E> Object m3328x(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Double> function1, @NotNull Continuation<? super Double> continuation) {
        return C7090s.m3160w(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: y */
    private static final Object m3327y(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3167p(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: z */
    private static final Object m3326z(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C7090s.m3166q(adVar, function1, continuation);
    }
}
