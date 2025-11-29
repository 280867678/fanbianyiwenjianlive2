package com.google.android.exoplayer2.util;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.util.oa0;
import com.google.android.exoplayer2.util.ra0;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* loaded from: classes6.dex */
public class ab0 {
    public static final ab0 OooO0OO = OooO0o0();
    public final boolean OooO00o;
    @Nullable
    public final Constructor<MethodHandles.Lookup> OooO0O0;

    /* loaded from: classes6.dex */
    public static final class OooO00o extends ab0 {

        /* renamed from: com.google.android.exoplayer2.util.ab0$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class ExecutorC3010OooO00o implements Executor {
            public final Handler OooO0Oo = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.OooO0Oo.post(runnable);
            }
        }

        public OooO00o() {
            super(Build.VERSION.SDK_INT >= 24);
        }

        @Override // com.google.android.exoplayer2.util.ab0
        public Executor OooO0O0() {
            return new ExecutorC3010OooO00o();
        }

        @Override // com.google.android.exoplayer2.util.ab0
        @Nullable
        public Object OooO0oO(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
            if (Build.VERSION.SDK_INT >= 26) {
                return ab0.super.OooO0oO(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }
    }

    public ab0(boolean z) {
        this.OooO00o = z;
        Constructor<MethodHandles.Lookup> constructor = null;
        if (z) {
            try {
                constructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
                constructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.OooO0O0 = constructor;
    }

    public static ab0 OooO0o() {
        return OooO0OO;
    }

    public static ab0 OooO0o0() {
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            return new OooO00o();
        }
        return new ab0(true);
    }

    public List<? extends oa0.OooO00o> OooO00o(@Nullable Executor executor) {
        sa0 sa0Var = new sa0(executor);
        return this.OooO00o ? Arrays.asList(qa0.OooO00o, sa0Var) : Collections.singletonList(sa0Var);
    }

    @Nullable
    public Executor OooO0O0() {
        return null;
    }

    public List<? extends ra0.OooO00o> OooO0OO() {
        return this.OooO00o ? Collections.singletonList(ya0.OooO00o) : Collections.emptyList();
    }

    public int OooO0Oo() {
        return this.OooO00o ? 1 : 0;
    }

    @Nullable
    @IgnoreJRERequirement
    public Object OooO0oO(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
        Constructor<MethodHandles.Lookup> constructor = this.OooO0O0;
        return (constructor != null ? constructor.newInstance(cls, -1) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    @IgnoreJRERequirement
    public boolean OooO0oo(Method method) {
        return this.OooO00o && method.isDefault();
    }
}
