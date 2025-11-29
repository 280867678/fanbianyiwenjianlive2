package tencent.p081bu;

import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* compiled from: Platform.java */
/* renamed from: tencent.bu.x */
/* loaded from: classes.dex */
public class C1217x {

    /* renamed from: c */
    public static final C1217x f6350c;

    /* renamed from: a */
    public final boolean f6351a;
    @Nullable

    /* renamed from: b */
    public final Constructor<MethodHandles.Lookup> f6352b;

    /* compiled from: Platform.java */
    /* renamed from: tencent.bu.x$a */
    /* loaded from: classes.dex */
    public static final class C1218a extends C1217x {

        /* compiled from: Platform.java */
        /* renamed from: tencent.bu.x$a$a */
        /* loaded from: classes.dex */
        public static final class ExecutorC1219a implements Executor {

            /* renamed from: a */
            public final Handler f6353a = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f6353a.post(runnable);
            }
        }

        public C1218a() {
            super(true);
        }

        @Override // tencent.p081bu.C1217x
        /* renamed from: a */
        public Executor mo9571a() {
            return new ExecutorC1219a();
        }

        @Override // tencent.p081bu.C1217x
        @Nullable
        /* renamed from: b */
        public Object mo9570b(Method method, Class<?> cls, Object obj, Object... objArr) {
            return C1217x.super.mo9570b(method, cls, obj, objArr);
        }
    }

    static {
        C1217x xVar;
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            xVar = new C1218a();
        } else {
            xVar = new C1217x(true);
        }
        f6350c = xVar;
    }

    public C1217x(boolean z) {
        this.f6351a = z;
        Constructor<MethodHandles.Lookup> constructor = null;
        if (z) {
            try {
                constructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
                constructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.f6352b = constructor;
    }

    @Nullable
    /* renamed from: a */
    public Executor mo9571a() {
        return null;
    }

    @Nullable
    @IgnoreJRERequirement
    /* renamed from: b */
    public Object mo9570b(Method method, Class<?> cls, Object obj, Object... objArr) {
        Constructor<MethodHandles.Lookup> constructor = this.f6352b;
        return (constructor != null ? constructor.newInstance(cls, -1) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }
}
