package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuation$DefaultImpls;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.internal.AtomicOp;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OpDescriptor;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00112\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00110 :\u0006$%&'()B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000bJT\u0010\u0014\u001a\u00020\t\"\u0004\b\u0000\u0010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\"\u0010\u0013\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\bJ\u0019\u0010\u001a\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00018V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00018@@\u0000X\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001dR$\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00110 8V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl;", "", "locked", "<init>", "(Z)V", "", "owner", "holdsLock", "(Ljava/lang/Object;)Z", "", "lock", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lockSuspend", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/Function2;", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlin/coroutines/Continuation;", "block", "registerSelectClause2", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "tryLock", "unlock", "(Ljava/lang/Object;)V", "isLocked", "()Z", "isLockedEmptyQueueState$kotlinx_coroutines_core", "isLockedEmptyQueueState", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnLock", "()Lkotlinx/coroutines/selects/SelectClause2;", "onLock", "LockCont", "LockSelect", "LockWaiter", "LockedQueue", "TryLockDesc", "UnlockOp", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class MutexImpl implements Mutex, SelectClause2<Object, Mutex> {
    static final AtomicReferenceFieldUpdater _state$FU = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "_state");
    volatile Object _state;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\"\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H&J\u0006\u0010\t\u001a\u00020\u0007J\n\u0010\n\u001a\u0004\u0018\u00010\u0004H&R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/DisposableHandle;", "owner", "", "(Ljava/lang/Object;)V", "completeResumeLockWaiter", "", "token", "dispose", "tryResumeLockWaiter", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
    private static abstract class LockWaiter extends LockFreeLinkedListNode implements DisposableHandle {
        @Nullable
        @JvmField
        public final Object owner;

        public abstract void completeResumeLockWaiter(@NotNull Object obj);

        @Nullable
        public abstract Object tryResumeLockWaiter();

        public LockWaiter(@Nullable Object obj) {
            this.owner = obj;
        }

        public final void dispose() {
            remove();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockCont;", "Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "owner", "", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "completeResumeLockWaiter", "token", "toString", "", "tryResumeLockWaiter", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
    private static final class LockCont extends LockWaiter {
        @NotNull
        @JvmField
        public final CancellableContinuation<Unit> cont;

        public LockCont(@Nullable Object obj, @NotNull CancellableContinuation<? super Unit> cancellableContinuation) {
            super(obj);
            this.cont = cancellableContinuation;
        }

        @Nullable
        public Object tryResumeLockWaiter() {
            return CancellableContinuation$DefaultImpls.tryResume$default(this.cont, Unit.INSTANCE, null, 2, null);
        }

        public void completeResumeLockWaiter(@NotNull Object obj) {
            this.cont.completeResume(obj);
        }

        @NotNull
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("LockCont[");
            stringBuilder.append(this.owner);
            stringBuilder.append(", ");
            stringBuilder.append(this.cont);
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BL\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\nø\u0001\u0000¢\u0006\u0002\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0016R1\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\n8\u0006X\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0006X\u0004¢\u0006\u0002\n\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockSelect;", "R", "Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "owner", "", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Object;Lkotlinx/coroutines/sync/Mutex;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "completeResumeLockWaiter", "", "token", "toString", "", "tryResumeLockWaiter", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
    private static final class LockSelect<R> extends LockWaiter {
        @NotNull
        @JvmField
        public final Function2<Mutex, Continuation<? super R>, Object> block;
        @NotNull
        @JvmField
        public final Mutex mutex;
        @NotNull
        @JvmField
        public final SelectInstance<R> select;

        public LockSelect(@Nullable Object obj, @NotNull Mutex mutex, @NotNull SelectInstance<? super R> selectInstance, @NotNull Function2<? super Mutex, ? super Continuation<? super R>, ? extends Object> function2) {
            super(obj);
            this.mutex = mutex;
            this.select = selectInstance;
            this.block = function2;
        }

        @Nullable
        public Object tryResumeLockWaiter() {
            return this.select.trySelect() ? MutexKt.SELECT_SUCCESS : null;
        }

        public void completeResumeLockWaiter(@NotNull Object obj) {
            if (DebugKt.getASSERTIONS_ENABLED()) {
                if ((obj == MutexKt.SELECT_SUCCESS ? true : null) == null) {
                    throw new AssertionError();
                }
            }
            ContinuationKt.startCoroutine(this.block, this.mutex, this.select.getCompletion());
        }

        @NotNull
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("LockSelect[");
            stringBuilder.append(this.owner);
            String str = ", ";
            stringBuilder.append(str);
            stringBuilder.append(this.mutex);
            stringBuilder.append(str);
            stringBuilder.append(this.select);
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "owner", "", "(Ljava/lang/Object;)V", "toString", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
    private static final class LockedQueue extends LockFreeLinkedListHead {
        @NotNull
        @JvmField
        public Object owner;

        public LockedQueue(@NotNull Object obj) {
            this.owner = obj;
        }

        @NotNull
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("LockedQueue[");
            stringBuilder.append(this.owner);
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0016\u0010\f\u001a\u0004\u0018\u00010\u00052\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc;", "Lkotlinx/coroutines/internal/AtomicDesc;", "mutex", "Lkotlinx/coroutines/sync/MutexImpl;", "owner", "", "(Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;)V", "complete", "", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "failure", "prepare", "PrepareOp", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
    private static final class TryLockDesc extends AtomicDesc {
        @NotNull
        @JvmField
        public final MutexImpl mutex;
        @Nullable
        @JvmField
        public final Object owner;

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc$PrepareOp;", "Lkotlinx/coroutines/internal/OpDescriptor;", "atomicOp", "Lkotlinx/coroutines/internal/AtomicOp;", "(Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc;Lkotlinx/coroutines/internal/AtomicOp;)V", "getAtomicOp", "()Lkotlinx/coroutines/internal/AtomicOp;", "perform", "", "affected", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
        private final class PrepareOp extends OpDescriptor {
            @NotNull
            private final AtomicOp<?> atomicOp;

            public PrepareOp(@NotNull AtomicOp<?> atomicOp) {
                this.atomicOp = atomicOp;
            }

            @NotNull
            public AtomicOp<?> getAtomicOp() {
                return this.atomicOp;
            }

            @Nullable
            public Object perform(@Nullable Object obj) {
                Object access$getEMPTY_UNLOCKED$p = getAtomicOp().isDecided() ? MutexKt.EMPTY_UNLOCKED : getAtomicOp();
                if (obj != null) {
                    MutexImpl._state$FU.compareAndSet((MutexImpl) obj, this, access$getEMPTY_UNLOCKED$p);
                    return null;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl");
            }
        }

        public TryLockDesc(@NotNull MutexImpl mutexImpl, @Nullable Object obj) {
            this.mutex = mutexImpl;
            this.owner = obj;
        }

        @Nullable
        public Object prepare(@NotNull AtomicOp<?> atomicOp) {
            PrepareOp prepareOp = new PrepareOp(atomicOp);
            if (MutexImpl._state$FU.compareAndSet(this.mutex, MutexKt.EMPTY_UNLOCKED, prepareOp) == null) {
                return MutexKt.LOCK_FAIL;
            }
            return prepareOp.perform(this.mutex);
        }

        public void complete(@NotNull AtomicOp<?> atomicOp, @Nullable Object obj) {
            if (obj != null) {
                obj = MutexKt.EMPTY_UNLOCKED;
            } else {
                obj = this.owner;
                obj = obj == null ? MutexKt.EMPTY_LOCKED : new Empty(obj);
            }
            MutexImpl._state$FU.compareAndSet(this.mutex, atomicOp, obj);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068VX\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$UnlockOp;", "Lkotlinx/coroutines/internal/OpDescriptor;", "queue", "Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;", "(Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;)V", "atomicOp", "Lkotlinx/coroutines/internal/AtomicOp;", "getAtomicOp", "()Lkotlinx/coroutines/internal/AtomicOp;", "perform", "", "affected", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
    private static final class UnlockOp extends OpDescriptor {
        @NotNull
        @JvmField
        public final LockedQueue queue;

        @Nullable
        public AtomicOp<?> getAtomicOp() {
            return null;
        }

        public UnlockOp(@NotNull LockedQueue lockedQueue) {
            this.queue = lockedQueue;
        }

        @Nullable
        public Object perform(@Nullable Object obj) {
            Object access$getEMPTY_UNLOCKED$p = this.queue.isEmpty() ? MutexKt.EMPTY_UNLOCKED : this.queue;
            if (obj != null) {
                MutexImpl mutexImpl = (MutexImpl) obj;
                MutexImpl._state$FU.compareAndSet(mutexImpl, this, access$getEMPTY_UNLOCKED$p);
                return mutexImpl._state == this.queue ? MutexKt.UNLOCK_FAIL : null;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl");
            }
        }
    }

    @NotNull
    public SelectClause2<Object, Mutex> getOnLock() {
        return this;
    }

    public MutexImpl(boolean z) {
        this._state = z ? MutexKt.EMPTY_LOCKED : MutexKt.EMPTY_UNLOCKED;
    }

    public final boolean isLockedEmptyQueueState$kotlinx_coroutines_core() {
        Object obj = this._state;
        return (obj instanceof LockedQueue) && ((LockedQueue) obj).isEmpty();
    }

    @Nullable
    public Object lock(@Nullable Object obj, @NotNull Continuation<? super Unit> continuation) {
        if (tryLock(obj)) {
            return Unit.INSTANCE;
        }
        Continuation<? super Unit> lockSuspend = lockSuspend(obj, continuation);
        return lockSuspend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? lockSuspend : Unit.INSTANCE;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <R> void registerSelectClause2(@org.jetbrains.annotations.NotNull kotlinx.coroutines.selects.SelectInstance<? super R> r8, @org.jetbrains.annotations.Nullable java.lang.Object r9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super kotlinx.coroutines.sync.Mutex, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r10) {
        /*
        r7 = this;
    L_0x0000:
        r0 = r8.isSelected();
        if (r0 == 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = r7._state;
        r1 = r0 instanceof kotlinx.coroutines.sync.Empty;
        if (r1 == 0) goto L_0x0066;
    L_0x000d:
        r1 = r0;
        r1 = (kotlinx.coroutines.sync.Empty) r1;
        r2 = r1.locked;
        r3 = kotlinx.coroutines.sync.MutexKt.UNLOCKED;
        if (r2 == r3) goto L_0x0025;
    L_0x0018:
        r2 = _state$FU;
        r3 = new kotlinx.coroutines.sync.MutexImpl$LockedQueue;
        r1 = r1.locked;
        r3.<init>(r1);
        r2.compareAndSet(r7, r0, r3);
        goto L_0x0000;
    L_0x0025:
        r0 = new kotlinx.coroutines.sync.MutexImpl$TryLockDesc;
        r0.<init>(r7, r9);
        r0 = r8.performAtomicTrySelect(r0);
        if (r0 != 0) goto L_0x0038;
    L_0x0030:
        r8 = r8.getCompletion();
        kotlinx.coroutines.intrinsics.UndispatchedKt.startCoroutineUnintercepted(r10, r7, r8);
        return;
    L_0x0038:
        r1 = kotlinx.coroutines.selects.SelectKt.getALREADY_SELECTED();
        if (r0 != r1) goto L_0x003f;
    L_0x003e:
        return;
    L_0x003f:
        r1 = kotlinx.coroutines.sync.MutexKt.LOCK_FAIL;
        if (r0 != r1) goto L_0x0046;
    L_0x0045:
        goto L_0x0000;
    L_0x0046:
        r1 = kotlinx.coroutines.internal.AtomicKt.RETRY_ATOMIC;
        if (r0 != r1) goto L_0x004b;
    L_0x004a:
        goto L_0x0000;
    L_0x004b:
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r9 = "performAtomicTrySelect(TryLockDesc) returned ";
        r8.append(r9);
        r8.append(r0);
        r8 = r8.toString();
        r9 = new java.lang.IllegalStateException;
        r8 = r8.toString();
        r9.<init>(r8);
        throw r9;
    L_0x0066:
        r1 = r0 instanceof kotlinx.coroutines.sync.MutexImpl.LockedQueue;
        if (r1 == 0) goto L_0x00b2;
    L_0x006a:
        r1 = r0;
        r1 = (kotlinx.coroutines.sync.MutexImpl.LockedQueue) r1;
        r2 = r1.owner;
        r3 = 0;
        r4 = 1;
        if (r2 == r9) goto L_0x0075;
    L_0x0073:
        r2 = 1;
        goto L_0x0076;
    L_0x0075:
        r2 = 0;
    L_0x0076:
        if (r2 == 0) goto L_0x0097;
    L_0x0078:
        r2 = new kotlinx.coroutines.sync.MutexImpl$LockSelect;
        r2.<init>(r9, r7, r8, r10);
        r5 = new kotlinx.coroutines.sync.MutexImpl$registerSelectClause2$$inlined$addLastIf$1;
        r5.<init>(r2, r2, r7, r0);
    L_0x0082:
        r0 = r1.getPrevNode();
        r0 = r0.tryCondAddNext(r2, r1, r5);
        if (r0 == r4) goto L_0x0090;
    L_0x008c:
        r6 = 2;
        if (r0 == r6) goto L_0x0091;
    L_0x008f:
        goto L_0x0082;
    L_0x0090:
        r3 = 1;
    L_0x0091:
        if (r3 == 0) goto L_0x0000;
    L_0x0093:
        r8.disposeOnSelect(r2);
        return;
    L_0x0097:
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r10 = "Already locked by ";
        r8.append(r10);
        r8.append(r9);
        r8 = r8.toString();
        r9 = new java.lang.IllegalStateException;
        r8 = r8.toString();
        r9.<init>(r8);
        throw r9;
    L_0x00b2:
        r1 = r0 instanceof kotlinx.coroutines.internal.OpDescriptor;
        if (r1 == 0) goto L_0x00bd;
    L_0x00b6:
        r0 = (kotlinx.coroutines.internal.OpDescriptor) r0;
        r0.perform(r7);
        goto L_0x0000;
    L_0x00bd:
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r9 = "Illegal state ";
        r8.append(r9);
        r8.append(r0);
        r8 = r8.toString();
        r9 = new java.lang.IllegalStateException;
        r8 = r8.toString();
        r9.<init>(r8);
        goto L_0x00d9;
    L_0x00d8:
        throw r9;
    L_0x00d9:
        goto L_0x00d8;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.MutexImpl.registerSelectClause2(kotlinx.coroutines.selects.SelectInstance, java.lang.Object, kotlin.jvm.functions.Function2):void");
    }

    public boolean holdsLock(@NotNull Object obj) {
        Object obj2 = this._state;
        if (obj2 instanceof Empty) {
            if (((Empty) obj2).locked != obj) {
                return false;
            }
        } else if (!(obj2 instanceof LockedQueue) || ((LockedQueue) obj2).owner != obj) {
            return false;
        }
        return true;
    }

    public boolean isLocked() {
        boolean z;
        while (true) {
            Object obj = this._state;
            z = true;
            if (obj instanceof Empty) {
                break;
            } else if (obj instanceof LockedQueue) {
                return true;
            } else {
                if (obj instanceof OpDescriptor) {
                    ((OpDescriptor) obj).perform(this);
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Illegal state ");
                    stringBuilder.append(obj);
                    throw new IllegalStateException(stringBuilder.toString().toString());
                }
            }
        }
        if (((Empty) obj).locked == MutexKt.UNLOCKED) {
            z = false;
        }
        return z;
    }

    public boolean tryLock(@Nullable Object obj) {
        while (true) {
            Object obj2 = this._state;
            boolean z = true;
            if (obj2 instanceof Empty) {
                if (((Empty) obj2).locked != MutexKt.UNLOCKED) {
                    return false;
                }
                if (_state$FU.compareAndSet(this, obj2, obj == null ? MutexKt.EMPTY_LOCKED : new Empty(obj))) {
                    return true;
                }
            } else if (obj2 instanceof LockedQueue) {
                break;
            } else if (obj2 instanceof OpDescriptor) {
                ((OpDescriptor) obj2).perform(this);
            } else {
                obj = new StringBuilder();
                obj.append("Illegal state ");
                obj.append(obj2);
                throw new IllegalStateException(obj.toString().toString());
            }
        }
        if (((LockedQueue) obj2).owner == obj) {
            z = false;
        }
        if (z) {
            return false;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Already locked by ");
        stringBuilder.append(obj);
        throw new IllegalStateException(stringBuilder.toString().toString());
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.Nullable
    final /* synthetic */ java.lang.Object lockSuspend(@org.jetbrains.annotations.Nullable java.lang.Object r17, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
        r16 = this;
        r8 = r16;
        r9 = r17;
        r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r18);
        r10 = kotlinx.coroutines.CancellableContinuationKt.getOrCreateCancellableContinuation(r0);
        r11 = new kotlinx.coroutines.sync.MutexImpl$LockCont;
        r11.<init>(r9, r10);
    L_0x0011:
        r3 = r8._state;
        r0 = r3 instanceof kotlinx.coroutines.sync.Empty;
        if (r0 == 0) goto L_0x004f;
    L_0x0017:
        r0 = r3;
        r0 = (kotlinx.coroutines.sync.Empty) r0;
        r1 = r0.locked;
        r2 = kotlinx.coroutines.sync.MutexKt.UNLOCKED;
        if (r1 == r2) goto L_0x002f;
    L_0x0022:
        r1 = _state$FU;
        r2 = new kotlinx.coroutines.sync.MutexImpl$LockedQueue;
        r0 = r0.locked;
        r2.<init>(r0);
        r1.compareAndSet(r8, r3, r2);
        goto L_0x0011;
    L_0x002f:
        if (r9 != 0) goto L_0x0036;
    L_0x0031:
        r0 = kotlinx.coroutines.sync.MutexKt.EMPTY_LOCKED;
        goto L_0x003b;
    L_0x0036:
        r0 = new kotlinx.coroutines.sync.Empty;
        r0.<init>(r9);
    L_0x003b:
        r1 = _state$FU;
        r0 = r1.compareAndSet(r8, r3, r0);
        if (r0 == 0) goto L_0x0011;
    L_0x0043:
        r0 = kotlin.Unit.INSTANCE;
        r1 = kotlin.Result.Companion;
        r0 = kotlin.Result.constructor-impl(r0);
        r10.resumeWith(r0);
        goto L_0x0083;
    L_0x004f:
        r0 = r3 instanceof kotlinx.coroutines.sync.MutexImpl.LockedQueue;
        if (r0 == 0) goto L_0x00ac;
    L_0x0053:
        r12 = r3;
        r12 = (kotlinx.coroutines.sync.MutexImpl.LockedQueue) r12;
        r0 = r12.owner;
        r13 = 0;
        r14 = 1;
        if (r0 == r9) goto L_0x005e;
    L_0x005c:
        r0 = 1;
        goto L_0x005f;
    L_0x005e:
        r0 = 0;
    L_0x005f:
        if (r0 == 0) goto L_0x0091;
    L_0x0061:
        r15 = new kotlinx.coroutines.sync.MutexImpl$lockSuspend$$inlined$suspendAtomicCancellableCoroutineReusable$lambda$1;
        r0 = r15;
        r1 = r11;
        r2 = r11;
        r4 = r10;
        r5 = r11;
        r6 = r16;
        r7 = r17;
        r0.<init>(r1, r2, r3, r4, r5, r6, r7);
    L_0x006f:
        r0 = r12.getPrevNode();
        r0 = r0.tryCondAddNext(r11, r12, r15);
        if (r0 == r14) goto L_0x007d;
    L_0x0079:
        r1 = 2;
        if (r0 == r1) goto L_0x007e;
    L_0x007c:
        goto L_0x006f;
    L_0x007d:
        r13 = 1;
    L_0x007e:
        if (r13 == 0) goto L_0x0011;
    L_0x0080:
        kotlinx.coroutines.CancellableContinuationKt.removeOnCancellation(r10, r11);
    L_0x0083:
        r0 = r10.getResult();
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (r0 != r1) goto L_0x0090;
    L_0x008d:
        kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r18);
    L_0x0090:
        return r0;
    L_0x0091:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Already locked by ";
        r0.append(r1);
        r0.append(r9);
        r0 = r0.toString();
        r1 = new java.lang.IllegalStateException;
        r0 = r0.toString();
        r1.<init>(r0);
        throw r1;
    L_0x00ac:
        r0 = r3 instanceof kotlinx.coroutines.internal.OpDescriptor;
        if (r0 == 0) goto L_0x00b7;
    L_0x00b0:
        r3 = (kotlinx.coroutines.internal.OpDescriptor) r3;
        r3.perform(r8);
        goto L_0x0011;
    L_0x00b7:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Illegal state ";
        r0.append(r1);
        r0.append(r3);
        r0 = r0.toString();
        r1 = new java.lang.IllegalStateException;
        r0 = r0.toString();
        r1.<init>(r0);
        goto L_0x00d3;
    L_0x00d2:
        throw r1;
    L_0x00d3:
        goto L_0x00d2;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.MutexImpl.lockSuspend(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void unlock(@Nullable Object obj) {
        Object obj2;
        LockedQueue lockedQueue;
        LockWaiter lockWaiter;
        while (true) {
            obj2 = this._state;
            String str = " but expected ";
            String str2 = "Mutex is locked by ";
            Object obj3 = 1;
            StringBuilder stringBuilder;
            if (obj2 instanceof Empty) {
                if (obj == null) {
                    if (((Empty) obj2).locked == MutexKt.UNLOCKED) {
                        obj3 = null;
                    }
                    if (obj3 == null) {
                        throw new IllegalStateException("Mutex is not locked".toString());
                    }
                } else {
                    Empty empty = (Empty) obj2;
                    if (empty.locked != obj) {
                        obj3 = null;
                    }
                    if (obj3 == null) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str2);
                        stringBuilder.append(empty.locked);
                        stringBuilder.append(str);
                        stringBuilder.append(obj);
                        throw new IllegalStateException(stringBuilder.toString().toString());
                    }
                }
                if (_state$FU.compareAndSet(this, obj2, MutexKt.EMPTY_UNLOCKED)) {
                    return;
                }
            } else if (obj2 instanceof OpDescriptor) {
                ((OpDescriptor) obj2).perform(this);
            } else if (obj2 instanceof LockedQueue) {
                if (obj != null) {
                    lockedQueue = (LockedQueue) obj2;
                    if (lockedQueue.owner != obj) {
                        obj3 = null;
                    }
                    if (obj3 == null) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str2);
                        stringBuilder.append(lockedQueue.owner);
                        stringBuilder.append(str);
                        stringBuilder.append(obj);
                        throw new IllegalStateException(stringBuilder.toString().toString());
                    }
                }
                lockedQueue = (LockedQueue) obj2;
                LockFreeLinkedListNode removeFirstOrNull = lockedQueue.removeFirstOrNull();
                if (removeFirstOrNull == null) {
                    UnlockOp unlockOp = new UnlockOp(lockedQueue);
                    if (_state$FU.compareAndSet(this, obj2, unlockOp) && unlockOp.perform(this) == null) {
                        return;
                    }
                }
                lockWaiter = (LockWaiter) removeFirstOrNull;
                obj2 = lockWaiter.tryResumeLockWaiter();
                if (obj2 != null) {
                    break;
                }
            } else {
                obj = new StringBuilder();
                obj.append("Illegal state ");
                obj.append(obj2);
                throw new IllegalStateException(obj.toString().toString());
            }
        }
        obj = lockWaiter.owner;
        if (obj == null) {
            obj = MutexKt.LOCKED;
        }
        lockedQueue.owner = obj;
        lockWaiter.completeResumeLockWaiter(obj2);
    }

    @NotNull
    public String toString() {
        while (true) {
            Object obj = this._state;
            String str = "Mutex[";
            if (!(obj instanceof Empty)) {
                if (!(obj instanceof OpDescriptor)) {
                    break;
                }
                ((OpDescriptor) obj).perform(this);
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(((Empty) obj).locked);
                stringBuilder.append(']');
                return stringBuilder.toString();
            }
        }
        if (obj instanceof LockedQueue) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(((LockedQueue) obj).owner);
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Illegal state ");
        stringBuilder.append(obj);
        throw new IllegalStateException(stringBuilder.toString().toString());
    }
}
