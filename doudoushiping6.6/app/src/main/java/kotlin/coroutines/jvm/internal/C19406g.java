package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;
import kotlin.AbstractC19741t;
import kotlin.jvm.AbstractC19542c;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bR\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m10020e = {"Lkotlin/coroutines/jvm/internal/ModuleNameRetriever;", "", "()V", "cache", "Lkotlin/coroutines/jvm/internal/ModuleNameRetriever$Cache;", "notOnJava9", "buildCache", "continuation", "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "getModuleName", "", "Cache", "kotlin-stdlib"})
/* renamed from: kotlin.coroutines.jvm.internal.g */
/* loaded from: classes.dex */
public final class C19406g {
    @AbstractC19542c
    @AbstractC21187e

    /* renamed from: a */
    public static C19407a f59961a;

    /* renamed from: b */
    public static final C19406g f59962b = new C19406g();

    /* renamed from: c */
    private static final C19407a f59963c = new C19407a(null, null, null);

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m10020e = {"Lkotlin/coroutines/jvm/internal/ModuleNameRetriever$Cache;", "", "getModuleMethod", "Ljava/lang/reflect/Method;", "getDescriptorMethod", "nameMethod", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "kotlin-stdlib"})
    /* renamed from: kotlin.coroutines.jvm.internal.g$a */
    /* loaded from: classes.dex */
    public static final class C19407a {
        @AbstractC19542c
        @AbstractC21187e

        /* renamed from: a */
        public final Method f59964a;
        @AbstractC19542c
        @AbstractC21187e

        /* renamed from: b */
        public final Method f59965b;
        @AbstractC19542c
        @AbstractC21187e

        /* renamed from: c */
        public final Method f59966c;

        public C19407a(@AbstractC21187e Method method, @AbstractC21187e Method method2, @AbstractC21187e Method method3) {
            this.f59964a = method;
            this.f59965b = method2;
            this.f59966c = method3;
        }
    }

    private C19406g() {
    }

    @AbstractC21187e
    /* renamed from: a */
    public final String m11358a(@AbstractC21186d BaseContinuationImpl continuation) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        C19563ae.m10736f(continuation, "continuation");
        C19407a aVar = f59961a;
        if (aVar == null) {
            aVar = m11357b(continuation);
        }
        if (aVar == f59963c || (method = aVar.f59964a) == null || (invoke = method.invoke(continuation.getClass(), new Object[0])) == null || (method2 = aVar.f59965b) == null || (invoke2 = method2.invoke(invoke, new Object[0])) == null) {
            return null;
        }
        Method method3 = aVar.f59966c;
        Object invoke3 = method3 != null ? method3.invoke(invoke2, new Object[0]) : null;
        if (!(invoke3 instanceof String)) {
            invoke3 = null;
        }
        return (String) invoke3;
    }

    /* renamed from: b */
    private final C19407a m11357b(BaseContinuationImpl baseContinuationImpl) {
        try {
            C19407a aVar = new C19407a(Class.class.getDeclaredMethod("getModule", new Class[0]), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            f59961a = aVar;
            return aVar;
        } catch (Exception unused) {
            C19407a aVar2 = f59963c;
            f59961a = aVar2;
            return aVar2;
        }
    }
}
