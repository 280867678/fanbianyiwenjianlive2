package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.C6699bm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.xiaomi.push.hc */
/* loaded from: classes2.dex */
public class C6541hc {
    /* renamed from: a */
    private static HashMap<String, ArrayList<C6548hj>> m1651a(Context context, List<C6548hj> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        HashMap<String, ArrayList<C6548hj>> hashMap = new HashMap<>();
        for (C6548hj hjVar : list) {
            m1652a(context, hjVar);
            ArrayList<C6548hj> arrayList = hashMap.get(hjVar.m1614c());
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                hashMap.put(hjVar.m1614c(), arrayList);
            }
            arrayList.add(hjVar);
        }
        return hashMap;
    }

    /* renamed from: a */
    private static void m1654a(Context context, AbstractC6543he heVar, HashMap<String, ArrayList<C6548hj>> hashMap) {
        for (Map.Entry<String, ArrayList<C6548hj>> entry : hashMap.entrySet()) {
            try {
                ArrayList<C6548hj> value = entry.getValue();
                if (!(value == null || value.size() == 0)) {
                    heVar.mo494a(value, value.get(0).m1607e(), entry.getKey());
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m1653a(Context context, AbstractC6543he heVar, List<C6548hj> list) {
        HashMap<String, ArrayList<C6548hj>> a = m1651a(context, list);
        if (a == null || a.size() == 0) {
            AbstractC6188c.m3173a("TinyData TinyDataCacheUploader.uploadTinyData itemsUploading == null || itemsUploading.size() == 0  ts:" + System.currentTimeMillis());
            return;
        }
        m1654a(context, heVar, a);
    }

    /* renamed from: a */
    private static void m1652a(Context context, C6548hj hjVar) {
        if (hjVar.f24929a) {
            hjVar.m1624a("push_sdk_channel");
        }
        if (TextUtils.isEmpty(hjVar.m1610d())) {
            hjVar.m1603f(C6699bm.m569a());
        }
        hjVar.m1617b(System.currentTimeMillis());
        if (TextUtils.isEmpty(hjVar.m1607e())) {
            hjVar.m1605e(context.getPackageName());
        }
        if (TextUtils.isEmpty(hjVar.m1614c())) {
            hjVar.m1605e(hjVar.m1607e());
        }
    }
}
