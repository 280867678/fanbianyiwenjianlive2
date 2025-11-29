package com.vivo.push.p424g;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.vivo.push.g.g */
/* loaded from: classes2.dex */
public class BaseSharePreference {

    /* renamed from: a */
    protected Context f19226a;

    /* renamed from: b */
    private String f19227b;

    /* renamed from: c */
    private volatile SharedPreferences f19228c;

    /* renamed from: d */
    private HashMap<String, String> f19229d = new HashMap<>();

    /* renamed from: e */
    private HashMap<String, Long> f19230e = new HashMap<>();

    /* renamed from: f */
    private HashMap<String, Integer> f19231f = new HashMap<>();

    /* renamed from: g */
    private HashMap<String, Boolean> f19232g = new HashMap<>();

    /* renamed from: a */
    public final void m5183a(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f19227b = str;
            this.f19228c = context.getSharedPreferences(this.f19227b, 0);
            this.f19226a = context;
            HashMap hashMap = new HashMap();
            hashMap.put("com.vivo.push.secure_sub_iv", "34,32,33,37,33,34,32,33,33,33,34,41,35,35,32,32");
            hashMap.put("com.vivo.push.secure_sub_key", "33,34,35,36,37,38,39,40,41,32,38,37,33,35,34,33");
            hashMap.put("com.vivo.push.secure_cache_iv", "34,32,33,37,33,34,32,33,33,33,34,41,35,32,32,32");
            hashMap.put("com.vivo.push.secure_cache_key", "33,34,35,36,37,38,39,40,41,32,38,37,36,35,34,33");
            m5177a(hashMap);
            return;
        }
        throw new RuntimeException("sharedFileName can't be null");
    }

    /* renamed from: a */
    public final void m5178a(String str, String str2) {
        this.f19229d.put(str, str2);
        m5176b();
        if (this.f19228c != null) {
            SharedPreferences.Editor edit = this.f19228c.edit();
            edit.putString(str, str2);
            m5182a(edit);
        }
    }

    /* renamed from: a */
    private void m5177a(Map<String, String> map) {
        if (map.size() > 0) {
            m5176b();
            if (this.f19228c != null) {
                SharedPreferences.Editor edit = this.f19228c.edit();
                for (String str : map.keySet()) {
                    String str2 = map.get(str);
                    this.f19229d.put(str, str2);
                    edit.putString(str, str2);
                }
                m5182a(edit);
            }
        }
    }

    /* renamed from: a */
    public final void m5180a(String str, int i) {
        this.f19231f.put(str, Integer.valueOf(i));
        m5176b();
        if (this.f19228c != null) {
            SharedPreferences.Editor edit = this.f19228c.edit();
            edit.putInt(str, i);
            m5182a(edit);
        }
    }

    /* renamed from: a */
    public final void m5179a(String str, long j) {
        this.f19230e.put(str, Long.valueOf(j));
        m5176b();
        if (this.f19228c != null) {
            SharedPreferences.Editor edit = this.f19228c.edit();
            edit.putLong(str, j);
            m5182a(edit);
        }
    }

    /* renamed from: b */
    public final String m5173b(String str, String str2) {
        String str3 = this.f19229d.get(str);
        if (str3 != null) {
            return str3;
        }
        m5176b();
        if (this.f19228c != null) {
            str3 = this.f19228c.getString(str, str2);
            if (!TextUtils.isEmpty(str3) && !str3.equals(str2)) {
                this.f19229d.put(str, str3);
            }
        }
        return str3;
    }

    /* renamed from: a */
    public final int m5181a(String str) {
        Integer num = this.f19231f.get(str);
        if (num != null) {
            return num.intValue();
        }
        m5176b();
        if (this.f19228c != null) {
            num = Integer.valueOf(this.f19228c.getInt(str, 0));
            if (!num.equals(0)) {
                this.f19231f.put(str, num);
            }
        }
        return num.intValue();
    }

    /* renamed from: b */
    public final long m5174b(String str, long j) {
        Long l = this.f19230e.get(str);
        if (l != null) {
            return l.longValue();
        }
        m5176b();
        if (this.f19228c != null) {
            l = Long.valueOf(this.f19228c.getLong(str, j));
            if (!l.equals(Long.valueOf(j))) {
                this.f19230e.put(str, l);
            }
        }
        return l.longValue();
    }

    /* renamed from: b */
    public final void m5175b(String str) {
        this.f19230e.remove(str);
        this.f19231f.remove(str);
        this.f19232g.remove(str);
        this.f19229d.remove(str);
        m5176b();
        if (this.f19228c != null) {
            SharedPreferences.Editor edit = this.f19228c.edit();
            if (this.f19228c.contains(str)) {
                edit.remove(str);
                m5182a(edit);
            }
        }
    }

    /* renamed from: a */
    public static void m5182a(SharedPreferences.Editor editor) {
        if (editor != null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                editor.apply();
            } else {
                editor.commit();
            }
        }
    }

    /* renamed from: a */
    public final void m5184a() {
        this.f19230e.clear();
        this.f19231f.clear();
        this.f19232g.clear();
        this.f19229d.clear();
        m5176b();
        if (this.f19228c != null) {
            SharedPreferences.Editor edit = this.f19228c.edit();
            edit.clear();
            m5182a(edit);
        }
    }

    /* renamed from: b */
    private void m5176b() {
        if (this.f19228c == null) {
            Context context = this.f19226a;
            if (context != null) {
                this.f19228c = context.getSharedPreferences(this.f19227b, 0);
                return;
            }
            throw new RuntimeException("SharedPreferences is not init", new Throwable());
        }
    }
}
