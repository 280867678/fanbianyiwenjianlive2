package com.kuaishou.weapon.p0;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ˉ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC0174 implements Runnable {

    /* renamed from: ˎ  reason: contains not printable characters */
    public static final int f433 = 1;

    /* renamed from: ˏ  reason: contains not printable characters */
    public static final int f434 = 2;

    /* renamed from: ˑ  reason: contains not printable characters */
    public static final int f435 = 4;

    /* renamed from: י  reason: contains not printable characters */
    public static final int f436 = 0;

    /* renamed from: ـ  reason: contains not printable characters */
    public static final int f437 = 8;

    /* renamed from: ٴ  reason: contains not printable characters */
    public static final int f438 = 1;

    /* renamed from: ᐧ  reason: contains not printable characters */
    public static final int f439 = 3;

    /* renamed from: ᴵ  reason: contains not printable characters */
    public static final int f440 = 4;

    /* renamed from: ᵎ  reason: contains not printable characters */
    public static long f441;

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f442;

    /* renamed from: ʼ  reason: contains not printable characters */
    public C0163 f443;

    /* renamed from: ʽ  reason: contains not printable characters */
    public C0171 f444;

    /* renamed from: ʾ  reason: contains not printable characters */
    public File f445;

    /* renamed from: ʿ  reason: contains not printable characters */
    public C0161 f446;

    /* renamed from: ˆ  reason: contains not printable characters */
    public int f447;

    /* renamed from: ˉ  reason: contains not printable characters */
    public boolean f449;

    /* renamed from: ˈ  reason: contains not printable characters */
    public int f448 = 0;

    /* renamed from: ˊ  reason: contains not printable characters */
    public List<Integer> f450 = new ArrayList();

    /* renamed from: ˋ  reason: contains not printable characters */
    public Map<Integer, C0175> f451 = new HashMap();

    /* renamed from: com.kuaishou.weapon.p0.ˉ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class C0175 {

        /* renamed from: ʻ  reason: contains not printable characters */
        public int f452;

        public C0175(int i) {
            this.f452 = i;
        }
    }

    public RunnableC0174(Context context, int i, boolean z) {
        this.f447 = 0;
        this.f449 = false;
        this.f442 = context;
        this.f443 = C0163.m1806(context);
        this.f444 = C0171.m1843(context);
        this.f446 = C0161.m1793(context);
        this.f445 = new File(context.getFilesDir(), C0224.f705);
        this.f447 = i;
        this.f449 = z;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    private void m1861(C0169 c0169) {
        File file;
        Object obj;
        long j;
        Object obj2;
        try {
            if (TextUtils.isEmpty(c0169.f383) || c0169.f383.length() < 10) {
                this.f443.m1813(c0169.f374, c0169.f377, (PackageInfo) null);
                return;
            }
            if (!this.f445.exists()) {
                this.f445.mkdir();
            }
            File file2 = this.f445;
            File file3 = new File(file2, c0169.f374 + "-" + c0169.f377 + C0224.f705);
            File file4 = this.f445;
            File file5 = new File(file4, c0169.f374 + "-" + c0169.f377 + ".zip");
            boolean m1628 = C0117.m1616().m1628(c0169.f382, file3);
            if (m1628) {
                if (file5.exists()) {
                    file5.delete();
                }
                int m2253 = C0211.m2253(file3.getAbsolutePath(), file5.getAbsolutePath(), C0217.m2288("a3NyaXNrY3RsYnVzaW5zc3Z4cHprd3NwYWlvcXBrc3M=".getBytes("utf-8"), 2));
                if (m2253 != 0) {
                    long length = file5.exists() ? file5.length() : -1L;
                    if (file5.exists()) {
                        file5.delete();
                    }
                    HashMap hashMap = new HashMap();
                    file = file5;
                    hashMap.put("e", C0102.f88);
                    StringBuilder sb = new StringBuilder();
                    obj2 = "e";
                    sb.append(c0169.f374);
                    hashMap.put("pk", sb.toString());
                    hashMap.put("pv", c0169.f377);
                    hashMap.put("m", c0169.f383);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(length);
                    hashMap.put("len", sb2.toString());
                    hashMap.put(C0171.f406, ExifInterface.GPS_DIRECTION_TRUE);
                    C0204.m2170(this.f442, "1002001", hashMap);
                    m1628 = false;
                } else {
                    file = file5;
                    obj2 = "e";
                }
                if (m2253 == 0 && file3.exists()) {
                    file3.delete();
                }
                obj = obj2;
            } else {
                file = file5;
                HashMap hashMap2 = new HashMap();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(c0169.f374);
                hashMap2.put("pk", sb3.toString());
                hashMap2.put("pv", c0169.f377);
                hashMap2.put("m", c0169.f383);
                obj = "e";
                hashMap2.put(obj, "download fail");
                hashMap2.put(C0171.f406, ExifInterface.GPS_DIRECTION_TRUE);
                C0204.m2170(this.f442, "1002001", hashMap2);
                this.f451.put(Integer.valueOf(c0169.f374), new C0175(3));
            }
            String m1487 = C0075.m1487(file);
            if (m1628 && c0169.f383.equals(m1487)) {
                C0154.m1774(file.getAbsolutePath(), Boolean.TRUE);
                c0169.f378 = file.getAbsolutePath();
                if (this.f443.m1814(c0169, (String) null, (String) null)) {
                    Map<Integer, C0175> map = this.f451;
                    if (map != null && !map.containsKey(Integer.valueOf(c0169.f374))) {
                        this.f451.put(Integer.valueOf(c0169.f374), new C0175(1));
                    }
                    this.f446.m1797(C0161.f342, System.currentTimeMillis(), true);
                    return;
                }
                Map<Integer, C0175> map2 = this.f451;
                if (map2 != null && !map2.containsKey(Integer.valueOf(c0169.f374))) {
                    this.f451.put(Integer.valueOf(c0169.f374), new C0175(4));
                }
                this.f443.m1813(c0169.f374, c0169.f377, (PackageInfo) null);
                return;
            }
            if (file3.exists()) {
                j = file3.length();
                file3.delete();
            } else {
                j = -1;
            }
            this.f443.m1813(c0169.f374, c0169.f377, (PackageInfo) null);
            HashMap hashMap3 = new HashMap();
            hashMap3.put(obj, C0102.f89);
            hashMap3.put("ret", m1628 ? "1" : "0");
            hashMap3.put("am", c0169.f383);
            hashMap3.put("acm", m1487);
            hashMap3.put("p", file.getAbsolutePath());
            StringBuilder sb4 = new StringBuilder();
            sb4.append(j);
            hashMap3.put("len", sb4.toString());
            hashMap3.put(C0171.f406, ExifInterface.GPS_DIRECTION_TRUE);
            C0204.m2170(this.f442, "1002001", hashMap3);
        } catch (Throwable unused) {
            this.f443.m1813(c0169.f374, c0169.f377, (PackageInfo) null);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator<String> it;
        JSONObject jSONObject;
        boolean z;
        String str;
        try {
            try {
            } finally {
                WeaponHI.iD();
            }
        } catch (Throwable unused) {
            this.f443.m1817();
            this.f444.m1848();
        }
        synchronized (RunnableC0174.class) {
            int i = this.f447;
            if (i == 1 || i == 2 || i == 4 || this.f449 || System.currentTimeMillis() - f441 >= DefaultDrmSessionManager.DEFAULT_SESSION_KEEPALIVE_MS) {
                this.f444.m1857();
                f441 = System.currentTimeMillis();
                if ((System.currentTimeMillis() - this.f446.m1800(C0161.f342)) - (this.f446.m1794(C0161.f343, 6) * C0215.f623) > 0) {
                    List<C0169> m1852 = this.f444.m1852();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<C0169> arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    JSONObject m1862 = m1862();
                    if (m1862 == null) {
                        throw new Exception("pluginJsonObject is null ");
                    }
                    boolean z2 = false;
                    try {
                        boolean m1773 = C0152.m1773(this.f442);
                        Iterator<String> keys = m1862.keys();
                        HashSet<String> hashSet = new HashSet();
                        boolean z3 = false;
                        while (keys.hasNext()) {
                            String next = keys.next();
                            if (m1773 && next.endsWith("64")) {
                                if (next.length() > 3) {
                                    hashSet.add(next.substring(0, next.length() - 3));
                                    str = next.substring(0, next.length() - 3) + ".32";
                                    hashSet.add(str);
                                }
                                z3 = true;
                            } else if (!m1773 && next.endsWith("32")) {
                                if (next.length() > 3) {
                                    hashSet.add(next.substring(0, next.length() - 3));
                                    str = next.substring(0, next.length() - 3) + ".64";
                                    hashSet.add(str);
                                }
                                z3 = true;
                            } else if (m1773 && next.endsWith("v8")) {
                                if (next.length() > 3) {
                                    hashSet.add(next.substring(0, next.length() - 3));
                                    str = next.substring(0, next.length() - 3) + ".v7";
                                    hashSet.add(str);
                                }
                                z3 = true;
                            } else if (!m1773 && next.endsWith("v7")) {
                                if (next.length() > 3) {
                                    hashSet.add(next.substring(0, next.length() - 3));
                                    str = next.substring(0, next.length() - 3) + ".v8";
                                    hashSet.add(str);
                                }
                                z3 = true;
                            }
                        }
                        if (z3) {
                            for (String str2 : hashSet) {
                                m1862.remove(str2);
                            }
                        }
                        z2 = z3;
                    } catch (Throwable unused2) {
                    }
                    Iterator<String> keys2 = m1862.keys();
                    while (keys2.hasNext()) {
                        String next2 = keys2.next();
                        C0169 m1540 = C0089.m1540(m1862.optJSONObject(next2));
                        if (m1540 != null) {
                            if (z2 && !m1540.f398 && (next2.endsWith("32") || next2.endsWith("64") || next2.endsWith("v7") || next2.endsWith("v8"))) {
                                m1540.f398 = true;
                            }
                            if (m1540.f395) {
                                arrayList4.add(next2);
                            }
                            if (!m1540.f398) {
                                arrayList3.add(m1540);
                            }
                            int indexOf = m1852.indexOf(m1540);
                            if (indexOf < 0 || !m1540.f398) {
                                it = keys2;
                                jSONObject = m1862;
                                z = z2;
                                if (m1540.f398) {
                                    arrayList2.add(m1540);
                                }
                            } else {
                                C0169 c0169 = m1852.get(indexOf);
                                if (C0154.m1779(m1540.f377, c0169.f377)) {
                                    if (m1540.f397 != c0169.f397) {
                                        this.f444.m1855(m1540.f374, m1540.f397);
                                    }
                                    if (!this.f444.m1856(m1540.f374)) {
                                        arrayList2.add(m1540);
                                    }
                                    it = keys2;
                                    jSONObject = m1862;
                                    z = z2;
                                } else {
                                    jSONObject = m1862;
                                    z = z2;
                                    it = keys2;
                                    this.f446.m1797(C0161.f342, System.currentTimeMillis(), true);
                                    if (m1540.f397 != c0169.f397) {
                                        this.f444.m1855(m1540.f374, m1540.f397);
                                    }
                                    arrayList.add(m1540);
                                }
                                m1852.remove(indexOf);
                            }
                            m1862 = jSONObject;
                            z2 = z;
                            keys2 = it;
                        }
                    }
                    for (C0169 c01692 : m1852) {
                        if (!arrayList4.contains(c01692.f376)) {
                            List<Integer> list = this.f450;
                            if (list != null) {
                                list.add(Integer.valueOf(c01692.f374));
                            }
                            this.f443.m1811(c01692.f376);
                        }
                    }
                    for (C0169 c01693 : arrayList3) {
                        if (!arrayList4.contains(c01693.f376)) {
                            List<Integer> list2 = this.f450;
                            if (list2 != null) {
                                list2.add(Integer.valueOf(c01693.f374));
                            }
                            this.f443.m1811(c01693.f376);
                        }
                    }
                    ArrayList<C0169> arrayList5 = new ArrayList();
                    if (arrayList2.size() != 0) {
                        arrayList5.addAll(arrayList2);
                    }
                    if (arrayList.size() != 0) {
                        arrayList5.addAll(arrayList);
                    }
                    for (C0169 c01694 : arrayList5) {
                        if (c01694 != null) {
                            if (arrayList.contains(c01694)) {
                                this.f443.m1813(c01694.f374, c01694.f377, (PackageInfo) null);
                            } else if (arrayList2.contains(c01694)) {
                                m1861(c01694);
                            }
                        }
                    }
                } else {
                    this.f443.m1817();
                    this.f444.m1848();
                }
            }
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m1862() {
        try {
            String str = C0116.f138 + C0116.f144;
            String m1677 = C0126.m1677(this.f442);
            if (!TextUtils.isEmpty(m1677)) {
                str = str + "?" + m1677;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject m1676 = C0126.m1676(this.f442);
            if (m1676 != null) {
                jSONObject.put("data", new C0068(this.f442).m1464(m1676.toString()));
            }
            JSONObject jSONObject2 = new JSONObject(C0117.m1616().m1624(new C0119(str, jSONObject)));
            int optInt = jSONObject2.optInt("result", 0);
            if (optInt != 1) {
                if (optInt != -7) {
                    return null;
                }
                C0161.m1793(this.f442).m1796(C0161.f341, 1, false);
                return null;
            }
            String m1462 = new C0068(this.f442).m1462(jSONObject2.getString("antispamPluginManageRsp"));
            if (TextUtils.isEmpty(m1462)) {
                if (this.f448 == 0) {
                    this.f448 = 8;
                }
                throw new NetworkErrorException("kuaishou risk pluginloader response is null");
            }
            JSONObject jSONObject3 = new JSONObject(m1462);
            if (jSONObject3.optInt(NotificationCompat.CATEGORY_STATUS, 0) == 1) {
                return jSONObject3.optJSONObject("plugin");
            }
            C0161 c0161 = this.f446;
            if (c0161 == null) {
                return null;
            }
            c0161.m1797(C0161.f342, System.currentTimeMillis(), true);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
