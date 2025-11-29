package android.support.p019v4.app;

import android.arch.lifecycle.AbstractC0034e;
import android.arch.lifecycle.AbstractC0057s;
import android.os.Bundle;
import android.support.annotation.AbstractC0205ac;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.Loader;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: android.support.v4.app.LoaderManager */
/* loaded from: classes3.dex */
public abstract class LoaderManager {

    /* renamed from: android.support.v4.app.LoaderManager$LoaderCallbacks */
    /* loaded from: classes3.dex */
    public interface LoaderCallbacks<D> {
        @AbstractC0205ac
        @AbstractC0208af
        Loader<D> onCreateLoader(int i, @AbstractC0209ag Bundle bundle);

        @AbstractC0205ac
        void onLoadFinished(@AbstractC0208af Loader<D> loader, D d);

        @AbstractC0205ac
        void onLoaderReset(@AbstractC0208af Loader<D> loader);
    }

    @AbstractC0205ac
    public abstract void destroyLoader(int i);

    @Deprecated
    public abstract void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    @AbstractC0209ag
    public abstract <D> Loader<D> getLoader(int i);

    public boolean hasRunningLoaders() {
        return false;
    }

    @AbstractC0205ac
    @AbstractC0208af
    public abstract <D> Loader<D> initLoader(int i, @AbstractC0209ag Bundle bundle, @AbstractC0208af LoaderCallbacks<D> loaderCallbacks);

    public abstract void markForRedelivery();

    @AbstractC0205ac
    @AbstractC0208af
    public abstract <D> Loader<D> restartLoader(int i, @AbstractC0209ag Bundle bundle, @AbstractC0208af LoaderCallbacks<D> loaderCallbacks);

    @AbstractC0208af
    public static <T extends AbstractC0034e & AbstractC0057s> LoaderManager getInstance(@AbstractC0208af T t) {
        return new LoaderManagerImpl(t, t.getViewModelStore());
    }

    public static void enableDebugLogging(boolean z) {
        LoaderManagerImpl.DEBUG = z;
    }
}
