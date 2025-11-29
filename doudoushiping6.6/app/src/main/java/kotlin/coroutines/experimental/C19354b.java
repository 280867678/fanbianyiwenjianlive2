package kotlin.coroutines.experimental;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.google.android.exoplayer2.text.p214f.C6639b;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.coroutines.experimental.AbstractC19371e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0000H\u0002J\u0013\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J5\u0010\u0011\u001a\u0002H\u0012\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u0002H\u00122\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00120\u0015H\u0016¢\u0006\u0002\u0010\u0016J(\u0010\u0017\u001a\u0004\u0018\u0001H\u0018\"\b\b\u0000\u0010\u0018*\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001aH\u0096\u0002¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0014\u0010\u001e\u001a\u00020\u00012\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0016J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\b\u0010 \u001a\u00020!H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\""}, m10020e = {"Lkotlin/coroutines/experimental/CombinedContext;", "Lkotlin/coroutines/experimental/CoroutineContext;", C6639b.f21500I, "element", "Lkotlin/coroutines/experimental/CoroutineContext$Element;", "(Lkotlin/coroutines/experimental/CoroutineContext;Lkotlin/coroutines/experimental/CoroutineContext$Element;)V", "getElement", "()Lkotlin/coroutines/experimental/CoroutineContext$Element;", "getLeft", "()Lkotlin/coroutines/experimental/CoroutineContext;", "contains", "", "containsAll", "context", "equals", "other", "", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "get", "E", TransferTable.f7663g, "Lkotlin/coroutines/experimental/CoroutineContext$Key;", "(Lkotlin/coroutines/experimental/CoroutineContext$Key;)Lkotlin/coroutines/experimental/CoroutineContext$Element;", "hashCode", "", "minusKey", "size", "toString", "", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.b */
/* loaded from: classes.dex */
public final class C19354b implements AbstractC19371e {
    @AbstractC21186d

    /* renamed from: a */
    private final AbstractC19371e f59917a;
    @AbstractC21186d

    /* renamed from: b */
    private final AbstractC19371e.AbstractC19373b f59918b;

    public C19354b(@AbstractC21186d AbstractC19371e left, @AbstractC21186d AbstractC19371e.AbstractC19373b element) {
        C19563ae.m10736f(left, "left");
        C19563ae.m10736f(element, "element");
        this.f59917a = left;
        this.f59918b = element;
    }

    @AbstractC21186d
    /* renamed from: a */
    public final AbstractC19371e m11462a() {
        return this.f59917a;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e
    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19371e mo11411a(@AbstractC21186d AbstractC19371e context) {
        C19563ae.m10736f(context, "context");
        return AbstractC19371e.C19372a.m11428a(this, context);
    }

    @AbstractC21186d
    /* renamed from: b */
    public final AbstractC19371e.AbstractC19373b m11459b() {
        return this.f59918b;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e
    @AbstractC21187e
    /* renamed from: a */
    public <E extends AbstractC19371e.AbstractC19373b> E mo11412a(@AbstractC21186d AbstractC19371e.AbstractC19375c<E> key) {
        C19563ae.m10736f(key, "key");
        AbstractC19371e eVar = this;
        while (true) {
            C19354b bVar = (C19354b) eVar;
            E e = (E) bVar.f59918b.mo11412a(key);
            if (e != null) {
                return e;
            }
            eVar = bVar.f59917a;
            if (!(eVar instanceof C19354b)) {
                return (E) eVar.mo11412a(key);
            }
        }
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e
    /* renamed from: a */
    public <R> R mo11413a(R r, @AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19371e.AbstractC19373b, ? extends R> operation) {
        C19563ae.m10736f(operation, "operation");
        return operation.invoke((Object) this.f59917a.mo11413a(r, operation), this.f59918b);
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e
    @AbstractC21186d
    /* renamed from: b */
    public AbstractC19371e mo11410b(@AbstractC21186d AbstractC19371e.AbstractC19375c<?> key) {
        C19563ae.m10736f(key, "key");
        if (this.f59918b.mo11412a((AbstractC19371e.AbstractC19375c<AbstractC19371e.AbstractC19373b>) key) != null) {
            return this.f59917a;
        }
        AbstractC19371e b = this.f59917a.mo11410b(key);
        return b == this.f59917a ? this : b == C19377g.f59934a ? this.f59918b : new C19354b(b, this.f59918b);
    }

    /* renamed from: c */
    private final int m11458c() {
        AbstractC19371e eVar = this.f59917a;
        if (eVar instanceof C19354b) {
            return ((C19354b) eVar).m11458c() + 1;
        }
        return 2;
    }

    /* renamed from: a */
    private final boolean m11460a(AbstractC19371e.AbstractC19373b bVar) {
        return C19563ae.m10758a(mo11412a((AbstractC19371e.AbstractC19375c<AbstractC19371e.AbstractC19373b>) bVar.mo11427a()), bVar);
    }

    /* renamed from: a */
    private final boolean m11461a(C19354b bVar) {
        while (m11460a(bVar.f59918b)) {
            AbstractC19371e eVar = bVar.f59917a;
            if (eVar instanceof C19354b) {
                bVar = (C19354b) eVar;
            } else if (eVar != null) {
                return m11460a((AbstractC19371e.AbstractC19373b) eVar);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.experimental.CoroutineContext.Element");
            }
        }
        return false;
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (this != obj) {
            if (obj instanceof C19354b) {
                C19354b bVar = (C19354b) obj;
                if (bVar.m11458c() != m11458c() || !bVar.m11461a(this)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f59917a.hashCode() + this.f59918b.hashCode();
    }

    @AbstractC21186d
    public String toString() {
        return "[" + ((String) mo11413a("", CombinedContext$toString$1.INSTANCE)) + "]";
    }
}
