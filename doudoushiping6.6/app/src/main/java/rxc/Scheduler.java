package rxc;

import java.util.concurrent.TimeUnit;
import rxc.annotations.Experimental;
import rxc.functions.Action0;
import rxc.functions.Func1;
import rxc.internal.operators.CryptoBox;
import rxc.internal.schedulers.SchedulerWhen;
import rxc.internal.subscriptions.SequentialSubscription;

/* loaded from: classes6.dex */
public abstract class Scheduler {
    static final long CLOCK_DRIFT_TOLERANCE_NANOS = TimeUnit.MINUTES.toNanos(Long.getLong(CryptoBox.decrypt("57967C049A2BEAB72FE9082E66B4E855C8D8688180219E7CE000ADD6771A4FE1"), 15).longValue());

    public abstract Worker createWorker();

    /* loaded from: classes6.dex */
    public abstract class Worker implements Subscription {
        public abstract Subscription schedule(Action0 action0);

        public abstract Subscription schedule(Action0 action0, long j, TimeUnit timeUnit);

        public Subscription schedulePeriodically(final Action0 action0, long j, long j2, TimeUnit timeUnit) {
            final long nanos = timeUnit.toNanos(j2);
            final long nanos2 = TimeUnit.MILLISECONDS.toNanos(now());
            final long nanos3 = nanos2 + timeUnit.toNanos(j);
            SequentialSubscription sequentialSubscription = new SequentialSubscription();
            final SequentialSubscription sequentialSubscription2 = new SequentialSubscription(sequentialSubscription);
            sequentialSubscription.replace(schedule(new Action0() { // from class: rxc.Scheduler.Worker.1
                long count;
                long lastNowNanos;
                long startInNanos;

                {
                    this.lastNowNanos = nanos2;
                    this.startInNanos = nanos3;
                }

                @Override // rxc.functions.Action0
                public void call() {
                    long j3;
                    action0.call();
                    if (!sequentialSubscription2.isUnsubscribed()) {
                        long nanos4 = TimeUnit.MILLISECONDS.toNanos(Worker.this.now());
                        long j4 = this.lastNowNanos;
                        if (Scheduler.CLOCK_DRIFT_TOLERANCE_NANOS + nanos4 < j4 || nanos4 >= j4 + nanos + Scheduler.CLOCK_DRIFT_TOLERANCE_NANOS) {
                            long j5 = nanos;
                            long j6 = nanos4 + j5;
                            long j7 = this.count + 1;
                            this.count = j7;
                            this.startInNanos = j6 - (j5 * j7);
                            j3 = j6;
                        } else {
                            long j8 = this.startInNanos;
                            long j9 = this.count + 1;
                            this.count = j9;
                            j3 = j8 + (j9 * nanos);
                        }
                        this.lastNowNanos = nanos4;
                        sequentialSubscription2.replace(Worker.this.schedule(this, j3 - nanos4, TimeUnit.NANOSECONDS));
                    }
                }
            }, j, timeUnit));
            return sequentialSubscription2;
        }

        public long now() {
            return System.currentTimeMillis();
        }
    }

    public long now() {
        return System.currentTimeMillis();
    }

    @Experimental
    public <S extends Scheduler & Subscription> S when(Func1<Observable<Observable<Completable>>, Completable> func1) {
        return new SchedulerWhen(func1, this);
    }
}
