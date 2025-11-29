package com.gg.ssp.video.videoview.a;

import android.content.Context;
import android.util.Log;

/* compiled from: AppContextAttach */
public class a {
    private static Context a;

    static void a(Context context) {
        a = context.getApplicationContext();
    }

    public static Context a() {
        Context context = a;
        if (context != null) {
            return context;
        }
        Log.e("AppContextAttach", "app context not init !!!");
        throw new RuntimeException("if you need context for using decoder, you must call PlayerLibrary.init(context).");
    }
}
