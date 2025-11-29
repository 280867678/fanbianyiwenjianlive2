package com.amazonaws.cognito.clientcontext.datacollection;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class ContextDataAggregator {

    /* renamed from: a */
    private final List<DataCollector> f6176a;

    /* loaded from: classes2.dex */
    private static class InstanceHolder {

        /* renamed from: a */
        private static final ContextDataAggregator f6177a = new ContextDataAggregator();

        private InstanceHolder() {
        }
    }

    private ContextDataAggregator() {
        this.f6176a = m66050b();
    }

    protected ContextDataAggregator(List<DataCollector> list) {
        this.f6176a = list;
    }

    /* renamed from: a */
    public static ContextDataAggregator m66053a() {
        return InstanceHolder.f6177a;
    }

    /* renamed from: a */
    public Map<String, String> m66052a(Context context) {
        HashMap hashMap = new HashMap();
        for (DataCollector dataCollector : this.f6176a) {
            hashMap.putAll(dataCollector.mo66042a(context));
        }
        m66051a(hashMap);
        return hashMap;
    }

    /* renamed from: a */
    private void m66051a(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getValue() == null) {
                map.remove(entry.getKey());
            }
        }
    }

    /* renamed from: b */
    private List<DataCollector> m66050b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ApplicationDataCollector());
        arrayList.add(new BuildDataCollector());
        arrayList.add(new DeviceDataCollector());
        arrayList.add(new TelephonyDataCollector());
        return arrayList;
    }
}
