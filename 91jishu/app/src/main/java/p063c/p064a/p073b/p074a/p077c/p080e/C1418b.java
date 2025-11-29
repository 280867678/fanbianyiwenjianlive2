package p063c.p064a.p073b.p074a.p077c.p080e;

import android.os.Build;
import com.umeng.analytics.pro.C6475am;
import java.util.HashMap;
import java.util.Map;
import p063c.p064a.p073b.p074a.p077c.C1410a;
import p063c.p064a.p073b.p074a.p077c.p081f.C1423c;
import p063c.p064a.p073b.p074a.p077c.p081f.C1425e;
import p063c.p064a.p073b.p074a.p077c.p081f.C1430h;

/* renamed from: c.a.b.a.c.e.b */
/* loaded from: classes.dex */
public class C1418b {

    /* renamed from: a */
    private static long f6595a = System.currentTimeMillis();

    /* renamed from: a */
    public static String m20766a(C1410a c1410a, String str, long j, String str2, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        String str3 = null;
        if (i == 0) {
            return null;
        }
        try {
            String m20733l = C1423c.m20733l(c1410a.f6533b);
            if (m20733l == null) {
                C1425e.m20728b("get utdid failure, so build report failure, now return");
                return null;
            }
            String[] m20736i = C1423c.m20736i(c1410a.f6533b);
            String str4 = m20736i[0];
            if (m20736i.length > 1 && str4 != null && !"Wi-Fi".equals(str4)) {
                str3 = m20736i[1];
            }
            String str5 = "" + (j > 0 ? j : System.currentTimeMillis());
            String m20765b = m20765b(str2);
            String m20765b2 = m20765b(String.valueOf(i));
            String m20765b3 = m20765b(C1430h.m20716b(obj));
            String m20765b4 = m20765b(C1430h.m20716b(obj2));
            String m20765b5 = m20765b(C1430h.m20716b(obj3));
            String m20765b6 = m20765b(C1430h.m20717a(map));
            String m20765b7 = m20765b(C1423c.m20740e(c1410a.f6533b));
            String m20765b8 = m20765b(C1423c.m20739f(c1410a.f6533b));
            String m20765b9 = m20765b(Build.BRAND);
            m20765b(C1423c.m20741d());
            m20765b(m20765b7);
            String m20765b10 = m20765b(Build.MODEL);
            String m20765b11 = m20765b(C1423c.m20735j(c1410a.f6533b));
            String m20765b12 = m20765b(C1423c.m20743b(c1410a.f6533b));
            String m20765b13 = m20765b(str4);
            String m20765b14 = m20765b(str3);
            String m20765b15 = m20765b(str);
            String m20765b16 = m20765b(c1410a.f6537f);
            String m20765b17 = m20765b(c1410a.f6538g);
            String m20765b18 = m20765b(c1410a.f6539h);
            String m20765b19 = m20765b(c1410a.f6539h);
            m20765b(C1423c.m20742c());
            String m20765b20 = m20765b(C1423c.m20738g());
            String str6 = c1410a.f6534c;
            String str7 = C6475am.f26180av;
            String m20765b21 = m20765b(Build.VERSION.RELEASE);
            String str8 = "" + f6595a;
            String m20765b22 = m20765b(m20733l);
            String m20765b23 = m20765b(c1410a.f6542k);
            C1430h.m20715c("");
            if (str6 != null && str6.contains("aliyunos")) {
                str7 = "y";
            }
            HashMap hashMap = new HashMap();
            hashMap.put(EnumC1417a.IMEI.toString(), m20765b7);
            hashMap.put(EnumC1417a.IMSI.toString(), m20765b8);
            hashMap.put(EnumC1417a.BRAND.toString(), m20765b9);
            hashMap.put(EnumC1417a.DEVICE_MODEL.toString(), m20765b10);
            hashMap.put(EnumC1417a.RESOLUTION.toString(), m20765b11);
            hashMap.put(EnumC1417a.CARRIER.toString(), m20765b12);
            hashMap.put(EnumC1417a.ACCESS.toString(), m20765b13);
            hashMap.put(EnumC1417a.ACCESS_SUBTYPE.toString(), m20765b14);
            hashMap.put(EnumC1417a.CHANNEL.toString(), m20765b17);
            hashMap.put(EnumC1417a.APPKEY.toString(), m20765b15);
            hashMap.put(EnumC1417a.APPVERSION.toString(), m20765b16);
            hashMap.put(EnumC1417a.LL_USERNICK.toString(), m20765b18);
            hashMap.put(EnumC1417a.USERNICK.toString(), m20765b19);
            hashMap.put(EnumC1417a.LL_USERID.toString(), "-");
            hashMap.put(EnumC1417a.USERID.toString(), "-");
            hashMap.put(EnumC1417a.LANGUAGE.toString(), m20765b20);
            hashMap.put(EnumC1417a.OS.toString(), str7);
            hashMap.put(EnumC1417a.OSVERSION.toString(), m20765b21);
            hashMap.put(EnumC1417a.SDKVERSION.toString(), "1.0");
            hashMap.put(EnumC1417a.START_SESSION_TIMESTAMP.toString(), "" + f6595a);
            hashMap.put(EnumC1417a.UTDID.toString(), m20765b22);
            hashMap.put(EnumC1417a.SDKTYPE.toString(), "mini");
            hashMap.put(EnumC1417a.RESERVE2.toString(), m20765b22);
            hashMap.put(EnumC1417a.RESERVE3.toString(), "-");
            hashMap.put(EnumC1417a.RESERVE4.toString(), "-");
            hashMap.put(EnumC1417a.RESERVE5.toString(), "-");
            hashMap.put(EnumC1417a.RESERVES.toString(), m20765b23);
            hashMap.put(EnumC1417a.RECORD_TIMESTAMP.toString(), str5);
            hashMap.put(EnumC1417a.PAGE.toString(), m20765b);
            hashMap.put(EnumC1417a.EVENTID.toString(), m20765b2);
            hashMap.put(EnumC1417a.ARG1.toString(), m20765b3);
            hashMap.put(EnumC1417a.ARG2.toString(), m20765b4);
            hashMap.put(EnumC1417a.ARG3.toString(), m20765b5);
            hashMap.put(EnumC1417a.ARGS.toString(), m20765b6);
            return m20764c(hashMap);
        } catch (Exception e) {
            C1425e.m20727c("UTRestAPI buildTracePostReqDataObj catch!", e);
            return "";
        }
    }

