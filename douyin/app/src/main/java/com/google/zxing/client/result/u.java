package com.google.zxing.client.result;

import com.google.android.exoplayer2.text.ttml.b;
import com.google.zxing.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: SMSMMSResultParser.java */
/* loaded from: classes.dex */
public final class u extends t {
    @Override // com.google.zxing.client.result.t
    public v a(k kVar) {
        String str;
        String str2;
        String b2 = t.b(kVar);
        String str3 = null;
        if (!b2.startsWith("sms:") && !b2.startsWith("SMS:") && !b2.startsWith("mms:") && !b2.startsWith("MMS:")) {
            return null;
        }
        Map<String, String> b3 = t.b(b2);
        boolean z = false;
        if (b3 == null || b3.isEmpty()) {
            str = null;
        } else {
            str3 = b3.get("subject");
            str = b3.get(b.n);
            z = true;
        }
        int indexOf = b2.indexOf(63, 4);
        if (indexOf < 0 || !z) {
            str2 = b2.substring(4);
        } else {
            str2 = b2.substring(4, indexOf);
        }
        int i = -1;
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        while (true) {
            int i2 = i + 1;
            int indexOf2 = str2.indexOf(44, i2);
            if (indexOf2 > i) {
                a(arrayList, arrayList2, str2.substring(i2, indexOf2));
                i = indexOf2;
            } else {
                a(arrayList, arrayList2, str2.substring(i2));
                return new v((String[]) arrayList.toArray(new String[arrayList.size()]), (String[]) arrayList2.toArray(new String[arrayList2.size()]), str3, str);
            }
        }
    }

    private static void a(Collection<String> collection, Collection<String> collection2, String str) {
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
