package kotlin.coroutines.experimental.p498b;

import android.support.p014f.C0460a;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import kotlin.AbstractC19741t;
import kotlin.coroutines.AbstractC19337c;
import kotlin.coroutines.experimental.AbstractC19367c;
import kotlin.coroutines.experimental.AbstractC19368d;
import kotlin.coroutines.experimental.AbstractC19371e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\r0\f\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m10020e = {"Lkotlin/coroutines/experimental/migration/ExperimentalContinuationInterceptorMigration;", "Lkotlin/coroutines/experimental/ContinuationInterceptor;", "interceptor", "Lkotlin/coroutines/ContinuationInterceptor;", "(Lkotlin/coroutines/ContinuationInterceptor;)V", "getInterceptor", "()Lkotlin/coroutines/ContinuationInterceptor;", TransferTable.f7663g, "Lkotlin/coroutines/experimental/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/experimental/CoroutineContext$Key;", "interceptContinuation", "Lkotlin/coroutines/experimental/Continuation;", C0460a.f1912er, "continuation", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.b.f */
/* loaded from: classes.dex */
public final class C19362f implements AbstractC19368d {
    @AbstractC21186d

    /* renamed from: b */
    private final AbstractC19337c f59926b;

    public C19362f(@AbstractC21186d AbstractC19337c interceptor) {
        C19563ae.m10736f(interceptor, "interceptor");
        this.f59926b = interceptor;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e.AbstractC19373b, kotlin.coroutines.experimental.AbstractC19371e
    /* renamed from: a */
    public <R> R mo11413a(R r, @AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19371e.AbstractC19373b, ? extends R> operation) {
        C19563ae.m10736f(operation, "operation");
        return (R) AbstractC19368d.C19369a.m11432a(this, r, operation);
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e.AbstractC19373b, kotlin.coroutines.experimental.AbstractC19371e
    @AbstractC21187e
    /* renamed from: a */
    public <E extends AbstractC19371e.AbstractC19373b> E mo11412a(@AbstractC21186d AbstractC19371e.AbstractC19375c<E> key) {
        C19563ae.m10736f(key, "key");
        return (E) AbstractC19368d.C19369a.m11431a(this, key);
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e
    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19371e mo11411a(@AbstractC21186d AbstractC19371e context) {
        C19563ae.m10736f(context, "context");
        return AbstractC19368d.C19369a.m11430a(this, context);
    }

    @AbstractC21186d
    /* renamed from: b */
    public final AbstractC19337c m11441b() {
        return this.f59926b;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e.AbstractC19373b, kotlin.coroutines.experimental.AbstractC19371e
    @AbstractC21186d
    /* renamed from: b */
    public AbstractC19371e mo11410b(@AbstractC21186d AbstractC19371e.AbstractC19375c<?> key) {
        C19563ae.m10736f(key, "key");
        return AbstractC19368d.C19369a.m11429b(this, key);
    }

    @Override // kotlin.coroutines.experimental.AbstractC19371e.AbstractC19373b
    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19371e.AbstractC19375c<?> mo11427a() {
        return AbstractC19368d.f59932a;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19368d
    @AbstractC21186d
    /* renamed from: a */
    public <T> AbstractC19367c<T> mo11433a(@AbstractC21186d AbstractC19367c<? super T> continuation) {
        C19563ae.m10736f(continuation, "continuation");
        return C19359d.m11451a(this.f59926b.mo11455a(C19359d.m11448a(continuation)));
    }
}
