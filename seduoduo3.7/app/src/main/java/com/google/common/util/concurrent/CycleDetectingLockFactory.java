package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.MapMaker;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;
import java.util.logging.Logger;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public class CycleDetectingLockFactory {

    /* renamed from: a */
    public static final ConcurrentMap<Class<? extends Enum>, Map<? extends Enum, LockGraphNode>> f26506a = new MapMaker().m18175g().m18176f();

    /* renamed from: b */
    public static final Logger f26507b = Logger.getLogger(CycleDetectingLockFactory.class.getName());

    /* renamed from: c */
    public static final ThreadLocal<ArrayList<LockGraphNode>> f26508c = new ThreadLocal<ArrayList<LockGraphNode>>() { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.1
        @Override // java.lang.ThreadLocal
        public ArrayList<LockGraphNode> initialValue() {
            return Lists.m18193b(3);
        }
    };

    /* renamed from: d */
    public final Policy f26509d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public interface CycleDetectingLock {
        /* renamed from: b */
        LockGraphNode mo16825b();

        /* renamed from: c */
        boolean mo16824c();
    }

    /* loaded from: classes2.dex */
    final class CycleDetectingReentrantReadWriteLock extends ReentrantReadWriteLock implements CycleDetectingLock {

        /* renamed from: a */
        public final CycleDetectingReentrantReadLock f26512a;

        /* renamed from: b */
        public final CycleDetectingReentrantWriteLock f26513b;

        /* renamed from: c */
        public final LockGraphNode f26514c;

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock
        /* renamed from: b */
        public LockGraphNode mo16825b() {
            return this.f26514c;
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock
        /* renamed from: c */
        public boolean mo16824c() {
            return isWriteLockedByCurrentThread() || getReadHoldCount() > 0;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public ReentrantReadWriteLock.ReadLock readLock() {
            return this.f26512a;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public ReentrantReadWriteLock.WriteLock writeLock() {
            return this.f26513b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class ExampleStackTrace extends IllegalStateException {

        /* renamed from: a */
        public static final StackTraceElement[] f26516a = new StackTraceElement[0];

        /* renamed from: b */
        public static final ImmutableSet<String> f26517b = ImmutableSet.m18365a(CycleDetectingLockFactory.class.getName(), ExampleStackTrace.class.getName(), LockGraphNode.class.getName());

        public ExampleStackTrace(LockGraphNode lockGraphNode, LockGraphNode lockGraphNode2) {
            super(lockGraphNode.m16823a() + " -> " + lockGraphNode2.m16823a());
            StackTraceElement[] stackTrace = getStackTrace();
            int length = stackTrace.length;
            for (int i = 0; i < length; i++) {
                if (WithExplicitOrdering.class.getName().equals(stackTrace[i].getClassName())) {
                    setStackTrace(f26516a);
                    return;
                } else if (!f26517b.contains(stackTrace[i].getClassName())) {
                    setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i, length));
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class LockGraphNode {

        /* renamed from: a */
        public final Map<LockGraphNode, ExampleStackTrace> f26518a;

        /* renamed from: b */
        public final Map<LockGraphNode, PotentialDeadlockException> f26519b;

        /* renamed from: c */
        public final String f26520c;

        /* renamed from: a */
        public String m16823a() {
            return this.f26520c;
        }

        /* renamed from: a */
        public void m16820a(Policy policy, List<LockGraphNode> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                m16821a(policy, list.get(i));
            }
        }

        /* renamed from: a */
        public void m16821a(Policy policy, LockGraphNode lockGraphNode) {
            Preconditions.m19016b(this != lockGraphNode, "Attempted to acquire multiple locks with the same rank %s", lockGraphNode.m16823a());
            if (!this.f26518a.containsKey(lockGraphNode)) {
                PotentialDeadlockException potentialDeadlockException = this.f26519b.get(lockGraphNode);
                if (potentialDeadlockException != null) {
                    policy.mo16819a(new PotentialDeadlockException(lockGraphNode, this, potentialDeadlockException.m16818b()));
                    return;
                }
                ExampleStackTrace a = lockGraphNode.m16822a(this, Sets.m17737c());
                if (a == null) {
                    this.f26518a.put(lockGraphNode, new ExampleStackTrace(lockGraphNode, this));
                    return;
                }
                PotentialDeadlockException potentialDeadlockException2 = new PotentialDeadlockException(lockGraphNode, this, a);
                this.f26519b.put(lockGraphNode, potentialDeadlockException2);
                policy.mo16819a(potentialDeadlockException2);
            }
        }

        /* renamed from: a */
        public final ExampleStackTrace m16822a(LockGraphNode lockGraphNode, Set<LockGraphNode> set) {
            if (!set.add(this)) {
                return null;
            }
            ExampleStackTrace exampleStackTrace = this.f26518a.get(lockGraphNode);
            if (exampleStackTrace != null) {
                return exampleStackTrace;
            }
            for (Map.Entry<LockGraphNode, ExampleStackTrace> entry : this.f26518a.entrySet()) {
                LockGraphNode key = entry.getKey();
                ExampleStackTrace a = key.m16822a(lockGraphNode, set);
                if (a != null) {
                    ExampleStackTrace exampleStackTrace2 = new ExampleStackTrace(key, this);
                    exampleStackTrace2.setStackTrace(entry.getValue().getStackTrace());
                    exampleStackTrace2.initCause(a);
                    return exampleStackTrace2;
                }
            }
            return null;
        }
    }

    @Beta
    /* loaded from: classes2.dex */
    public enum Policies implements Policy {
        THROW { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.1
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policy
            /* renamed from: a */
            public void mo16819a(PotentialDeadlockException potentialDeadlockException) {
                throw potentialDeadlockException;
            }
        },
        WARN { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.2
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policy
            /* renamed from: a */
            public void mo16819a(PotentialDeadlockException potentialDeadlockException) {
                CycleDetectingLockFactory.f26507b.log(Level.SEVERE, "Detected potential deadlock", (Throwable) potentialDeadlockException);
            }
        },
        DISABLED { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.3
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policy
            /* renamed from: a */
            public void mo16819a(PotentialDeadlockException potentialDeadlockException) {
            }
        }
    }

    @Beta
    /* loaded from: classes2.dex */
    public interface Policy {
        /* renamed from: a */
        void mo16819a(PotentialDeadlockException potentialDeadlockException);
    }

    @Beta
    /* loaded from: classes2.dex */
    public static final class PotentialDeadlockException extends ExampleStackTrace {

        /* renamed from: c */
        public final ExampleStackTrace f26525c;

        /* renamed from: b */
        public ExampleStackTrace m16818b() {
            return this.f26525c;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            StringBuilder sb = new StringBuilder(super.getMessage());
            for (Throwable th = this.f26525c; th != null; th = th.getCause()) {
                sb.append(", ");
                sb.append(th.getMessage());
            }
            return sb.toString();
        }

        public PotentialDeadlockException(LockGraphNode lockGraphNode, LockGraphNode lockGraphNode2, ExampleStackTrace exampleStackTrace) {
            super(lockGraphNode, lockGraphNode2);
            this.f26525c = exampleStackTrace;
            initCause(exampleStackTrace);
        }
    }

    @Beta
    /* loaded from: classes2.dex */
    public static final class WithExplicitOrdering<E extends Enum<E>> extends CycleDetectingLockFactory {
    }

    /* renamed from: c */
    public static void m16826c(CycleDetectingLock cycleDetectingLock) {
        if (!cycleDetectingLock.mo16824c()) {
            ArrayList<LockGraphNode> arrayList = f26508c.get();
            LockGraphNode b = cycleDetectingLock.mo16825b();
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (arrayList.get(size) == b) {
                    arrayList.remove(size);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m16829a(CycleDetectingLock cycleDetectingLock) {
        if (!cycleDetectingLock.mo16824c()) {
            ArrayList<LockGraphNode> arrayList = f26508c.get();
            LockGraphNode b = cycleDetectingLock.mo16825b();
            b.m16820a(this.f26509d, arrayList);
            arrayList.add(b);
        }
    }

    /* loaded from: classes2.dex */
    final class CycleDetectingReentrantLock extends ReentrantLock implements CycleDetectingLock {

        /* renamed from: a */
        public final LockGraphNode f26510a;
        public final /* synthetic */ CycleDetectingLockFactory this$0;

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock
        /* renamed from: b */
        public LockGraphNode mo16825b() {
            return this.f26510a;
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.CycleDetectingLock
        /* renamed from: c */
        public boolean mo16824c() {
            return isHeldByCurrentThread();
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lock() {
            this.this$0.m16829a(this);
            try {
                super.lock();
            } finally {
                CycleDetectingLockFactory.m16826c(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            this.this$0.m16829a(this);
            try {
                super.lockInterruptibly();
            } finally {
                CycleDetectingLockFactory.m16826c(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            this.this$0.m16829a(this);
            try {
                return super.tryLock();
            } finally {
                CycleDetectingLockFactory.m16826c(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                CycleDetectingLockFactory.m16826c(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long j, TimeUnit timeUnit) throws InterruptedException {
            this.this$0.m16829a(this);
            try {
                return super.tryLock(j, timeUnit);
            } finally {
                CycleDetectingLockFactory.m16826c(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class CycleDetectingReentrantReadLock extends ReentrantReadWriteLock.ReadLock {

        /* renamed from: a */
        public final CycleDetectingReentrantReadWriteLock f26511a;
        public final /* synthetic */ CycleDetectingLockFactory this$0;

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lock() {
            this.this$0.m16829a(this.f26511a);
            try {
                super.lock();
            } finally {
                CycleDetectingLockFactory.m16826c(this.f26511a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            this.this$0.m16829a(this.f26511a);
            try {
                super.lockInterruptibly();
            } finally {
                CycleDetectingLockFactory.m16826c(this.f26511a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            this.this$0.m16829a(this.f26511a);
            try {
                return super.tryLock();
            } finally {
                CycleDetectingLockFactory.m16826c(this.f26511a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                CycleDetectingLockFactory.m16826c(this.f26511a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long j, TimeUnit timeUnit) throws InterruptedException {
            this.this$0.m16829a(this.f26511a);
            try {
                return super.tryLock(j, timeUnit);
            } finally {
                CycleDetectingLockFactory.m16826c(this.f26511a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class CycleDetectingReentrantWriteLock extends ReentrantReadWriteLock.WriteLock {

        /* renamed from: a */
        public final CycleDetectingReentrantReadWriteLock f26515a;
        public final /* synthetic */ CycleDetectingLockFactory this$0;

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lock() {
            this.this$0.m16829a(this.f26515a);
            try {
                super.lock();
            } finally {
                CycleDetectingLockFactory.m16826c(this.f26515a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            this.this$0.m16829a(this.f26515a);
            try {
                super.lockInterruptibly();
            } finally {
                CycleDetectingLockFactory.m16826c(this.f26515a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            this.this$0.m16829a(this.f26515a);
            try {
                return super.tryLock();
            } finally {
                CycleDetectingLockFactory.m16826c(this.f26515a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                CycleDetectingLockFactory.m16826c(this.f26515a);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long j, TimeUnit timeUnit) throws InterruptedException {
            this.this$0.m16829a(this.f26515a);
            try {
                return super.tryLock(j, timeUnit);
            } finally {
                CycleDetectingLockFactory.m16826c(this.f26515a);
            }
        }
    }
}
