package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutineContext.kt */
/* loaded from: classes.dex */
public final class CoroutineContext$plus$1 extends Lambda implements Function2<CoroutineContext, CoroutineContext.Element, CoroutineContext> {

    /* renamed from: b */
    public static final CoroutineContext$plus$1 f40428b = new CoroutineContext$plus$1();

    public CoroutineContext$plus$1() {
        super(2);
    }

    @NotNull
    /* renamed from: a */
    public final CoroutineContext mo3665b(@NotNull CoroutineContext acc, @NotNull CoroutineContext.Element element) {
        Intrinsics.m3923c(acc, "acc");
        Intrinsics.m3923c(element, "element");
        CoroutineContext b = acc.mo4017b(element.getKey());
        if (b == EmptyCoroutineContext.f40429a) {
            return element;
        }
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) b.mo4018a(ContinuationInterceptor.f40424c);
        if (continuationInterceptor == null) {
            return new CombinedContext(b, element);
        }
        CoroutineContext b2 = b.mo4017b(ContinuationInterceptor.f40424c);
        return b2 == EmptyCoroutineContext.f40429a ? new CombinedContext(element, continuationInterceptor) : new CombinedContext(new CombinedContext(b2, element), continuationInterceptor);
    }
}
