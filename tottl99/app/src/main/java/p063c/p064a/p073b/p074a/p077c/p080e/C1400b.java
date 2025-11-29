package p063c.p064a.p073b.p074a.p077c.p080e;

import android.os.Build;
import com.umeng.analytics.pro.C6448am;
import java.util.HashMap;
import java.util.Map;
import p063c.p064a.p073b.p074a.p077c.C1392a;
import p063c.p064a.p073b.p074a.p077c.p081f.C1405c;
import p063c.p064a.p073b.p074a.p077c.p081f.C1407e;
import p063c.p064a.p073b.p074a.p077c.p081f.C1412h;

/* renamed from: c.a.b.a.c.e.b */
/* loaded from: classes.dex */
public class C1400b {

    /* renamed from: a */
    private static long f6589a = System.currentTimeMillis();

    /* renamed from: a */
    public static String m7268a(C1392a c1392a, String str, long j, String str2, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        String str3 = null;
        if (i == 0) {
            return null;
        }
        try {
            String m7301l = C1405c.m7301l(c1392a.f6527b);
            if (m7301l == null) {
                C1407e.m7306b("get utdid failure, so build report failure, now return");
                return null;
            }
            String[] m7298i = C1405c.m7298i(c1392a.f6527b);
            String str4 = m7298i[0];
            if (m7298i.length > 1 && str4 != null && !"Wi-Fi".equals(str4)) {
                str3 = m7298i[1];
            }
            String str5 = "" + (j > 0 ? j : System.currentTimeMillis());
            String m7269b = m7269b(str2);
            String m7269b2 = m7269b(String.valueOf(i));
            String m7269b3 = m7269b(C1412h.m7318b(obj));
            String m7269b4 = m7269b(C1412h.m7318b(obj2));
            String m7269b5 = m7269b(C1412h.m7318b(obj3));
            String m7269b6 = m7269b(C1412h.m7317a(map));
            String m7269b7 = m7269b(C1405c.m7294e(c1392a.f6527b));
            String m7269b8 = m7269b(C1405c.m7295f(c1392a.f6527b));
            String m7269b9 = m7269b(Build.BRAND);
            m7269b(C1405c.m7293d());
            m7269b(m7269b7);
            String m7269b10 = m7269b(Build.MODEL);
            String m7269b11 = m7269b(C1405c.m7299j(c1392a.f6527b));
            String m7269b12 = m7269b(C1405c.m7291b(c1392a.f6527b));
            String m7269b13 = m7269b(str4);
            String m7269b14 = m7269b(str3);
            String m7269b15 = m7269b(str);
            String m7269b16 = m7269b(c1392a.f6531f);
            String m7269b17 = m7269b(c1392a.f6532g);
            String m7269b18 = m7269b(c1392a.f6533h);
            String m7269b19 = m7269b(c1392a.f6533h);
            m7269b(C1405c.m7292c());
            String m7269b20 = m7269b(C1405c.m7296g());
            String str6 = c1392a.f6528c;
            String str7 = C6448am.f24019av;
            String m7269b21 = m7269b(Build.VERSION.RELEASE);
            String str8 = "" + f6589a;
            String m7269b22 = m7269b(m7301l);
            String m7269b23 = m7269b(c1392a.f6536k);
            C1412h.m7319c("");
            if (str6 != null && str6.contains("aliyunos")) {
                str7 = "y";
            }
            HashMap hashMap = new HashMap();
            hashMap.put(EnumC1399a.IMEI.toString(), m7269b7);
            hashMap.put(EnumC1399a.IMSI.toString(), m7269b8);
            hashMap.put(EnumC1399a.BRAND.toString(), m7269b9);
            hashMap.put(EnumC1399a.DEVICE_MODEL.toString(), m7269b10);
            hashMap.put(EnumC1399a.RESOLUTION.toString(), m7269b11);
            hashMap.put(EnumC1399a.CARRIER.toString(), m7269b12);
            hashMap.put(EnumC1399a.ACCESS.toString(), m7269b13);
            hashMap.put(EnumC1399a.ACCESS_SUBTYPE.toString(), m7269b14);
            hashMap.put(EnumC1399a.CHANNEL.toString(), m7269b17);
            hashMap.put(EnumC1399a.APPKEY.toString(), m7269b15);
            hashMap.put(EnumC1399a.APPVERSION.toString(), m7269b16);
            hashMap.put(EnumC1399a.LL_USERNICK.toString(), m7269b18);
            hashMap.put(EnumC1399a.USERNICK.toString(), m7269b19);
            hashMap.put(EnumC1399a.LL_USERID.toString(), "-");
            hashMap.put(EnumC1399a.USERID.toString(), "-");
            hashMap.put(EnumC1399a.LANGUAGE.toString(), m7269b20);
            hashMap.put(EnumC1399a.OS.toString(), str7);
            hashMap.put(EnumC1399a.OSVERSION.toString(), m7269b21);
            hashMap.put(EnumC1399a.SDKVERSION.toString(), "1.0");
            hashMap.put(EnumC1399a.START_SESSION_TIMESTAMP.toString(), "" + f6589a);
            hashMap.put(EnumC1399a.UTDID.toString(), m7269b22);
            hashMap.put(EnumC1399a.SDKTYPE.toString(), "mini");
            hashMap.put(EnumC1399a.RESERVE2.toString(), m7269b22);
            hashMap.put(EnumC1399a.RESERVE3.toString(), "-");
            hashMap.put(EnumC1399a.RESERVE4.toString(), "-");
            hashMap.put(EnumC1399a.RESERVE5.toString(), "-");
            hashMap.put(EnumC1399a.RESERVES.toString(), m7269b23);
            hashMap.put(EnumC1399a.RECORD_TIMESTAMP.toString(), str5);
            hashMap.put(EnumC1399a.PAGE.toString(), m7269b);
            hashMap.put(EnumC1399a.EVENTID.toString(), m7269b2);
            hashMap.put(EnumC1399a.ARG1.toString(), m7269b3);
            hashMap.put(EnumC1399a.ARG2.toString(), m7269b4);
            hashMap.put(EnumC1399a.ARG3.toString(), m7269b5);
            hashMap.put(EnumC1399a.ARGS.toString(), m7269b6);
            return m7270c(hashMap);
        } catch (Exception e) {
            C1407e.m7307c("UTRestAPI buildTracePostReqDataObj catch!", e);
            return "";
        }
    }

