package kotlin.coroutines;

import android.support.p014f.C0460a;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19147ag;
import kotlin.C19193bi;
import kotlin.NotImplementedError;
import kotlin.Result;
import kotlin.coroutines.intrinsics.C19397a;
import kotlin.coroutines.jvm.internal.C19405f;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19560ab;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a<\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\u00012\u001a\b\u0004\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\f\u0012\u0004\u0012\u00020\r0\u000bH\u0087\bø\u0001\u0000\u001a3\u0010\u000e\u001a\u0002H\b\"\u0004\b\u0000\u0010\b2\u001a\b\u0004\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0007\u0012\u0004\u0012\u00020\r0\u000bH\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0010\u001aD\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0007\"\u0004\b\u0000\u0010\b*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a]\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0007\"\u0004\b\u0000\u0010\u0015\"\u0004\b\u0001\u0010\b*#\b\u0001\u0012\u0004\u0012\u0002H\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0016¢\u0006\u0002\b\u00172\u0006\u0010\u0018\u001a\u0002H\u00152\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0019\u001a&\u0010\u001a\u001a\u00020\r\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\u00072\u0006\u0010\u001b\u001a\u0002H\bH\u0087\b¢\u0006\u0002\u0010\u001c\u001a!\u0010\u001d\u001a\u00020\r\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\u00072\u0006\u0010\u001e\u001a\u00020\u001fH\u0087\b\u001a>\u0010 \u001a\u00020\r\"\u0004\b\u0000\u0010\b*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007H\u0007ø\u0001\u0000¢\u0006\u0002\u0010!\u001aW\u0010 \u001a\u00020\r\"\u0004\b\u0000\u0010\u0015\"\u0004\b\u0001\u0010\b*#\b\u0001\u0012\u0004\u0012\u0002H\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0016¢\u0006\u0002\b\u00172\u0006\u0010\u0018\u001a\u0002H\u00152\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\"\"\u001b\u0010\u0000\u001a\u00020\u00018Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006#"}, m10020e = {"coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext$annotations", "()V", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Continuation", "Lkotlin/coroutines/Continuation;", C0460a.f1912er, "context", "resumeWith", "Lkotlin/Function1;", "Lkotlin/Result;", "", "suspendCoroutine", "block", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCoroutine", "", "completion", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "R", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "receiver", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "resume", "value", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", "resumeWithException", "exception", "", "startCoroutine", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "kotlin-stdlib"})
/* renamed from: kotlin.coroutines.d */
/* loaded from: classes.dex */
public final class C19340d {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    public static /* synthetic */ void m11490a() {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final <T> void m11489a(@AbstractC21186d AbstractC19336b<? super T> bVar, T t) {
        Result.C19115a aVar = Result.Companion;
        bVar.resumeWith(Result.m73603constructorimpl(t));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final <T> void m11488a(@AbstractC21186d AbstractC19336b<? super T> bVar, Throwable th) {
        Result.C19115a aVar = Result.Companion;
        bVar.resumeWith(Result.m73603constructorimpl(C19147ag.m14494a(th)));
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\nR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m10020e = {"kotlin/coroutines/ContinuationKt$Continuation$1", "Lkotlin/coroutines/Continuation;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "resumeWith", "", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "kotlin-stdlib"})
    /* renamed from: kotlin.coroutines.d$a */
    /* loaded from: classes.dex */
    public static final class C19341a implements AbstractC19336b<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC19342e f59905a;

        /* renamed from: b */
        final /* synthetic */ AbstractC19518b f59906b;

        public C19341a(AbstractC19342e eVar, AbstractC19518b bVar) {
            this.f59905a = eVar;
            this.f59906b = bVar;
        }

        @Override // kotlin.coroutines.AbstractC19336b
        @AbstractC21186d
        public AbstractC19342e getContext() {
            return this.f59905a;
        }

        @Override // kotlin.coroutines.AbstractC19336b
        public void resumeWith(@AbstractC21186d Object obj) {
            this.f59906b.invoke(Result.m73602boximpl(obj));
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final <T> AbstractC19336b<T> m11487a(AbstractC19342e eVar, AbstractC19518b<? super Result<? extends T>, C19193bi> bVar) {
        return new C19341a(eVar, bVar);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19336b<C19193bi> m11486a(@AbstractC21186d AbstractC19518b<? super AbstractC19336b<? super T>, ? extends Object> createCoroutine, @AbstractC21186d AbstractC19336b<? super T> completion) {
        C19563ae.m10736f(createCoroutine, "$this$createCoroutine");
        C19563ae.m10736f(completion, "completion");
        return new C19389g(C19397a.m11391a(C19397a.m11389a(createCoroutine, completion)), C19397a.m11384b());
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final <R, T> AbstractC19336b<C19193bi> m11485a(@AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19336b<? super T>, ? extends Object> createCoroutine, R r, @AbstractC21186d AbstractC19336b<? super T> completion) {
        C19563ae.m10736f(createCoroutine, "$this$createCoroutine");
        C19563ae.m10736f(completion, "completion");
        return new C19389g(C19397a.m11391a(C19397a.m11388a(createCoroutine, r, completion)), C19397a.m11384b());
    }

    @AbstractC19148ah(m14484a = "1.3")
    /* renamed from: b */
    public static final <T> void m11483b(@AbstractC21186d AbstractC19518b<? super AbstractC19336b<? super T>, ? extends Object> startCoroutine, @AbstractC21186d AbstractC19336b<? super T> completion) {
        C19563ae.m10736f(startCoroutine, "$this$startCoroutine");
        C19563ae.m10736f(completion, "completion");
        AbstractC19336b a = C19397a.m11391a(C19397a.m11389a(startCoroutine, completion));
        C19193bi biVar = C19193bi.f59810a;
        Result.C19115a aVar = Result.Companion;
        a.resumeWith(Result.m73603constructorimpl(biVar));
    }

    @AbstractC19148ah(m14484a = "1.3")
    /* renamed from: b */
    public static final <R, T> void m11482b(@AbstractC21186d AbstractC19529m<? super R, ? super AbstractC19336b<? super T>, ? extends Object> startCoroutine, R r, @AbstractC21186d AbstractC19336b<? super T> completion) {
        C19563ae.m10736f(startCoroutine, "$this$startCoroutine");
        C19563ae.m10736f(completion, "completion");
        AbstractC19336b a = C19397a.m11391a(C19397a.m11388a(startCoroutine, r, completion));
        C19193bi biVar = C19193bi.f59810a;
        Result.C19115a aVar = Result.Companion;
        a.resumeWith(Result.m73603constructorimpl(biVar));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: c */
    private static final <T> Object m11481c(AbstractC19518b<? super AbstractC19336b<? super T>, C19193bi> bVar, AbstractC19336b<? super T> bVar2) {
        C19560ab.m10778a(0);
        C19389g gVar = new C19389g(C19397a.m11391a(bVar2));
        bVar.invoke(gVar);
        Object a = gVar.m11393a();
        if (a == C19397a.m11384b()) {
            C19405f.m11359c(bVar2);
        }
        C19560ab.m10778a(1);
        return a;
    }

    /* renamed from: b */
    private static final AbstractC19342e m11484b() {
        throw new NotImplementedError("Implemented as intrinsic");
    }
}
