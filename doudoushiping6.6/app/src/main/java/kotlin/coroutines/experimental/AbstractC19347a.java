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
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m10020e = {"Lkotlin/coroutines/experimental/AbstractCoroutineContextElement;", "Lkotlin/coroutines/experimental/CoroutineContext$Element;", TransferTable.f7663g, "Lkotlin/coroutines/experimental/CoroutineContext$Key;", "(Lkotlin/coroutines/experimental/CoroutineContext$Key;)V", "getKey", "()Lkotlin/coroutines/experimental/CoroutineContext$Key;", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.a */
/* loaded from: classes.dex */
public abstract class AbstractC19347a implements AbstractC19371e.AbstractC19373b {
    @AbstractC21186d

    /* renamed from: a */
    private final AbstractC19371e.AbstractC19375c<?> f59907a;

    public AbstractC19347a(@AbstractC21186d AbstractC19371e.AbstractC19375c<?> key) {
        C19563ae.m10736f(key, "key");
        this.f59907a = key;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e.AbstractC19373b, kotlin.coroutines.experimental.AbstractC19371e
    /* renamed from: a */
    public <R> R mo11413a(R r, @AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19371e.AbstractC19373b, ? extends R> operation) {
        C19563ae.m10736f(operation, "operation");
        return (R) AbstractC19371e.AbstractC19373b.C19374a.m11426a(this, r, operation);
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e.AbstractC19373b, kotlin.coroutines.experimental.AbstractC19371e
    @AbstractC21187e
    /* renamed from: a */
    public <E extends AbstractC19371e.AbstractC19373b> E mo11412a(@AbstractC21186d AbstractC19371e.AbstractC19375c<E> key) {
        C19563ae.m10736f(key, "key");
        return (E) AbstractC19371e.AbstractC19373b.C19374a.m11425a(this, key);
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e.AbstractC19373b
    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19371e.AbstractC19375c<?> mo11427a() {
        return this.f59907a;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e
    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19371e mo11411a(@AbstractC21186d AbstractC19371e context) {
        C19563ae.m10736f(context, "context");
        return AbstractC19371e.AbstractC19373b.C19374a.m11424a(this, context);
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e.AbstractC19373b, kotlin.coroutines.experimental.AbstractC19371e
    @AbstractC21186d
    /* renamed from: b */
    public AbstractC19371e mo11410b(@AbstractC21186d AbstractC19371e.AbstractC19375c<?> key) {
        C19563ae.m10736f(key, "key");
        return AbstractC19371e.AbstractC19373b.C19374a.m11423b(this, key);
    }
}
