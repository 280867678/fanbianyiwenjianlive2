package p063c.p064a.p073b.p074a.p077c.p080e;

import android.os.Build;
import com.umeng.analytics.pro.C6817am;
import java.util.HashMap;
import java.util.Map;
import p063c.p064a.p073b.p074a.p077c.C1418a;
import p063c.p064a.p073b.p074a.p077c.p081f.C1431c;
import p063c.p064a.p073b.p074a.p077c.p081f.C1433e;
import p063c.p064a.p073b.p074a.p077c.p081f.C1438h;

/* renamed from: c.a.b.a.c.e.b */
/* loaded from: classes.dex */
public class C1426b {

    /* renamed from: a */
    private static long f6582a = System.currentTimeMillis();

    /* renamed from: a */
    public static String m21811a(C1418a c1418a, String str, long j, String str2, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        String str3 = null;
        if (i == 0) {
            return null;
        }
        try {
            String m21778l = C1431c.m21778l(c1418a.f6520b);
            if (m21778l == null) {
                C1433e.m21773b("get utdid failure, so build report failure, now return");
                return null;
            }
            String[] m21781i = C1431c.m21781i(c1418a.f6520b);
            String str4 = m21781i[0];
            if (m21781i.length > 1 && str4 != null && !"Wi-Fi".equals(str4)) {
                str3 = m21781i[1];
            }
            String str5 = "" + (j > 0 ? j : System.currentTimeMillis());
            String m21810b = m21810b(str2);
            String m21810b2 = m21810b(String.valueOf(i));
            String m21810b3 = m21810b(C1438h.m21761b(obj));
            String m21810b4 = m21810b(C1438h.m21761b(obj2));
            String m21810b5 = m21810b(C1438h.m21761b(obj3));
            String m21810b6 = m21810b(C1438h.m21762a(map));
            String m21810b7 = m21810b(C1431c.m21785e(c1418a.f6520b));
            String m21810b8 = m21810b(C1431c.m21784f(c1418a.f6520b));
            String m21810b9 = m21810b(Build.BRAND);
            m21810b(C1431c.m21786d());
            m21810b(m21810b7);
            String m21810b10 = m21810b(Build.MODEL);
            String m21810b11 = m21810b(C1431c.m21780j(c1418a.f6520b));
            String m21810b12 = m21810b(C1431c.m21788b(c1418a.f6520b));
            String m21810b13 = m21810b(str4);
            String m21810b14 = m21810b(str3);
            String m21810b15 = m21810b(str);
            String m21810b16 = m21810b(c1418a.f6524f);
            String m21810b17 = m21810b(c1418a.f6525g);
            String m21810b18 = m21810b(c1418a.f6526h);
            String m21810b19 = m21810b(c1418a.f6526h);
            m21810b(C1431c.m21787c());
            String m21810b20 = m21810b(C1431c.m21783g());
            String str6 = c1418a.f6521c;
            String str7 = C6817am.f26938av;
            String m21810b21 = m21810b(Build.VERSION.RELEASE);
            String str8 = "" + f6582a;
            String m21810b22 = m21810b(m21778l);
            String m21810b23 = m21810b(c1418a.f6529k);
            C1438h.m21760c("");
            if (str6 != null && str6.contains("aliyunos")) {
                str7 = "y";
            }
            HashMap hashMap = new HashMap();
            hashMap.put(EnumC1425a.IMEI.toString(), m21810b7);
            hashMap.put(EnumC1425a.IMSI.toString(), m21810b8);
            hashMap.put(EnumC1425a.BRAND.toString(), m21810b9);
            hashMap.put(EnumC1425a.DEVICE_MODEL.toString(), m21810b10);
            hashMap.put(EnumC1425a.RESOLUTION.toString(), m21810b11);
            hashMap.put(EnumC1425a.CARRIER.toString(), m21810b12);
            hashMap.put(EnumC1425a.ACCESS.toString(), m21810b13);
            hashMap.put(EnumC1425a.ACCESS_SUBTYPE.toString(), m21810b14);
            hashMap.put(EnumC1425a.CHANNEL.toString(), m21810b17);
            hashMap.put(EnumC1425a.APPKEY.toString(), m21810b15);
            hashMap.put(EnumC1425a.APPVERSION.toString(), m21810b16);
            hashMap.put(EnumC1425a.LL_USERNICK.toString(), m21810b18);
            hashMap.put(EnumC1425a.USERNICK.toString(), m21810b19);
            hashMap.put(EnumC1425a.LL_USERID.toString(), "-");
            hashMap.put(EnumC1425a.USERID.toString(), "-");
            hashMap.put(EnumC1425a.LANGUAGE.toString(), m21810b20);
            hashMap.put(EnumC1425a.OS.toString(), str7);
            hashMap.put(EnumC1425a.OSVERSION.toString(), m21810b21);
            hashMap.put(EnumC1425a.SDKVERSION.toString(), "1.0");
            hashMap.put(EnumC1425a.START_SESSION_TIMESTAMP.toString(), "" + f6582a);
            hashMap.put(EnumC1425a.UTDID.toString(), m21810b22);
            hashMap.put(EnumC1425a.SDKTYPE.toString(), "mini");
            hashMap.put(EnumC1425a.RESERVE2.toString(), m21810b22);
            hashMap.put(EnumC1425a.RESERVE3.toString(), "-");
            hashMap.put(EnumC1425a.RESERVE4.toString(), "-");
            hashMap.put(EnumC1425a.RESERVE5.toString(), "-");
            hashMap.put(EnumC1425a.RESERVES.toString(), m21810b23);
            hashMap.put(EnumC1425a.RECORD_TIMESTAMP.toString(), str5);
            hashMap.put(EnumC1425a.PAGE.toString(), m21810b);
            hashMap.put(EnumC1425a.EVENTID.toString(), m21810b2);
            hashMap.put(EnumC1425a.ARG1.toString(), m21810b3);
            hashMap.put(EnumC1425a.ARG2.toString(), m21810b4);
            hashMap.put(EnumC1425a.ARG3.toString(), m21810b5);
            hashMap.put(EnumC1425a.ARGS.toString(), m21810b6);
            return m21809c(hashMap);
        } catch (Exception e) {
            C1433e.m21772c("UTRestAPI buildTracePostReqDataObj catch!", e);
            return "";
        }
    }

