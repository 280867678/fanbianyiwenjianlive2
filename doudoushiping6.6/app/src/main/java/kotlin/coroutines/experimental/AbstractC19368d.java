package kotlin.coroutines.experimental;

import android.support.p014f.C0460a;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.coroutines.experimental.AbstractC19371e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.1")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003H&¨\u0006\u0007"}, m10020e = {"Lkotlin/coroutines/experimental/ContinuationInterceptor;", "Lkotlin/coroutines/experimental/CoroutineContext$Element;", "interceptContinuation", "Lkotlin/coroutines/experimental/Continuation;", C0460a.f1912er, "continuation", "Key", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.d */
/* loaded from: classes.dex */
public interface AbstractC19368d extends AbstractC19371e.AbstractC19373b {

    /* renamed from: a */
    public static final C19370b f59932a = C19370b.f59933a;

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3})
    /* renamed from: kotlin.coroutines.experimental.d$a */
    /* loaded from: classes.dex */
    public static final class C19369a {
        /* renamed from: a */
        public static <R> R m11432a(AbstractC19368d dVar, R r, @AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19371e.AbstractC19373b, ? extends R> operation) {
            C19563ae.m10736f(operation, "operation");
            return (R) AbstractC19371e.AbstractC19373b.C19374a.m11426a(dVar, r, operation);
        }

        @AbstractC21187e
        /* renamed from: a */
        public static <E extends AbstractC19371e.AbstractC19373b> E m11431a(AbstractC19368d dVar, @AbstractC21186d AbstractC19371e.AbstractC19375c<E> key) {
            C19563ae.m10736f(key, "key");
            return (E) AbstractC19371e.AbstractC19373b.C19374a.m11425a(dVar, key);
        }

        @AbstractC21186d
        /* renamed from: a */
        public static AbstractC19371e m11430a(AbstractC19368d dVar, @AbstractC21186d AbstractC19371e context) {
            C19563ae.m10736f(context, "context");
            return AbstractC19371e.AbstractC19373b.C19374a.m11424a(dVar, context);
        }

        @AbstractC21186d
        /* renamed from: b */
        public static AbstractC19371e m11429b(AbstractC19368d dVar, @AbstractC21186d AbstractC19371e.AbstractC19375c<?> key) {
            C19563ae.m10736f(key, "key");
            return AbstractC19371e.AbstractC19373b.C19374a.m11423b(dVar, key);
        }
    }

    @AbstractC21186d
    /* renamed from: a */
    <T> AbstractC19367c<T> mo11433a(@AbstractC21186d AbstractC19367c<? super T> cVar);

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m10020e = {"Lkotlin/coroutines/experimental/ContinuationInterceptor$Key;", "Lkotlin/coroutines/experimental/CoroutineContext$Key;", "Lkotlin/coroutines/experimental/ContinuationInterceptor;", "()V", "kotlin-stdlib-coroutines"})
    /* renamed from: kotlin.coroutines.experimental.d$b */
    /* loaded from: classes.dex */
    public static final class C19370b implements AbstractC19371e.AbstractC19375c<AbstractC19368d> {

        /* renamed from: a */
        static final /* synthetic */ C19370b f59933a = new C19370b();

        private C19370b() {
        }
    }
}
