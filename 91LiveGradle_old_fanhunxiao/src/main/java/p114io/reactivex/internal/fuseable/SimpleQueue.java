package p114io.reactivex.internal.fuseable;

/* renamed from: io.reactivex.internal.fuseable.SimpleQueue */
public interface SimpleQueue<T> {
    void clear();

    boolean isEmpty();

    boolean offer(T t);

    T poll() throws Exception;
}
