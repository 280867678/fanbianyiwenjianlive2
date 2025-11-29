package androidx.lifecycle;

import android.app.Application;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;

/* renamed from: androidx.lifecycle.u */
/* loaded from: classes.dex */
public class ViewModelProvider {

    /* renamed from: a */
    private static final String f7022a = "androidx.lifecycle.ViewModelProvider.DefaultKey";

    /* renamed from: b */
    private final AbstractC0825b f7023b;

    /* renamed from: c */
    private final ViewModelStore f7024c;

    /* compiled from: ViewModelProvider.java */
    /* renamed from: androidx.lifecycle.u$b */
    /* loaded from: classes.dex */
    public interface AbstractC0825b {
        @NonNull
        /* renamed from: a */
        <T extends ViewModel> T mo37068a(@NonNull Class<T> cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewModelProvider.java */
    /* renamed from: androidx.lifecycle.u$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0826c implements AbstractC0825b {
        @NonNull
        /* renamed from: a */
        public abstract <T extends ViewModel> T m37108a(@NonNull String str, @NonNull Class<T> cls);

        AbstractC0826c() {
        }

        @Override // androidx.lifecycle.ViewModelProvider.AbstractC0825b
        @NonNull
        /* renamed from: a */
        public <T extends ViewModel> T mo37068a(@NonNull Class<T> cls) {
            throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
        }
    }

    public ViewModelProvider(@NonNull ViewModelStoreOwner wVar, @NonNull AbstractC0825b bVar) {
        this(wVar.getViewModelStore(), bVar);
    }

    public ViewModelProvider(@NonNull ViewModelStore vVar, @NonNull AbstractC0825b bVar) {
        this.f7023b = bVar;
        this.f7024c = vVar;
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public <T extends ViewModel> T m37111a(@NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) m37110a("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public <T extends ViewModel> T m37110a(@NonNull String str, @NonNull Class<T> cls) {
        T t;
        T t2 = (T) this.f7024c.m37106a(str);
        if (cls.isInstance(t2)) {
            return t2;
        }
        AbstractC0825b bVar = this.f7023b;
        if (bVar instanceof AbstractC0826c) {
            t = (T) ((AbstractC0826c) bVar).m37108a(str, cls);
        } else {
            t = (T) bVar.mo37068a(cls);
        }
        this.f7024c.m37105a(str, t);
        return t;
    }

    /* compiled from: ViewModelProvider.java */
    /* renamed from: androidx.lifecycle.u$d */
    /* loaded from: classes.dex */
    public static class C0827d implements AbstractC0825b {
        @Override // androidx.lifecycle.ViewModelProvider.AbstractC0825b
        @NonNull
        /* renamed from: a */
        public <T extends ViewModel> T mo37068a(@NonNull Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            }
        }
    }

    /* compiled from: ViewModelProvider.java */
    /* renamed from: androidx.lifecycle.u$a */
    /* loaded from: classes.dex */
    public static class C0824a extends C0827d {

        /* renamed from: a */
        private static C0824a f7025a;

        /* renamed from: b */
        private Application f7026b;

        @NonNull
        /* renamed from: a */
        public static C0824a m37109a(@NonNull Application application) {
            if (f7025a == null) {
                f7025a = new C0824a(application);
            }
            return f7025a;
        }

        public C0824a(@NonNull Application application) {
            this.f7026b = application;
        }

        @Override // androidx.lifecycle.ViewModelProvider.C0827d, androidx.lifecycle.ViewModelProvider.AbstractC0825b
        @NonNull
        /* renamed from: a */
        public <T extends ViewModel> T mo37068a(@NonNull Class<T> cls) {
            if (!AndroidViewModel.class.isAssignableFrom(cls)) {
                return (T) super.mo37068a(cls);
            }
            try {
                return cls.getConstructor(Application.class).newInstance(this.f7026b);
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("Cannot create an instance of " + cls, e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Cannot create an instance of " + cls, e4);
            }
        }
    }
}
