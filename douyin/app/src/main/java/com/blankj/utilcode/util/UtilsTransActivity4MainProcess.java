package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Intent;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.blankj.utilcode.util.g1;

/* loaded from: classes.dex */
public class UtilsTransActivity4MainProcess extends UtilsTransActivity {
    public static void a(UtilsTransActivity.TransActivityDelegate transActivityDelegate) {
        UtilsTransActivity.a(null, null, transActivityDelegate, UtilsTransActivity4MainProcess.class);
    }

    public static void a(g1.b<Intent> bVar, UtilsTransActivity.TransActivityDelegate transActivityDelegate) {
        UtilsTransActivity.a(null, bVar, transActivityDelegate, UtilsTransActivity4MainProcess.class);
    }

    public static void a(Activity activity, UtilsTransActivity.TransActivityDelegate transActivityDelegate) {
        UtilsTransActivity.a(activity, null, transActivityDelegate, UtilsTransActivity4MainProcess.class);
    }

    public static void a(Activity activity, g1.b<Intent> bVar, UtilsTransActivity.TransActivityDelegate transActivityDelegate) {
        UtilsTransActivity.a(activity, bVar, transActivityDelegate, UtilsTransActivity4MainProcess.class);
    }
}
