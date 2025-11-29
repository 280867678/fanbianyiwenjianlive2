package kotlin.coroutines;

import android.support.p014f.C0460a;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.coroutines.AbstractC19342e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fJ(\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0005H\u0096\u0002¢\u0006\u0002\u0010\u0006J\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\t0\b\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\bH&J\u0014\u0010\u000b\u001a\u00020\f2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016J\u0014\u0010\r\u001a\u00020\u000e2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¨\u0006\u0010"}, m10020e = {"Lkotlin/coroutines/ContinuationInterceptor;", "Lkotlin/coroutines/CoroutineContext$Element;", "get", "E", TransferTable.f7663g, "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "interceptContinuation", "Lkotlin/coroutines/Continuation;", C0460a.f1912er, "continuation", "minusKey", "Lkotlin/coroutines/CoroutineContext;", "releaseInterceptedContinuation", "", "Key", "kotlin-stdlib"})
/* renamed from: kotlin.coroutines.c */
/* loaded from: classes.dex */
public interface AbstractC19337c extends AbstractC19342e.AbstractC19344b {

    /* renamed from: a */
    public static final C19339b f59903a = C19339b.f59904a;

    @AbstractC21186d
    /* renamed from: a */
    <T> AbstractC19336b<T> mo11455a(@AbstractC21186d AbstractC19336b<? super T> bVar);

    /* renamed from: b */
    void mo11453b(@AbstractC21186d AbstractC19336b<?> bVar);

    @Override // kotlin.coroutines.AbstractC19342e.AbstractC19344b, kotlin.coroutines.AbstractC19342e
    @AbstractC21187e
    <E extends AbstractC19342e.AbstractC19344b> E get(@AbstractC21186d AbstractC19342e.AbstractC19346c<E> cVar);

    @Override // kotlin.coroutines.AbstractC19342e.AbstractC19344b, kotlin.coroutines.AbstractC19342e
    @AbstractC21186d
    AbstractC19342e minusKey(@AbstractC21186d AbstractC19342e.AbstractC19346c<?> cVar);

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m10020e = {"Lkotlin/coroutines/ContinuationInterceptor$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlin/coroutines/ContinuationInterceptor;", "()V", "kotlin-stdlib"})
    /* renamed from: kotlin.coroutines.c$b */
    /* loaded from: classes.dex */
    public static final class C19339b implements AbstractC19342e.AbstractC19346c<AbstractC19337c> {

        /* renamed from: a */
        static final /* synthetic */ C19339b f59904a = new C19339b();

        private C19339b() {
        }
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3})
    /* renamed from: kotlin.coroutines.c$a */
    /* loaded from: classes.dex */
    public static final class C19338a {
        /* renamed from: a */
        public static <R> R m11495a(AbstractC19337c cVar, R r, @AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19342e.AbstractC19344b, ? extends R> operation) {
            C19563ae.m10736f(operation, "operation");
            return (R) AbstractC19342e.AbstractC19344b.C19345a.m11479a(cVar, r, operation);
        }

        @AbstractC21186d
        /* renamed from: a */
        public static AbstractC19342e m11492a(AbstractC19337c cVar, @AbstractC21186d AbstractC19342e context) {
            C19563ae.m10736f(context, "context");
            return AbstractC19342e.AbstractC19344b.C19345a.m11477a(cVar, context);
        }

        /* renamed from: a */
        public static void m11494a(AbstractC19337c cVar, @AbstractC21186d AbstractC19336b<?> continuation) {
            C19563ae.m10736f(continuation, "continuation");
        }

        @AbstractC21187e
        /* renamed from: a */
        public static <E extends AbstractC19342e.AbstractC19344b> E m11493a(AbstractC19337c cVar, @AbstractC21186d AbstractC19342e.AbstractC19346c<E> key) {
            C19563ae.m10736f(key, "key");
            if (key != AbstractC19337c.f59903a) {
                return null;
            }
            if (cVar != null) {
                return cVar;
            }
            throw new TypeCastException("null cannot be cast to non-null type E");
        }

        @AbstractC21186d
        /* renamed from: b */
        public static AbstractC19342e m11491b(AbstractC19337c cVar, @AbstractC21186d AbstractC19342e.AbstractC19346c<?> key) {
            C19563ae.m10736f(key, "key");
            Object obj = cVar;
            if (key == AbstractC19337c.f59903a) {
                obj = EmptyCoroutineContext.INSTANCE;
            }
            return (AbstractC19342e) obj;
        }
    }
}
