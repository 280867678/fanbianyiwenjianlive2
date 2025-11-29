package p472k;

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
import p472k.AbstractC7660e;
import p472k.AbstractC7669h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.q */
/* loaded from: classes2.dex */
public class C7715q {

    /* renamed from: a */
    private static final C7715q f27691a = m32544e();

    /* renamed from: b */
    private final boolean f27692b;
    @Nullable

    /* renamed from: c */
    private final Constructor<MethodHandles.Lookup> f27693c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.q$a */
    /* loaded from: classes2.dex */
    public static final class C7716a extends C7715q {

        /* renamed from: k.q$a$a */
        /* loaded from: classes2.dex */
        static final class ExecutorC7717a implements Executor {

            /* renamed from: a */
            private final Handler f27694a = new Handler(Looper.getMainLooper());

            ExecutorC7717a() {
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f27694a.post(runnable);
            }
        }

        C7716a() {
            super(Build.VERSION.SDK_INT >= 24);
        }

        @Override // p472k.C7715q
        /* renamed from: b */
        public Executor mo26327b() {
            return new ExecutorC7717a();
        }

        @Override // p472k.C7715q
        @Nullable
        /* renamed from: g */
        Object mo26330g(Method method, Class<?> cls, Object obj, Object... objArr) {
            if (Build.VERSION.SDK_INT >= 26) {
                return super.mo26330g(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }
    }

    C7715q(boolean z) {
        this.f27692b = z;
        Constructor<MethodHandles.Lookup> constructor = null;
        if (z) {
            try {
                constructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
                constructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.f27693c = constructor;
    }

    /* renamed from: e */
    private static C7715q m32544e() {
        return "Dalvik".equals(System.getProperty("java.vm.name")) ? new C7716a() : new C7715q(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static C7715q m32545f() {
        return f27691a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<? extends AbstractC7660e.AbstractC7661a> mo26326a(@Nullable Executor executor) {
        C7671i c7671i = new C7671i(executor);
        return this.f27692b ? Arrays.asList(C7663g.f27589a, c7671i) : Collections.singletonList(c7671i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public Executor mo26327b() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public List<? extends AbstractC7669h.AbstractC7670a> mo26328c() {
        return this.f27692b ? Collections.singletonList(C7695o.f27644a) : Collections.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int mo26329d() {
        return this.f27692b ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    @IgnoreJRERequirement
    /* renamed from: g */
    public Object mo26330g(Method method, Class<?> cls, Object obj, Object... objArr) {
        Constructor<MethodHandles.Lookup> constructor = this.f27693c;
        return (constructor != null ? constructor.newInstance(cls, -1) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @IgnoreJRERequirement
    /* renamed from: h */
    public boolean mo26331h(Method method) {
        return this.f27692b && method.isDefault();
    }
}
