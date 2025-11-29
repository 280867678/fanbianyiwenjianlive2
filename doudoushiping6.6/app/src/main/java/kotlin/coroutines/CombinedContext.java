package kotlin.coroutines;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.google.android.exoplayer2.text.p214f.C6639b;
import java.io.Serializable;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.TypeCastException;
import kotlin.coroutines.AbstractC19342e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001!B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0000H\u0002J\u0013\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J5\u0010\u000f\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u0002H\u00102\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00100\u0013H\u0016¢\u0006\u0002\u0010\u0014J(\u0010\u0015\u001a\u0004\u0018\u0001H\u0016\"\b\b\u0000\u0010\u0016*\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0018H\u0096\u0002¢\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0014\u0010\u001c\u001a\u00020\u00012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u000eH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, m10020e = {"Lkotlin/coroutines/CombinedContext;", "Lkotlin/coroutines/CoroutineContext;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", C6639b.f21500I, "element", "Lkotlin/coroutines/CoroutineContext$Element;", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext$Element;)V", "contains", "", "containsAll", "context", "equals", "other", "", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "get", "E", TransferTable.f7663g, "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "hashCode", "", "minusKey", "size", "toString", "", "writeReplace", "Serialized", "kotlin-stdlib"})
/* loaded from: classes.dex */
public final class CombinedContext implements Serializable, AbstractC19342e {
    private final AbstractC19342e.AbstractC19344b element;
    private final AbstractC19342e left;

    public CombinedContext(@AbstractC21186d AbstractC19342e left, @AbstractC21186d AbstractC19342e.AbstractC19344b element) {
        C19563ae.m10736f(left, "left");
        C19563ae.m10736f(element, "element");
        this.left = left;
        this.element = element;
    }

    @Override // kotlin.coroutines.AbstractC19342e
    @AbstractC21186d
    public AbstractC19342e plus(@AbstractC21186d AbstractC19342e context) {
        C19563ae.m10736f(context, "context");
        return AbstractC19342e.C19343a.m11480a(this, context);
    }

    @Override // kotlin.coroutines.AbstractC19342e
    @AbstractC21187e
    public <E extends AbstractC19342e.AbstractC19344b> E get(@AbstractC21186d AbstractC19342e.AbstractC19346c<E> key) {
        C19563ae.m10736f(key, "key");
        AbstractC19342e eVar = this;
        while (true) {
            CombinedContext combinedContext = (CombinedContext) eVar;
            E e = (E) combinedContext.element.get(key);
            if (e != null) {
                return e;
            }
            eVar = combinedContext.left;
            if (!(eVar instanceof CombinedContext)) {
                return (E) eVar.get(key);
            }
        }
    }

    @Override // kotlin.coroutines.AbstractC19342e
    public <R> R fold(R r, @AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19342e.AbstractC19344b, ? extends R> operation) {
        C19563ae.m10736f(operation, "operation");
        return operation.invoke((Object) this.left.fold(r, operation), this.element);
    }

    @Override // kotlin.coroutines.AbstractC19342e
    @AbstractC21186d
    public AbstractC19342e minusKey(@AbstractC21186d AbstractC19342e.AbstractC19346c<?> key) {
        C19563ae.m10736f(key, "key");
        if (this.element.get(key) != null) {
            return this.left;
        }
        AbstractC19342e minusKey = this.left.minusKey(key);
        return minusKey == this.left ? this : minusKey == EmptyCoroutineContext.INSTANCE ? this.element : new CombinedContext(minusKey, this.element);
    }

    /* renamed from: a */
    private final int m11498a() {
        CombinedContext combinedContext = this;
        int i = 2;
        while (true) {
            AbstractC19342e eVar = combinedContext.left;
            if (!(eVar instanceof CombinedContext)) {
                eVar = null;
            }
            combinedContext = (CombinedContext) eVar;
            if (combinedContext == null) {
                return i;
            }
            i++;
        }
    }

    /* renamed from: a */
    private final boolean m11496a(AbstractC19342e.AbstractC19344b bVar) {
        return C19563ae.m10758a(get(bVar.mo11456a()), bVar);
    }

    /* renamed from: a */
    private final boolean m11497a(CombinedContext combinedContext) {
        while (m11496a(combinedContext.element)) {
            AbstractC19342e eVar = combinedContext.left;
            if (eVar instanceof CombinedContext) {
                combinedContext = (CombinedContext) eVar;
            } else if (eVar != null) {
                return m11496a((AbstractC19342e.AbstractC19344b) eVar);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
            }
        }
        return false;
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (this != obj) {
            if (obj instanceof CombinedContext) {
                CombinedContext combinedContext = (CombinedContext) obj;
                if (combinedContext.m11498a() != m11498a() || !combinedContext.m11497a(this)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.left.hashCode() + this.element.hashCode();
    }

    @AbstractC21186d
    public String toString() {
        return "[" + ((String) fold("", CombinedContext$toString$1.INSTANCE)) + "]";
    }

    private final Object writeReplace() {
        int a = m11498a();
        AbstractC19342e[] eVarArr = new AbstractC19342e[a];
        Ref.IntRef intRef = new Ref.IntRef();
        boolean z = false;
        intRef.element = 0;
        fold(C19193bi.f59810a, new CombinedContext$writeReplace$1(eVarArr, intRef));
        if (intRef.element == a) {
            z = true;
        }
        if (z) {
            return new Serialized(eVarArr);
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u0000 \f2\u00060\u0001j\u0002`\u0002:\u0001\fB\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0002R\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, m10020e = {"Lkotlin/coroutines/CombinedContext$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "elements", "", "Lkotlin/coroutines/CoroutineContext;", "([Lkotlin/coroutines/CoroutineContext;)V", "getElements", "()[Lkotlin/coroutines/CoroutineContext;", "[Lkotlin/coroutines/CoroutineContext;", "readResolve", "", "Companion", "kotlin-stdlib"})
    /* loaded from: classes.dex */
    private static final class Serialized implements Serializable {
        public static final C19334a Companion = new C19334a(null);
        private static final long serialVersionUID = 0;
        @AbstractC21186d
        private final AbstractC19342e[] elements;

        @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m10020e = {"Lkotlin/coroutines/CombinedContext$Serialized$Companion;", "", "()V", "serialVersionUID", "", "kotlin-stdlib"})
        /* renamed from: kotlin.coroutines.CombinedContext$Serialized$a */
        /* loaded from: classes.dex */
        public static final class C19334a {
            private C19334a() {
            }

            public /* synthetic */ C19334a(C19599u uVar) {
                this();
            }
        }

        public Serialized(@AbstractC21186d AbstractC19342e[] elements) {
            C19563ae.m10736f(elements, "elements");
            this.elements = elements;
        }

        @AbstractC21186d
        public final AbstractC19342e[] getElements() {
            return this.elements;
        }

        private final Object readResolve() {
            AbstractC19342e[] eVarArr = this.elements;
            AbstractC19342e eVar = EmptyCoroutineContext.INSTANCE;
            for (AbstractC19342e eVar2 : eVarArr) {
                eVar = eVar.plus(eVar2);
            }
            return eVar;
        }
    }
}
