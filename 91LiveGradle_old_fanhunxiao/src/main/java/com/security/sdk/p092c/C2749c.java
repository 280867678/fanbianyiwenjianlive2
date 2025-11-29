package com.security.sdk.p092c;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* renamed from: com.security.sdk.c.c */
public class C2749c {

    /* renamed from: a */
    private SharedPreferences f1855a;

    /* renamed from: b */
    private SharedPreferences.Editor f1856b = this.f1855a.edit();

    public C2749c(Context context) {
        this.f1855a = context.getSharedPreferences("security_info", 0);
    }

    public C2749c(Context context, String str) {
        this.f1855a = context.getSharedPreferences(str, 0);
    }

    /* renamed from: a */
    public void mo39965a() {
        this.f1856b.clear();
        this.f1856b.commit();
    }

    /* renamed from: a */
    public void mo39966a(String str) {
        this.f1856b.remove(str);
        this.f1856b.commit();
    }

    /* renamed from: a */
    public void mo39967a(String str, Object obj) {
        SharedPreferences.Editor editor;
        String obj2;
        if (obj instanceof String) {
            editor = this.f1856b;
            obj2 = (String) obj;
        } else {
            if (obj instanceof Integer) {
                this.f1856b.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Boolean) {
                this.f1856b.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Float) {
                this.f1856b.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Long) {
                this.f1856b.putLong(str, ((Long) obj).longValue());
            } else {
                editor = this.f1856b;
                obj2 = obj.toString();
            }
            this.f1856b.commit();
        }
        editor.putString(str, obj2);
        this.f1856b.commit();
    }

    /* renamed from: b */
    public Boolean mo39968b(String str) {
        return Boolean.valueOf(this.f1855a.contains(str));
    }

    /* renamed from: b */
    public Object mo39969b(String str, Object obj) {
        return obj instanceof String ? this.f1855a.getString(str, (String) obj) : obj instanceof Integer ? Integer.valueOf(this.f1855a.getInt(str, ((Integer) obj).intValue())) : obj instanceof Boolean ? Boolean.valueOf(this.f1855a.getBoolean(str, ((Boolean) obj).booleanValue())) : obj instanceof Float ? Float.valueOf(this.f1855a.getFloat(str, ((Float) obj).floatValue())) : obj instanceof Long ? Long.valueOf(this.f1855a.getLong(str, ((Long) obj).longValue())) : this.f1855a.getString(str, null);
    }

    /* renamed from: b */
    public Map<String, ?> mo39970b() {
        return this.f1855a.getAll();
    }
}
