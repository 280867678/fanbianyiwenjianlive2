package kotlin.coroutines.jvm.internal;

import com.lody.virtual.server.p371pm.VUserManagerService;
import java.lang.reflect.Method;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DebugMetadata.kt */
/* loaded from: classes.dex */
public final class ModuleNameRetriever {

    /* renamed from: b */
    public static Cache f40456b;
    @NotNull

    /* renamed from: c */
    public static final ModuleNameRetriever f40457c = new ModuleNameRetriever();

    /* renamed from: a */
    public static final Cache f40455a = new Cache(null, null, null);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DebugMetadata.kt */
    /* loaded from: classes.dex */
    public static final class Cache {
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: a */
        public final Method f40458a;
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: b */
        public final Method f40459b;
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: c */
        public final Method f40460c;

        public Cache(@Nullable Method method, @Nullable Method method2, @Nullable Method method3) {
            this.f40458a = method;
            this.f40459b = method2;
            this.f40460c = method3;
        }
    }

    /* renamed from: a */
    public final Cache m3996a(BaseContinuationImpl baseContinuationImpl) {
        try {
            Cache cache = new Cache(Class.class.getDeclaredMethod("getModule", new Class[0]), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod(VUserManagerService.TAG_NAME, new Class[0]));
            f40456b = cache;
            return cache;
        } catch (Exception unused) {
            Cache cache2 = f40455a;
            f40456b = cache2;
            return cache2;
        }
    }

    @Nullable
    /* renamed from: b */
    public final String m3995b(@NotNull BaseContinuationImpl continuation) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        Intrinsics.m3923c(continuation, "continuation");
        Cache cache = f40456b;
        if (cache == null) {
            cache = m3996a(continuation);
        }
        if (cache == f40455a || (method = cache.f40458a) == null || (invoke = method.invoke(continuation.getClass(), new Object[0])) == null || (method2 = cache.f40459b) == null || (invoke2 = method2.invoke(invoke, new Object[0])) == null) {
            return null;
        }
        Method method3 = cache.f40460c;
        Object invoke3 = method3 != null ? method3.invoke(invoke2, new Object[0]) : null;
        if (!(invoke3 instanceof String)) {
            invoke3 = null;
        }
        return (String) invoke3;
    }
}
