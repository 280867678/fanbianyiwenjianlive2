package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CoroutineExceptionHandler.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, m3940d2 = {"Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext$Element;", "handleException", "", "context", "Lkotlin/coroutines/CoroutineContext;", "exception", "", "Key", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* loaded from: classes2.dex */
public interface CoroutineExceptionHandler extends CoroutineContext.Element {

    /* renamed from: a */
    public static final C7008b f35385a = C7008b.f35386a;

    /* compiled from: CoroutineExceptionHandler.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3939k = 3, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.CoroutineExceptionHandler$a */
    /* loaded from: classes2.dex */
    public static final class C7007a {
        /* renamed from: a */
        public static <R> R m3914a(CoroutineExceptionHandler coroutineExceptionHandler, R r, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
            Intrinsics.checkParameterIsNotNull(operation, "operation");
            return (R) CoroutineContext.Element.DefaultImpls.fold(coroutineExceptionHandler, r, operation);
        }

        @Nullable
        /* renamed from: a */
        public static <E extends CoroutineContext.Element> E m3913a(CoroutineExceptionHandler coroutineExceptionHandler, @NotNull CoroutineContext.Key<E> key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            return (E) CoroutineContext.Element.DefaultImpls.get(coroutineExceptionHandler, key);
        }

        @NotNull
        /* renamed from: a */
        public static CoroutineContext m3912a(CoroutineExceptionHandler coroutineExceptionHandler, @NotNull CoroutineContext context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            return CoroutineContext.Element.DefaultImpls.plus(coroutineExceptionHandler, context);
        }

        @NotNull
        /* renamed from: b */
        public static CoroutineContext m3911b(CoroutineExceptionHandler coroutineExceptionHandler, @NotNull CoroutineContext.Key<?> key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            return CoroutineContext.Element.DefaultImpls.minusKey(coroutineExceptionHandler, key);
        }
    }

    void handleException(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th);

    /* compiled from: CoroutineExceptionHandler.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m3940d2 = {"Lkotlinx/coroutines/CoroutineExceptionHandler$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "()V", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.CoroutineExceptionHandler$b */
    /* loaded from: classes2.dex */
    public static final class C7008b implements CoroutineContext.Key<CoroutineExceptionHandler> {

        /* renamed from: a */
        static final /* synthetic */ C7008b f35386a = new C7008b();

        private C7008b() {
        }
    }
}
