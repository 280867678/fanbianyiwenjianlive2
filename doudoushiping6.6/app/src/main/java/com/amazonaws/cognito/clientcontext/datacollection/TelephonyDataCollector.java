package com.amazonaws.cognito.clientcontext.datacollection;

import android.content.Context;
import android.telephony.TelephonyManager;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class TelephonyDataCollector extends DataCollector {
    @Override // com.amazonaws.cognito.clientcontext.datacollection.DataCollector
    /* renamed from: a */
    public Map<String, String> mo66042a(Context context) {
        HashMap hashMap = new HashMap();
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            hashMap.put(DataRecordKey.f6199u, String.valueOf(telephonyManager.hasIccCard()));
            hashMap.put(DataRecordKey.f6200v, String.valueOf(telephonyManager.isNetworkRoaming()));
            hashMap.put(DataRecordKey.f6201w, telephonyManager.getNetworkOperatorName());
            hashMap.put(DataRecordKey.f6202x, String.valueOf(telephonyManager.getNetworkType()));
            hashMap.put(DataRecordKey.f6203y, String.valueOf(telephonyManager.getPhoneType()));
            if (telephonyManager.getSimState() == 5) {
                hashMap.put(DataRecordKey.f6204z, String.valueOf(telephonyManager.getSimCountryIso()));
                hashMap.put(DataRecordKey.f6178A, String.valueOf(telephonyManager.getSimOperatorName()));
            }
        }
        return hashMap;
    }
}
