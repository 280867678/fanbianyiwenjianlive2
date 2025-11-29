package io.reactivex.internal.functions;

import io.reactivex.Notification;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function3;
import io.reactivex.functions.Function4;
import io.reactivex.functions.Function5;
import io.reactivex.functions.Function6;
import io.reactivex.functions.Function7;
import io.reactivex.functions.Function8;
import io.reactivex.functions.Function9;
import io.reactivex.functions.LongConsumer;
import io.reactivex.functions.Predicate;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class Functions {

    /* renamed from: a */
    public static final Function<Object, Object> f35572a = new Identity();

    /* renamed from: b */
    public static final Runnable f35573b = new EmptyRunnable();

    /* renamed from: c */
    public static final Action f35574c = new EmptyAction();

    /* renamed from: d */
    public static final Consumer<Object> f35575d = new EmptyConsumer();

    /* renamed from: e */
    public static final Consumer<Throwable> f35576e = new ErrorConsumer();

    /* renamed from: f */
    public static final Consumer<Throwable> f35577f = new OnErrorMissingConsumer();

    /* renamed from: g */
    public static final LongConsumer f35578g = new EmptyLongConsumer();

    /* renamed from: h */
    public static final Predicate<Object> f35579h = new TruePredicate();

    /* renamed from: i */
    public static final Predicate<Object> f35580i = new FalsePredicate();

    /* renamed from: j */
    public static final Callable<Object> f35581j = new NullCallable();

    /* renamed from: k */
    public static final Comparator<Object> f35582k = new NaturalObjectComparator();

    /* renamed from: l */
    public static final Consumer<Subscription> f35583l = new MaxRequestSubscription();

    /* loaded from: classes2.dex */
    static final class ActionConsumer<T> implements Consumer<T> {

        /* renamed from: a */
        public final Action f35584a;

        @Override // io.reactivex.functions.Consumer
        public void accept(T t) throws Exception {
            this.f35584a.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Array2Func<T1, T2, R> implements Function<Object[], R> {

        /* renamed from: a */
        public final BiFunction<? super T1, ? super T2, ? extends R> f35585a;

        public Array2Func(BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
            this.f35585a = biFunction;
        }

        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 2) {
                return this.f35585a.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    /* loaded from: classes2.dex */
    static final class Array3Func<T1, T2, T3, R> implements Function<Object[], R> {

        /* renamed from: a */
        public final Function3<T1, T2, T3, R> f35586a;

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 3) {
                return (R) this.f35586a.m5627a(objArr[0], objArr[1], objArr[2]);
            }
            throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
        }
    }

    /* loaded from: classes2.dex */
    static final class Array4Func<T1, T2, T3, T4, R> implements Function<Object[], R> {

        /* renamed from: a */
        public final Function4<T1, T2, T3, T4, R> f35587a;

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 4) {
                return (R) this.f35587a.m5626a(objArr[0], objArr[1], objArr[2], objArr[3]);
            }
            throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
        }
    }

    /* loaded from: classes2.dex */
    static final class Array5Func<T1, T2, T3, T4, T5, R> implements Function<Object[], R> {

        /* renamed from: a */
        public final Function5<T1, T2, T3, T4, T5, R> f35588a;

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 5) {
                return (R) this.f35588a.m5625a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
        }
    }

    /* loaded from: classes2.dex */
    static final class Array6Func<T1, T2, T3, T4, T5, T6, R> implements Function<Object[], R> {

        /* renamed from: a */
        public final Function6<T1, T2, T3, T4, T5, T6, R> f35589a;

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 6) {
                return (R) this.f35589a.m5624a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
            }
            throw new IllegalArgumentException("Array of size 6 expected but got " + objArr.length);
        }
    }

    /* loaded from: classes2.dex */
    static final class Array7Func<T1, T2, T3, T4, T5, T6, T7, R> implements Function<Object[], R> {

        /* renamed from: a */
        public final Function7<T1, T2, T3, T4, T5, T6, T7, R> f35590a;

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 7) {
                return (R) this.f35590a.m5623a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
            }
            throw new IllegalArgumentException("Array of size 7 expected but got " + objArr.length);
        }
    }

    /* loaded from: classes2.dex */
    static final class Array8Func<T1, T2, T3, T4, T5, T6, T7, T8, R> implements Function<Object[], R> {

        /* renamed from: a */
        public final Function8<T1, T2, T3, T4, T5, T6, T7, T8, R> f35591a;

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 8) {
                return (R) this.f35591a.m5622a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7]);
            }
            throw new IllegalArgumentException("Array of size 8 expected but got " + objArr.length);
        }
    }

    /* loaded from: classes2.dex */
    static final class Array9Func<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements Function<Object[], R> {

        /* renamed from: a */
        public final Function9<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> f35592a;

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 9) {
                return (R) this.f35592a.m5621a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7], objArr[8]);
            }
            throw new IllegalArgumentException("Array of size 9 expected but got " + objArr.length);
        }
    }

    /* loaded from: classes2.dex */
    static final class ArrayListCapacityCallable<T> implements Callable<List<T>> {

        /* renamed from: a */
        public final int f35593a;

        @Override // java.util.concurrent.Callable
        public List<T> call() throws Exception {
            return new ArrayList(this.f35593a);
        }
    }

    /* loaded from: classes2.dex */
    static final class BooleanSupplierPredicateReverse<T> implements Predicate<T> {

        /* renamed from: a */
        public final BooleanSupplier f35594a;

        @Override // io.reactivex.functions.Predicate
        public boolean test(T t) throws Exception {
            return !this.f35594a.getAsBoolean();
        }
    }

    /* loaded from: classes2.dex */
    public static class BoundedConsumer implements Consumer<Subscription> {

        /* renamed from: a */
        public final int f35595a;

        /* renamed from: a */
        public void accept(Subscription subscription) throws Exception {
            subscription.mo287c(this.f35595a);
        }
    }

    /* loaded from: classes2.dex */
    static final class CastToClass<T, U> implements Function<T, U> {

        /* renamed from: a */
        public final Class<U> f35596a;

        @Override // io.reactivex.functions.Function
        public U apply(T t) throws Exception {
            return this.f35596a.cast(t);
        }
    }

    /* loaded from: classes2.dex */
    static final class ClassFilter<T, U> implements Predicate<T> {

        /* renamed from: a */
        public final Class<U> f35597a;

        @Override // io.reactivex.functions.Predicate
        public boolean test(T t) throws Exception {
            return this.f35597a.isInstance(t);
        }
    }

    /* loaded from: classes2.dex */
    static final class EmptyAction implements Action {
        @Override // io.reactivex.functions.Action
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    /* loaded from: classes2.dex */
    static final class EmptyConsumer implements Consumer<Object> {
        @Override // io.reactivex.functions.Consumer
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    /* loaded from: classes2.dex */
    static final class EmptyLongConsumer implements LongConsumer {
        @Override // io.reactivex.functions.LongConsumer
        public void accept(long j) {
        }
    }

    /* loaded from: classes2.dex */
    static final class EmptyRunnable implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    /* loaded from: classes2.dex */
    static final class EqualsPredicate<T> implements Predicate<T> {

        /* renamed from: a */
        public final T f35598a;

        @Override // io.reactivex.functions.Predicate
        public boolean test(T t) throws Exception {
            return ObjectHelper.m5574a(t, this.f35598a);
        }
    }

    /* loaded from: classes2.dex */
    static final class ErrorConsumer implements Consumer<Throwable> {
        /* renamed from: a */
        public void accept(Throwable th) {
            RxJavaPlugins.m4582b(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class FalsePredicate implements Predicate<Object> {
        @Override // io.reactivex.functions.Predicate
        public boolean test(Object obj) {
            return false;
        }
    }

    /* loaded from: classes2.dex */
    static final class FutureAction implements Action {

        /* renamed from: a */
        public final Future<?> f35599a;

        @Override // io.reactivex.functions.Action
        public void run() throws Exception {
            this.f35599a.get();
        }
    }

    /* loaded from: classes2.dex */
    enum HashSetCallable implements Callable<Set<Object>> {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        public Set<Object> call() throws Exception {
            return new HashSet();
        }
    }

    /* loaded from: classes2.dex */
    static final class Identity implements Function<Object, Object> {
        @Override // io.reactivex.functions.Function
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class JustValue<T, U> implements Callable<U>, Function<T, U> {

        /* renamed from: a */
        public final U f35602a;

        public JustValue(U u) {
            this.f35602a = u;
        }

        @Override // io.reactivex.functions.Function
        public U apply(T t) throws Exception {
            return this.f35602a;
        }

        @Override // java.util.concurrent.Callable
        public U call() throws Exception {
            return this.f35602a;
        }
    }

    /* loaded from: classes2.dex */
    static final class ListSorter<T> implements Function<List<T>, List<T>> {

        /* renamed from: a */
        public final Comparator<? super T> f35603a;

        /* renamed from: a */
        public List<T> apply(List<T> list) {
            Collections.sort(list, this.f35603a);
            return list;
        }
    }

    /* loaded from: classes2.dex */
    static final class MaxRequestSubscription implements Consumer<Subscription> {
        /* renamed from: a */
        public void accept(Subscription subscription) throws Exception {
            subscription.mo287c(Long.MAX_VALUE);
        }
    }

    /* loaded from: classes2.dex */
    enum NaturalComparator implements Comparator<Object> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* loaded from: classes2.dex */
    static final class NaturalObjectComparator implements Comparator<Object> {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* loaded from: classes2.dex */
    static final class NotificationOnComplete<T> implements Action {

        /* renamed from: a */
        public final Consumer<? super Notification<T>> f35606a;

        @Override // io.reactivex.functions.Action
        public void run() throws Exception {
            this.f35606a.accept(Notification.m5722a());
        }
    }

    /* loaded from: classes2.dex */
    static final class NotificationOnError<T> implements Consumer<Throwable> {

        /* renamed from: a */
        public final Consumer<? super Notification<T>> f35607a;

        /* renamed from: a */
        public void accept(Throwable th) throws Exception {
            this.f35607a.accept(Notification.m5720a(th));
        }
    }

    /* loaded from: classes2.dex */
    static final class NotificationOnNext<T> implements Consumer<T> {

        /* renamed from: a */
        public final Consumer<? super Notification<T>> f35608a;

        @Override // io.reactivex.functions.Consumer
        public void accept(T t) throws Exception {
            this.f35608a.accept(Notification.m5721a(t));
        }
    }

    /* loaded from: classes2.dex */
    static final class NullCallable implements Callable<Object> {
        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    /* loaded from: classes2.dex */
    static final class OnErrorMissingConsumer implements Consumer<Throwable> {
        /* renamed from: a */
        public void accept(Throwable th) {
            RxJavaPlugins.m4582b(new OnErrorNotImplementedException(th));
        }
    }

    /* loaded from: classes2.dex */
    static final class TimestampFunction<T> implements Function<T, Timed<T>> {

        /* renamed from: a */
        public final TimeUnit f35609a;

        /* renamed from: b */
        public final Scheduler f35610b;

        @Override // io.reactivex.functions.Function
        public Timed<T> apply(T t) throws Exception {
            return new Timed<>(t, this.f35610b.mo4527a(this.f35609a), this.f35609a);
        }
    }

    /* loaded from: classes2.dex */
    static final class ToMapKeySelector<K, T> implements BiConsumer<Map<K, T>, T> {

        /* renamed from: a */
        public final Function<? super T, ? extends K> f35611a;

        /* renamed from: a */
        public void accept(Map<K, T> map, T t) throws Exception {
            map.put(this.f35611a.apply(t), t);
        }
    }

    /* loaded from: classes2.dex */
    static final class ToMapKeyValueSelector<K, V, T> implements BiConsumer<Map<K, V>, T> {

        /* renamed from: a */
        public final Function<? super T, ? extends V> f35612a;

        /* renamed from: b */
        public final Function<? super T, ? extends K> f35613b;

        /* renamed from: a */
        public void accept(Map<K, V> map, T t) throws Exception {
            map.put(this.f35613b.apply(t), this.f35612a.apply(t));
        }
    }

    /* loaded from: classes2.dex */
    static final class ToMultimapKeyValueSelector<K, V, T> implements BiConsumer<Map<K, Collection<V>>, T> {

        /* renamed from: a */
        public final Function<? super K, ? extends Collection<? super V>> f35614a;

        /* renamed from: b */
        public final Function<? super T, ? extends V> f35615b;

        /* renamed from: c */
        public final Function<? super T, ? extends K> f35616c;

        /* renamed from: a */
        public void accept(Map<K, Collection<V>> map, T t) throws Exception {
            K apply = this.f35616c.apply(t);
            Collection<? super V> collection = map.get(apply);
            if (collection == null) {
                collection = this.f35614a.apply(apply);
                map.put(apply, collection);
            }
            collection.add(this.f35615b.apply(t));
        }
    }

    /* loaded from: classes2.dex */
    static final class TruePredicate implements Predicate<Object> {
        @Override // io.reactivex.functions.Predicate
        public boolean test(Object obj) {
            return true;
        }
    }

    public Functions() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static <T1, T2, R> Function<Object[], R> m5597a(BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
        ObjectHelper.m5573a(biFunction, "f is null");
        return new Array2Func(biFunction);
    }

    /* renamed from: b */
    public static <T, U> Function<T, U> m5595b(U u) {
        return new JustValue(u);
    }

    /* renamed from: a */
    public static <T> Consumer<T> m5598a() {
        return (Consumer<T>) f35575d;
    }

    /* renamed from: a */
    public static <T> Callable<T> m5596a(T t) {
        return new JustValue(t);
    }
}
