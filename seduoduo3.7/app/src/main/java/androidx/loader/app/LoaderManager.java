package androidx.loader.app;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.loader.content.Loader;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public abstract class LoaderManager {

    /* loaded from: classes.dex */
    public interface LoaderCallbacks<D> {
        @MainThread
        /* renamed from: a */
        void m38169a(@NonNull Loader<D> loader);

        @MainThread
        /* renamed from: a */
        void m38168a(@NonNull Loader<D> loader, D d);
    }

    @NonNull
    /* renamed from: a */
    public static <T extends LifecycleOwner & ViewModelStoreOwner> LoaderManager m38170a(@NonNull T t) {
        return new LoaderManagerImpl(t, t.getViewModelStore());
    }

    /* renamed from: a */
    public abstract void mo38167a();

    @Deprecated
    /* renamed from: a */
    public abstract void mo38166a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);
}
