package rxc.observers;

import rxc.Observer;
import rxc.exceptions.Exceptions;
import rxc.internal.operators.NotificationLite;

/* loaded from: classes6.dex */
public class SerializedObserver<T> implements Observer<T> {
    private final Observer<? super T> actual;
    private boolean emitting;

    /* renamed from: nl */
    private final NotificationLite<T> f67647nl = NotificationLite.instance();
    private FastList queue;
    private volatile boolean terminated;

    /* loaded from: classes6.dex */
    final class FastList {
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

    /* JADX WARN: Code restructure failed: missing block: B:61:0x002f, code lost:
        continue;
     */
    @Override // rxc.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onNext(T r8) {
        /*
            r7 = this;
            boolean r0 = r7.terminated
            if (r0 == 0) goto L5
            return
        L5:
            monitor-enter(r7)
            boolean r0 = r7.terminated     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto Lc
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L73
            return
        Lc:
            boolean r0 = r7.emitting     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L26
            rxc.observers.SerializedObserver$FastList r0 = r7.queue     // Catch: java.lang.Throwable -> L73
            if (r0 != 0) goto L1b
            rxc.observers.SerializedObserver$FastList r0 = new rxc.observers.SerializedObserver$FastList     // Catch: java.lang.Throwable -> L73
            r0.<init>()     // Catch: java.lang.Throwable -> L73
            r7.queue = r0     // Catch: java.lang.Throwable -> L73
        L1b:
            rxc.internal.operators.NotificationLite<T> r1 = r7.f67647nl     // Catch: java.lang.Throwable -> L73
            java.lang.Object r8 = r1.next(r8)     // Catch: java.lang.Throwable -> L73
            r0.add(r8)     // Catch: java.lang.Throwable -> L73
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L73
            return
        L26:
            r0 = 1
            r7.emitting = r0     // Catch: java.lang.Throwable -> L73
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L73
            rxc.Observer<? super T> r1 = r7.actual     // Catch: java.lang.Throwable -> L6a
            r1.onNext(r8)     // Catch: java.lang.Throwable -> L6a
        L2f:
            monitor-enter(r7)
            rxc.observers.SerializedObserver$FastList r1 = r7.queue     // Catch: java.lang.Throwable -> L67
            r2 = 0
            if (r1 != 0) goto L39
            r7.emitting = r2     // Catch: java.lang.Throwable -> L67
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L67
            return
        L39:
            r3 = 0
            r7.queue = r3     // Catch: java.lang.Throwable -> L67
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L67
            java.lang.Object[] r1 = r1.array
            int r3 = r1.length
        L40:
            if (r2 >= r3) goto L2f
            r4 = r1[r2]
            if (r4 != 0) goto L47
            goto L2f
        L47:
            rxc.internal.operators.NotificationLite<T> r5 = r7.f67647nl     // Catch: java.lang.Throwable -> L57
            rxc.Observer<? super T> r6 = r7.actual     // Catch: java.lang.Throwable -> L57
            boolean r4 = r5.accept(r6, r4)     // Catch: java.lang.Throwable -> L57
            if (r4 == 0) goto L54
            r7.terminated = r0     // Catch: java.lang.Throwable -> L57
            return
        L54:
            int r2 = r2 + 1
            goto L40
        L57:
            r1 = move-exception
            r7.terminated = r0
            rxc.exceptions.Exceptions.throwIfFatal(r1)
            rxc.Observer<? super T> r0 = r7.actual
            java.lang.Throwable r8 = rxc.exceptions.OnErrorThrowable.addValueAsLastCause(r1, r8)
            r0.onError(r8)
            return
        L67:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L67
            throw r8
        L6a:
            r1 = move-exception
            r7.terminated = r0
            rxc.Observer<? super T> r0 = r7.actual
            rxc.exceptions.Exceptions.throwOrReport(r1, r0, r8)
            return
        L73:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L73
            throw r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rxc.observers.SerializedObserver.onNext(java.lang.Object):void");
    }

    @Override // rxc.Observer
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
                        fastList.add(this.f67647nl.error(th));
                        return;
                    }
                    this.emitting = true;
                    this.actual.onError(th);
                }
            }
        }
    }

    @Override // rxc.Observer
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
                        fastList.add(this.f67647nl.completed());
                        return;
                    }
                    this.emitting = true;
                    this.actual.onCompleted();
                }
            }
        }
    }
}
