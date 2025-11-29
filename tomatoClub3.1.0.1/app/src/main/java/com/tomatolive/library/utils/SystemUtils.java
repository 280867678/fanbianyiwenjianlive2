package com.tomatolive.library.utils;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.TypedValue;
import com.tomatolive.library.TomatoLiveSDK;

/* loaded from: classes2.dex */
public class SystemUtils {
    private SystemUtils() {
    }

    public static Bitmap decodeResource(Resources resources, int i) {
        TypedValue typedValue = new TypedValue();
        resources.openRawResource(i, typedValue);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inTargetDensity = typedValue.density;
        return BitmapFactory.decodeResource(resources, i, options);
    }

    public static String getResString(int i) {
        Application application = TomatoLiveSDK.getSingleton().getApplication();
        return application != null ? application.getResources().getString(i) : "";
    }
}
