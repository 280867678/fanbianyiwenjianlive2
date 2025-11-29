package com.p232b;

import android.content.Context;
import android.content.ContextWrapper;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;
import java.io.IOException;

/* compiled from: DB.java */
/* renamed from: com.b.s */
/* loaded from: classes.dex */
public final class C2677s extends SQLiteOpenHelper {

    /* renamed from: b */
    private static boolean f13325b = true;

    /* renamed from: c */
    private static boolean f13326c = false;

    /* renamed from: a */
    private AbstractC2673o f13327a;

    /* compiled from: DB.java */
    /* renamed from: com.b.s$a */
    /* loaded from: classes.dex */
    public static class C2678a extends ContextWrapper {

        /* renamed from: a */
        private String f13328a;

        /* renamed from: b */
        private Context f13329b;

        public C2678a(Context context, String str) {
            super(context);
            this.f13328a = str;
            this.f13329b = context;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public final File getDatabasePath(String str) {
            try {
                if (C2677s.f13325b && C2653do.m11729a(this.f13329b, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    String str2 = this.f13328a + "/" + str;
                    File file = new File(this.f13328a);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    if (!C2677s.f13326c || !C2677s.f13325b) {
                        boolean unused = C2677s.f13326c = true;
                        File file2 = new File(this.f13328a + File.separator + System.currentTimeMillis() + ".db");
                        if (file2.createNewFile()) {
                            file2.delete();
                        } else {
                            boolean unused2 = C2677s.f13325b = false;
                            return super.getDatabasePath(str);
                        }
                    }
                    boolean z = false;
                    File file3 = new File(str2);
                    if (!file3.exists()) {
                        try {
                            z = file3.createNewFile();
                        } catch (IOException unused3) {
                            boolean unused4 = C2677s.f13325b = false;
                        }
                    } else {
                        z = true;
                    }
                    return z ? file3 : super.getDatabasePath(str);
                }
                return super.getDatabasePath(str);
            } catch (Throwable unused5) {
                boolean unused6 = C2677s.f13325b = false;
                return super.getDatabasePath(str);
            }
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public final SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory) {
            SQLiteDatabase sQLiteDatabase;
            if (getDatabasePath(str) != null) {
                try {
                    sQLiteDatabase = SQLiteDatabase.openOrCreateDatabase(getDatabasePath(str), (SQLiteDatabase.CursorFactory) null);
                } catch (Throwable unused) {
                    sQLiteDatabase = null;
                }
                if (sQLiteDatabase != null) {
                    return sQLiteDatabase;
                }
            }
            return SQLiteDatabase.openOrCreateDatabase(this.f13329b.getApplicationContext().getDatabasePath(str), (SQLiteDatabase.CursorFactory) null);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public final SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
            SQLiteDatabase sQLiteDatabase;
            if (getDatabasePath(str) != null) {
                try {
                    sQLiteDatabase = SQLiteDatabase.openOrCreateDatabase(getDatabasePath(str), (SQLiteDatabase.CursorFactory) null);
                } catch (Throwable unused) {
                    sQLiteDatabase = null;
                }
                if (sQLiteDatabase != null) {
                    return sQLiteDatabase;
                }
            }
            return SQLiteDatabase.openOrCreateDatabase(this.f13329b.getApplicationContext().getDatabasePath(str), (SQLiteDatabase.CursorFactory) null);
        }
    }

    public C2677s(Context context, String str, AbstractC2673o oVar) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        this.f13327a = oVar;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.f13327a.mo11614a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        AbstractC2673o oVar = this.f13327a;
    }
}
