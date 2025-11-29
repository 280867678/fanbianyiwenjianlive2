package tencent.p077bq;

import android.content.Intent;
import android.util.Log;
import tencent.p461o3.AbstractApplicationC3661k;

/* renamed from: tencent.bq.a */
/* loaded from: classes.dex */
public class CommonUtils {

    /* renamed from: a */
    public static final String f6187a = "a";

    /* renamed from: a */
    public static boolean m9645a(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        Intent launchIntentForPackage = AbstractApplicationC3661k.f15444c.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage != null) {
            AbstractApplicationC3661k.f15444c.startActivity(launchIntentForPackage);
            return true;
        }
        String str2 = f6187a;
        Log.d(str2, "open target pkg :" + str + " fail");
        return false;
    }
}
