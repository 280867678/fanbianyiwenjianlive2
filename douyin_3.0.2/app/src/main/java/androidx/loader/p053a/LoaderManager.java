package androidx.loader.p053a;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.loader.content.Loader;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: androidx.loader.a.a */
/* loaded from: classes.dex */
public abstract class LoaderManager {

    /* compiled from: LoaderManager.java */
    /* renamed from: androidx.loader.a.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0706a<D> {
        @NonNull
        @MainThread
        /* renamed from: a */
        Loader<D> m33403a(int i, @Nullable Bundle bundle);

        @MainThread
        /* renamed from: a */
        void m33402a(@NonNull Loader<D> cVar);

        @MainThread
        /* renamed from: a */
        void m33401a(@NonNull Loader<D> cVar, D d);
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public abstract <D> Loader<D> mo33398a(int i, @Nullable Bundle bundle, @NonNull AbstractC0706a<D> aVar);

    /* renamed from: a */
    public abstract void mo33400a();

    @MainThread
    /* renamed from: a */
    public abstract void mo33399a(int i);

    @Deprecated
    /* renamed from: a */
    public abstract void mo33396a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    @Nullable
    /* renamed from: b */
    public abstract <D> Loader<D> mo33394b(int i);

    @NonNull
    @MainThread
    /* renamed from: b */
    public abstract <D> Loader<D> mo33393b(int i, @Nullable Bundle bundle, @NonNull AbstractC0706a<D> aVar);

    /* renamed from: b */
    public boolean mo33395b() {
        return false;
    }

    @NonNull
    /* renamed from: a */
    public static <T extends LifecycleOwner & ViewModelStoreOwner> LoaderManager m33405a(@NonNull T t) {
        return new LoaderManagerImpl(t, t.getViewModelStore());
    }

    /* renamed from: a */
    public static void m33404a(boolean z) {
        LoaderManagerImpl.f5586b = z;
    }
}
