package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Supplier;
import java.lang.ref.WeakReference;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class Striped<L> {

    /* renamed from: a */
    public static final Supplier<ReadWriteLock> f26672a = new Supplier<ReadWriteLock>() { // from class: com.google.common.util.concurrent.Striped.5
        @Override // com.google.common.base.Supplier
        public ReadWriteLock get() {
            return new ReentrantReadWriteLock();
        }
    };

    /* renamed from: b */
    public static final Supplier<ReadWriteLock> f26673b = new Supplier<ReadWriteLock>() { // from class: com.google.common.util.concurrent.Striped.6
        @Override // com.google.common.base.Supplier
        public ReadWriteLock get() {
            return new WeakSafeReadWriteLock();
        }
    };

    /* renamed from: com.google.common.util.concurrent.Striped$1 */
    /* loaded from: classes2.dex */
    public final class C39431 implements Supplier<Lock> {
        @Override // com.google.common.base.Supplier
        public Lock get() {
            return new PaddedLock();
        }
    }

    /* renamed from: com.google.common.util.concurrent.Striped$2 */
    /* loaded from: classes2.dex */
    public final class C39442 implements Supplier<Lock> {
        @Override // com.google.common.base.Supplier
        public Lock get() {
            return new ReentrantLock(false);
        }
    }

    /* renamed from: com.google.common.util.concurrent.Striped$3 */
    /* loaded from: classes2.dex */
    public final class C39453 implements Supplier<Semaphore> {

        /* renamed from: a */
        public final /* synthetic */ int f26674a;

        @Override // com.google.common.base.Supplier
        public Semaphore get() {
            return new PaddedSemaphore(this.f26674a);
        }
    }

    /* renamed from: com.google.common.util.concurrent.Striped$4 */
    /* loaded from: classes2.dex */
    public final class C39464 implements Supplier<Semaphore> {

        /* renamed from: a */
        public final /* synthetic */ int f26675a;

        @Override // com.google.common.base.Supplier
        public Semaphore get() {
            return new Semaphore(this.f26675a, false);
        }
    }

    /* loaded from: classes2.dex */
    private static class CompactStriped<L> extends PowerOfTwoStriped<L> {
    }

    @VisibleForTesting
    /* loaded from: classes2.dex */
    static class LargeLazyStriped<L> extends PowerOfTwoStriped<L> {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class PaddedLock extends ReentrantLock {
        public PaddedLock() {
            super(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class PaddedSemaphore extends Semaphore {
        public PaddedSemaphore(int i) {
            super(i, false);
        }
    }

    /* loaded from: classes2.dex */
    private static abstract class PowerOfTwoStriped<L> extends Striped<L> {
    }

    @VisibleForTesting
    /* loaded from: classes2.dex */
    static class SmallLazyStriped<L> extends PowerOfTwoStriped<L> {

        /* loaded from: classes2.dex */
        private static final class ArrayReference<L> extends WeakReference<L> {
        }
    }

    /* loaded from: classes2.dex */
    private static final class WeakSafeCondition extends ForwardingCondition {

        /* renamed from: a */
        public final Condition f26676a;

        /* renamed from: b */
        public final WeakSafeReadWriteLock f26677b;

        public WeakSafeCondition(Condition condition, WeakSafeReadWriteLock weakSafeReadWriteLock) {
            this.f26676a = condition;
            this.f26677b = weakSafeReadWriteLock;
        }

        @Override // com.google.common.util.concurrent.ForwardingCondition
        /* renamed from: a */
        public Condition mo16724a() {
            return this.f26676a;
        }
    }

    /* loaded from: classes2.dex */
    private static final class WeakSafeLock extends ForwardingLock {

        /* renamed from: a */
        public final Lock f26678a;

        /* renamed from: b */
        public final WeakSafeReadWriteLock f26679b;

        public WeakSafeLock(Lock lock, WeakSafeReadWriteLock weakSafeReadWriteLock) {
            this.f26678a = lock;
            this.f26679b = weakSafeReadWriteLock;
        }

        @Override // com.google.common.util.concurrent.ForwardingLock
        /* renamed from: a */
        public Lock mo16723a() {
            return this.f26678a;
        }

        @Override // com.google.common.util.concurrent.ForwardingLock, java.util.concurrent.locks.Lock
        public Condition newCondition() {
            return new WeakSafeCondition(this.f26678a.newCondition(), this.f26679b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class WeakSafeReadWriteLock implements ReadWriteLock {

        /* renamed from: a */
        public final ReadWriteLock f26680a = new ReentrantReadWriteLock();

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock readLock() {
            return new WeakSafeLock(this.f26680a.readLock(), this);
        }

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock writeLock() {
            return new WeakSafeLock(this.f26680a.writeLock(), this);
        }
    }
}
