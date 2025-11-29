package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.lody.virtual.remote.InstalledAppInfo;
import com.tencent.tbs.video.interfaces.AbstractC4913a;

/* loaded from: classes2.dex */
public class TbsVideo {
    public static boolean canUseTbsPlayer(Context context) {
        return C4840p.m7851a(context).m7854a();
    }

    public static boolean canUseYunbo(Context context) {
        return C4840p.m7851a(context).m7854a() && QbSdk.canUseVideoFeatrue(context, 1);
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
        intent.setFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
        intent.setPackage(context.getPackageName());
        intent.putExtra("extraData", bundle);
        context.startActivity(intent);
    }

    public static boolean openYunboVideo(Context context, String str, Bundle bundle, AbstractC4913a aVar) {
        if (canUseYunbo(context)) {
            return C4840p.m7851a(context).m7850a(str, bundle, aVar);
        }
        return false;
    }
}
