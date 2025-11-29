package com.huawei.agconnect.core.p302a;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.huawei.agconnect.core.AbstractC3194b;
import com.huawei.agconnect.core.C3188a;
import com.huawei.agconnect.core.ServiceDiscovery;
import com.p416ut.device.AidConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.huawei.agconnect.core.a.b */
/* loaded from: classes.dex */
public class C3190b {

    /* renamed from: a */
    private Context f15263a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.huawei.agconnect.core.a.b$a */
    /* loaded from: classes.dex */
    public static class C3192a implements Serializable, Comparator<Map.Entry<String, Integer>> {
        private C3192a() {
        }

        /* renamed from: a */
        public int compare(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
            return entry.getValue().intValue() - entry2.getValue().intValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3190b(Context context) {
        this.f15263a = context;
    }

    /* renamed from: a */
    private <T extends AbstractC3194b> T m9453a(String str) {
        String str2;
        StringBuilder sb;
        String str3;
        try {
            Class<?> cls = Class.forName(str);
            if (AbstractC3194b.class.isAssignableFrom(cls)) {
                return (T) ((AbstractC3194b) Class.forName(str).newInstance());
            }
            Log.e("ServiceRegistrarParser", cls + " must extends from ServiceRegistrar.");
            return null;
        } catch (ClassNotFoundException e) {
            str3 = "ServiceRegistrarParser";
            sb = new StringBuilder();
            sb.append("Can not found service class, ");
            str2 = e.getMessage();
            sb.append(str2);
            Log.e(str3, sb.toString());
            return null;
        } catch (IllegalAccessException e2) {
            str3 = "ServiceRegistrarParser";
            sb = new StringBuilder();
            sb.append("instantiate service class exception ");
            str2 = e2.getLocalizedMessage();
            sb.append(str2);
            Log.e(str3, sb.toString());
            return null;
        } catch (InstantiationException e3) {
            str3 = "ServiceRegistrarParser";
            sb = new StringBuilder();
            sb.append("instantiate service class exception ");
            str2 = e3.getLocalizedMessage();
            sb.append(str2);
            Log.e(str3, sb.toString());
            return null;
        }
    }

    /* renamed from: b */
    private List<String> m9452b() {
        String str;
        StringBuilder sb;
        ArrayList arrayList = new ArrayList();
        Bundle c = m9451c();
        if (c == null) {
            return arrayList;
        }
        HashMap hashMap = new HashMap(10);
        for (String str2 : c.keySet()) {
            if ("com.huawei.agconnect.core.ServiceRegistrar".equals(c.getString(str2))) {
                String[] split = str2.split(":");
                if (split.length == 2) {
                    try {
                        hashMap.put(split[0], Integer.valueOf(split[1]));
                    } catch (NumberFormatException e) {
                        str = "ServiceRegistrarParser";
                        sb = new StringBuilder();
                        sb.append("registrar configuration format error:");
                        str2 = e.getMessage();
                    }
                } else if (split.length == 1) {
                    hashMap.put(split[0], Integer.valueOf((int) AidConstants.EVENT_REQUEST_STARTED));
                } else {
                    str = "ServiceRegistrarParser";
                    sb = new StringBuilder();
                    sb.append("registrar configuration error, ");
                    sb.append(str2);
                    Log.e(str, sb.toString());
                }
            }
        }
        ArrayList<Map.Entry> arrayList2 = new ArrayList(hashMap.entrySet());
        Collections.sort(arrayList2, new C3192a());
        for (Map.Entry entry : arrayList2) {
            arrayList.add(entry.getKey());
        }
        return arrayList;
    }

    /* renamed from: c */
    private Bundle m9451c() {
        ServiceInfo serviceInfo;
        PackageManager packageManager = this.f15263a.getPackageManager();
        if (packageManager == null) {
            return null;
        }
        try {
            serviceInfo = packageManager.getServiceInfo(new ComponentName(this.f15263a, ServiceDiscovery.class), 128);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("ServiceRegistrarParser", "get ServiceDiscovery exception." + e.getLocalizedMessage());
        }
        if (serviceInfo != null) {
            return serviceInfo.metaData;
        }
        Log.e("ServiceRegistrarParser", "Can not found ServiceDiscovery service.");
        return null;
    }

    /* renamed from: a */
    public List<C3188a> m9454a() {
        Log.i("ServiceRegistrarParser", "getServices");
        List<String> b = m9452b();
        ArrayList arrayList = new ArrayList();
        for (String str : b) {
            AbstractC3194b a = m9453a(str);
            if (a != null) {
                a.m9449a(this.f15263a);
                List<C3188a> b2 = a.m9448b(this.f15263a);
                if (b2 != null) {
                    arrayList.addAll(b2);
                }
            }
        }
        Log.i("ServiceRegistrarParser", "services:" + Integer.valueOf(arrayList.size()));
        return arrayList;
    }
}
