package com.security.sdk.c;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f614a;

    /* renamed from: b  reason: collision with root package name */
    private SharedPreferences.Editor f615b;

    public c(Context context) {
        this.f614a = context.getSharedPreferences("security_info", 0);
        this.f615b = this.f614a.edit();
    }

    public c(Context context, String str) {
        this.f614a = context.getSharedPreferences(str, 0);
        this.f615b = this.f614a.edit();
    }

    public void a() {
        this.f615b.clear();
        this.f615b.commit();
    }

    public void a(String str) {
        this.f615b.remove(str);
        this.f615b.commit();
    }

    public void a(String str, Object obj) {
        SharedPreferences.Editor editor;
        String obj2;
        if (obj instanceof String) {
            editor = this.f615b;
            obj2 = (String) obj;
        } else {
            if (obj instanceof Integer) {
                this.f615b.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Boolean) {
                this.f615b.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Float) {
                this.f615b.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Long) {
                this.f615b.putLong(str, ((Long) obj).longValue());
            } else {
                editor = this.f615b;
                obj2 = obj.toString();
            }
            this.f615b.commit();
        }
        editor.putString(str, obj2);
        this.f615b.commit();
    }

    public Boolean b(String str) {
        return Boolean.valueOf(this.f614a.contains(str));
    }

    public Object b(String str, Object obj) {
        return obj instanceof String ? this.f614a.getString(str, (String) obj) : obj instanceof Integer ? Integer.valueOf(this.f614a.getInt(str, ((Integer) obj).intValue())) : obj instanceof Boolean ? Boolean.valueOf(this.f614a.getBoolean(str, ((Boolean) obj).booleanValue())) : obj instanceof Float ? Float.valueOf(this.f614a.getFloat(str, ((Float) obj).floatValue())) : obj instanceof Long ? Long.valueOf(this.f614a.getLong(str, ((Long) obj).longValue())) : this.f614a.getString(str, null);
    }

    public Map<String, ?> b() {
        return this.f614a.getAll();
    }
}
