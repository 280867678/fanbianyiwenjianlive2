package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.sdk.c */
/* loaded from: classes4.dex */
public class C2601c {

    /* renamed from: e */
    public static C2601c f1670e;

    /* renamed from: g */
    public static boolean f1671g;

    /* renamed from: a */
    public String f1672a = "EmergenceMsgPublisher";

    /* renamed from: b */
    public String f1673b = "tbs_emergence";

    /* renamed from: c */
    public String f1674c = "emergence_executed_ids";

    /* renamed from: d */
    public String f1675d = "emergence_ids";

    /* renamed from: f */
    public final Map<Integer, AbstractC2602a> f1676f = new LinkedHashMap();

    /* renamed from: com.tencent.smtt.sdk.c$a */
    /* loaded from: classes4.dex */
    public interface AbstractC2602a {
        /* renamed from: a */
        void mo30a(String str);
    }

    /* renamed from: com.tencent.smtt.sdk.c$b */
    /* loaded from: classes4.dex */
    public static class C2603b {

        /* renamed from: a */
        public int f1677a = -1;

        /* renamed from: b */
        public int f1678b = -1;

        /* renamed from: c */
        public String f1679c = "";

        /* renamed from: d */
        public long f1680d = -1;

        public String toString() {
            return "{seqId=" + this.f1677a + ", code=" + this.f1678b + ", extra='" + this.f1679c + "', expired=" + this.f1680d + '}';
        }
    }

    /* renamed from: a */
    public static C2601c m680a() {
        if (f1670e == null) {
            f1670e = new C2601c();
        }
        return f1670e;
    }

    /* renamed from: a */
    private void m678a(Context context, C2603b bVar, AbstractC2602a aVar) {
        String[] split;
        if (aVar != null) {
            m676a("Executed command: " + bVar.f1678b + ", extra: " + bVar.f1679c);
            aVar.mo30a(bVar.f1679c);
            SharedPreferences sharedPreferences = context.getSharedPreferences(this.f1673b, 4);
            String string = sharedPreferences.getString(this.f1674c, "");
            HashSet<Integer> hashSet = new HashSet();
            if (!TextUtils.isEmpty(string) && (split = string.split(",")) != null && split.length > 0) {
                try {
                    for (String str : split) {
                        hashSet.add(Integer.valueOf(Integer.parseInt(str)));
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            hashSet.add(Integer.valueOf(bVar.f1677a));
            StringBuilder sb = new StringBuilder();
            for (Integer num : hashSet) {
                sb.append(num);
                sb.append(",");
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString(this.f1674c, sb.toString());
            edit.commit();
        }
    }

    /* renamed from: a */
    private void m676a(String str) {
    }

    /* renamed from: a */
    public Map<Integer, C2603b> m679a(Context context) {
        String[] split;
        String str;
        HashMap hashMap = new HashMap();
        SharedPreferences sharedPreferences = context.getSharedPreferences(this.f1673b, 0);
        if (context == null) {
            str = "Unexpected null context!";
        } else {
            String string = sharedPreferences.getString(this.f1675d, "");
            if (TextUtils.isEmpty(string)) {
                str = "Empty local emergence ids!";
            } else {
                m676a("Local emergence ids: " + string);
                String[] split2 = string.split(";");
                if (split2 != null) {
                    for (String str2 : split2) {
                        if (!TextUtils.isEmpty(str2) && (split = str2.split(",")) != null && split.length == 4) {
                            C2603b bVar = new C2603b();
                            try {
                                bVar.f1677a = Integer.parseInt(split[0]);
                                bVar.f1678b = Integer.parseInt(split[1]);
                                bVar.f1679c = String.valueOf(split[2]);
                                bVar.f1680d = Long.parseLong(split[3]);
                            } catch (Throwable unused) {
                            }
                            if (System.currentTimeMillis() < bVar.f1680d) {
                                hashMap.put(Integer.valueOf(bVar.f1677a), bVar);
                            }
                        }
                    }
                }
                String string2 = sharedPreferences.getString(this.f1674c, "");
                m676a("Executed ids: " + string2);
                String[] split3 = string2.split(",");
                if (split3 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (String str3 : split3) {
                        if (!TextUtils.isEmpty(str3)) {
                            int i = -1;
                            try {
                                i = Integer.parseInt(str3);
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                            if (i > 0) {
                                arrayList.add(Integer.valueOf(i));
                            }
                        }
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        hashMap.remove(arrayList.get(i2));
                    }
                }
                return hashMap;
            }
        }
        m676a(str);
        return hashMap;
    }

    /* renamed from: a */
    public void m677a(Context context, Integer num, AbstractC2602a aVar) {
        Map<Integer, C2603b> a = m679a(context);
        for (Integer num2 : a.keySet()) {
            C2603b bVar = a.get(num2);
            if (bVar == null) {
                m676a("Unexpected null command!");
            } else if (bVar.f1678b == num.intValue()) {
                m678a(context, bVar, aVar);
                return;
            }
        }
        if (!f1671g) {
            this.f1676f.put(num, aVar);
            m676a("Emergence config did not arrived yet, code[" + num + "] has been suspended");
        }
    }

    /* renamed from: b */
    public void m675b(Context context) {
        Map<Integer, C2603b> a = m679a(context);
        m676a("On notify emergence, validate commands: " + a);
        f1671g = true;
        for (Integer num : this.f1676f.keySet()) {
            for (Integer num2 : a.keySet()) {
                if (a.get(num2).f1678b == num.intValue()) {
                    m678a(context, a.get(num2), this.f1676f.get(num));
                }
            }
        }
        if (!this.f1676f.isEmpty()) {
            m676a("Emergency code[" + this.f1676f.keySet() + "] did not happen, clear suspended queries");
            this.f1676f.clear();
        }
    }
}
