package com.xiaomi.push.providers;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import org.eclipse.jetty.http.C20551j;

/* renamed from: com.xiaomi.push.providers.a */
/* loaded from: classes3.dex */
public class C17094a extends SQLiteOpenHelper {

    /* renamed from: b */
    private static int f54450b = 1;

    /* renamed from: a */
    public static final Object f54449a = new Object();

    /* renamed from: c */
    private static final String[] f54451c = {"package_name", "TEXT", "message_ts", " LONG DEFAULT 0 ", C20551j.f63434i, " LONG DEFAULT 0 ", "network_type", " INT DEFAULT -1 ", "rcv", " INT DEFAULT -1 ", "imsi", "TEXT"};

    public C17094a(Context context) {
        super(context, "traffic.db", (SQLiteDatabase.CursorFactory) null, f54450b);
    }

    /* renamed from: a */
    private void m19597a(SQLiteDatabase sQLiteDatabase) {
        StringBuilder sb = new StringBuilder("CREATE TABLE traffic(_id INTEGER  PRIMARY KEY ,");
        for (int i = 0; i < f54451c.length - 1; i += 2) {
            if (i != 0) {
                sb.append(C16737c.f52602r);
            }
            sb.append(f54451c[i]);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(f54451c[i + 1]);
        }
        sb.append(");");
        sQLiteDatabase.execSQL(sb.toString());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        synchronized (f54449a) {
            try {
                m19597a(sQLiteDatabase);
            } catch (SQLException e) {
                AbstractC16662c.m22020a(e);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
