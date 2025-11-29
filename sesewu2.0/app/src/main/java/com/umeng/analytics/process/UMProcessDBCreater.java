package com.umeng.analytics.process;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.UMDBUtils;
import java.io.File;
import tencent.p583s1.outline;

/* renamed from: com.umeng.analytics.process.b */
/* loaded from: classes.dex */
public class UMProcessDBCreater extends SQLiteOpenHelper {
    public UMProcessDBCreater(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
    }

    /* renamed from: a */
    public static UMProcessDBCreater m11025a(Context context, String str) {
        String b = m11023b(context, str);
        DBConstant.f3887h.equals(str);
        return new UMProcessDBCreater(context, b, null, 1);
    }

    /* renamed from: b */
    public static String m11023b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = DBConstant.f3887h;
        }
        String str2 = UMDBUtils.m11224b(context) + "subprocess/";
        if (DBConstant.f3887h.equals(str)) {
            str2 = UMDBUtils.m11224b(context);
        }
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return String.format(outline.m3662D(str2, DBConstant.f3884e), str);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m11024a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* renamed from: a */
    private void m11024a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("create table if not exists __et_p(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __pn TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: a */
    public static String m11026a(Context context) {
        return UMDBUtils.m11224b(context) + "subprocess/";
    }
}
