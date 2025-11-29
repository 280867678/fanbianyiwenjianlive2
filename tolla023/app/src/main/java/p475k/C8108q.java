package p475k;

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
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p475k.AbstractC8053e;
import p475k.AbstractC8062h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.q */
/* loaded from: classes2.dex */
public class C8108q {

    /* renamed from: a */
    private static final C8108q f31412a = m335e();

    /* renamed from: b */
    private final boolean f31413b;
    @Nullable

    /* renamed from: c */
    private final Constructor<MethodHandles.Lookup> f31414c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.q$a */
    /* loaded from: classes2.dex */
    public static final class C8109a extends C8108q {

        /* renamed from: k.q$a$a */
        /* loaded from: classes2.dex */
        static final class ExecutorC8110a implements Executor {

            /* renamed from: a */
            private final Handler f31415a = new Handler(Looper.getMainLooper());

            ExecutorC8110a() {
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f31415a.post(runnable);
            }
        }

        C8109a() {
            super(Build.VERSION.SDK_INT >= 24);
        }

        @Override // p475k.C8108q
        /* renamed from: b */
        public Executor mo332b() {
            return new ExecutorC8110a();
        }

        @Override // p475k.C8108q
        @Nullable
        /* renamed from: g */
        Object mo331g(Method method, Class<?> cls, Object obj, Object... objArr) {
            if (Build.VERSION.SDK_INT >= 26) {
                return super.mo331g(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }
    }

    C8108q(boolean z) {
        this.f31413b = z;
        Constructor<MethodHandles.Lookup> constructor = null;
        if (z) {
            try {
                constructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
                constructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.f31414c = constructor;
    }

    /* renamed from: e */
    private static C8108q m335e() {
        return "Dalvik".equals(System.getProperty("java.vm.name")) ? new C8109a() : new C8108q(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static C8108q m334f() {
        return f31412a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<? extends AbstractC8053e.AbstractC8054a> m338a(@Nullable Executor executor) {
        C8064i c8064i = new C8064i(executor);
        return this.f31413b ? Arrays.asList(C8056g.f31310a, c8064i) : Collections.singletonList(c8064i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public Executor mo332b() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public List<? extends AbstractC8062h.AbstractC8063a> m337c() {
        return this.f31413b ? Collections.singletonList(C8088o.f31365a) : Collections.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m336d() {
        return this.f31413b ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    @IgnoreJRERequirement
    /* renamed from: g */
    public Object mo331g(Method method, Class<?> cls, Object obj, Object... objArr) {
        Constructor<MethodHandles.Lookup> constructor = this.f31414c;
        return (constructor != null ? constructor.newInstance(cls, -1) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @IgnoreJRERequirement
    /* renamed from: h */
    public boolean m333h(Method method) {
        return this.f31413b && method.isDefault();
    }
}
