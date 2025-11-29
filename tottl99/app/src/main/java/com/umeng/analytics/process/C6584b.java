package com.umeng.analytics.process;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6540h;
import java.io.File;

/* renamed from: com.umeng.analytics.process.b */
/* loaded from: classes.dex */
class C6584b extends SQLiteOpenHelper {
    C6584b(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C6584b m28801a(Context context, String str) {
        String m28804b = m28804b(context, str);
        AbstractC6582a.f24699h.equals(str);
        return new C6584b(context, m28804b, null, 1);
    }

    /* renamed from: a */
    public static String m28802a(Context context) {
        return C6540h.m28579b(context) + "subprocess/";
    }

    /* renamed from: a */
    private void m28803a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("create table if not exists __et_p(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __pn TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: b */
    public static String m28804b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = AbstractC6582a.f24699h;
        }
        String str2 = C6540h.m28579b(context) + "subprocess/";
        if (AbstractC6582a.f24699h.equals(str)) {
            str2 = C6540h.m28579b(context);
        }
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return String.format(str2 + AbstractC6582a.f24696e, str);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m28803a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
