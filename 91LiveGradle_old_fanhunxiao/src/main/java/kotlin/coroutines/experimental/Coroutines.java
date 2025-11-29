package kotlin.coroutines.experimental;

/* renamed from: kotlin.coroutines.experimental.Continuation */
public interface Coroutines<T> {
    CoroutineContext getContext();

    void resume(T t);

    void resumeWithException(Throwable th);
}
