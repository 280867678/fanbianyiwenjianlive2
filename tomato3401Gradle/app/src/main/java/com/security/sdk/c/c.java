package com.security.sdk.c;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f658a;

    /* renamed from: b  reason: collision with root package name */
    private SharedPreferences.Editor f659b;

    public c(Context context) {
        this.f658a = context.getSharedPreferences("security_info", 0);
        this.f659b = this.f658a.edit();
    }

    public c(Context context, String str) {
        this.f658a = context.getSharedPreferences(str, 0);
        this.f659b = this.f658a.edit();
    }

    public void a() {
        this.f659b.clear();
        this.f659b.commit();
    }

    public void a(String str) {
        this.f659b.remove(str);
        this.f659b.commit();
    }

    public void a(String str, Object obj) {
        SharedPreferences.Editor editor;
        String obj2;
        if (obj instanceof String) {
            editor = this.f659b;
            obj2 = (String) obj;
        } else {
            if (obj instanceof Integer) {
                this.f659b.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Boolean) {
                this.f659b.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Float) {
                this.f659b.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Long) {
                this.f659b.putLong(str, ((Long) obj).longValue());
            } else {
                editor = this.f659b;
                obj2 = obj.toString();
            }
            this.f659b.commit();
        }
        editor.putString(str, obj2);
        this.f659b.commit();
    }

    public Boolean b(String str) {
        return Boolean.valueOf(this.f658a.contains(str));
    }

    public Object b(String str, Object obj) {
        return obj instanceof String ? this.f658a.getString(str, (String) obj) : obj instanceof Integer ? Integer.valueOf(this.f658a.getInt(str, ((Integer) obj).intValue())) : obj instanceof Boolean ? Boolean.valueOf(this.f658a.getBoolean(str, ((Boolean) obj).booleanValue())) : obj instanceof Float ? Float.valueOf(this.f658a.getFloat(str, ((Float) obj).floatValue())) : obj instanceof Long ? Long.valueOf(this.f658a.getLong(str, ((Long) obj).longValue())) : this.f658a.getString(str, null);
    }

    public Map<String, ?> b() {
        return this.f658a.getAll();
    }
}
