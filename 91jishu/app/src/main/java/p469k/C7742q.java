package p469k;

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
import p469k.AbstractC7687e;
import p469k.AbstractC7696h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.q */
/* loaded from: classes2.dex */
public class C7742q {

    /* renamed from: a */
    private static final C7742q f30540a = m303e();

    /* renamed from: b */
    private final boolean f30541b;
    @Nullable

    /* renamed from: c */
    private final Constructor<MethodHandles.Lookup> f30542c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.q$a */
    /* loaded from: classes2.dex */
    public static final class C7743a extends C7742q {

        /* renamed from: k.q$a$a */
        /* loaded from: classes2.dex */
        static final class ExecutorC7744a implements Executor {

            /* renamed from: a */
            private final Handler f30543a = new Handler(Looper.getMainLooper());

            ExecutorC7744a() {
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f30543a.post(runnable);
            }
        }

        C7743a() {
            super(Build.VERSION.SDK_INT >= 24);
        }

        @Override // p469k.C7742q
        /* renamed from: b */
        public Executor mo300b() {
            return new ExecutorC7744a();
        }

        @Override // p469k.C7742q
        @Nullable
        /* renamed from: g */
        Object mo299g(Method method, Class<?> cls, Object obj, Object... objArr) {
            if (Build.VERSION.SDK_INT >= 26) {
                return super.mo299g(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }
    }

    C7742q(boolean z) {
        this.f30541b = z;
        Constructor<MethodHandles.Lookup> constructor = null;
        if (z) {
            try {
                constructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
                constructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.f30542c = constructor;
    }

    /* renamed from: e */
    private static C7742q m303e() {
        return "Dalvik".equals(System.getProperty("java.vm.name")) ? new C7743a() : new C7742q(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static C7742q m302f() {
        return f30540a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<? extends AbstractC7687e.AbstractC7688a> m306a(@Nullable Executor executor) {
        C7698i c7698i = new C7698i(executor);
        return this.f30541b ? Arrays.asList(C7690g.f30438a, c7698i) : Collections.singletonList(c7698i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public Executor mo300b() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public List<? extends AbstractC7696h.AbstractC7697a> m305c() {
        return this.f30541b ? Collections.singletonList(C7722o.f30493a) : Collections.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m304d() {
        return this.f30541b ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    @IgnoreJRERequirement
    /* renamed from: g */
    public Object mo299g(Method method, Class<?> cls, Object obj, Object... objArr) {
        Constructor<MethodHandles.Lookup> constructor = this.f30542c;
        return (constructor != null ? constructor.newInstance(cls, -1) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @IgnoreJRERequirement
    /* renamed from: h */
    public boolean m301h(Method method) {
        return this.f30541b && method.isDefault();
    }
}
