package com.kwad.components.ad.splashscreen.preload;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.components.ad.splashscreen.monitor.SplashMonitorInfo;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.components.core.video.f;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.core.d.b;
import com.kwad.sdk.core.diskcache.a.c;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ac;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class SplashPreloadManager {

    /* renamed from: a  reason: collision with root package name */
    private HashMap<String, PreLoadItem> f2444a;

    /* renamed from: b  reason: collision with root package name */
    private List<String> f2445b;
    private volatile SharedPreferences c;
    private final Object d;

    /* loaded from: classes6.dex */
    public static class PreLoadItem extends com.kwad.sdk.core.response.kwai.a implements Serializable {
        public long cacheTime;
        public long expiredTime;
        public String preloadId;
    }

    /* loaded from: classes6.dex */
    public static class PreLoadPara extends com.kwad.sdk.core.response.kwai.a implements Serializable {
        public int isValidReturned;
        public long spreadTime;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final SplashPreloadManager f2446a = new SplashPreloadManager((byte) 0);
    }

    private SplashPreloadManager() {
        this.d = new Object();
        this.f2444a = new HashMap<>();
        this.f2445b = new ArrayList();
        c();
    }

    /* synthetic */ SplashPreloadManager(byte b2) {
        this();
    }

    public static SplashPreloadManager a() {
        SplashPreloadManager splashPreloadManager = a.f2446a;
        if (splashPreloadManager.c == null) {
            splashPreloadManager.c();
        }
        return splashPreloadManager;
    }

    public static File a(String str) {
        if (str != null) {
            b.a("PreloadManager", "getVideoFile preloadId " + str + "  url " + str);
            File b2 = com.kwad.sdk.core.diskcache.a.a.a().b(str);
            if (b2 != null && b2.exists()) {
                return b2;
            }
            return null;
        }
        return null;
    }

    private void a(AdInfo adInfo) {
        PreLoadItem preLoadItem = new PreLoadItem();
        preLoadItem.cacheTime = System.currentTimeMillis();
        preLoadItem.expiredTime = System.currentTimeMillis() + (adInfo.adPreloadInfo.validityPeriod * 1000);
        preLoadItem.preloadId = com.kwad.sdk.core.response.a.a.U(adInfo);
        synchronized (this.d) {
            this.f2444a.put(adInfo.adPreloadInfo.preloadId, preLoadItem);
            if (!this.f2445b.contains(adInfo.adPreloadInfo.preloadId)) {
                this.f2445b.add(adInfo.adPreloadInfo.preloadId);
            }
        }
        if (this.c != null) {
            SharedPreferences.Editor edit = this.c.edit();
            edit.putString(adInfo.adPreloadInfo.preloadId, preLoadItem.toJson().toString());
            edit.apply();
        }
    }

    public static boolean b(AdResultData adResultData) {
        if (!adResultData.getAdTemplateList().isEmpty()) {
            AdTemplate adTemplate = adResultData.getAdTemplateList().get(0);
            if (!adTemplate.adInfoList.isEmpty()) {
                return com.kwad.sdk.core.response.a.a.X(adTemplate.adInfoList.get(0));
            }
        }
        return false;
    }

    private static boolean b(String str) {
        if (str != null) {
            File b2 = com.kwad.sdk.core.diskcache.a.a.a().b(str);
            StringBuilder sb = new StringBuilder("check preloadId ");
            sb.append(str);
            sb.append(" file exists ");
            sb.append(b2 == null ? "null" : Boolean.valueOf(b2.exists()));
            b.a("PreloadManager", sb.toString());
            if (b2 != null && b2.exists()) {
                return true;
            }
        }
        return false;
    }

    private void c() {
        Context context = KsAdSDKImpl.get().getContext();
        if (context != null) {
            this.c = context.getSharedPreferences("ksadsdk_splash_preload_id_list", 0);
            d();
        }
    }

    private void d() {
        Map<String, ?> all = this.c.getAll();
        ArrayList<String> arrayList = new ArrayList();
        for (String str : all.keySet()) {
            PreLoadItem preLoadItem = new PreLoadItem();
            try {
                Object obj = all.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!TextUtils.isEmpty(str2)) {
                        preLoadItem.parseJson(new JSONObject(str2));
                        if (!TextUtils.isEmpty(preLoadItem.preloadId)) {
                            File b2 = com.kwad.sdk.core.diskcache.a.a.a().b(preLoadItem.preloadId);
                            if (b2 == null || !b2.exists()) {
                                arrayList.add(preLoadItem.preloadId);
                                b.a("PreloadManager", "Remove null file list " + preLoadItem.preloadId);
                            } else {
                                synchronized (this.d) {
                                    this.f2444a.put(str, preLoadItem);
                                    if (!this.f2445b.contains(str)) {
                                        this.f2445b.add(str);
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                b.a(e);
            }
        }
        SharedPreferences.Editor edit = this.c.edit();
        for (String str3 : arrayList) {
            edit.remove(str3);
        }
        edit.apply();
    }

    private void e() {
        int size;
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.d) {
            ArrayList<String> arrayList = new ArrayList();
            for (String str : this.f2444a.keySet()) {
                PreLoadItem preLoadItem = this.f2444a.get(str);
                if (preLoadItem != null && preLoadItem.expiredTime < currentTimeMillis) {
                    arrayList.add(str);
                }
            }
            SharedPreferences.Editor edit = this.c.edit();
            for (String str2 : arrayList) {
                this.f2445b.remove(str2);
                this.f2444a.remove(str2);
                edit.remove(str2);
                com.kwad.sdk.core.diskcache.a.a.a().c(str2);
            }
            edit.apply();
            size = this.f2445b.size();
        }
        if (size > 30) {
            b.a("PreloadManager", "大于 30 按失效日期远近顺序移除");
            int i = size - 15;
            for (int i2 = 0; i2 < i; i2++) {
                long j = Long.MAX_VALUE;
                String str3 = "";
                synchronized (this.d) {
                    for (PreLoadItem preLoadItem2 : this.f2444a.values()) {
                        if (preLoadItem2.expiredTime < j) {
                            j = preLoadItem2.expiredTime;
                            str3 = preLoadItem2.preloadId;
                        }
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        this.f2445b.remove(str3);
                        this.f2444a.remove(str3);
                        this.c.edit().remove(str3).apply();
                        b.a("PreloadManager", "移除 preloadId = " + str3 + " expiredTime =  " + j);
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    com.kwad.sdk.core.diskcache.a.a.a().c(str3);
                }
            }
        }
    }

    public final int a(AdResultData adResultData, boolean z) {
        AdTemplate adTemplate;
        Iterator<AdTemplate> it = adResultData.getAdTemplateList().iterator();
        com.kwad.components.ad.splashscreen.monitor.a.a();
        com.kwad.components.ad.splashscreen.monitor.a.a(adResultData);
        int i = 0;
        while (true) {
            adTemplate = null;
            if (!it.hasNext()) {
                break;
            }
            AdTemplate next = it.next();
            if (next != null) {
                for (AdInfo adInfo : next.adInfoList) {
                    if (adInfo.adPreloadInfo == null || this.c == null) {
                        com.kwad.components.ad.splashscreen.monitor.a.a();
                        com.kwad.components.ad.splashscreen.monitor.a.a(adInfo, 3, SplashMonitorInfo.ERROR_PRELOAD_ID_INVALID_MSG);
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (!b(adInfo.adPreloadInfo.preloadId)) {
                            String b2 = com.kwad.sdk.core.response.a.a.W(adInfo) ? com.kwad.sdk.core.response.a.a.b(adInfo) : com.kwad.sdk.core.response.a.a.X(adInfo) ? com.kwad.sdk.core.response.a.a.P(adInfo).materialUrl : null;
                            if (!TextUtils.isEmpty(b2)) {
                                String U = com.kwad.sdk.core.response.a.a.U(adInfo);
                                if (adInfo.adPreloadInfo.preloadType != 1 || ac.c(KsAdSDKImpl.get().getContext()) || z) {
                                    b.a("PreloadManager", "start Download preloadId " + U + " true url " + b2);
                                    e();
                                    c.a aVar = new c.a();
                                    if (f.a(b2, U, aVar)) {
                                        a(adInfo);
                                        i++;
                                        com.kwad.components.ad.splashscreen.monitor.a.a().a(adInfo, SystemClock.elapsedRealtime() - elapsedRealtime, 1);
                                    } else {
                                        com.kwad.components.ad.splashscreen.monitor.a.a();
                                        com.kwad.components.ad.splashscreen.monitor.a.a(adInfo, 4, aVar.f3215a);
                                        com.kwad.components.core.i.a.a().a(next, 1, aVar.f3215a);
                                    }
                                } else {
                                    com.kwad.components.ad.splashscreen.monitor.a.a();
                                    com.kwad.components.ad.splashscreen.monitor.a.a(adInfo, 1, SplashMonitorInfo.ERROR_NET_MSG);
                                }
                            } else {
                                com.kwad.components.ad.splashscreen.monitor.a.a();
                                com.kwad.components.ad.splashscreen.monitor.a.a(adInfo, 2, SplashMonitorInfo.ERROR_URL_INVALID_MSG);
                            }
                        } else {
                            com.kwad.components.ad.splashscreen.monitor.a.a().a(adInfo, SystemClock.elapsedRealtime() - elapsedRealtime, 2);
                            a(adInfo);
                            i++;
                        }
                    }
                }
            }
        }
        if (adResultData.getAdTemplateList().size() > 0) {
            adTemplate = adResultData.getAdTemplateList().get(0);
        }
        if (i > 0) {
            com.kwad.components.core.i.a.a().a(adTemplate, i);
        }
        return i;
    }

    public final boolean a(AdResultData adResultData) {
        PreLoadItem preLoadItem;
        boolean z = false;
        z = false;
        z = false;
        if (!adResultData.getAdTemplateList().isEmpty()) {
            AdTemplate adTemplate = adResultData.getAdTemplateList().get(0);
            if (!adTemplate.adInfoList.isEmpty()) {
                AdInfo adInfo = adTemplate.adInfoList.get(0);
                if (adInfo.adPreloadInfo != null) {
                    String U = com.kwad.sdk.core.response.a.a.U(adInfo);
                    z = b(U);
                    PreLoadPara preLoadPara = new PreLoadPara();
                    int i = z ? 1 : 0;
                    int i2 = z ? 1 : 0;
                    int i3 = z ? 1 : 0;
                    int i4 = z ? 1 : 0;
                    preLoadPara.isValidReturned = i;
                    if (z) {
                        synchronized (this.d) {
                            preLoadItem = this.f2444a.get(U);
                        }
                        if (preLoadItem != null) {
                            preLoadPara.spreadTime = preLoadItem.cacheTime;
                        }
                    }
                    b.a("PreloadManager", "check checked " + z + " spreadTime " + preLoadPara.spreadTime);
                    com.kwad.sdk.core.report.a.a(adTemplate, preLoadPara.toJson());
                }
            }
        }
        return z;
    }

    public final List<String> b() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.d) {
            b.a("PreloadManager", "getPreloadIdList start ");
            for (int i = 0; i < this.f2445b.size(); i++) {
                String str = this.f2445b.get(i);
                File b2 = com.kwad.sdk.core.diskcache.a.a.a().b(str);
                if (b2 != null && b2.exists()) {
                    arrayList.add(str);
                }
            }
            b.a("PreloadManager", "getPreloadIdList end ");
        }
        b.a("PreloadManager", "getPreloadIdList " + this.f2445b.size());
        return arrayList;
    }
}
