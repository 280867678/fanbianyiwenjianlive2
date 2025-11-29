package tencent.p769y1;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import tencent.p583s1.outline;
import tencent.p707w1.FileReadRecordBean;

/* renamed from: tencent.y1.e */
/* loaded from: classes.dex */
public class FileReadRecordDB extends SQLiteOpenHelper {

    /* renamed from: a */
    public String f26181a = "FileReadRecord";

    /* renamed from: b */
    public String f26182b;

    public FileReadRecordDB(Context context) {
        super(context, "hwTxtReader", (SQLiteDatabase.CursorFactory) null, 1);
        StringBuilder T = outline.m3646T("create table if not exists ");
        outline.m3602s0(T, this.f26181a, " (", "searchId", " integer primary key autoincrement,");
        outline.m3602s0(T, "fileHashName", " varchar(50),", "filePath", " varchar(100), ");
        outline.m3602s0(T, "fileName", " varchar(100),", "paragraphIndex", " integer, ");
        this.f26182b = outline.m3653M(T, "chartIndex", " integer)");
    }

    /* renamed from: Q */
    public FileReadRecordBean m806Q(String str) {
        Cursor s;
        if (TextUtils.isEmpty(str) || !m805b("fileHashName", str).booleanValue() || (s = m803s("fileHashName", str)) == null) {
            return null;
        }
        if (s.getCount() > 0) {
            s.moveToFirst();
            FileReadRecordBean eVar = new FileReadRecordBean();
            eVar.f23173a = s.getString(s.getColumnIndex("fileHashName"));
            eVar.f23174b = s.getInt(s.getColumnIndex("searchId"));
            eVar.f23176d = s.getString(s.getColumnIndex("filePath"));
            eVar.f23175c = s.getString(s.getColumnIndex("fileName"));
            eVar.f23177e = s.getInt(s.getColumnIndex("paragraphIndex"));
            eVar.f23178f = s.getInt(s.getColumnIndex("chartIndex"));
            s.close();
            return eVar;
        }
        s.close();
        return null;
    }

    /* renamed from: b */
    public final Boolean m805b(String str, String str2) {
        Cursor s = m803s(str, str2);
        if (s != null) {
            if (s.getCount() > 0) {
                s.close();
                return Boolean.TRUE;
            }
            s.close();
        }
        return Boolean.FALSE;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* renamed from: q */
    public void m804q() {
        getWritableDatabase().execSQL(this.f26182b);
    }

    /* renamed from: s */
    public final Cursor m803s(String str, String str2) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        StringBuilder T = outline.m3646T("select * from ");
        outline.m3602s0(T, this.f26181a, " where ", str, " = '");
        T.append(str2);
        T.append("'");
        return writableDatabase.rawQuery(T.toString(), null);
    }
}
