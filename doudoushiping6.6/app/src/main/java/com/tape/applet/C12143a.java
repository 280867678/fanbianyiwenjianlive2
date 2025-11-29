package com.tape.applet;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.support.p019v4.app.NotificationCompat;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapp_extensions.activities.WebAppActivity;
import com.gen.p172mh.webapp_extensions.fragments.MainFragment;
import com.gen.p172mh.webapp_extensions.matisse.engine.impl.GlideEngine;
import com.gen.p172mh.webapps.webEngine.impl.DefaultWebEngine;
import com.one.cucumber.base.tinker.C8861d;
import com.tape.applet.C12144b;
import com.tape.applet.C12147d;
import com.tencent.bugly.Bugly;
import com.tomatolive.library.utils.LogConstants;
import java.util.HashMap;

/* renamed from: com.tape.applet.a */
/* loaded from: classes3.dex */
public class C12143a {

    /* renamed from: a */
    private static final String f41203a = "id";

    /* renamed from: b */
    private static final String f41204b = "key";

    /* renamed from: a */
    public static C12144b m31176a(Context context, String str, String str2, String str3, String str4) {
        return new C12144b.C12145a(context).m31166a(str).m31165b(str2).m31164c(str3).m31163d(str4).m31167a();
    }

    /* renamed from: a */
    public static C12147d m31169a(String str, String str2, String str3, String str4, String str5) {
        return new C12147d.C12148a().m31160a(str).m31159b(str2).m31158c(str3).m31157d(str4).m31156e(str5).m31161a();
    }

    /* renamed from: a */
    public static void m31172a(C12144b bVar, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("appid", str);
        m31170a(bVar, hashMap);
    }

    /* renamed from: a */
    public static void m31171a(C12144b bVar, String str, String str2, String str3, String str4, String str5, String str6) {
        HashMap hashMap = new HashMap();
        hashMap.put("appid", str);
        hashMap.put("game_id", str2);
        hashMap.put(C8861d.f28800f, str3);
        hashMap.put("game_path", str4);
        hashMap.put(LogConstants.ACCOUNT, str5);
        hashMap.put("token", str6);
        m31170a(bVar, hashMap);
    }

    /* renamed from: a */
    public static void m31170a(C12144b bVar, HashMap<String, String> hashMap) {
        HashMap hashMap2 = new HashMap();
        hashMap2.put("id", bVar.f41206b);
        hashMap2.put("key", bVar.f41207c);
        MainFragment.setApiHost(bVar.f41208d);
        MainFragment.setup(hashMap2);
        Intent intent = new Intent(bVar.f41205a, WebAppActivity.class);
        intent.putExtra(WebAppActivity.FRAGMENT_CLASS_KEY, MainFragment.class.getName());
        intent.putExtra(WebAppActivity.APP_ID_KEY, bVar.f41209e);
        if (hashMap != null) {
            intent.putExtra(WebAppActivity.INIT_PARAMS, hashMap);
        }
        bVar.f41205a.startActivity(intent);
    }

    /* renamed from: a */
    public static void m31173a(C12144b bVar, C12147d dVar, String str, long j, String str2, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("id", bVar.f41206b);
        hashMap.put("key", bVar.f41207c);
        MainFragment.setApiHost(bVar.f41208d);
        MainFragment.setup(hashMap);
        Intent intent = new Intent(bVar.f41205a, WebAppActivity.class);
        intent.putExtra(WebAppActivity.FRAGMENT_CLASS_KEY, MainFragment.class.getName());
        intent.putExtra(WebAppActivity.APP_ID_KEY, bVar.f41209e);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("httpHost", dVar.f41221a);
        hashMap2.put("imHost", dVar.f41222b);
        hashMap2.put("apiKey", dVar.f41224d);
        hashMap2.put("appFlag", dVar.f41223c);
        hashMap2.put("secretKey", dVar.f41225e);
        hashMap2.put("thirdUserName", str2);
        hashMap2.put("thirdUserId", j + "");
        hashMap2.put("forWhat", "mall");
        hashMap2.put("skuId", str);
        hashMap2.put("action", "addOrder");
        hashMap2.put("hideBackButton", Bugly.SDK_IS_DEV);
        hashMap2.put("orderCode", i + "");
        intent.putExtra(WebAppActivity.INIT_PARAMS, hashMap2);
        bVar.f41205a.startActivity(intent);
    }

    /* renamed from: a */
    public static void m31174a(C12144b bVar, C12147d dVar, long j, String str, int i, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("id", bVar.f41206b);
        hashMap.put("key", bVar.f41207c);
        MainFragment.setApiHost(bVar.f41208d);
        MainFragment.setup(hashMap);
        Intent intent = new Intent(bVar.f41205a, WebAppActivity.class);
        intent.putExtra(WebAppActivity.FRAGMENT_CLASS_KEY, MainFragment.class.getName());
        intent.putExtra(WebAppActivity.APP_ID_KEY, bVar.f41209e);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("httpHost", dVar.f41221a);
        hashMap2.put("imHost", dVar.f41222b);
        hashMap2.put("apiKey", dVar.f41224d);
        hashMap2.put("appFlag", dVar.f41223c);
        hashMap2.put("secretKey", dVar.f41225e);
        hashMap2.put("thirdUserName", str);
        hashMap2.put("thirdUserId", j + "");
        hashMap2.put("forWhat", "mall");
        hashMap2.put("action", "orderList");
        hashMap2.put("orderCode", i + "");
        hashMap2.put("orderListTitle", str2 + "");
        intent.putExtra(WebAppActivity.INIT_PARAMS, hashMap2);
        bVar.f41205a.startActivity(intent);
    }

    /* renamed from: a */
    public static void m31175a(C12144b bVar, C12147d dVar, long j, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("id", bVar.f41206b);
        hashMap.put("key", bVar.f41207c);
        MainFragment.setApiHost(bVar.f41208d);
        MainFragment.setup(hashMap);
        Intent intent = new Intent(bVar.f41205a, WebAppActivity.class);
        intent.putExtra(WebAppActivity.FRAGMENT_CLASS_KEY, MainFragment.class.getName());
        intent.putExtra(WebAppActivity.APP_ID_KEY, bVar.f41209e);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("httpHost", dVar.f41221a);
        hashMap2.put("imHost", dVar.f41222b);
        hashMap2.put("apiKey", dVar.f41224d);
        hashMap2.put("appFlag", dVar.f41223c);
        hashMap2.put("secretKey", dVar.f41225e);
        hashMap2.put("thirdUserName", str);
        hashMap2.put("thirdUserId", j + "");
        hashMap2.put("forWhat", "help");
        hashMap2.put("action", NotificationCompat.CATEGORY_SERVICE);
        intent.putExtra(WebAppActivity.INIT_PARAMS, hashMap2);
        bVar.f41205a.startActivity(intent);
    }

    /* renamed from: a */
    public static void m31177a(Application application) {
        WebApplication.getInstance().init(application).setDebug(false).setImageEngine(new GlideEngine()).setWebEngine(new DefaultWebEngine()).setWebViewDebug(true);
    }
}
