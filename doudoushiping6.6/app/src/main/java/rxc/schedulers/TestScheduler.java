package rxc.schedulers;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import rxc.Scheduler;
import rxc.Subscription;
import rxc.functions.Action0;
import rxc.internal.operators.CryptoBox;
import rxc.subscriptions.BooleanSubscription;
import rxc.subscriptions.Subscriptions;

/* loaded from: classes6.dex */
public class TestScheduler extends Scheduler {
    static long counter;
    final Queue<TimedAction> queue = new PriorityQueue(11, new CompareActionsByTime());
    long time;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class TimedAction {
        final Action0 action;
        private final long count;
        final Scheduler.Worker scheduler;
        final long time;

        TimedAction(Scheduler.Worker worker, long j, Action0 action0) {
            long j2 = TestScheduler.counter;
            TestScheduler.counter = 1 + j2;
            this.count = j2;
            this.time = j;
            this.action = action0;
            this.scheduler = worker;
        }

        public String toString() {
            return String.format(CryptoBox.decrypt("94CBEBEED5DE7E7E269072702CB1DFFCB2C2435E22DDEC11E6AD48DC3D818E7C451EA72A8F7D178A"), Long.valueOf(this.time), this.action.toString());
        }
    }

    /* loaded from: classes6.dex */
    final class CompareActionsByTime implements Comparator<TimedAction> {
        CompareActionsByTime() {
        }

        public int compare(TimedAction timedAction, TimedAction timedAction2) {
            if (timedAction.time == timedAction2.time) {
                if (timedAction.count < timedAction2.count) {
                    return -1;
                }
                return timedAction.count > timedAction2.count ? 1 : 0;
            } else if (timedAction.time < timedAction2.time) {
                return -1;
            } else {
                return timedAction.time > timedAction2.time ? 1 : 0;
            }
        }
    }

    @Override // rxc.Scheduler
    public long now() {
        return TimeUnit.NANOSECONDS.toMillis(this.time);
    }

    public void advanceTimeBy(long j, TimeUnit timeUnit) {
        advanceTimeTo(this.time + timeUnit.toNanos(j), TimeUnit.NANOSECONDS);
    }

    public void advanceTimeTo(long j, TimeUnit timeUnit) {
        triggerActions(timeUnit.toNanos(j));
    }

    public void triggerActions() {
        triggerActions(this.time);
    }

    private void triggerActions(long j) {
        while (!this.queue.isEmpty()) {
            TimedAction peek = this.queue.peek();
            if (peek.time > j) {
                break;
            }
            this.time = peek.time == 0 ? this.time : peek.time;
            this.queue.remove();
            if (!peek.scheduler.isUnsubscribed()) {
                peek.action.call();
            }
        }
        this.time = j;
    }

    @Override // rxc.Scheduler
    public Scheduler.Worker createWorker() {
        return new InnerTestScheduler();
    }

    /* loaded from: classes6.dex */
    final class InnerTestScheduler extends Scheduler.Worker {

        /* renamed from: s */
        private final BooleanSubscription f67649s = new BooleanSubscription();

        InnerTestScheduler() {
        }

        @Override // rxc.Subscription
        public void unsubscribe() {
            this.f67649s.unsubscribe();
        }

        @Override // rxc.Subscription
        public boolean isUnsubscribed() {
            return this.f67649s.isUnsubscribed();
        }

        @Override // rxc.Scheduler.Worker
        public Subscription schedule(Action0 action0, long j, TimeUnit timeUnit) {
            final TimedAction timedAction = new TimedAction(this, TestScheduler.this.time + timeUnit.toNanos(j), action0);
            TestScheduler.this.queue.add(timedAction);
            return Subscriptions.create(new Action0() { // from class: rxc.schedulers.TestScheduler.InnerTestScheduler.1
                @Override // rxc.functions.Action0
                public void call() {
                    TestScheduler.this.queue.remove(timedAction);
                }
            });
        }

        @Override // rxc.Scheduler.Worker
        public Subscription schedule(Action0 action0) {
            final TimedAction timedAction = new TimedAction(this, 0L, action0);
            TestScheduler.this.queue.add(timedAction);
            return Subscriptions.create(new Action0() { // from class: rxc.schedulers.TestScheduler.InnerTestScheduler.2
                @Override // rxc.functions.Action0
                public void call() {
                    TestScheduler.this.queue.remove(timedAction);
                }
            });
        }

        @Override // rxc.Scheduler.Worker
        public long now() {
            return TestScheduler.this.now();
        }
    }
}
