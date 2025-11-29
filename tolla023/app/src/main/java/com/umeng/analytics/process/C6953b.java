package com.umeng.analytics.process;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6909h;
import java.io.File;

/* renamed from: com.umeng.analytics.process.b */
/* loaded from: classes2.dex */
class C6953b extends SQLiteOpenHelper {
    C6953b(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C6953b m3591a(Context context, String str) {
        String m3589b = m3589b(context, str);
        AbstractC6951a.f27618h.equals(str);
        return new C6953b(context, m3589b, null, 1);
    }

    /* renamed from: a */
    public static String m3592a(Context context) {
        return C6909h.m3806b(context) + "subprocess/";
    }

    /* renamed from: a */
    private void m3590a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("create table if not exists __et_p(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __pn TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: b */
    public static String m3589b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = AbstractC6951a.f27618h;
        }
        String str2 = C6909h.m3806b(context) + "subprocess/";
        if (AbstractC6951a.f27618h.equals(str)) {
            str2 = C6909h.m3806b(context);
        }
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return String.format(str2 + AbstractC6951a.f27615e, str);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m3590a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
