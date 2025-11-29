package kotlin.coroutines.experimental.p498b;

import android.support.p014f.C0460a;
import kotlin.AbstractC19741t;
import kotlin.Result;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.AbstractC19342e;
import kotlin.coroutines.experimental.AbstractC19367c;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u001e\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m10020e = {"Lkotlin/coroutines/experimental/migration/ContinuationMigration;", C0460a.f1912er, "Lkotlin/coroutines/Continuation;", "continuation", "Lkotlin/coroutines/experimental/Continuation;", "(Lkotlin/coroutines/experimental/Continuation;)V", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getContinuation", "()Lkotlin/coroutines/experimental/Continuation;", "resumeWith", "", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.b.c */
/* loaded from: classes.dex */
public final class C19358c<T> implements AbstractC19336b<T> {
    @AbstractC21186d

    /* renamed from: a */
    private final AbstractC19342e f59922a;
    @AbstractC21186d

    /* renamed from: b */
    private final AbstractC19367c<T> f59923b;

    /* JADX WARN: Multi-variable type inference failed */
    public C19358c(@AbstractC21186d AbstractC19367c<? super T> continuation) {
        C19563ae.m10736f(continuation, "continuation");
        this.f59923b = continuation;
        this.f59922a = C19359d.m11446a(this.f59923b.getContext());
    }

    @AbstractC21186d
    /* renamed from: a */
    public final AbstractC19367c<T> m11452a() {
        return this.f59923b;
    }

    @Override // kotlin.coroutines.AbstractC19336b
    @AbstractC21186d
    public AbstractC19342e getContext() {
        return this.f59922a;
    }

    @Override // kotlin.coroutines.AbstractC19336b
    public void resumeWith(@AbstractC21186d Object obj) {
        if (Result.m73609isSuccessimpl(obj)) {
            this.f59923b.resume(obj);
        }
        Throwable th = Result.m73606exceptionOrNullimpl(obj);
        if (th != null) {
            this.f59923b.resumeWithException(th);
        }
    }
}
