package com.huawei.hms.framework.network.grs.p323b;

import android.content.Context;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.framework.common.hianalytics.LinkedHashMapPack;
import com.huawei.hms.framework.network.grs.p323b.p325b.C3288a;
import com.wasai.apk.socket.ConnectManager;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.framework.network.grs.b.e */
/* loaded from: classes.dex */
public class C3294e {
    /* renamed from: a */
    public static void m8857a(final ArrayList<C3293d> arrayList, final long j, final JSONArray jSONArray, final Context context) {
        if (context != null && arrayList != null && arrayList.size() > 0 && HianalyticsHelper.getInstance().isEnableReportNoSeed(context)) {
            HianalyticsHelper.getInstance().getReportExecutor().submit(new Runnable() { // from class: com.huawei.hms.framework.network.grs.b.e.1
                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    C3288a aVar = new C3288a();
                    aVar.put("total_time", j);
                    aVar.put("network_type", NetworkUtil.getNetworkType(context));
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        C3293d dVar = (C3293d) it2.next();
                        if (dVar.m8868h()) {
                            aVar.put(C3294e.m8856b(dVar));
                            it2.remove();
                            z = true;
                            break;
                        }
                    }
                    if (!z && arrayList.size() > 0) {
                        ArrayList arrayList2 = arrayList;
                        C3293d dVar2 = (C3293d) arrayList2.get(arrayList2.size() - 1);
                        aVar.put(C3294e.m8856b(dVar2));
                        arrayList.remove(dVar2);
                    }
                    if (arrayList.size() > 0) {
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            jSONArray.put(new JSONObject(C3294e.m8856b((C3293d) it3.next())));
                        }
                    }
                    if (jSONArray.length() > 0) {
                        aVar.put("failed_info", jSONArray.toString());
                    }
                    Logger.m8960d("HaReportHelper", "grssdk report data to aiops is: %s", new JSONObject(aVar.get()));
                    HianalyticsHelper.getInstance().onEvent(aVar.get(), "networkkit_grs");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static LinkedHashMap<String, String> m8856b(C3293d dVar) {
        LinkedHashMapPack linkedHashMapPack = new LinkedHashMapPack();
        Exception j = dVar.m8866j();
        if (j != null) {
            linkedHashMapPack.put("error_code", ExceptionCode.getErrorCodeFromException(j));
            linkedHashMapPack.put("exception_name", j.getClass().getSimpleName());
            linkedHashMapPack.put(ConnectManager.MESSAGE, StringUtils.anonymizeMessage(j.getMessage()));
        } else {
            linkedHashMapPack.put("error_code", dVar.m8864l());
            linkedHashMapPack.put("exception_name", dVar.m8869g());
        }
        try {
            linkedHashMapPack.put("domain", new URL(dVar.m8865k()).getHost());
        } catch (MalformedURLException e) {
            Logger.m8951w("HaReportHelper", "report host MalformedURLException", e);
        }
        linkedHashMapPack.put("req_start_time", dVar.m8888a());
        linkedHashMapPack.put("req_end_time", dVar.m8883b());
        linkedHashMapPack.put("req_total_time", dVar.m8863m());
        return linkedHashMapPack.getAll();
    }
}
