package kotlin.coroutines.experimental;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.coroutines.experimental.AbstractC19371e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.1")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J5\u0010\u0003\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u0002H\u00042\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00040\u0007H\u0016¢\u0006\u0002\u0010\tJ(\u0010\n\u001a\u0004\u0018\u0001H\u000b\"\b\b\u0000\u0010\u000b*\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\rH\u0096\u0002¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0014\u0010\u0011\u001a\u00020\u00012\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rH\u0016J\u0011\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016¨\u0006\u0016"}, m10020e = {"Lkotlin/coroutines/experimental/EmptyCoroutineContext;", "Lkotlin/coroutines/experimental/CoroutineContext;", "()V", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "Lkotlin/coroutines/experimental/CoroutineContext$Element;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "get", "E", TransferTable.f7663g, "Lkotlin/coroutines/experimental/CoroutineContext$Key;", "(Lkotlin/coroutines/experimental/CoroutineContext$Key;)Lkotlin/coroutines/experimental/CoroutineContext$Element;", "hashCode", "", "minusKey", "plus", "context", "toString", "", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.g */
/* loaded from: classes.dex */
public final class C19377g implements AbstractC19371e {

    /* renamed from: a */
    public static final C19377g f59934a = new C19377g();

    @Override // kotlin.coroutines.experimental.AbstractC19371e
    /* renamed from: a */
    public <R> R mo11413a(R r, @AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19371e.AbstractC19373b, ? extends R> operation) {
        C19563ae.m10736f(operation, "operation");
        return r;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e
    @AbstractC21187e
    /* renamed from: a */
    public <E extends AbstractC19371e.AbstractC19373b> E mo11412a(@AbstractC21186d AbstractC19371e.AbstractC19375c<E> key) {
        C19563ae.m10736f(key, "key");
        return null;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e
    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19371e mo11411a(@AbstractC21186d AbstractC19371e context) {
        C19563ae.m10736f(context, "context");
        return context;
    }

    public int hashCode() {
        return 0;
    }

    @AbstractC21186d
    public String toString() {
        return "EmptyCoroutineContext";
    }

    private C19377g() {
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e
    @AbstractC21186d
    /* renamed from: b */
    public AbstractC19371e mo11410b(@AbstractC21186d AbstractC19371e.AbstractC19375c<?> key) {
        C19563ae.m10736f(key, "key");
        return this;
    }
}
