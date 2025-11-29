package kotlin.coroutines.jvm.internal;

import java.io.Serializable;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19147ag;
import kotlin.C19193bi;
import kotlin.Result;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.intrinsics.C19397a;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b!\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u00032\u00020\u0004B\u0017\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001¢\u0006\u0002\u0010\u0006J$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016J\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\"\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0013H$ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\rH\u0014J\u001e\u0010\u0016\u001a\u00020\r2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0013ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, m10020e = {"Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Ljava/io/Serializable;", "completion", "(Lkotlin/coroutines/Continuation;)V", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "getCompletion", "()Lkotlin/coroutines/Continuation;", "create", "", "value", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "invokeSuspend", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)Ljava/lang/Object;", "releaseIntercepted", "resumeWith", "(Ljava/lang/Object;)V", "toString", "", "kotlin-stdlib"})
/* loaded from: classes.dex */
public abstract class BaseContinuationImpl implements Serializable, AbstractC19336b<Object>, AbstractC19402c {
    @AbstractC21187e
    private final AbstractC19336b<Object> completion;

    @AbstractC21187e
    protected abstract Object invokeSuspend(@AbstractC21186d Object obj);

    protected void releaseIntercepted() {
    }

    public BaseContinuationImpl(@AbstractC21187e AbstractC19336b<Object> bVar) {
        this.completion = bVar;
    }

    @AbstractC21187e
    public final AbstractC19336b<Object> getCompletion() {
        return this.completion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.AbstractC19336b
    public final void resumeWith(@AbstractC21186d Object obj) {
        Object invokeSuspend;
        AbstractC19336b bVar = this;
        while (true) {
            BaseContinuationImpl baseContinuationImpl = (BaseContinuationImpl) bVar;
            C19405f.m11360b(baseContinuationImpl);
            AbstractC19336b bVar2 = baseContinuationImpl.completion;
            if (bVar2 == null) {
                C19563ae.m10770a();
            }
            try {
                invokeSuspend = baseContinuationImpl.invokeSuspend(obj);
            } catch (Throwable th) {
                Result.C19115a aVar = Result.Companion;
                obj = Result.m73603constructorimpl(C19147ag.m14494a(th));
            }
            if (invokeSuspend != C19397a.m11384b()) {
                Result.C19115a aVar2 = Result.Companion;
                obj = Result.m73603constructorimpl(invokeSuspend);
                baseContinuationImpl.releaseIntercepted();
                if (bVar2 instanceof BaseContinuationImpl) {
                    bVar = bVar2;
                } else {
                    bVar2.resumeWith(obj);
                    return;
                }
            } else {
                return;
            }
        }
    }

    @AbstractC21186d
    public AbstractC19336b<C19193bi> create(@AbstractC21186d AbstractC19336b<?> completion) {
        C19563ae.m10736f(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @AbstractC21186d
    public AbstractC19336b<C19193bi> create(@AbstractC21187e Object obj, @AbstractC21186d AbstractC19336b<?> completion) {
        C19563ae.m10736f(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    @AbstractC21186d
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Serializable stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC19402c
    @AbstractC21187e
    public AbstractC19402c getCallerFrame() {
        AbstractC19336b<Object> bVar = this.completion;
        if (!(bVar instanceof AbstractC19402c)) {
            bVar = null;
        }
        return (AbstractC19402c) bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC19402c
    @AbstractC21187e
    public StackTraceElement getStackTraceElement() {
        return C19404e.m11365a(this);
    }
}
