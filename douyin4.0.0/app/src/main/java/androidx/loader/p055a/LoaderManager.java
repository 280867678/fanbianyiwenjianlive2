package androidx.loader.p055a;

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
    public interface AbstractC0832a<D> {
        @NonNull
        @MainThread
        /* renamed from: a */
        Loader<D> m37101a(int i, @Nullable Bundle bundle);

        @MainThread
        /* renamed from: a */
        void m37100a(@NonNull Loader<D> cVar);

        @MainThread
        /* renamed from: a */
        void m37099a(@NonNull Loader<D> cVar, D d);
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public abstract <D> Loader<D> mo37096a(int i, @Nullable Bundle bundle, @NonNull AbstractC0832a<D> aVar);

    /* renamed from: a */
    public abstract void mo37098a();

    @MainThread
    /* renamed from: a */
    public abstract void mo37097a(int i);

    @Deprecated
    /* renamed from: a */
    public abstract void mo37094a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    @Nullable
    /* renamed from: b */
    public abstract <D> Loader<D> mo37092b(int i);

    @NonNull
    @MainThread
    /* renamed from: b */
    public abstract <D> Loader<D> mo37091b(int i, @Nullable Bundle bundle, @NonNull AbstractC0832a<D> aVar);

    /* renamed from: b */
    public boolean mo37093b() {
        return false;
    }

    @NonNull
    /* renamed from: a */
    public static <T extends LifecycleOwner & ViewModelStoreOwner> LoaderManager m37103a(@NonNull T t) {
        return new LoaderManagerImpl(t, t.getViewModelStore());
    }

    /* renamed from: a */
    public static void m37102a(boolean z) {
        LoaderManagerImpl.f7029b = z;
    }
}
