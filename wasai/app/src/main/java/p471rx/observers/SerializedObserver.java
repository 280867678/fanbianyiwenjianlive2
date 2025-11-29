package p471rx.observers;

import p471rx.Observer;
import p471rx.exceptions.Exceptions;
import p471rx.internal.operators.NotificationLite;

/* renamed from: rx.observers.SerializedObserver */
/* loaded from: classes2.dex */
public class SerializedObserver<T> implements Observer<T> {
    private final Observer<? super T> actual;
    private boolean emitting;
    private FastList queue;
    private volatile boolean terminated;

    /* renamed from: rx.observers.SerializedObserver$FastList */
    /* loaded from: classes2.dex */
    static final class FastList {
        Object[] array;
        int size;

        FastList() {
        }

        public void add(Object obj) {
            int i = this.size;
            Object[] objArr = this.array;
            if (objArr == null) {
                objArr = new Object[16];
                this.array = objArr;
            } else if (i == objArr.length) {
                Object[] objArr2 = new Object[(i >> 2) + i];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                this.array = objArr2;
                objArr = objArr2;
            }
            objArr[i] = obj;
            this.size = i + 1;
        }
    }

    public SerializedObserver(Observer<? super T> observer) {
        this.actual = observer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x002d, code lost:
        continue;
     */
    @Override // p471rx.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onNext(T r7) {
        /*
            r6 = this;
            boolean r0 = r6.terminated
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            monitor-enter(r6)
            boolean r0 = r6.terminated     // Catch: all -> 0x006f
            if (r0 == 0) goto L_0x000c
            monitor-exit(r6)     // Catch: all -> 0x006f
            return
        L_0x000c:
            boolean r0 = r6.emitting     // Catch: all -> 0x006f
            if (r0 == 0) goto L_0x0024
            rx.observers.SerializedObserver$FastList r0 = r6.queue     // Catch: all -> 0x006f
            if (r0 != 0) goto L_0x001b
            rx.observers.SerializedObserver$FastList r0 = new rx.observers.SerializedObserver$FastList     // Catch: all -> 0x006f
            r0.<init>()     // Catch: all -> 0x006f
            r6.queue = r0     // Catch: all -> 0x006f
        L_0x001b:
            java.lang.Object r7 = p471rx.internal.operators.NotificationLite.next(r7)     // Catch: all -> 0x006f
            r0.add(r7)     // Catch: all -> 0x006f
            monitor-exit(r6)     // Catch: all -> 0x006f
            return
        L_0x0024:
            r0 = 1
            r6.emitting = r0     // Catch: all -> 0x006f
            monitor-exit(r6)     // Catch: all -> 0x006f
            rx.Observer<? super T> r1 = r6.actual     // Catch: Throwable -> 0x0066
            r1.onNext(r7)     // Catch: Throwable -> 0x0066
        L_0x002d:
            monitor-enter(r6)
            rx.observers.SerializedObserver$FastList r1 = r6.queue     // Catch: all -> 0x0063
            r2 = 0
            if (r1 != 0) goto L_0x0037
            r6.emitting = r2     // Catch: all -> 0x0063
            monitor-exit(r6)     // Catch: all -> 0x0063
            return
        L_0x0037:
            r3 = 0
            r6.queue = r3     // Catch: all -> 0x0063
            monitor-exit(r6)     // Catch: all -> 0x0063
            java.lang.Object[] r1 = r1.array
            int r3 = r1.length
        L_0x003e:
            if (r2 >= r3) goto L_0x002d
            r4 = r1[r2]
            if (r4 != 0) goto L_0x0045
            goto L_0x002d
        L_0x0045:
            rx.Observer<? super T> r5 = r6.actual     // Catch: Throwable -> 0x0053
            boolean r4 = p471rx.internal.operators.NotificationLite.accept(r5, r4)     // Catch: Throwable -> 0x0053
            if (r4 == 0) goto L_0x0050
            r6.terminated = r0     // Catch: Throwable -> 0x0053
            return
        L_0x0050:
            int r2 = r2 + 1
            goto L_0x003e
        L_0x0053:
            r1 = move-exception
            r6.terminated = r0
            p471rx.exceptions.Exceptions.throwIfFatal(r1)
            rx.Observer<? super T> r0 = r6.actual
            java.lang.Throwable r7 = p471rx.exceptions.OnErrorThrowable.addValueAsLastCause(r1, r7)
            r0.onError(r7)
            return
        L_0x0063:
            r7 = move-exception
            monitor-exit(r6)     // Catch: all -> 0x0063
            throw r7
        L_0x0066:
            r1 = move-exception
            r6.terminated = r0
            rx.Observer<? super T> r0 = r6.actual
            p471rx.exceptions.Exceptions.throwOrReport(r1, r0, r7)
            return
        L_0x006f:
            r7 = move-exception
            monitor-exit(r6)     // Catch: all -> 0x006f
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p471rx.observers.SerializedObserver.onNext(java.lang.Object):void");
    }

    @Override // p471rx.Observer
    public void onError(Throwable th) {
        Exceptions.throwIfFatal(th);
        if (!this.terminated) {
            synchronized (this) {
                if (!this.terminated) {
                    this.terminated = true;
                    if (this.emitting) {
                        FastList fastList = this.queue;
                        if (fastList == null) {
                            fastList = new FastList();
                            this.queue = fastList;
                        }
                        fastList.add(NotificationLite.error(th));
                        return;
                    }
                    this.emitting = true;
                    this.actual.onError(th);
                }
            }
        }
    }

    @Override // p471rx.Observer
    public void onCompleted() {
        if (!this.terminated) {
            synchronized (this) {
                if (!this.terminated) {
                    this.terminated = true;
                    if (this.emitting) {
                        FastList fastList = this.queue;
                        if (fastList == null) {
                            fastList = new FastList();
                            this.queue = fastList;
                        }
                        fastList.add(NotificationLite.completed());
                        return;
                    }
                    this.emitting = true;
                    this.actual.onCompleted();
                }
            }
        }
    }
}
