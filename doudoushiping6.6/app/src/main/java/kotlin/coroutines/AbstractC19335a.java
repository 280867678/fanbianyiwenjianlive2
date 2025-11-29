package kotlin.coroutines;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.coroutines.AbstractC19342e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m10020e = {"Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlin/coroutines/CoroutineContext$Element;", TransferTable.f7663g, "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)V", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "kotlin-stdlib"})
/* renamed from: kotlin.coroutines.a */
/* loaded from: classes.dex */
public abstract class AbstractC19335a implements AbstractC19342e.AbstractC19344b {
    @AbstractC21186d

    /* renamed from: a */
    private final AbstractC19342e.AbstractC19346c<?> f59902a;

    public AbstractC19335a(@AbstractC21186d AbstractC19342e.AbstractC19346c<?> key) {
        C19563ae.m10736f(key, "key");
        this.f59902a = key;
    }

    @Override // kotlin.coroutines.AbstractC19342e.AbstractC19344b
    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19342e.AbstractC19346c<?> mo11456a() {
        return this.f59902a;
    }

    @Override // kotlin.coroutines.AbstractC19342e.AbstractC19344b, kotlin.coroutines.AbstractC19342e
    public <R> R fold(R r, @AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19342e.AbstractC19344b, ? extends R> operation) {
        C19563ae.m10736f(operation, "operation");
        return (R) AbstractC19342e.AbstractC19344b.C19345a.m11479a(this, r, operation);
    }

    @Override // kotlin.coroutines.AbstractC19342e.AbstractC19344b, kotlin.coroutines.AbstractC19342e
    @AbstractC21187e
    public <E extends AbstractC19342e.AbstractC19344b> E get(@AbstractC21186d AbstractC19342e.AbstractC19346c<E> key) {
        C19563ae.m10736f(key, "key");
        return (E) AbstractC19342e.AbstractC19344b.C19345a.m11478a(this, key);
    }

    @Override // kotlin.coroutines.AbstractC19342e.AbstractC19344b, kotlin.coroutines.AbstractC19342e
    @AbstractC21186d
    public AbstractC19342e minusKey(@AbstractC21186d AbstractC19342e.AbstractC19346c<?> key) {
        C19563ae.m10736f(key, "key");
        return AbstractC19342e.AbstractC19344b.C19345a.m11476b(this, key);
    }

    @Override // kotlin.coroutines.AbstractC19342e
    @AbstractC21186d
    public AbstractC19342e plus(@AbstractC21186d AbstractC19342e context) {
        C19563ae.m10736f(context, "context");
        return AbstractC19342e.AbstractC19344b.C19345a.m11477a(this, context);
    }
}
