package com.amazonaws.cognito.clientcontext.datacollection;

import android.content.Context;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class BuildDataCollector extends DataCollector {
    @Override // com.amazonaws.cognito.clientcontext.datacollection.DataCollector
    /* renamed from: a */
    public Map<String, String> mo66042a(Context context) {
        HashMap hashMap = new HashMap();
        hashMap.put(DataRecordKey.f6183e, Build.BRAND);
        hashMap.put(DataRecordKey.f6184f, Build.FINGERPRINT);
        hashMap.put(DataRecordKey.f6185g, Build.HARDWARE);
        hashMap.put(DataRecordKey.f6187i, Build.MODEL);
        hashMap.put(DataRecordKey.f6188j, Build.PRODUCT);
        hashMap.put(DataRecordKey.f6189k, Build.TYPE);
        hashMap.put(DataRecordKey.f6190l, Build.VERSION.RELEASE);
        hashMap.put(DataRecordKey.f6191m, Build.VERSION.SDK);
        return hashMap;
    }
}
