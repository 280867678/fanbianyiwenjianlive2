package com.google.stat;

import android.app.Activity;
import android.content.Context;
import com.google.gson.Gson;
import com.google.stat.bean.PackageBean;
import com.google.stat.utils.DesBox;
import com.google.stat.utils.HttpModule;
import com.google.stat.utils.UtilsPackage;
import com.umeng.socialize.p418c.C16310c;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class StatCore {
    private static List<Activity> sActivities = new LinkedList();

    public static void init(Activity activity, String str, String str2) {
        sActivities.add(0, activity);
        send(str, str2);
    }

    public static void add(Activity activity) {
        sActivities.add(0, activity);
    }

    private static void send(final String str, final String str2) {
        new Thread(new Runnable() { // from class: com.google.stat.StatCore.1
            @Override // java.lang.Runnable
            public void run() {
                PackageBean packageBean = UtilsPackage.getPackageBean((Context) StatCore.sActivities.get(0));
                packageBean.setAppid(str);
                packageBean.setDevId(str2);
                Hashtable hashtable = new Hashtable();
                hashtable.put("type", "1");
                try {
                    hashtable.put(C16310c.f50906t, new DesBox("google.com").encrypt(new Gson().toJson(packageBean)));
                } catch (Exception unused) {
                }
                HttpModule.sendPost("http://bbniao.net/j1", 0, hashtable);
            }
        }).start();
    }
}
