package retrofit2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.AbstractC21753d;
import retrofit2.AbstractC21763g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: retrofit2.o */
/* loaded from: classes3.dex */
public class C21798o {

    /* renamed from: a */
    private static final C21798o f67508a = m330f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo328a(Method method) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public Executor mo329b() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo325c() {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int mo323e() {
        return 0;
    }

    C21798o() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C21798o m331a() {
        return f67508a;
    }

    /* renamed from: f */
    private static C21798o m330f() {
        try {
            Class.forName("android.os.Build");
            if (Build.VERSION.SDK_INT != 0) {
                return new C21799a();
            }
        } catch (ClassNotFoundException unused) {
        }
        try {
            Class.forName("java.util.Optional");
            return new C21801b();
        } catch (ClassNotFoundException unused2) {
            return new C21798o();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<? extends AbstractC21753d.AbstractC21754a> mo326a(@Nullable Executor executor) {
        if (executor != null) {
            return Collections.singletonList(new C21767i(executor));
        }
        return Collections.singletonList(C21765h.f67445a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public List<? extends AbstractC21763g.AbstractC21764a> mo324d() {
        return Collections.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public Object mo327a(Method method, Class<?> cls, Object obj, @Nullable Object... objArr) throws Throwable {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @IgnoreJRERequirement
    /* renamed from: retrofit2.o$b */
    /* loaded from: classes3.dex */
    public static class C21801b extends C21798o {
        @Override // retrofit2.C21798o
        /* renamed from: c */
        int mo325c() {
            return 2;
        }

        @Override // retrofit2.C21798o
        /* renamed from: e */
        int mo323e() {
            return 1;
        }

        C21801b() {
        }

        @Override // retrofit2.C21798o
        /* renamed from: a */
        boolean mo328a(Method method) {
            return method.isDefault();
        }

        @Override // retrofit2.C21798o
        /* renamed from: a */
        Object mo327a(Method method, Class<?> cls, Object obj, @Nullable Object... objArr) throws Throwable {
            Constructor declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            return ((MethodHandles.Lookup) declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
        }

        @Override // retrofit2.C21798o
        /* renamed from: a */
        List<? extends AbstractC21753d.AbstractC21754a> mo326a(@Nullable Executor executor) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(C21756f.f67434a);
            if (executor != null) {
                arrayList.add(new C21767i(executor));
            } else {
                arrayList.add(C21765h.f67445a);
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // retrofit2.C21798o
        /* renamed from: d */
        List<? extends AbstractC21763g.AbstractC21764a> mo324d() {
            return Collections.singletonList(C21780m.f67480a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: retrofit2.o$a */
    /* loaded from: classes3.dex */
    public static class C21799a extends C21798o {
        C21799a() {
        }

        @Override // retrofit2.C21798o
        @IgnoreJRERequirement
        /* renamed from: a */
        boolean mo328a(Method method) {
            if (Build.VERSION.SDK_INT < 24) {
                return false;
            }
            return method.isDefault();
        }

        @Override // retrofit2.C21798o
        /* renamed from: b */
        public Executor mo329b() {
            return new ExecutorC21800a();
        }

        @Override // retrofit2.C21798o
        /* renamed from: a */
        List<? extends AbstractC21753d.AbstractC21754a> mo326a(@Nullable Executor executor) {
            if (executor != null) {
                C21767i iVar = new C21767i(executor);
                return Build.VERSION.SDK_INT >= 24 ? Arrays.asList(C21756f.f67434a, iVar) : Collections.singletonList(iVar);
            }
            throw new AssertionError();
        }

        @Override // retrofit2.C21798o
        /* renamed from: c */
        int mo325c() {
            return Build.VERSION.SDK_INT >= 24 ? 2 : 1;
        }

        @Override // retrofit2.C21798o
        /* renamed from: d */
        List<? extends AbstractC21763g.AbstractC21764a> mo324d() {
            if (Build.VERSION.SDK_INT >= 24) {
                return Collections.singletonList(C21780m.f67480a);
            }
            return Collections.emptyList();
        }

        @Override // retrofit2.C21798o
        /* renamed from: e */
        int mo323e() {
            return Build.VERSION.SDK_INT >= 24 ? 1 : 0;
        }

        /* renamed from: retrofit2.o$a$a */
        /* loaded from: classes.dex */
        static class ExecutorC21800a implements Executor {

            /* renamed from: a */
            private final Handler f67509a = new Handler(Looper.getMainLooper());

            ExecutorC21800a() {
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f67509a.post(runnable);
            }
        }
    }
}
