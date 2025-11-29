package androidx.lifecycle;

import android.app.Application;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;

/* compiled from: ViewModelProvider.java */
/* loaded from: classes.dex */
public class t {

    /* renamed from: c  reason: collision with root package name */
    private static final String f1412c = "androidx.lifecycle.ViewModelProvider.DefaultKey";

    /* renamed from: a  reason: collision with root package name */
    private final b f1413a;

    /* renamed from: b  reason: collision with root package name */
    private final u f1414b;

    /* compiled from: ViewModelProvider.java */
    /* loaded from: classes.dex */
    public interface b {
        @NonNull
        <T extends s> T a(@NonNull Class<T> cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewModelProvider.java */
    /* loaded from: classes.dex */
    public static abstract class c implements b {
        c() {
        }

        @Override // androidx.lifecycle.t.b
        @NonNull
        public <T extends s> T a(@NonNull Class<T> cls) {
            throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
        }

        @NonNull
        public abstract <T extends s> T a(@NonNull String str, @NonNull Class<T> cls);
    }

    /* compiled from: ViewModelProvider.java */
    /* loaded from: classes.dex */
    public static class d implements b {
        @Override // androidx.lifecycle.t.b
        @NonNull
        public <T extends s> T a(@NonNull Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            }
        }
    }

    public t(@NonNull v vVar, @NonNull b bVar) {
        this(vVar.getViewModelStore(), bVar);
    }

    @NonNull
    @MainThread
    public <T extends s> T a(@NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) a("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public t(@NonNull u uVar, @NonNull b bVar) {
        this.f1413a = bVar;
        this.f1414b = uVar;
    }

    /* compiled from: ViewModelProvider.java */
    /* loaded from: classes.dex */
    public static class a extends d {

        /* renamed from: b  reason: collision with root package name */
        private static a f1415b;

        /* renamed from: a  reason: collision with root package name */
        private Application f1416a;

        public a(@NonNull Application application) {
            this.f1416a = application;
        }

        @NonNull
        public static a a(@NonNull Application application) {
            if (f1415b == null) {
                f1415b = new a(application);
            }
            return f1415b;
        }

        @Override // androidx.lifecycle.t.d, androidx.lifecycle.t.b
        @NonNull
        public <T extends s> T a(@NonNull Class<T> cls) {
            if (!androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                return (T) super.a(cls);
            }
            try {
                return cls.getConstructor(Application.class).newInstance(this.f1416a);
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

    @NonNull
    @MainThread
    public <T extends s> T a(@NonNull String str, @NonNull Class<T> cls) {
        T t;
        T t2 = (T) this.f1414b.a(str);
        if (cls.isInstance(t2)) {
            return t2;
        }
        b bVar = this.f1413a;
        if (bVar instanceof c) {
            t = (T) ((c) bVar).a(str, cls);
        } else {
            t = (T) bVar.a(cls);
        }
        this.f1414b.a(str, t);
        return t;
    }
}
