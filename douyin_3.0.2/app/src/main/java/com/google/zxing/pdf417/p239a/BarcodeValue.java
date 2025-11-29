package com.google.zxing.pdf417.p239a;

import com.google.zxing.pdf417.PDF417Common;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.zxing.pdf417.a.b */
/* loaded from: classes.dex */
final class BarcodeValue {

    /* renamed from: a */
    private final Map<Integer, Integer> f24277a = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m12628a(int i) {
        Integer num = this.f24277a.get(Integer.valueOf(i));
        if (num == null) {
            num = 0;
        }
        this.f24277a.put(Integer.valueOf(i), Integer.valueOf(num.intValue() + 1));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] m12629a() {
        ArrayList arrayList = new ArrayList();
        int i = -1;
        for (Map.Entry<Integer, Integer> entry : this.f24277a.entrySet()) {
            if (entry.getValue().intValue() > i) {
                i = entry.getValue().intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (entry.getValue().intValue() == i) {
                arrayList.add(entry.getKey());
            }
        }
        return PDF417Common.m12661a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Integer m12627b(int i) {
        return this.f24277a.get(Integer.valueOf(i));
    }
}
