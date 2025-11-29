package com.umeng.analytics.process;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6567h;
import java.io.File;

/* renamed from: com.umeng.analytics.process.b */
/* loaded from: classes.dex */
class C6611b extends SQLiteOpenHelper {
    C6611b(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C6611b m3462a(Context context, String str) {
        String m3460b = m3460b(context, str);
        AbstractC6609a.f26860h.equals(str);
        return new C6611b(context, m3460b, null, 1);
    }

    /* renamed from: a */
    public static String m3463a(Context context) {
        return C6567h.m3677b(context) + "subprocess/";
    }

    /* renamed from: a */
    private void m3461a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("create table if not exists __et_p(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __pn TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* renamed from: b */
    public static String m3460b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = AbstractC6609a.f26860h;
        }
        String str2 = C6567h.m3677b(context) + "subprocess/";
        if (AbstractC6609a.f26860h.equals(str)) {
            str2 = C6567h.m3677b(context);
        }
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return String.format(str2 + AbstractC6609a.f26857e, str);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m3461a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
