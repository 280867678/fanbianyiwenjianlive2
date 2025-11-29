package io.rx_cache2;

import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ActionsList<T> {
    protected Observable<List<T>> cache;
    protected final Evict<T> evict;
    boolean startToEvict;

    public interface Func3<T> {
        boolean call(int i, int i2, T t);
    }

    public interface Func2 {
        boolean call(int i, int i2);
    }

    public interface Func1Count {
        boolean call(int i);
    }

    public interface Evict<T> {
        Observable<List<T>> call(Observable<List<T>> observable);
    }

    public interface Func1Element<T> {
        boolean call(T t);
    }

    public interface Replace<T> {
        T call(T t);
    }

    public ActionsList(Evict<T> evict, Observable<List<T>> observable) {
        this.evict = evict;
        this.cache = observable;
    }

    public static <T> ActionsList<T> with(Evict<T> evict, Observable<List<T>> observable) {
        return new ActionsList(evict, observable);
    }

    public ActionsList<T> add(Func2 func2, T t) {
        return addAll(func2, Arrays.asList(new Object[]{t}));
    }

    public ActionsList<T> addFirst(T t) {
        return addAll(new Func2() {
            public boolean call(int i, int i2) {
                return i == 0;
            }
        }, Arrays.asList(new Object[]{t}));
    }

    public ActionsList<T> addLast(T t) {
        return addAll(new Func2() {
            public boolean call(int i, int i2) {
                return i == i2;
            }
        }, Arrays.asList(new Object[]{t}));
    }

    public ActionsList<T> addAllFirst(List<T> list) {
        return addAll(new Func2() {
            public boolean call(int i, int i2) {
                return i == 0;
            }
        }, list);
    }

    public ActionsList<T> addAllLast(List<T> list) {
        return addAll(new Func2() {
            public boolean call(int i, int i2) {
                return i == i2;
            }
        }, list);
    }

    public ActionsList<T> addAll(final Func2 func2, final List<T> list) {
        this.cache = this.cache.map(new Function<List<T>, List<T>>() {
            public List<T> apply(List<T> list) throws Exception {
                int size = list.size();
                for (int i = 0; i <= size; i++) {
                    if (func2.call(i, size)) {
                        list.addAll(i, list);
                        break;
                    }
                }
                return list;
            }
        });
        return this;
    }

    public ActionsList<T> evictFirst() {
        return evict(new Func3<T>() {
            public boolean call(int i, int i2, T t) {
                return i == 0;
            }
        });
    }

    public ActionsList<T> evictFirstN(int i) {
        return evictFirstN(new Func1Count() {
            public boolean call(int i) {
                return true;
            }
        }, i);
    }

    public ActionsList<T> evictLast() {
        return evict(new Func3<T>() {
            public boolean call(int i, int i2, T t) {
                return i == i2 - 1;
            }
        });
    }

    public ActionsList<T> evictLastN(int i) {
        return evictLastN(new Func1Count() {
            public boolean call(int i) {
                return true;
            }
        }, i);
    }

    public ActionsList<T> evictFirst(final Func1Count func1Count) {
        return evict(new Func3<T>() {
            public boolean call(int i, int i2, T t) {
                return i == 0 && func1Count.call(i2) != 0;
            }
        });
    }

    public ActionsList<T> evictFirstN(final Func1Count func1Count, final int i) {
        return evictIterable(new Func3<T>() {
            public boolean call(int i, int i2, T t) {
                return i < i && func1Count.call(i2) != 0;
            }
        });
    }

    public ActionsList<T> evictLast(final Func1Count func1Count) {
        return evict(new Func3<T>() {
            public boolean call(int i, int i2, T t) {
                return i == i2 + -1 && func1Count.call(i2) != 0;
            }
        });
    }

    public ActionsList<T> evictLastN(final Func1Count func1Count, final int i) {
        this.startToEvict = false;
        return evictIterable(new Func3<T>() {
            public boolean call(int i, int i2, T t) {
                t = ActionsList.this;
                boolean z = true;
                if (!t.startToEvict) {
                    t.startToEvict = i2 - i == i;
                }
                if (ActionsList.this.startToEvict == null) {
                    return false;
                }
                if (i2 - i > i || func1Count.call(i2) == 0) {
                    z = false;
                }
                return z;
            }
        });
    }

    public ActionsList<T> evict(final Func1Element<T> func1Element) {
        return evict(new Func3<T>() {
            public boolean call(int i, int i2, T t) {
                return func1Element.call(t);
            }
        });
    }

    public ActionsList<T> evict(final Func3<T> func3) {
        this.cache = this.cache.map(new Function<List<T>, List<T>>() {
            public List<T> apply(List<T> list) throws Exception {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (func3.call(i, size, list.get(i))) {
                        list.remove(i);
                        break;
                    }
                }
                return list;
            }
        });
        return this;
    }

    public ActionsList<T> evictAll() {
        return evictIterable(new Func3<T>() {
            public boolean call(int i, int i2, T t) {
                return true;
            }
        });
    }

    public ActionsList<T> evictAllKeepingFirstN(final int i) {
        return evictIterable(new Func3<T>() {
            public boolean call(int i, int i2, T t) {
                return i >= i2 - (i2 - i);
            }
        });
    }

    public ActionsList<T> evictAllKeepingLastN(final int i) {
        return evictIterable(new Func3<T>() {
            public boolean call(int i, int i2, T t) {
                return i < i2 - i;
            }
        });
    }

    public ActionsList<T> evictIterable(final Func3<T> func3) {
        this.cache = this.cache.map(new Function<List<T>, List<T>>() {
            public List<T> apply(List<T> list) throws Exception {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (func3.call(i, size, list.get(i))) {
                        list.set(i, null);
                    }
                }
                list.removeAll(Collections.singleton(null));
                return list;
            }
        });
        return this;
    }

    public ActionsList<T> update(final Func1Element<T> func1Element, Replace<T> replace) {
        return update(new Func3<T>() {
            public boolean call(int i, int i2, T t) {
                return func1Element.call(t);
            }
        }, (Replace) replace);
    }

    public ActionsList<T> update(final Func3<T> func3, final Replace<T> replace) {
        this.cache = this.cache.map(new Function<List<T>, List<T>>() {
            public List<T> apply(List<T> list) throws Exception {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (func3.call(i, size, list.get(i))) {
                        list.set(i, replace.call(list.get(i)));
                        break;
                    }
                }
                return list;
            }
        });
        return this;
    }

    public ActionsList<T> updateIterable(final Func1Element<T> func1Element, Replace<T> replace) {
        return updateIterable(new Func3<T>() {
            public boolean call(int i, int i2, T t) {
                return func1Element.call(t);
            }
        }, (Replace) replace);
    }

    public ActionsList<T> updateIterable(final Func3<T> func3, final Replace<T> replace) {
        this.cache = this.cache.map(new Function<List<T>, List<T>>() {
            public List<T> apply(List<T> list) throws Exception {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (func3.call(i, size, list.get(i))) {
                        list.set(i, replace.call(list.get(i)));
                    }
                }
                return list;
            }
        });
        return this;
    }

    public Observable<List<T>> toObservable() {
        return this.evict.call(this.cache);
    }
}
