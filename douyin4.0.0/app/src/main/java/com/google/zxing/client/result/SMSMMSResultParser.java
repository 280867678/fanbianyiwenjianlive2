package com.google.zxing.client.result;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.zxing.Result;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.google.zxing.client.result.u */
/* loaded from: classes2.dex */
public final class SMSMMSResultParser extends ResultParser {
    /* renamed from: a */
    public SMSParsedResult mo15723b(Result kVar) {
        String str;
        String str2;
        String c = m15742c(kVar);
        String str3 = null;
        if (!c.startsWith("sms:") && !c.startsWith("SMS:") && !c.startsWith("mms:") && !c.startsWith("MMS:")) {
            return null;
        }
        Map<String, String> d = m15739d(c);
        boolean z = false;
        if (d == null || d.isEmpty()) {
            str = null;
        } else {
            str3 = d.get("subject");
            str = d.get(TtmlNode.f19462c);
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
                m15736a(arrayList, arrayList2, str2.substring(i2, indexOf2));
                i = indexOf2;
            } else {
                m15736a(arrayList, arrayList2, str2.substring(i2));
                return new SMSParsedResult((String[]) arrayList.toArray(new String[arrayList.size()]), (String[]) arrayList2.toArray(new String[arrayList2.size()]), str3, str);
            }
        }
    }

    /* renamed from: a */
    private static void m15736a(Collection<String> collection, Collection<String> collection2, String str) {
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
