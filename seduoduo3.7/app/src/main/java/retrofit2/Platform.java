package retrofit2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import retrofit2.CallAdapter;
import retrofit2.Converter;

/* loaded from: classes3.dex */
public class Platform {

    /* renamed from: a */
    public static final Platform f44539a = m206d();

    /* renamed from: b */
    public final boolean f44540b;

    /* renamed from: c */
    public final Constructor<MethodHandles.Lookup> f44541c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class Android extends Platform {

        /* loaded from: classes3.dex */
        static final class MainThreadExecutor implements Executor {

            /* renamed from: a */
            public final Handler f44542a = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f44542a.post(runnable);
            }
        }

        public Android() {
            super(Build.VERSION.SDK_INT >= 24);
        }

        @Override // retrofit2.Platform
        /* renamed from: a */
        public Executor mo204a() {
            return new MainThreadExecutor();
        }

        @Override // retrofit2.Platform
        /* renamed from: a */
        public Object mo203a(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
            if (Build.VERSION.SDK_INT >= 26) {
                return Platform.super.mo203a(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }
    }

    public Platform(boolean z) {
        this.f44540b = z;
        Constructor<MethodHandles.Lookup> constructor = null;
        if (z) {
            try {
                constructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
                constructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.f44541c = constructor;
    }

    /* renamed from: d */
    public static Platform m206d() {
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            return new Android();
        }
        return new Platform(true);
    }

    /* renamed from: e */
    public static Platform m205e() {
        return f44539a;
    }

    /* renamed from: a */
    public List<? extends CallAdapter.Factory> m209a(Executor executor) {
        DefaultCallAdapterFactory defaultCallAdapterFactory = new DefaultCallAdapterFactory(executor);
        return this.f44540b ? Arrays.asList(CompletableFutureCallAdapterFactory.f44449a, defaultCallAdapterFactory) : Collections.singletonList(defaultCallAdapterFactory);
    }

    /* renamed from: a */
    public Executor mo204a() {
        return null;
    }

    /* renamed from: b */
    public List<? extends Converter.Factory> m208b() {
        return this.f44540b ? Collections.singletonList(OptionalConverterFactory.f44494a) : Collections.emptyList();
    }

    /* renamed from: c */
    public int m207c() {
        return this.f44540b ? 1 : 0;
    }

    /* renamed from: a */
    public boolean m210a(Method method) {
        return this.f44540b && method.isDefault();
    }

    /* renamed from: a */
    public Object mo203a(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
        Constructor<MethodHandles.Lookup> constructor = this.f44541c;
        return (constructor != null ? constructor.newInstance(cls, -1) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }
}
