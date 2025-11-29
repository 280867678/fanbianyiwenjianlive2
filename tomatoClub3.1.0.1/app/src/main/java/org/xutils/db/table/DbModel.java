package org.xutils.db.table;

import android.text.TextUtils;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class DbModel {
    private HashMap<String, String> a = new HashMap<>();

    public void add(String str, String str2) {
        this.a.put(str, str2);
    }

    public boolean getBoolean(String str) {
        String str2 = this.a.get(str);
        if (str2 != null) {
            return str2.length() == 1 ? "1".equals(str2) : Boolean.valueOf(str2).booleanValue();
        }
        return false;
    }

    public HashMap<String, String> getDataMap() {
        return this.a;
    }

    public Date getDate(String str) {
        return new Date(Long.valueOf(this.a.get(str)).longValue());
    }

    public double getDouble(String str) {
        return Double.valueOf(this.a.get(str)).doubleValue();
    }

    public float getFloat(String str) {
        return Float.valueOf(this.a.get(str)).floatValue();
    }

    public int getInt(String str) {
        return Integer.valueOf(this.a.get(str)).intValue();
    }

    public long getLong(String str) {
        return Long.valueOf(this.a.get(str)).longValue();
    }

    public java.sql.Date getSqlDate(String str) {
        return new java.sql.Date(Long.valueOf(this.a.get(str)).longValue());
    }

    public String getString(String str) {
        return this.a.get(str);
    }

    public boolean isEmpty(String str) {
        return TextUtils.isEmpty(this.a.get(str));
    }
}