    /* renamed from: b */
    private static String m7269b(String str) {
        if (C1412h.m7319c(str)) {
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
    public static String m7270c(Map<String, String> map) {
        boolean z;
        EnumC1399a enumC1399a;
        StringBuffer stringBuffer = new StringBuffer();
        EnumC1399a[] values = EnumC1399a.values();
        int length = values.length;
        int i = 0;
        while (true) {
            String str = null;
            if (i >= length || (enumC1399a = values[i]) == EnumC1399a.ARGS) {
                break;
            }
            if (map.containsKey(enumC1399a.toString())) {
                str = C1412h.m7318b(map.get(enumC1399a.toString()));
                map.remove(enumC1399a.toString());
            }
            stringBuffer.append(m7269b(str));
            stringBuffer.append("||");
            i++;
        }
        EnumC1399a enumC1399a2 = EnumC1399a.ARGS;
        if (map.containsKey(enumC1399a2.toString())) {
            stringBuffer.append(m7269b(C1412h.m7318b(map.get(enumC1399a2.toString()))));
            map.remove(enumC1399a2.toString());
            z = false;
        } else {
            z = true;
        }
        for (String str2 : map.keySet()) {
            String m7318b = map.containsKey(str2) ? C1412h.m7318b(map.get(str2)) : null;
            if (z) {
                if ("StackTrace".equals(str2)) {
                    stringBuffer.append("StackTrace=====>");
                } else {
                    stringBuffer.append(m7269b(str2));
                    stringBuffer.append("=");
                }
                stringBuffer.append(m7318b);
                z = false;
            } else {
                boolean equals = "StackTrace".equals(str2);
                stringBuffer.append(",");
                if (equals) {
                    stringBuffer.append("StackTrace=====>");
                } else {
                    stringBuffer.append(m7269b(str2));
                    stringBuffer.append("=");
                }
                stringBuffer.append(m7318b);
            }
        }
        String stringBuffer2 = stringBuffer.toString();
        if (C1412h.m7320d(stringBuffer2) || !stringBuffer2.endsWith("||")) {
            return stringBuffer2;
        }
        return stringBuffer2 + "-";
    }
}
