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

@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"kotlinx/coroutines/channels/ChannelsKt__ChannelsKt", "kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt"}, m3935k = 4, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.q */
/* loaded from: classes2.dex */
public final class C6020q {
    @NotNull

    /* renamed from: a */
    public static final String f32077a = "Channel was closed";

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: A */
    private static final Object m3495A(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3173m(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: B */
    private static final Object m3494B(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3171n(adVar, function1, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: C */
    private static final Object m3493C(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3279a(adVar, function1, (Continuation<? super Unit>) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: D */
    private static final Object m3492D(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3247b(adVar, function1, (Continuation<? super Unit>) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: E */
    private static final Object m3491E(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3166r(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: F */
    private static final Object m3490F(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3229c(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: G */
    private static final Object m3489G(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3217d(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: H */
    private static final Object m3488H(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3206e(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: I */
    private static final Object m3487I(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3197f(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: J */
    private static final Object m3486J(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3169o(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: K */
    private static final Object m3485K(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3190g(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: L */
    private static final Object m3484L(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3184h(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: M */
    private static final Object m3483M(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3181i(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: N */
    private static final Object m3482N(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3179j(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: O */
    private static final Object m3481O(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3165s(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: P */
    private static final Object m3480P(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3164t(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: Q */
    private static final Object m3479Q(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3163u(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: R */
    private static final Object m3478R(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3160x(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: S */
    private static final Object m3477S(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3177k(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: T */
    private static final Object m3476T(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3175l(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: U */
    private static final Object m3475U(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3162v(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: V */
    private static final Object m3474V(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3161w(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3472a(@NotNull ReceiveChannel<? extends E> adVar, int i, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3302a(adVar, i, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3469a(@NotNull ReceiveChannel<? extends E> adVar, int i, @NotNull Function1<? super Integer, ? extends E> function1, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3299a(adVar, i, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3468a(@NotNull ReceiveChannel<? extends E> adVar, E e, @NotNull Continuation<? super Integer> continuation) {
        return C6022s.m3298a(adVar, e, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, R> Object m3467a(@NotNull ReceiveChannel<? extends E> adVar, R r, @NotNull Function2<? super R, ? super E, ? extends R> function2, @NotNull Continuation<? super R> continuation) {
        return C6022s.m3297a(adVar, r, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, R> Object m3466a(@NotNull ReceiveChannel<? extends E> adVar, R r, @NotNull Function3<? super Integer, ? super R, ? super E, ? extends R> function3, @NotNull Continuation<? super R> continuation) {
        return C6022s.m3296a(adVar, r, function3, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, C extends Collection<? super E>> Object m3464a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3294a(adVar, c, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, C extends Collection<? super E>> Object m3463a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3293a(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, C extends Collection<? super E>> Object m3462a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function2<? super Integer, ? super E, Boolean> function2, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3292a((ReceiveChannel) adVar, (Collection) c, (Function2) function2, (Continuation) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3461a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Comparator<? super E> comparator, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3291a(adVar, comparator, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <K, V, M extends Map<? super K, ? super V>> Object m3460a(@NotNull ReceiveChannel<? extends Tuples<? extends K, ? extends V>> adVar, @NotNull M m, @NotNull Continuation<? super M> continuation) {
        return C6022s.m3290a(adVar, m, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, K, M extends Map<? super K, ? super E>> Object m3459a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull M m, @NotNull Function1<? super E, ? extends K> function1, @NotNull Continuation<? super M> continuation) {
        return C6022s.m3289a(adVar, m, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, K, V, M extends Map<? super K, ? super V>> Object m3458a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull M m, @NotNull Function1<? super E, ? extends K> function1, @NotNull Function1<? super E, ? extends V> function12, @NotNull Continuation<? super M> continuation) {
        return C6022s.m3288a(adVar, m, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3457a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super Boolean> continuation) {
        return C6022s.m3174m(adVar, continuation);
    }

    @ExperimentalCoroutinesApi
    /* renamed from: a */
    public static final <E, R> R m3450a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super ReceiveChannel<? extends E>, ? extends R> function1) {
        return (R) C6022s.m3280a(adVar, function1);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3449a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Boolean> continuation) {
        return C6022s.m3168p(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, K, V> Object m3448a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends K> function1, @NotNull Function1<? super E, ? extends V> function12, @NotNull Continuation<? super Map<K, ? extends V>> continuation) {
        return C6022s.m3278a(adVar, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <S, E extends S> Object m3447a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function2<? super S, ? super E, ? extends S> function2, @NotNull Continuation<? super S> continuation) {
        return C6022s.m3277a(adVar, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <S, E extends S> Object m3446a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function3<? super Integer, ? super S, ? super E, ? extends S> function3, @NotNull Continuation<? super S> continuation) {
        return C6022s.m3276a(adVar, function3, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, C extends SendChannel<? super E>> Object m3442a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3272a(adVar, c, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, C extends SendChannel<? super E>> Object m3441a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3271a(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: a */
    public static final <E, C extends SendChannel<? super E>> Object m3440a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function2<? super Integer, ? super E, Boolean> function2, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3270a((ReceiveChannel) adVar, (SendChannel) c, (Function2) function2, (Continuation) continuation);
    }

    @ObsoleteCoroutinesApi
    /* renamed from: a */
    public static final <E, R> R m3438a(@NotNull BroadcastChannel<E> iVar, @NotNull Function1<? super ReceiveChannel<? extends E>, ? extends R> function1) {
        return (R) C6022s.m3269a(iVar, function1);
    }

    @ObsoleteCoroutinesApi
    @Nullable
    /* renamed from: a */
    public static final <E> Object m3437a(@NotNull BroadcastChannel<E> iVar, @NotNull Function1<? super E, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        return C6022s.m3268a(iVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final Function1<Throwable, Unit> m3473a(@NotNull ReceiveChannel<?> adVar) {
        return C6022s.m3266b(adVar);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final Function1<Throwable, Unit> m3436a(@NotNull ReceiveChannel<?>... adVarArr) {
        return C6022s.m3267a(adVarArr);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final <E> ReceiveChannel<E> m3471a(@NotNull ReceiveChannel<? extends E> adVar, int i, @NotNull CoroutineContext coroutineContext) {
        return C6022s.m3301a(adVar, i, coroutineContext);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final <E> ReceiveChannel<IndexedValue<E>> m3456a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext) {
        return C6022s.m3286a(adVar, coroutineContext);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final <E, K> ReceiveChannel<E> m3454a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super K>, ? extends Object> function2) {
        return C6022s.m3186h(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final <E> ReceiveChannel<E> m3452a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function3<? super Integer, ? super E, ? super Continuation<? super Boolean>, ? extends Object> function3) {
        return C6022s.m3282a(adVar, coroutineContext, function3);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final <E, R> ReceiveChannel<Tuples<E, R>> m3445a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull ReceiveChannel<? extends R> adVar2) {
        return C6022s.m3275a(adVar, adVar2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: a */
    public static final <E, R, V> ReceiveChannel<V> m3444a(@NotNull ReceiveChannel<? extends E> adVar, @NotNull ReceiveChannel<? extends R> adVar2, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super R, ? extends V> function2) {
        return C6022s.m3274a(adVar, adVar2, coroutineContext, function2);
    }

    @PublishedApi
    /* renamed from: a */
    public static final void m3465a(@NotNull ReceiveChannel<?> adVar, @Nullable Throwable th) {
        C6022s.m3295a(adVar, th);
    }

    /* renamed from: a */
    public static final <E> void m3439a(@NotNull SendChannel<? super E> ahVar, E e) {
        Channels.m3326a(ahVar, e);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E> Object m3434b(@NotNull ReceiveChannel<? extends E> adVar, int i, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3265b(adVar, i, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    private static final Object m3431b(@NotNull ReceiveChannel adVar, int i, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3299a(adVar, i, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E> Object m3430b(@NotNull ReceiveChannel<? extends E> adVar, E e, @NotNull Continuation<? super Integer> continuation) {
        return C6022s.m3261b(adVar, e, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    private static final Object m3429b(@NotNull ReceiveChannel adVar, Object obj, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C6022s.m3297a(adVar, obj, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    private static final Object m3428b(@NotNull ReceiveChannel adVar, Object obj, @NotNull Function3 function3, @NotNull Continuation continuation) {
        return C6022s.m3296a(adVar, obj, function3, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, C extends Collection<? super E>> Object m3427b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3258b(adVar, c, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, C extends Collection<? super E>> Object m3426b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3257b(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, R, C extends Collection<? super R>> Object m3425b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function2<? super Integer, ? super E, ? extends R> function2, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3256b((ReceiveChannel) adVar, (Collection) c, (Function2) function2, (Continuation) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E> Object m3424b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Comparator<? super E> comparator, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3255b(adVar, comparator, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, K, V, M extends Map<? super K, ? super V>> Object m3423b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull M m, @NotNull Function1<? super E, ? extends Tuples<? extends K, ? extends V>> function1, @NotNull Continuation<? super M> continuation) {
        return C6022s.m3254b(adVar, m, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, K, V, M extends Map<? super K, List<V>>> Object m3422b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull M m, @NotNull Function1<? super E, ? extends K> function1, @NotNull Function1<? super E, ? extends V> function12, @NotNull Continuation<? super M> continuation) {
        return C6022s.m3253b(adVar, m, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E> Object m3421b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super Integer> continuation) {
        return C6022s.m3172n(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E> Object m3416b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Boolean> continuation) {
        return C6022s.m3167q(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, K, V> Object m3415b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends K> function1, @NotNull Function1<? super E, ? extends V> function12, @NotNull Continuation<? super Map<K, ? extends List<? extends V>>> continuation) {
        return C6022s.m3246b(adVar, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    private static final Object m3414b(@NotNull ReceiveChannel adVar, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C6022s.m3277a(adVar, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    private static final Object m3413b(@NotNull ReceiveChannel adVar, @NotNull Function3 function3, @NotNull Continuation continuation) {
        return C6022s.m3276a(adVar, function3, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, C extends SendChannel<? super E>> Object m3412b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3243b(adVar, c, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, C extends SendChannel<? super E>> Object m3411b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3242b(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: b */
    public static final <E, R, C extends SendChannel<? super R>> Object m3410b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function2<? super Integer, ? super E, ? extends R> function2, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3241b((ReceiveChannel) adVar, (SendChannel) c, (Function2) function2, (Continuation) continuation);
    }

    @ObsoleteCoroutinesApi
    @Nullable
    /* renamed from: b */
    private static final Object m3409b(@NotNull BroadcastChannel iVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3268a(iVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: b */
    public static final <E> ReceiveChannel<E> m3435b(@NotNull ReceiveChannel<? extends E> adVar) {
        return C6022s.m3225d(adVar);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: b */
    public static final <E> ReceiveChannel<E> m3433b(@NotNull ReceiveChannel<? extends E> adVar, int i, @NotNull CoroutineContext coroutineContext) {
        return C6022s.m3264b(adVar, i, coroutineContext);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: b */
    public static final <E> ReceiveChannel<E> m3420b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return C6022s.m3284a(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: b */
    public static final <E, R> ReceiveChannel<R> m3418b(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> function3) {
        return C6022s.m3249b(adVar, coroutineContext, function3);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E, R, C extends Collection<? super R>> Object m3407c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3238c(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E, R, C extends Collection<? super R>> Object m3406c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function2<? super Integer, ? super E, ? extends R> function2, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3237c(adVar, c, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E, K, M extends Map<? super K, List<E>>> Object m3405c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull M m, @NotNull Function1<? super E, ? extends K> function1, @NotNull Continuation<? super M> continuation) {
        return C6022s.m3236c(adVar, m, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    private static final Object m3404c(@NotNull ReceiveChannel adVar, @NotNull Map map, @NotNull Function1 function1, @NotNull Function1 function12, @NotNull Continuation continuation) {
        return C6022s.m3288a(adVar, map, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E> Object m3403c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3252b(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E, K, V> Object m3398c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends Tuples<? extends K, ? extends V>> function1, @NotNull Continuation<? super Map<K, ? extends V>> continuation) {
        return C6022s.m3173m(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    private static final Object m3397c(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Function1 function12, @NotNull Continuation continuation) {
        return C6022s.m3278a(adVar, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E, R, C extends SendChannel<? super R>> Object m3396c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3227c(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: c */
    public static final <E, R, C extends SendChannel<? super R>> Object m3395c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function2<? super Integer, ? super E, ? extends R> function2, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3226c(adVar, c, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: c */
    public static final <E> ReceiveChannel<E> m3408c(@NotNull ReceiveChannel<? extends E> adVar) {
        return C6022s.m3239c(adVar);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: c */
    public static final <E> ReceiveChannel<E> m3402c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return C6022s.m3251b(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: c */
    public static final <E, R> ReceiveChannel<R> m3400c(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> function3) {
        return C6022s.m3231c(adVar, coroutineContext, function3);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    public static final <E, R, C extends Collection<? super R>> Object m3393d(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3224d(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    private static final Object m3392d(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C6022s.m3292a(adVar, collection, function2, (Continuation<? super Collection>) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    private static final Object m3391d(@NotNull ReceiveChannel adVar, @NotNull Map map, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3289a(adVar, map, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    private static final Object m3390d(@NotNull ReceiveChannel adVar, @NotNull Map map, @NotNull Function1 function1, @NotNull Function1 function12, @NotNull Continuation continuation) {
        return C6022s.m3253b(adVar, map, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    public static final <E> Object m3389d(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3234c(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    public static final <E, K> Object m3386d(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends K> function1, @NotNull Continuation<? super Map<K, ? extends E>> continuation) {
        return C6022s.m3171n(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    private static final Object m3385d(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Function1 function12, @NotNull Continuation continuation) {
        return C6022s.m3246b(adVar, function1, function12, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    public static final <E, R, C extends SendChannel<? super R>> Object m3384d(@NotNull ReceiveChannel<? extends E> adVar, @NotNull C c, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super C> continuation) {
        return C6022s.m3215d(adVar, c, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: d */
    private static final Object m3383d(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C6022s.m3270a(adVar, ahVar, function2, (Continuation<? super SendChannel>) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: d */
    public static final <E> ReceiveChannel<E> m3388d(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return C6022s.m3233c(adVar, coroutineContext, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: d */
    public static final <E> SelectClause1<E> m3394d(@NotNull ReceiveChannel<? extends E> adVar) {
        return C6022s.m3303a(adVar);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: e */
    private static final Object m3381e(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3293a(adVar, collection, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: e */
    private static final Object m3380e(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C6022s.m3256b(adVar, collection, function2, (Continuation<? super Collection>) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: e */
    private static final Object m3379e(@NotNull ReceiveChannel adVar, @NotNull Map map, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3254b(adVar, map, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: e */
    public static final <E> Object m3378e(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3220d(adVar, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: e */
    public static final <E> Object m3375e(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        return C6022s.m3279a(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: e */
    private static final Object m3374e(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3271a(adVar, ahVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: e */
    private static final Object m3373e(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C6022s.m3241b(adVar, ahVar, function2, (Continuation<? super SendChannel>) continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: e */
    public static final <E> ReceiveChannel<E> m3382e(@NotNull ReceiveChannel<? extends E> adVar) {
        return C6022s.m3213e(adVar);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: e */
    public static final <E, R> ReceiveChannel<R> m3377e(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super ReceiveChannel<? extends R>>, ? extends Object> function2) {
        return C6022s.m3208e(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    private static final Object m3372f(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3257b(adVar, collection, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    private static final Object m3371f(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C6022s.m3237c(adVar, collection, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    private static final Object m3370f(@NotNull ReceiveChannel adVar, @NotNull Map map, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3236c(adVar, map, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    public static final <E> Object m3369f(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3209e(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    public static final <E> Object m3366f(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super IndexedValue<? extends E>, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        return C6022s.m3247b(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    private static final Object m3365f(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3242b(adVar, ahVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: f */
    private static final Object m3364f(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function2 function2, @NotNull Continuation continuation) {
        return C6022s.m3226c(adVar, ahVar, function2, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: f */
    public static final <E, R> ReceiveChannel<R> m3368f(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        return C6022s.m3199f(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: g */
    private static final Object m3363g(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3238c(adVar, collection, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: g */
    public static final <E> Object m3362g(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super Boolean> continuation) {
        return C6022s.m3170o(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: g */
    public static final <E> Object m3359g(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Integer> continuation) {
        return C6022s.m3166r(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: g */
    private static final Object m3358g(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3227c(adVar, ahVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: g */
    public static final <E, R> ReceiveChannel<R> m3361g(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        return C6022s.m3192g(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: h */
    private static final Object m3357h(@NotNull ReceiveChannel adVar, @NotNull Collection collection, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3224d(adVar, collection, function1, continuation);
    }

    @ExperimentalCoroutinesApi
    @Nullable
    /* renamed from: h */
    public static final <E> Object m3356h(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3287a(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: h */
    public static final <E> Object m3353h(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3229c(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: h */
    private static final Object m3352h(@NotNull ReceiveChannel adVar, @NotNull SendChannel ahVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3215d(adVar, ahVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @NotNull
    /* renamed from: h */
    public static final <E> ReceiveChannel<E> m3355h(@NotNull ReceiveChannel<? extends E> adVar, @NotNull CoroutineContext coroutineContext, @NotNull Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return C6022s.m3219d(adVar, coroutineContext, function2);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: i */
    public static final <E> Object m3351i(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3200f(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: i */
    public static final <E> Object m3350i(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3217d(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: j */
    public static final <E> Object m3349j(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3193g(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: j */
    public static final <E> Object m3348j(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3206e(adVar, function1, continuation);
    }

    @Nullable
    /* renamed from: k */
    public static final <E> Object m3347k(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super List<? extends E>> continuation) {
        return C6022s.m3187h(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: k */
    public static final <E> Object m3346k(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3197f(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: l */
    public static final <K, V> Object m3345l(@NotNull ReceiveChannel<? extends Tuples<? extends K, ? extends V>> adVar, @NotNull Continuation<? super Map<K, ? extends V>> continuation) {
        return C6022s.m3182i(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: l */
    public static final <E, K> Object m3344l(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends K> function1, @NotNull Continuation<? super Map<K, ? extends List<? extends E>>> continuation) {
        return C6022s.m3169o(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: m */
    public static final <E> Object m3343m(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super List<E>> continuation) {
        return C6022s.m3180j(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: m */
    public static final <E> Object m3342m(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Integer> continuation) {
        return C6022s.m3190g(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: n */
    public static final <E> Object m3341n(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super Set<E>> continuation) {
        return C6022s.m3176l(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: n */
    public static final <E> Object m3340n(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Integer> continuation) {
        return C6022s.m3184h(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: o */
    public static final <E> Object m3339o(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Continuation<? super Set<? extends E>> continuation) {
        return C6022s.m3178k(adVar, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: o */
    public static final <E> Object m3338o(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3181i(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: p */
    public static final <E> Object m3337p(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3179j(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: q */
    public static final <E, R extends Comparable<? super R>> Object m3336q(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3165s(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: r */
    public static final <E, R extends Comparable<? super R>> Object m3335r(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, ? extends R> function1, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3164t(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: s */
    public static final <E> Object m3334s(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Boolean> continuation) {
        return C6022s.m3163u(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: t */
    public static final <E> Object m3333t(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super Tuples<? extends List<? extends E>, ? extends List<? extends E>>> continuation) {
        return C6022s.m3160x(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: u */
    public static final <E> Object m3332u(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3177k(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: v */
    public static final <E> Object m3331v(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Boolean> function1, @NotNull Continuation<? super E> continuation) {
        return C6022s.m3175l(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: w */
    public static final <E> Object m3330w(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Integer> function1, @NotNull Continuation<? super Integer> continuation) {
        return C6022s.m3162v(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: x */
    public static final <E> Object m3329x(@NotNull ReceiveChannel<? extends E> adVar, @NotNull Function1<? super E, Double> function1, @NotNull Continuation<? super Double> continuation) {
        return C6022s.m3161w(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: y */
    private static final Object m3328y(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3168p(adVar, function1, continuation);
    }

    @Annotations(level = DeprecationLevel.WARNING, message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4")
    @Nullable
    /* renamed from: z */
    private static final Object m3327z(@NotNull ReceiveChannel adVar, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return C6022s.m3167q(adVar, function1, continuation);
    }
}
