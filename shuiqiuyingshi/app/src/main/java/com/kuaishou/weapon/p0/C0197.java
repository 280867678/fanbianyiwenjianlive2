package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ˑ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0197 {

    /* renamed from: ʿ  reason: contains not printable characters */
    public Set<String> f599 = new HashSet();

    /* renamed from: ˆ  reason: contains not printable characters */
    public Set<String> f600 = new HashSet();

    /* renamed from: ˈ  reason: contains not printable characters */
    public Set<String> f601 = new HashSet();

    /* renamed from: ˉ  reason: contains not printable characters */
    public Set<String> f602 = new HashSet();

    /* renamed from: ʻ  reason: contains not printable characters */
    public String f595 = C0078.m1496("f118f1f9431de3a626df48d7302911", "0820");

    /* renamed from: ʼ  reason: contains not printable characters */
    public String f596 = C0078.m1496("f118f1ef4616f3fc27d1", "0820");

    /* renamed from: ʽ  reason: contains not printable characters */
    public String f597 = C0078.m1496("f118f1e84f0bf5ba3bd1579c6d35", "0820");

    /* renamed from: ʾ  reason: contains not printable characters */
    public String f598 = C0078.m1496("fc03e7a44510", "0820");

    /* renamed from: ʻ  reason: contains not printable characters */
    public Set<String> m2128() {
        try {
            Set<String> set = this.f602;
            if (set != null && set.size() > 0) {
                return this.f602;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:177:0x01e1, code lost:
        if (r1 != null) goto L130;
     */
    /* renamed from: ʻ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONArray m2129(Context context) {
        BufferedReader bufferedReader;
        HashSet hashSet;
        HashSet hashSet2;
        String packageName;
        boolean z;
        int indexOf;
        String substring;
        Set<String> set;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
        } catch (Exception unused) {
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            hashSet = new HashSet();
            hashSet2 = new HashSet();
            hashSet2.add("/system/fr");
            hashSet2.add("/system/em");
            hashSet2.add("/apex/com.");
            hashSet2.add("/data/dalv");
            hashSet2.add("/system/li");
            hashSet2.add("/vendor/li");
            hashSet2.add("/system/ve");
            packageName = context.getPackageName();
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
        if (TextUtils.isEmpty(packageName)) {
            try {
                bufferedReader.close();
            } catch (IOException unused4) {
            }
            return null;
        }
        this.f599.clear();
        this.f600.clear();
        this.f601.clear();
        this.f602.clear();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            if (!readLine.endsWith(".apk") && !readLine.endsWith(".jar") && !readLine.endsWith(".dex") && !readLine.endsWith(".odex") && !readLine.endsWith(".so")) {
                z = false;
                if (z && !readLine.contains("gson.jar") && !readLine.contains("volley.jar") && !readLine.contains("FwkPlugin") && (indexOf = readLine.indexOf(47)) >= 0) {
                    substring = readLine.substring(indexOf);
                    if (!substring.contains(this.f595) || substring.contains(this.f596) || substring.contains(this.f597)) {
                        set = this.f599;
                    } else {
                        if (substring.contains(this.f598) && !substring.contains("libart.so") && !substring.contains("libart64.so")) {
                            this.f602.add(substring);
                        }
                        if (!substring.contains("es/.0/") && !substring.contains("app_DvaPlugin") && !substring.contains("/system_ext/") && (!substring.contains(packageName) || substring.contains("odex_cache") || substring.contains("app_"))) {
                            String substring2 = substring.length() > 10 ? substring.substring(0, 10) : substring;
                            if (!substring.contains("FeatureFramework") && !substring.contains("GmsConfigOverlay") && !substring.contains("/system/app/") && !substring.contains("/system/vendor/lib/") && !substring.contains("/hw_") && !substring.contains("/system/product/lib")) {
                                if (substring.contains("mokee-") || substring.contains("mokee.")) {
                                    set = this.f600;
                                } else if (substring.contains("lineageos-") || substring.contains("lineageos.") || substring.contains("Hook") || substring.contains("hook")) {
                                    set = this.f601;
                                } else if (substring.contains("posedBridge") || !hashSet2.contains(substring2)) {
                                    hashSet.add(substring);
                                    if (hashSet.size() > 15 || this.f599.size() > 10 || this.f600.size() > 10 || this.f601.size() > 10) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    set.add(substring);
                }
            }
            z = true;
            if (z) {
                substring = readLine.substring(indexOf);
                if (!substring.contains(this.f595)) {
                }
                set = this.f599;
                set.add(substring);
            }
        }
        if (hashSet.size() > 0) {
            JSONArray jSONArray = new JSONArray((Collection) hashSet);
            try {
                bufferedReader.close();
            } catch (IOException unused5) {
            }
            return jSONArray;
        }
        try {
            bufferedReader.close();
        } catch (IOException unused6) {
        }
        return null;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public int m2130() {
        try {
            Set<String> set = this.f600;
            if (set != null && set.size() > 0) {
                return this.f600.size();
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public Set<String> m2131() {
        try {
            Set<String> set = this.f601;
            if (set != null && set.size() > 0) {
                return this.f601;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public Set m2132() {
        try {
            HashSet hashSet = new HashSet();
            Set<String> set = this.f599;
            if (set == null || set.size() <= 0) {
                return null;
            }
            for (String str : this.f599) {
                if (str.endsWith("dex")) {
                    hashSet.add(str);
                }
                if (hashSet.size() > 5) {
                    break;
                }
            }
            if (hashSet.size() <= 0) {
                return null;
            }
            return hashSet;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public JSONObject m2133() {
        String str;
        try {
            Set<String> set = this.f599;
            if (set == null || set.size() <= 0) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            for (String str2 : this.f599) {
                if (str2.contains(this.f595)) {
                    str = "0";
                } else if (str2.contains(this.f596)) {
                    str = "1";
                } else if (str2.contains(this.f597)) {
                    str = "2";
                }
                jSONObject.put(str, 1);
            }
            if (jSONObject.length() <= 0) {
                return null;
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
