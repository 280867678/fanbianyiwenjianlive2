package com.google.zxing.pdf417.decoder;

import com.google.zxing.pdf417.C7172a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.zxing.pdf417.decoder.b */
/* loaded from: classes4.dex */
final class C7183b {

    /* renamed from: a */
    private final Map<Integer, Integer> f23691a = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m46272a(int i) {
        Integer num = this.f23691a.get(Integer.valueOf(i));
        if (num == null) {
            num = 0;
        }
        this.f23691a.put(Integer.valueOf(i), Integer.valueOf(num.intValue() + 1));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] m46273a() {
        ArrayList arrayList = new ArrayList();
        int i = -1;
        for (Map.Entry<Integer, Integer> entry : this.f23691a.entrySet()) {
            if (entry.getValue().intValue() > i) {
                i = entry.getValue().intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (entry.getValue().intValue() == i) {
                arrayList.add(entry.getKey());
            }
        }
        return C7172a.m46353a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Integer m46271b(int i) {
        return this.f23691a.get(Integer.valueOf(i));
    }
}
