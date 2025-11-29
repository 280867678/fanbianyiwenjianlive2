package com.security.sdk.p321c;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* renamed from: com.security.sdk.c.c */
/* loaded from: classes3.dex */
public class C11571c {

    /* renamed from: a */
    private SharedPreferences f39710a;

    /* renamed from: b */
    private SharedPreferences.Editor f39711b;

    public C11571c(Context context) {
        this.f39710a = context.getSharedPreferences("security_info", 0);
        this.f39711b = this.f39710a.edit();
    }

    public C11571c(Context context, String str) {
        this.f39710a = context.getSharedPreferences(str, 0);
        this.f39711b = this.f39710a.edit();
    }

    /* renamed from: a */
    public void m33178a() {
        this.f39711b.clear();
        this.f39711b.commit();
    }

    /* renamed from: a */
    public void m33177a(String str) {
        this.f39711b.remove(str);
        this.f39711b.commit();
    }

    /* renamed from: a */
    public void m33176a(String str, Object obj) {
        SharedPreferences.Editor editor;
        String obj2;
        if (obj instanceof String) {
            editor = this.f39711b;
            obj2 = (String) obj;
        } else {
            if (obj instanceof Integer) {
                this.f39711b.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Boolean) {
                this.f39711b.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Float) {
                this.f39711b.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Long) {
                this.f39711b.putLong(str, ((Long) obj).longValue());
            } else {
                editor = this.f39711b;
                obj2 = obj.toString();
            }
            this.f39711b.commit();
        }
        editor.putString(str, obj2);
        this.f39711b.commit();
    }

    /* renamed from: b */
    public Boolean m33174b(String str) {
        return Boolean.valueOf(this.f39710a.contains(str));
    }

    /* renamed from: b */
    public Object m33173b(String str, Object obj) {
        return obj instanceof String ? this.f39710a.getString(str, (String) obj) : obj instanceof Integer ? Integer.valueOf(this.f39710a.getInt(str, ((Integer) obj).intValue())) : obj instanceof Boolean ? Boolean.valueOf(this.f39710a.getBoolean(str, ((Boolean) obj).booleanValue())) : obj instanceof Float ? Float.valueOf(this.f39710a.getFloat(str, ((Float) obj).floatValue())) : obj instanceof Long ? Long.valueOf(this.f39710a.getLong(str, ((Long) obj).longValue())) : this.f39710a.getString(str, null);
    }

    /* renamed from: b */
    public Map<String, ?> m33175b() {
        return this.f39710a.getAll();
    }
}
