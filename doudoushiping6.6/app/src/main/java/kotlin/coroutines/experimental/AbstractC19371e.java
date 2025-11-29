package kotlin.coroutines.experimental;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.1")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001:\u0002\u0011\u0012J5\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u00032\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\u00030\u0006H&¢\u0006\u0002\u0010\bJ(\u0010\t\u001a\u0004\u0018\u0001H\n\"\b\b\u0000\u0010\n*\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\fH¦\u0002¢\u0006\u0002\u0010\rJ\u0014\u0010\u000e\u001a\u00020\u00002\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH&J\u0011\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0002¨\u0006\u0013"}, m10020e = {"Lkotlin/coroutines/experimental/CoroutineContext;", "", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "Lkotlin/coroutines/experimental/CoroutineContext$Element;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "get", "E", TransferTable.f7663g, "Lkotlin/coroutines/experimental/CoroutineContext$Key;", "(Lkotlin/coroutines/experimental/CoroutineContext$Key;)Lkotlin/coroutines/experimental/CoroutineContext$Element;", "minusKey", "plus", "context", "Element", "Key", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.e */
/* loaded from: classes.dex */
public interface AbstractC19371e {

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003¨\u0006\u0004"}, m10020e = {"Lkotlin/coroutines/experimental/CoroutineContext$Key;", "E", "Lkotlin/coroutines/experimental/CoroutineContext$Element;", "", "kotlin-stdlib-coroutines"})
    /* renamed from: kotlin.coroutines.experimental.e$c */
    /* loaded from: classes.dex */
    public interface AbstractC19375c<E extends AbstractC19373b> {
    }

    /* renamed from: a */
    <R> R mo11413a(R r, @AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19373b, ? extends R> mVar);

    @AbstractC21187e
    /* renamed from: a */
    <E extends AbstractC19373b> E mo11412a(@AbstractC21186d AbstractC19375c<E> cVar);

    @AbstractC21186d
    /* renamed from: a */
    AbstractC19371e mo11411a(@AbstractC21186d AbstractC19371e eVar);

    @AbstractC21186d
    /* renamed from: b */
    AbstractC19371e mo11410b(@AbstractC21186d AbstractC19375c<?> cVar);

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3})
    /* renamed from: kotlin.coroutines.experimental.e$a */
    /* loaded from: classes.dex */
    public static final class C19372a {
        @AbstractC21186d
        /* renamed from: a */
        public static AbstractC19371e m11428a(AbstractC19371e eVar, @AbstractC21186d AbstractC19371e context) {
            C19563ae.m10736f(context, "context");
            return context == C19377g.f59934a ? eVar : (AbstractC19371e) context.mo11413a(eVar, CoroutineContext$plus$1.INSTANCE);
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J5\u0010\u0006\u001a\u0002H\u0007\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u0002H\u00072\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002H\u00070\nH\u0016¢\u0006\u0002\u0010\u000bJ(\u0010\f\u001a\u0004\u0018\u0001H\r\"\b\b\u0000\u0010\r*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\r0\u0003H\u0096\u0002¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016R\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010"}, m10020e = {"Lkotlin/coroutines/experimental/CoroutineContext$Element;", "Lkotlin/coroutines/experimental/CoroutineContext;", TransferTable.f7663g, "Lkotlin/coroutines/experimental/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/experimental/CoroutineContext$Key;", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "get", "E", "(Lkotlin/coroutines/experimental/CoroutineContext$Key;)Lkotlin/coroutines/experimental/CoroutineContext$Element;", "minusKey", "kotlin-stdlib-coroutines"})
    /* renamed from: kotlin.coroutines.experimental.e$b */
    /* loaded from: classes.dex */
    public interface AbstractC19373b extends AbstractC19371e {
        @Override // kotlin.coroutines.experimental.AbstractC19371e
        /* renamed from: a */
        <R> R mo11413a(R r, @AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19373b, ? extends R> mVar);

        @Override // kotlin.coroutines.experimental.AbstractC19371e
        @AbstractC21187e
        /* renamed from: a */
        <E extends AbstractC19373b> E mo11412a(@AbstractC21186d AbstractC19375c<E> cVar);

        @AbstractC21186d
        /* renamed from: a */
        AbstractC19375c<?> mo11427a();

        @Override // kotlin.coroutines.experimental.AbstractC19371e
        @AbstractC21186d
        /* renamed from: b */
        AbstractC19371e mo11410b(@AbstractC21186d AbstractC19375c<?> cVar);

        @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3})
        /* renamed from: kotlin.coroutines.experimental.e$b$a */
        /* loaded from: classes.dex */
        public static final class C19374a {
            @AbstractC21186d
            /* renamed from: a */
            public static AbstractC19371e m11424a(AbstractC19373b bVar, @AbstractC21186d AbstractC19371e context) {
                C19563ae.m10736f(context, "context");
                return C19372a.m11428a(bVar, context);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @AbstractC21187e
            /* renamed from: a */
            public static <E extends AbstractC19373b> E m11425a(AbstractC19373b bVar, @AbstractC21186d AbstractC19375c<E> key) {
                C19563ae.m10736f(key, "key");
                if (bVar.mo11427a() != key) {
                    return null;
                }
                if (bVar != 0) {
                    return bVar;
                }
                throw new TypeCastException("null cannot be cast to non-null type E");
            }

            /* renamed from: a */
            public static <R> R m11426a(AbstractC19373b bVar, R r, @AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19373b, ? extends R> operation) {
                C19563ae.m10736f(operation, "operation");
                return operation.invoke(r, bVar);
            }

            @AbstractC21186d
            /* renamed from: b */
            public static AbstractC19371e m11423b(AbstractC19373b bVar, @AbstractC21186d AbstractC19375c<?> key) {
                C19563ae.m10736f(key, "key");
                AbstractC19375c<?> a = bVar.mo11427a();
                AbstractC19371e eVar = bVar;
                if (a == key) {
                    eVar = C19377g.f59934a;
                }
                return eVar;
            }
        }
    }
}
