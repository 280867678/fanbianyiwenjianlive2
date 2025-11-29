package p114io.reactivex.internal.util;

import org.reactivestreams.Subscription;
import p114io.reactivex.internal.fuseable.SimpleQueue;
import p114io.reactivex.internal.queue.SpscArrayQueue;
import p114io.reactivex.internal.queue.SpscLinkedArrayQueue;

/* renamed from: io.reactivex.internal.util.QueueDrainHelper */
public final class QueueDrainHelper {
    public static <T> SimpleQueue<T> createQueue(int i) {
        if (i < 0) {
            return new SpscLinkedArrayQueue(-i);
        }
        return new SpscArrayQueue(i);
    }

    public static void request(Subscription subscription, int i) {
        subscription.request(i < 0 ? Long.MAX_VALUE : (long) i);
    }
}
