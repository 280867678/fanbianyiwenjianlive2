package com.umeng.analytics.process;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.UMDBUtils;
import java.io.File;

/* renamed from: com.umeng.analytics.process.b */
/* loaded from: classes2.dex */
public class UMProcessDBCreater extends SQLiteOpenHelper {
    public UMProcessDBCreater(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
    }

    /* renamed from: a */
    public static UMProcessDBCreater m7147a(Context context, String str) {
        String b = m7145b(context, str);
        "_main_".equals(str);
        return new UMProcessDBCreater(context, b, null, 1);
    }

    /* renamed from: b */
    public static String m7145b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "_main_";
        }
        String str2 = UMDBUtils.m7339b(context) + "subprocess/";
        if ("_main_".equals(str)) {
            str2 = UMDBUtils.m7339b(context);
        }
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return String.format(str2 + "ua_%s.db", str);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m7146a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* renamed from: a */
    public final void m7146a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("create table if not exists __et_p(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __pn TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: a */
    public static String m7148a(Context context) {
        return UMDBUtils.m7339b(context) + "subprocess/";
    }
}
