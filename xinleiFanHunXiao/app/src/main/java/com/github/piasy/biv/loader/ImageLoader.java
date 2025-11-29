package com.github.piasy.biv.loader;

import android.net.Uri;
import androidx.annotation.UiThread;
import java.io.File;

/* loaded from: classes6.dex */
public interface ImageLoader {

    @UiThread
    /* loaded from: classes6.dex */
    public interface Callback {
        void onCacheHit(int i, File file);

        void onCacheMiss(int i, File file);

        void onFail(Exception exc);

        void onFinish();

        void onProgress(int i);

        void onStart(boolean z);

        void onSuccess(File file);
    }

    void cancel(int i);

    void cancelAll();

    void loadImage(int i, Uri uri, Callback callback);

    void prefetch(Uri uri);
}
