package kotlin.coroutines.experimental.p498b;

import android.support.p014f.C0460a;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import kotlin.AbstractC19741t;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.AbstractC19337c;
import kotlin.coroutines.AbstractC19342e;
import kotlin.coroutines.experimental.AbstractC19368d;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\r0\f\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m10020e = {"Lkotlin/coroutines/experimental/migration/ContinuationInterceptorMigration;", "Lkotlin/coroutines/ContinuationInterceptor;", "interceptor", "Lkotlin/coroutines/experimental/ContinuationInterceptor;", "(Lkotlin/coroutines/experimental/ContinuationInterceptor;)V", "getInterceptor", "()Lkotlin/coroutines/experimental/ContinuationInterceptor;", TransferTable.f7663g, "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "interceptContinuation", "Lkotlin/coroutines/Continuation;", C0460a.f1912er, "continuation", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.b.b */
/* loaded from: classes.dex */
final class C19357b implements AbstractC19337c {
    @AbstractC21186d

    /* renamed from: b */
    private final AbstractC19368d f59921b;

    public C19357b(@AbstractC21186d AbstractC19368d interceptor) {
        C19563ae.m10736f(interceptor, "interceptor");
        this.f59921b = interceptor;
    }

    @AbstractC21186d
    /* renamed from: b */
    public final AbstractC19368d m11454b() {
        return this.f59921b;
    }

    @Override // kotlin.coroutines.AbstractC19337c
    /* renamed from: b */
    public void mo11453b(@AbstractC21186d AbstractC19336b<?> continuation) {
        C19563ae.m10736f(continuation, "continuation");
        AbstractC19337c.C19338a.m11494a(this, continuation);
    }

    @Override // kotlin.coroutines.AbstractC19342e.AbstractC19344b, kotlin.coroutines.AbstractC19342e
    public <R> R fold(R r, @AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19342e.AbstractC19344b, ? extends R> operation) {
        C19563ae.m10736f(operation, "operation");
        return (R) AbstractC19337c.C19338a.m11495a(this, r, operation);
    }

    @Override // kotlin.coroutines.AbstractC19337c, kotlin.coroutines.AbstractC19342e.AbstractC19344b, kotlin.coroutines.AbstractC19342e
    @AbstractC21187e
    public <E extends AbstractC19342e.AbstractC19344b> E get(@AbstractC21186d AbstractC19342e.AbstractC19346c<E> key) {
        C19563ae.m10736f(key, "key");
        return (E) AbstractC19337c.C19338a.m11493a(this, key);
    }

    @Override // kotlin.coroutines.AbstractC19337c, kotlin.coroutines.AbstractC19342e.AbstractC19344b, kotlin.coroutines.AbstractC19342e
    @AbstractC21186d
    public AbstractC19342e minusKey(@AbstractC21186d AbstractC19342e.AbstractC19346c<?> key) {
        C19563ae.m10736f(key, "key");
        return AbstractC19337c.C19338a.m11491b(this, key);
    }

    @Override // kotlin.coroutines.AbstractC19342e
    @AbstractC21186d
    public AbstractC19342e plus(@AbstractC21186d AbstractC19342e context) {
        C19563ae.m10736f(context, "context");
        return AbstractC19337c.C19338a.m11492a(this, context);
    }

    @Override // kotlin.coroutines.AbstractC19342e.AbstractC19344b
    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19342e.AbstractC19346c<?> mo11456a() {
        return AbstractC19337c.f59903a;
    }

    @Override // kotlin.coroutines.AbstractC19337c
    @AbstractC21186d
    /* renamed from: a */
    public <T> AbstractC19336b<T> mo11455a(@AbstractC21186d AbstractC19336b<? super T> continuation) {
        C19563ae.m10736f(continuation, "continuation");
        return C19359d.m11448a(this.f59921b.mo11433a(C19359d.m11451a(continuation)));
    }
}