    /* renamed from: b */
    private static String m21810b(String str) {
        if (C1438h.m21760c(str)) {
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
    public static String m21809c(Map<String, String> map) {
        boolean z;
        EnumC1425a enumC1425a;
        StringBuffer stringBuffer = new StringBuffer();
        EnumC1425a[] values = EnumC1425a.values();
        int length = values.length;
        int i = 0;
        while (true) {
            String str = null;
            if (i >= length || (enumC1425a = values[i]) == EnumC1425a.ARGS) {
                break;
            }
            if (map.containsKey(enumC1425a.toString())) {
                str = C1438h.m21761b(map.get(enumC1425a.toString()));
                map.remove(enumC1425a.toString());
            }
            stringBuffer.append(m21810b(str));
            stringBuffer.append("||");
            i++;
        }
        EnumC1425a enumC1425a2 = EnumC1425a.ARGS;
        if (map.containsKey(enumC1425a2.toString())) {
            stringBuffer.append(m21810b(C1438h.m21761b(map.get(enumC1425a2.toString()))));
            map.remove(enumC1425a2.toString());
            z = false;
        } else {
            z = true;
        }
        for (String str2 : map.keySet()) {
            String m21761b = map.containsKey(str2) ? C1438h.m21761b(map.get(str2)) : null;
            if (z) {
                if ("StackTrace".equals(str2)) {
                    stringBuffer.append("StackTrace=====>");
                } else {
                    stringBuffer.append(m21810b(str2));
                    stringBuffer.append("=");
                }
                stringBuffer.append(m21761b);
                z = false;
            } else {
                boolean equals = "StackTrace".equals(str2);
                stringBuffer.append(",");
                if (equals) {
                    stringBuffer.append("StackTrace=====>");
                } else {
                    stringBuffer.append(m21810b(str2));
                    stringBuffer.append("=");
                }
                stringBuffer.append(m21761b);
            }
        }
        String stringBuffer2 = stringBuffer.toString();
        if (C1438h.m21759d(stringBuffer2) || !stringBuffer2.endsWith("||")) {
            return stringBuffer2;
        }
        return stringBuffer2 + "-";
    }
}
