package com.hex.wanshiwu.v2.util;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.fanchen.imovie.AbstractMovieApplication;
import com.hex.specific.config.SpecificConfig;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.remote.VParceledListSlice;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.util.PMUtil */
/* loaded from: classes2.dex */
public class PMUtil {
    /* renamed from: a */
    public static Intent m8922a(String str) {
        Intent intent = new Intent();
        intent.setAction("com.jr1024ks328uhuqzk.MAIN");
        intent.setPackage(str);
        List<ResolveInfo> queryIntentActivities = AbstractMovieApplication.getContext().getPackageManager().queryIntentActivities(intent, VParceledListSlice.MAX_FIRST_IPC_SIZE);
        if (queryIntentActivities.isEmpty()) {
            return null;
        }
        ResolveInfo resolveInfo = queryIntentActivities.get(0);
        Intent intent2 = new Intent();
        intent2.setClassName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name);
        intent2.setFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
        return intent2;
    }

    /* renamed from: b */
    public static PackageInfo m8921b(String str) {
        try {
            return AbstractMovieApplication.getContext().getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static Intent m8920c(String str) {
        Intent intent = new Intent("android.intent.action.DELETE");
        intent.setData(Uri.parse("package:" + str));
        intent.addFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
        return intent;
    }

    /* renamed from: a */
    public static List<String> m8923a() {
        Intent intent = new Intent();
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setAction("android.intent.action.MAIN");
        List<ResolveInfo> queryIntentActivities = AbstractMovieApplication.getContext().getPackageManager().queryIntentActivities(intent, VParceledListSlice.MAX_FIRST_IPC_SIZE);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            if (resolveInfo.activityInfo.packageName.contains(SpecificConfig.f28514g)) {
                arrayList.add(resolveInfo.activityInfo.packageName);
            }
        }
        Collections.sort(arrayList, new Comparator<String>() { // from class: com.hex.wanshiwu.v2.util.PMUtil.1
            /* renamed from: a */
            public int compare(String str, String str2) {
                if (str.equals(SpecificConfig.f28514g)) {
                    return -1;
                }
                if (str2.equals(SpecificConfig.f28514g)) {
                    return 1;
                }
                if (str.equals(str2)) {
                    return 0;
                }
                return Integer.valueOf(str.substring(SpecificConfig.f28514g.length())).intValue() - Integer.valueOf(str.substring(SpecificConfig.f28514g.length())).intValue();
            }
        });
        return arrayList;
    }
}
