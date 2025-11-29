package com.google.zxing.client.result;

import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.zxing.C7107k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.google.zxing.client.result.u */
/* loaded from: classes4.dex */
public final class C7051u extends AbstractC7050t {
    /* renamed from: a */
    public C7052v mo46827b(C7107k kVar) {
        String str;
        String str2;
        String c = m46846c(kVar);
        String str3 = null;
        if (!c.startsWith("sms:") && !c.startsWith("SMS:") && !c.startsWith("mms:") && !c.startsWith("MMS:")) {
            return null;
        }
        Map<String, String> d = m46843d(c);
        boolean z = false;
        if (d == null || d.isEmpty()) {
            str = null;
        } else {
            str3 = d.get("subject");
            str = d.get(C6639b.f21507c);
            z = true;
        }
        int indexOf = c.indexOf(63, 4);
        if (indexOf < 0 || !z) {
            str2 = c.substring(4);
        } else {
            str2 = c.substring(4, indexOf);
        }
        int i = -1;
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        while (true) {
            int i2 = i + 1;
            int indexOf2 = str2.indexOf(44, i2);
            if (indexOf2 > i) {
                m46840a(arrayList, arrayList2, str2.substring(i2, indexOf2));
                i = indexOf2;
            } else {
                m46840a(arrayList, arrayList2, str2.substring(i2));
                return new C7052v((String[]) arrayList.toArray(f23192a), (String[]) arrayList2.toArray(f23192a), str3, str);
            }
        }
    }

    /* renamed from: a */
    private static void m46840a(Collection<String> collection, Collection<String> collection2, String str) {
        int indexOf = str.indexOf(59);
        String str2 = null;
        if (indexOf < 0) {
            collection.add(str);
            collection2.add(null);
            return;
        }
        collection.add(str.substring(0, indexOf));
        String substring = str.substring(indexOf + 1);
        if (substring.startsWith("via=")) {
            str2 = substring.substring(4);
        }
        collection2.add(str2);
    }
}