    /* renamed from: b */
    private static String m20765b(String str) {
        if (C1430h.m20715c(str)) {
            return "-";
        }
        if (str == null || "".equals(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] != '\n' && charArray[i] != '\r' && charArray[i] != '\t' && charArray[i] != '|') {
                sb.append(charArray[i]);
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static String m20764c(Map<String, String> map) {
        boolean z;
        EnumC1417a enumC1417a;
        StringBuffer stringBuffer = new StringBuffer();
        EnumC1417a[] values = EnumC1417a.values();
        int length = values.length;
        int i = 0;
        while (true) {
            String str = null;
            if (i >= length || (enumC1417a = values[i]) == EnumC1417a.ARGS) {
                break;
            }
            if (map.containsKey(enumC1417a.toString())) {
                str = C1430h.m20716b(map.get(enumC1417a.toString()));
                map.remove(enumC1417a.toString());
            }
            stringBuffer.append(m20765b(str));
            stringBuffer.append("||");
            i++;
        }
        EnumC1417a enumC1417a2 = EnumC1417a.ARGS;
        if (map.containsKey(enumC1417a2.toString())) {
            stringBuffer.append(m20765b(C1430h.m20716b(map.get(enumC1417a2.toString()))));
            map.remove(enumC1417a2.toString());
            z = false;
        } else {
            z = true;
        }
        for (String str2 : map.keySet()) {
            String m20716b = map.containsKey(str2) ? C1430h.m20716b(map.get(str2)) : null;
            if (z) {
                if ("StackTrace".equals(str2)) {
                    stringBuffer.append("StackTrace=====>");
                } else {
                    stringBuffer.append(m20765b(str2));
                    stringBuffer.append("=");
                }
                stringBuffer.append(m20716b);
                z = false;
            } else {
                boolean equals = "StackTrace".equals(str2);
                stringBuffer.append(",");
                if (equals) {
                    stringBuffer.append("StackTrace=====>");
                } else {
                    stringBuffer.append(m20765b(str2));
                    stringBuffer.append("=");
                }
                stringBuffer.append(m20716b);
            }
        }
        String stringBuffer2 = stringBuffer.toString();
        if (C1430h.m20714d(stringBuffer2) || !stringBuffer2.endsWith("||")) {
            return stringBuffer2;
        }
        return stringBuffer2 + "-";
    }
}
