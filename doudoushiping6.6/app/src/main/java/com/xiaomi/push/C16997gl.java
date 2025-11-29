package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.C17138ao;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.xiaomi.push.gl */
/* loaded from: classes5.dex */
public class C16997gl {
    /* renamed from: a */
    private static HashMap<String, ArrayList<C17026hj>> m20388a(Context context, List<C17026hj> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        HashMap<String, ArrayList<C17026hj>> hashMap = new HashMap<>();
        for (C17026hj hjVar : list) {
            m20389a(context, hjVar);
            ArrayList<C17026hj> arrayList = hashMap.get(hjVar.m20280c());
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                hashMap.put(hjVar.m20280c(), arrayList);
            }
            arrayList.add(hjVar);
        }
        return hashMap;
    }

    /* renamed from: a */
    private static void m20391a(Context context, AbstractC16999gn gnVar, HashMap<String, ArrayList<C17026hj>> hashMap) {
        for (Map.Entry<String, ArrayList<C17026hj>> entry : hashMap.entrySet()) {
            try {
                ArrayList<C17026hj> value = entry.getValue();
                if (!(value == null || value.size() == 0)) {
                    gnVar.mo19310a(value, value.get(0).m20273e(), entry.getKey());
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m20390a(Context context, AbstractC16999gn gnVar, List<C17026hj> list) {
        HashMap<String, ArrayList<C17026hj>> a = m20388a(context, list);
        if (a == null || a.size() == 0) {
            AbstractC16662c.m22023a("TinyData TinyDataCacheUploader.uploadTinyData itemsUploading == null || itemsUploading.size() == 0  ts:" + System.currentTimeMillis());
            return;
        }
        m20391a(context, gnVar, a);
    }

    /* renamed from: a */
    private static void m20389a(Context context, C17026hj hjVar) {
        if (hjVar.f53636a) {
            hjVar.m20290a("push_sdk_channel");
        }
        if (TextUtils.isEmpty(hjVar.m20276d())) {
            hjVar.m20269f(C17138ao.m19424a());
        }
        hjVar.m20283b(System.currentTimeMillis());
        if (TextUtils.isEmpty(hjVar.m20273e())) {
            hjVar.m20271e(context.getPackageName());
        }
        if (TextUtils.isEmpty(hjVar.m20280c())) {
            hjVar.m20271e(hjVar.m20273e());
        }
    }
}
