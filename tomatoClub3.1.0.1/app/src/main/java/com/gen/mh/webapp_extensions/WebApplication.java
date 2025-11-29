package com.gen.mh.webapp_extensions;

import android.app.Application;
import android.os.Environment;
import android.util.Log;
import com.gen.mh.webapp_extensions.matisse.engine.ImageEngine;
import com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.views.NoScrollerView;
import java.io.File;

/* loaded from: classes.dex */
public class WebApplication {
    private static final String TAG = "WebApplication";
    private static WebApplication webApplication = new WebApplication();
    private Application sysApplication;
    private String tempRoot = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "temp";

    public static WebApplication getInstance() {
        WebApplication webApplication2 = webApplication;
        if (webApplication2 != null) {
            return webApplication2;
        }
        return null;
    }

    public Application getApplication() {
        return this.sysApplication;
    }

    public String getTempRoot() {
        return this.tempRoot;
    }

    public WebApplication init(Application application) {
        q8.a(application);
        this.sysApplication = application;
        SelectionSpec.getInstance().imageEngine = new GlideEngine();
        return this;
    }

    public WebApplication setDebug(boolean z) {
        Logger.DEBUG = z;
        return this;
    }

    public WebApplication setImageEngine(ImageEngine imageEngine) {
        if (imageEngine != null) {
            SelectionSpec.getInstance().imageEngine = imageEngine;
        }
        return this;
    }

    public void setTempRoot(String str) {
        Log.e(TAG, "setTempRoot: " + str);
        this.tempRoot = str;
    }

    public WebApplication setWebViewDebug(boolean z) {
        NoScrollerView.WebViewDebug = z;
        return this;
    }
}
