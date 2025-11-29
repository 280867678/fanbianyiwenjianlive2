package kotlin.coroutines.experimental.p498b;

import android.support.p014f.C0460a;
import kotlin.AbstractC19741t;
import kotlin.C19147ag;
import kotlin.Result;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.experimental.AbstractC19367c;
import kotlin.coroutines.experimental.AbstractC19371e;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, m10020e = {"Lkotlin/coroutines/experimental/migration/ExperimentalContinuationMigration;", C0460a.f1912er, "Lkotlin/coroutines/experimental/Continuation;", "continuation", "Lkotlin/coroutines/Continuation;", "(Lkotlin/coroutines/Continuation;)V", "context", "Lkotlin/coroutines/experimental/CoroutineContext;", "getContext", "()Lkotlin/coroutines/experimental/CoroutineContext;", "getContinuation", "()Lkotlin/coroutines/Continuation;", "resume", "", "value", "(Ljava/lang/Object;)V", "resumeWithException", "exception", "", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.b.g */
/* loaded from: classes.dex */
public final class C19363g<T> implements AbstractC19367c<T> {
    @AbstractC21186d

    /* renamed from: a */
    private final AbstractC19371e f59927a;
    @AbstractC21186d

    /* renamed from: b */
    private final AbstractC19336b<T> f59928b;

    /* JADX WARN: Multi-variable type inference failed */
    public C19363g(@AbstractC21186d AbstractC19336b<? super T> continuation) {
        C19563ae.m10736f(continuation, "continuation");
        this.f59928b = continuation;
        this.f59927a = C19359d.m11449a(this.f59928b.getContext());
    }

    @AbstractC21186d
    /* renamed from: a */
    public final AbstractC19336b<T> m11440a() {
        return this.f59928b;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19367c
    @AbstractC21186d
    public AbstractC19371e getContext() {
        return this.f59927a;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19367c
    public void resume(T t) {
        AbstractC19336b<T> bVar = this.f59928b;
        Result.C19115a aVar = Result.Companion;
        bVar.resumeWith(Result.m73603constructorimpl(t));
    }

    @Override // kotlin.coroutines.experimental.AbstractC19367c
    public void resumeWithException(@AbstractC21186d Throwable exception) {
        C19563ae.m10736f(exception, "exception");
        AbstractC19336b<T> bVar = this.f59928b;
        Result.C19115a aVar = Result.Companion;
        bVar.resumeWith(Result.m73603constructorimpl(C19147ag.m14494a(exception)));
    }
}
