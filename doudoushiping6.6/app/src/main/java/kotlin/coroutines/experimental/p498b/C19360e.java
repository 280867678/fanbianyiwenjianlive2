package kotlin.coroutines.experimental.p498b;

import kotlin.AbstractC19741t;
import kotlin.coroutines.AbstractC19342e;
import kotlin.coroutines.experimental.AbstractC19347a;
import kotlin.coroutines.experimental.AbstractC19371e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m10020e = {"Lkotlin/coroutines/experimental/migration/ExperimentalContextMigration;", "Lkotlin/coroutines/experimental/AbstractCoroutineContextElement;", "context", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;)V", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "Key", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.b.e */
/* loaded from: classes.dex */
final class C19360e extends AbstractC19347a {

    /* renamed from: a */
    public static final C19361a f59924a = new C19361a(null);
    @AbstractC21186d

    /* renamed from: b */
    private final AbstractC19342e f59925b;

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m10020e = {"Lkotlin/coroutines/experimental/migration/ExperimentalContextMigration$Key;", "Lkotlin/coroutines/experimental/CoroutineContext$Key;", "Lkotlin/coroutines/experimental/migration/ExperimentalContextMigration;", "()V", "kotlin-stdlib-coroutines"})
    /* renamed from: kotlin.coroutines.experimental.b.e$a */
    /* loaded from: classes.dex */
    public static final class C19361a implements AbstractC19371e.AbstractC19375c<C19360e> {
        private C19361a() {
        }

        public /* synthetic */ C19361a(C19599u uVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19360e(@AbstractC21186d AbstractC19342e context) {
        super(f59924a);
        C19563ae.m10736f(context, "context");
        this.f59925b = context;
    }

    @AbstractC21186d
    /* renamed from: b */
    public final AbstractC19342e m11442b() {
        return this.f59925b;
    }
}
