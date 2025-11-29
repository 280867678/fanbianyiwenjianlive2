package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.tbs.video.interfaces.AbstractC13302a;
import com.umeng.socialize.net.dplus.C16398a;

/* loaded from: classes5.dex */
public class TbsVideo {
    public static boolean canUseTbsPlayer(Context context) {
        return C13229r.m26835a(context).m26838a();
    }

    public static boolean canUseYunbo(Context context) {
        return C13229r.m26835a(context).m26838a() && QbSdk.canUseVideoFeatrue(context, 1);
    }

    public static void openVideo(Context context, String str) {
        openVideo(context, str, null);
    }

    public static void openVideo(Context context, String str, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            Log.e("TbsVideo", "videoUrl is empty!");
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("videoUrl", str);
        Intent intent = new Intent("com.tencent.smtt.tbs.video.PLAY");
        intent.setFlags(C16398a.f51297ad);
        intent.setPackage(context.getPackageName());
        intent.putExtra("extraData", bundle);
        context.startActivity(intent);
    }

    public static boolean openYunboVideo(Context context, String str, Bundle bundle, AbstractC13302a aVar) {
        if (canUseYunbo(context)) {
            return C13229r.m26835a(context).m26834a(str, bundle, aVar);
        }
        return false;
    }
}
