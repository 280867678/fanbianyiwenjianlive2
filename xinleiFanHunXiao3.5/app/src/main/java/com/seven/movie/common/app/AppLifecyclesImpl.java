package com.seven.movie.common.app;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.model.GlideUrl;
import com.common.use.util.Utils;
import com.github.piasy.biv.BigImageViewer;
import com.jess.arms.base.delegate.AppLifecycles;
import com.jess.arms.http.OkHttpUrlLoader;
import com.jess.arms.http.imageloader.glide.ProgressInterceptor;
import com.seven.movie.commonres.image.HGlideImageLoader;
import com.squareup.leakcanary.LeakCanary;
import java.io.InputStream;
import okhttp3.OkHttpClient;

/* loaded from: classes10.dex */
public class AppLifecyclesImpl implements AppLifecycles {
    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void attachBaseContext(@NonNull Context context) {
    }

    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void onTerminate(@NonNull Application application) {
    }

    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void onCreate(@NonNull Application application) {
        if (!LeakCanary.isInAnalyzerProcess(application)) {
            Utils.init(application);
            BigImageViewer.initialize(HGlideImageLoader.with(application));
        }
    }

    private void initGlide(Context context) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new ProgressInterceptor());
        Glide.get(context).getRegistry().replace(GlideUrl.class, InputStream.class, new OkHttpUrlLoader.Factory(builder.build()));
    }
}
