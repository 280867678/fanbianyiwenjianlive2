package kotlin.coroutines.jvm.internal;

import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.AbstractC19337c;
import kotlin.coroutines.AbstractC19342e;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005B!\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003J\b\u0010\r\u001a\u00020\u000eH\u0014R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m10020e = {"Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "completion", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/coroutines/Continuation;)V", "_context", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/CoroutineContext;)V", "context", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "intercepted", "releaseIntercepted", "", "kotlin-stdlib"})
/* loaded from: classes.dex */
public abstract class ContinuationImpl extends BaseContinuationImpl {
    private final AbstractC19342e _context;

    /* renamed from: a */
    private transient AbstractC19336b<Object> f59958a;

    public ContinuationImpl(@AbstractC21187e AbstractC19336b<Object> bVar, @AbstractC21187e AbstractC19342e eVar) {
        super(bVar);
        this._context = eVar;
    }

    public ContinuationImpl(@AbstractC21187e AbstractC19336b<Object> bVar) {
        this(bVar, bVar != null ? bVar.getContext() : null);
    }

    @Override // kotlin.coroutines.AbstractC19336b
    @AbstractC21186d
    public AbstractC19342e getContext() {
        AbstractC19342e eVar = this._context;
        if (eVar == null) {
            C19563ae.m10770a();
        }
        return eVar;
    }

    @AbstractC21186d
    public final AbstractC19336b<Object> intercepted() {
        ContinuationImpl continuationImpl = this.f59958a;
        if (continuationImpl == null) {
            AbstractC19337c cVar = (AbstractC19337c) getContext().get(AbstractC19337c.f59903a);
            if (cVar == null || (continuationImpl = cVar.mo11455a(this)) == null) {
                continuationImpl = this;
            }
            this.f59958a = continuationImpl;
        }
        return continuationImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    protected void releaseIntercepted() {
        AbstractC19336b<?> bVar = this.f59958a;
        if (!(bVar == null || bVar == this)) {
            AbstractC19342e.AbstractC19344b bVar2 = getContext().get(AbstractC19337c.f59903a);
            if (bVar2 == null) {
                C19563ae.m10770a();
            }
            ((AbstractC19337c) bVar2).mo11453b(bVar);
        }
        this.f59958a = C19401b.f59959a;
    }
}
