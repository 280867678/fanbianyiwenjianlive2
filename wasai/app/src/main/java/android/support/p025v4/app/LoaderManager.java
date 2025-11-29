package android.support.p025v4.app;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.ViewModelStoreOwner;
import android.os.Bundle;
import android.support.p025v4.content.Loader;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: android.support.v4.app.u */
/* loaded from: classes.dex */
public abstract class LoaderManager {

    /* compiled from: LoaderManager.java */
    /* renamed from: android.support.v4.app.u$a */
    /* loaded from: classes.dex */
    public interface AbstractC0296a<D> {
        Loader<D> onCreateLoader(int i, Bundle bundle);

        void onLoadFinished(Loader<D> eVar, D d);

        void onLoaderReset(Loader<D> eVar);
    }

    /* renamed from: a */
    public abstract <D> Loader<D> mo24534a(int i, Bundle bundle, AbstractC0296a<D> aVar);

    /* renamed from: a */
    public abstract void mo24536a();

    /* renamed from: a */
    public abstract void mo24535a(int i);

    @Deprecated
    /* renamed from: a */
    public abstract void mo24532a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* renamed from: a */
    public static <T extends LifecycleOwner & ViewModelStoreOwner> LoaderManager m24533a(T t) {
        return new LoaderManagerImpl(t, t.getViewModelStore());
    }
}
