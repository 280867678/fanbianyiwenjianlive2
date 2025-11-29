package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0002\u0018\u00002\u00060\u0018j\u0002`,2\u00020-B!\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\rj\b\u0012\u0004\u0012\u00020\u0005`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u001e\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00188B@BX\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00038V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0013\u0010!\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b!\u0010 R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038F@FX\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010 \"\u0004\b\"\u0010#R\u0013\u0010$\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b$\u0010 R\u001c\u0010\u0002\u001a\u00020\u00018\u0016@\u0016X\u0004¢\u0006\f\n\u0004\b\u0002\u0010%\u001a\u0004\b&\u0010'R(\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00058F@FX\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\f¨\u0006+"}, d2 = {"Lkotlinx/coroutines/JobSupport$Finishing;", "Lkotlinx/coroutines/NodeList;", "list", "", "isCompleting", "", "rootCause", "<init>", "(Lkotlinx/coroutines/NodeList;ZLjava/lang/Throwable;)V", "exception", "", "addExceptionLocked", "(Ljava/lang/Throwable;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "allocateList", "()Ljava/util/ArrayList;", "proposedException", "", "sealLocked", "(Ljava/lang/Throwable;)Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "", "value", "getExceptionsHolder", "()Ljava/lang/Object;", "setExceptionsHolder", "(Ljava/lang/Object;)V", "exceptionsHolder", "isActive", "()Z", "isCancelling", "setCompleting", "(Z)V", "isSealed", "Lkotlinx/coroutines/NodeList;", "getList", "()Lkotlinx/coroutines/NodeList;", "getRootCause", "()Ljava/lang/Throwable;", "setRootCause", "kotlinx-coroutines-core", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lkotlinx/coroutines/Incomplete;"}, k = 1, mv = {1, 1, 16})
final class JobSupport$Finishing implements Incomplete {
    private volatile Object _exceptionsHolder = null;
    private volatile int _isCompleting;
    private volatile Object _rootCause;
    @NotNull
    private final NodeList list;

    @NotNull
    public NodeList getList() {
        return this.list;
    }

    public JobSupport$Finishing(@NotNull NodeList nodeList, boolean z, @Nullable Throwable th) {
        this.list = nodeList;
        this._isCompleting = z;
        this._rootCause = th;
    }

    public final boolean isCompleting() {
        return this._isCompleting;
    }

    public final void setCompleting(boolean z) {
        this._isCompleting = z;
    }

    @Nullable
    public final Throwable getRootCause() {
        return (Throwable) this._rootCause;
    }

    public final void setRootCause(@Nullable Throwable th) {
        this._rootCause = th;
    }

    private final Object getExceptionsHolder() {
        return this._exceptionsHolder;
    }

    private final void setExceptionsHolder(Object obj) {
        this._exceptionsHolder = obj;
    }

    public final boolean isSealed() {
        return getExceptionsHolder() == JobSupportKt.SEALED;
    }

    public final boolean isCancelling() {
        return getRootCause() != null;
    }

    public boolean isActive() {
        return getRootCause() == null;
    }

    @NotNull
    public final List<Throwable> sealLocked(@Nullable Throwable th) {
        List allocateList;
        Object exceptionsHolder = getExceptionsHolder();
        if (exceptionsHolder == null) {
            allocateList = allocateList();
        } else if (exceptionsHolder instanceof Throwable) {
            ArrayList allocateList2 = allocateList();
            allocateList2.add(exceptionsHolder);
            allocateList = allocateList2;
        } else if (exceptionsHolder instanceof ArrayList) {
            allocateList = (ArrayList) exceptionsHolder;
        } else {
            th = new StringBuilder();
            th.append("State is ");
            th.append(exceptionsHolder);
            throw new IllegalStateException(th.toString().toString());
        }
        Object rootCause = getRootCause();
        if (rootCause != null) {
            allocateList.add(0, rootCause);
        }
        if (!(th == null || (Intrinsics.areEqual((Object) th, rootCause) ^ 1) == 0)) {
            allocateList.add(th);
        }
        setExceptionsHolder(JobSupportKt.SEALED);
        return allocateList;
    }

    public final void addExceptionLocked(@NotNull Throwable th) {
        Throwable rootCause = getRootCause();
        if (rootCause == null) {
            setRootCause(th);
        } else if (th != rootCause) {
            rootCause = getExceptionsHolder();
            if (rootCause == null) {
                setExceptionsHolder(th);
            } else if (rootCause instanceof Throwable) {
                if (th != rootCause) {
                    ArrayList allocateList = allocateList();
                    allocateList.add(rootCause);
                    allocateList.add(th);
                    setExceptionsHolder(allocateList);
                }
            } else if (rootCause instanceof ArrayList) {
                ((ArrayList) rootCause).add(th);
            } else {
                th = new StringBuilder();
                th.append("State is ");
                th.append(rootCause);
                throw new IllegalStateException(th.toString().toString());
            }
        }
    }

    private final ArrayList<Throwable> allocateList() {
        return new ArrayList(4);
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Finishing[cancelling=");
        stringBuilder.append(isCancelling());
        stringBuilder.append(", completing=");
        stringBuilder.append(isCompleting());
        stringBuilder.append(", rootCause=");
        stringBuilder.append(getRootCause());
        stringBuilder.append(", exceptions=");
        stringBuilder.append(getExceptionsHolder());
        stringBuilder.append(", list=");
        stringBuilder.append(getList());
        stringBuilder.append(']');
        return stringBuilder.toString();
    }
}
