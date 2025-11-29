package p471rx.internal.observers;

import java.util.List;
import java.util.concurrent.TimeUnit;
import p471rx.Producer;
import p471rx.Subscriber;
import p471rx.functions.Action0;
import p471rx.observers.AssertableSubscriber;
import p471rx.observers.TestSubscriber;

/* renamed from: rx.internal.observers.AssertableSubscriberObservable */
/* loaded from: classes2.dex */
public class AssertableSubscriberObservable<T> extends Subscriber<T> implements AssertableSubscriber<T> {

    /* renamed from: ts */
    private final TestSubscriber<T> f26422ts;

    public AssertableSubscriberObservable(TestSubscriber<T> testSubscriber) {
        this.f26422ts = testSubscriber;
    }

    public static <T> AssertableSubscriberObservable<T> create(long j) {
        TestSubscriber testSubscriber = new TestSubscriber(j);
        AssertableSubscriberObservable<T> assertableSubscriberObservable = new AssertableSubscriberObservable<>(testSubscriber);
        assertableSubscriberObservable.add(testSubscriber);
        return assertableSubscriberObservable;
    }

    @Override // p471rx.Subscriber, p471rx.observers.AssertableSubscriber
    public void onStart() {
        this.f26422ts.onStart();
    }

    @Override // p471rx.Observer
    public void onCompleted() {
        this.f26422ts.onCompleted();
    }

    @Override // p471rx.Subscriber, p471rx.observers.AssertableSubscriber
    public void setProducer(Producer producer) {
        this.f26422ts.setProducer(producer);
    }

    @Override // p471rx.observers.AssertableSubscriber
    public final int getCompletions() {
        return this.f26422ts.getCompletions();
    }

    @Override // p471rx.Observer
    public void onError(Throwable th) {
        this.f26422ts.onError(th);
    }

    @Override // p471rx.observers.AssertableSubscriber
    public List<Throwable> getOnErrorEvents() {
        return this.f26422ts.getOnErrorEvents();
    }

    @Override // p471rx.Observer
    public void onNext(T t) {
        this.f26422ts.onNext(t);
    }

    @Override // p471rx.observers.AssertableSubscriber
    public final int getValueCount() {
        return this.f26422ts.getValueCount();
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> requestMore(long j) {
        this.f26422ts.requestMore(j);
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public List<T> getOnNextEvents() {
        return this.f26422ts.getOnNextEvents();
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertReceivedOnNext(List<T> list) {
        this.f26422ts.assertReceivedOnNext(list);
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public final AssertableSubscriber<T> awaitValueCount(int i, long j, TimeUnit timeUnit) {
        if (this.f26422ts.awaitValueCount(i, j, timeUnit)) {
            return this;
        }
        throw new AssertionError("Did not receive enough values in time. Expected: " + i + ", Actual: " + this.f26422ts.getValueCount());
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertTerminalEvent() {
        this.f26422ts.assertTerminalEvent();
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertUnsubscribed() {
        this.f26422ts.assertUnsubscribed();
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertNoErrors() {
        this.f26422ts.assertNoErrors();
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> awaitTerminalEvent() {
        this.f26422ts.awaitTerminalEvent();
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> awaitTerminalEvent(long j, TimeUnit timeUnit) {
        this.f26422ts.awaitTerminalEvent(j, timeUnit);
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> awaitTerminalEventAndUnsubscribeOnTimeout(long j, TimeUnit timeUnit) {
        this.f26422ts.awaitTerminalEventAndUnsubscribeOnTimeout(j, timeUnit);
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public Thread getLastSeenThread() {
        return this.f26422ts.getLastSeenThread();
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertCompleted() {
        this.f26422ts.assertCompleted();
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertNotCompleted() {
        this.f26422ts.assertNotCompleted();
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertError(Class<? extends Throwable> cls) {
        this.f26422ts.assertError(cls);
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertError(Throwable th) {
        this.f26422ts.assertError(th);
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertNoTerminalEvent() {
        this.f26422ts.assertNoTerminalEvent();
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertNoValues() {
        this.f26422ts.assertNoValues();
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertValueCount(int i) {
        this.f26422ts.assertValueCount(i);
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertValues(T... tArr) {
        this.f26422ts.assertValues(tArr);
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertValue(T t) {
        this.f26422ts.assertValue(t);
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public final AssertableSubscriber<T> assertValuesAndClear(T t, T... tArr) {
        this.f26422ts.assertValuesAndClear(t, tArr);
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public final AssertableSubscriber<T> perform(Action0 action0) {
        action0.call();
        return this;
    }

    public String toString() {
        return this.f26422ts.toString();
    }

    @Override // p471rx.observers.AssertableSubscriber
    public final AssertableSubscriber<T> assertResult(T... tArr) {
        this.f26422ts.assertValues(tArr);
        this.f26422ts.assertNoErrors();
        this.f26422ts.assertCompleted();
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public final AssertableSubscriber<T> assertFailure(Class<? extends Throwable> cls, T... tArr) {
        this.f26422ts.assertValues(tArr);
        this.f26422ts.assertError(cls);
        this.f26422ts.assertNotCompleted();
        return this;
    }

    @Override // p471rx.observers.AssertableSubscriber
    public final AssertableSubscriber<T> assertFailureAndMessage(Class<? extends Throwable> cls, String str, T... tArr) {
        this.f26422ts.assertValues(tArr);
        this.f26422ts.assertError(cls);
        this.f26422ts.assertNotCompleted();
        String message = this.f26422ts.getOnErrorEvents().get(0).getMessage();
        if (message == str || (str != null && str.equals(message))) {
            return this;
        }
        throw new AssertionError("Error message differs. Expected: '" + str + "', Received: '" + message + "'");
    }
}
