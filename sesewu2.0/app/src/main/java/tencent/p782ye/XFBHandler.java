package tencent.p782ye;

import java.util.HashMap;
import java.util.Map;
import tencent.p127dc.C1548p0;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;

/* renamed from: tencent.ye.a */
/* loaded from: classes.dex */
public class XFBHandler {

    /* renamed from: a */
    public static EnumC4689a f26482a;

    /* renamed from: a */
    public static Map<String, String> m544a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/x-www-form-urlencoded");
        hashMap.put("User-Agent", "Mozilla/5.0 (compatible; MSIE 9.0; Windows NT 6.1; Trident/5.0; BOIE9;ZHCN)");
        hashMap.put("Referer", str);
        return hashMap;
    }

    /* renamed from: b */
    public static String m543b(String str, String str2, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        outline.m3602s0(sb, C1548p0.f7683a, "/", str, ".php?t=");
        sb.append(str2);
        sb.append("&p=");
        sb.append(i);
        sb.append("&sj=");
        sb.append(i2);
        return sb.toString();
    }

    /* renamed from: c */
    public static String m542c(String str, String str2, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        outline.m3602s0(sb, C1548p0.f7683a, "/", str, ".php?w=");
        sb.append(str2);
        sb.append("&p=");
        sb.append(i);
        sb.append("&sj=");
        sb.append(i2);
        return sb.toString();
    }
}
