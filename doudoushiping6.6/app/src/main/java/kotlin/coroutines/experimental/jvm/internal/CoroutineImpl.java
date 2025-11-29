package kotlin.coroutines.experimental.jvm.internal;

import com.one.cucumber.p292ui.search.SearchItemFragment;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.TypeCastException;
import kotlin.coroutines.experimental.AbstractC19367c;
import kotlin.coroutines.experimental.AbstractC19371e;
import kotlin.coroutines.experimental.p497a.C19348a;
import kotlin.jvm.AbstractC19542c;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\b&\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016J\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016J\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H$J\u0012\u0010\u0019\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00038\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u00058\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m10020e = {"Lkotlin/coroutines/experimental/jvm/internal/CoroutineImpl;", "Lkotlin/jvm/internal/Lambda;", "", "Lkotlin/coroutines/experimental/Continuation;", "arity", "", "completion", "(ILkotlin/coroutines/experimental/Continuation;)V", "_context", "Lkotlin/coroutines/experimental/CoroutineContext;", "_facade", "context", "getContext", "()Lkotlin/coroutines/experimental/CoroutineContext;", "facade", "getFacade", "()Lkotlin/coroutines/experimental/Continuation;", SearchItemFragment.f33956c, "create", "", "value", "doResume", "data", "exception", "", "resume", "resumeWithException", "kotlin-stdlib-coroutines"})
/* loaded from: classes.dex */
public abstract class CoroutineImpl extends Lambda<Object> implements AbstractC19367c<Object> {
    private final AbstractC19371e _context;
    private AbstractC19367c<Object> _facade;
    @AbstractC19542c
    @AbstractC21187e
    protected AbstractC19367c<Object> completion;
    @AbstractC19542c
    protected int label;

    @AbstractC21187e
    protected abstract Object doResume(@AbstractC21187e Object obj, @AbstractC21187e Throwable th);

    public CoroutineImpl(int i, @AbstractC21187e AbstractC19367c<Object> cVar) {
        super(i);
        this.completion = cVar;
        this.label = this.completion != null ? 0 : -1;
        AbstractC19367c<Object> cVar2 = this.completion;
        this._context = cVar2 != null ? cVar2.getContext() : null;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19367c
    @AbstractC21186d
    public AbstractC19371e getContext() {
        AbstractC19371e eVar = this._context;
        if (eVar == null) {
            C19563ae.m10770a();
        }
        return eVar;
    }

    @AbstractC21186d
    public final AbstractC19367c<Object> getFacade() {
        if (this._facade == null) {
            AbstractC19371e eVar = this._context;
            if (eVar == null) {
                C19563ae.m10770a();
            }
            this._facade = C19383a.m11403a(eVar, this);
        }
        AbstractC19367c<Object> cVar = this._facade;
        if (cVar == null) {
            C19563ae.m10770a();
        }
        return cVar;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19367c
    public void resume(@AbstractC21187e Object obj) {
        AbstractC19367c<Object> cVar = this.completion;
        if (cVar == null) {
            C19563ae.m10770a();
        }
        try {
            Object doResume = doResume(obj, null);
            if (doResume == C19348a.m11471b()) {
                return;
            }
            if (cVar != null) {
                cVar.resume(doResume);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.experimental.Continuation<kotlin.Any?>");
        } catch (Throwable th) {
            cVar.resumeWithException(th);
        }
    }

    @Override // kotlin.coroutines.experimental.AbstractC19367c
    public void resumeWithException(@AbstractC21186d Throwable exception) {
        C19563ae.m10736f(exception, "exception");
        AbstractC19367c<Object> cVar = this.completion;
        if (cVar == null) {
            C19563ae.m10770a();
        }
        try {
            Object doResume = doResume(null, exception);
            if (doResume == C19348a.m11471b()) {
                return;
            }
            if (cVar != null) {
                cVar.resume(doResume);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.experimental.Continuation<kotlin.Any?>");
        } catch (Throwable th) {
            cVar.resumeWithException(th);
        }
    }

    @AbstractC21186d
    public AbstractC19367c<C19193bi> create(@AbstractC21186d AbstractC19367c<?> completion) {
        C19563ae.m10736f(completion, "completion");
        throw new IllegalStateException("create(Continuation) has not been overridden");
    }

    @AbstractC21186d
    public AbstractC19367c<C19193bi> create(@AbstractC21187e Object obj, @AbstractC21186d AbstractC19367c<?> completion) {
        C19563ae.m10736f(completion, "completion");
        throw new IllegalStateException("create(Any?;Continuation) has not been overridden");
    }
}
