package org.xutils.p602db.table;

import android.text.TextUtils;
import java.util.Date;
import java.util.HashMap;

/* renamed from: org.xutils.db.table.DbModel */
/* loaded from: classes3.dex */
public final class DbModel {

    /* renamed from: a */
    private HashMap<String, String> f66891a = new HashMap<>();

    public String getString(String str) {
        return this.f66891a.get(str);
    }

    public int getInt(String str) {
        return Integer.valueOf(this.f66891a.get(str)).intValue();
    }

    public boolean getBoolean(String str) {
        String str2 = this.f66891a.get(str);
        if (str2 != null) {
            return str2.length() == 1 ? "1".equals(str2) : Boolean.valueOf(str2).booleanValue();
        }
        return false;
    }

    public double getDouble(String str) {
        return Double.valueOf(this.f66891a.get(str)).doubleValue();
    }

    public float getFloat(String str) {
        return Float.valueOf(this.f66891a.get(str)).floatValue();
    }

    public long getLong(String str) {
        return Long.valueOf(this.f66891a.get(str)).longValue();
    }

    public Date getDate(String str) {
        return new Date(Long.valueOf(this.f66891a.get(str)).longValue());
    }

    public java.sql.Date getSqlDate(String str) {
        return new java.sql.Date(Long.valueOf(this.f66891a.get(str)).longValue());
    }

    public void add(String str, String str2) {
        this.f66891a.put(str, str2);
    }

    public HashMap<String, String> getDataMap() {
        return this.f66891a;
    }

    public boolean isEmpty(String str) {
        return TextUtils.isEmpty(this.f66891a.get(str));
    }
}
