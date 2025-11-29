package d.e.b.e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.duoduo.dj.App;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DbHelper.java */
/* loaded from: classes.dex */
public class a extends SQLiteOpenHelper {
    static final String A = "DLLength";
    static final String B = "DLPath";
    static final String C = "CachePath";
    static final String D = "DLType";
    static final String E = "DLQuality";
    static final String F = "DLUrl";
    static final String G = "Bitrate";
    static final String H = "TFavoriteVideo";
    static final String I = "PlId";
    static final String J = "Id";
    static final String K = "Uid";
    static final String L = "Name";
    static final String M = "UserId";
    static final String N = "User";
    static final String O = "UserIcon";
    static final String P = "Duration";
    static final String Q = "Size";
    static final String R = "Width";
    static final String S = "Height";
    static final String T = "Aspect";
    static final String U = "Color";
    static final String V = "Hot";
    static final String W = "Download";
    static final String X = "Favorite";
    static final String Y = "Comment";
    static final String Z = "Share";

    /* renamed from: a  reason: collision with root package name */
    private static final String f7796a = "DbHelper";
    static final String a0 = "Path";

    /* renamed from: b  reason: collision with root package name */
    private static final String f7797b = "duoduo_dj.db";
    static final String b0 = "Cover";

    /* renamed from: c  reason: collision with root package name */
    private static final String f7798c = "_id";

    /* renamed from: d  reason: collision with root package name */
    static final String f7799d = "Id";

    /* renamed from: e  reason: collision with root package name */
    static final String f7800e = "Name";

    /* renamed from: f  reason: collision with root package name */
    static final String f7801f = "Artist";

    /* renamed from: g  reason: collision with root package name */
    static final String f7802g = "User";

    /* renamed from: h  reason: collision with root package name */
    static final String f7803h = "UserId";

    /* renamed from: i  reason: collision with root package name */
    static final String f7804i = "UserIcon";

    /* renamed from: j  reason: collision with root package name */
    static final String f7805j = "Duration";

    /* renamed from: k  reason: collision with root package name */
    static final String f7806k = "Size";
    static final String l = "Format";
    static final String m = "Path";
    static final String n = "Cover";
    static final String o = "TPlaylist";
    static final String p = "PlId";
    static final String q = "Uid";
    static final String r = "POrder";
    static final String s = "Pos";
    static final String t = "FilePath";
    static final String u = "AccessTime";
    static final String v = "TConcernList";
    static final String w = "TDownloadDetail";
    static final String x = "TDownload";
    static final String y = "DLStatus";
    static final String z = "DLSize";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public a(int i2) {
        super((Context) App.e(), f7797b, (SQLiteDatabase.CursorFactory) null, i2);
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS TConcernList ( _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, Id INTEGER NOT NULL, Uid INTEGER NOT NULL, Name VARCHAR(100), Artist VARCHAR(50), UserId INTEGER, User VARCHAR(50), UserIcon VARCHAR(256), Format VARCHAR(10), Duration INTEGER, Size INTEGER, Path VARCHAR(20), Cover VARCHAR(256), FilePath VARCHAR(256), Pos INTEGER, POrder INTEGER, Bitrate INTEGER, AccessTime INTEGER );");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idxTCL_Id ON TConcernList(Uid,Id);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idxTCL__id ON TConcernList(Id);");
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS TDownload ( _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, Id INTEGER NOT NULL, Name VARCHAR(100), Artist VARCHAR(50), UserId INTEGER, User VARCHAR(50), UserIcon VARCHAR(256), Format VARCHAR(10), Duration INTEGER, Size INTEGER, Path VARCHAR(20), Cover VARCHAR(256), DLStatus INTEGER, DLLength INTEGER, DLSize INTEGER, DLPath VARCHAR(256), CachePath VARCHAR(256), DLType INTEGER, Bitrate INTEGER, DLQuality INTEGER, DLUrl VARCHAR(256) );");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idxTDL_Id ON TDownload(Id,DLQuality);");
    }

    private void c(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS TFavoriteVideo ( _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, Id INTEGER NOT NULL, Uid INTEGER NOT NULL, PlId INTEGER NOT NULL, UserId INTEGER , Aspect DOUBLE , Color VARCHAR(25), Comment INTEGER, Cover VARCHAR(256), Download INTEGER, Duration INTEGER, Favorite INTEGER, Height INTEGER, Hot INTEGER, Path VARCHAR(256), Share INTEGER, Size INTEGER, UserIcon VARCHAR(256), Name VARCHAR(128), Width INTEGER, User VARCHAR(50) );");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idxTFV__id ON TFavoriteVideo(_id);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idxTFV_Id ON TFavoriteVideo(PlId,Uid,Id);");
    }

    private void d(SQLiteDatabase sQLiteDatabase) {
        b(sQLiteDatabase);
        e(sQLiteDatabase);
        c(sQLiteDatabase);
        a(sQLiteDatabase);
    }

    private void e(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS TPlaylist ( _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, Id INTEGER NOT NULL, PlId INTEGER NOT NULL, Uid INTEGER NOT NULL, Name VARCHAR(100), Artist VARCHAR(50), UserId INTEGER, User VARCHAR(50), UserIcon VARCHAR(256), Format VARCHAR(10), Duration INTEGER, Size INTEGER, Path VARCHAR(20), Cover VARCHAR(256), FilePath VARCHAR(256), Pos INTEGER, POrder INTEGER, Bitrate INTEGER, AccessTime INTEGER );");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idxTPlaylist__id ON TPlaylist(_id);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getReadableDatabase() {
        com.duoduo.util.v0.a.c(f7796a, "读数据库");
        return super.getWritableDatabase();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        com.duoduo.util.v0.a.c(f7796a, "写数据库");
        return super.getWritableDatabase();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        d(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        switch (i2) {
            case 2:
                a(sQLiteDatabase, o, t, "VARCHAR(256)");
            case 3:
                a(sQLiteDatabase, w, "UserId", "INTEGER");
                a(sQLiteDatabase, w, "UserIcon", "VARCHAR(256)");
                a(sQLiteDatabase, w, "Cover", "VARCHAR(256)");
                a(sQLiteDatabase, o, "UserId", "INTEGER");
                a(sQLiteDatabase, o, "UserIcon", "VARCHAR(256)");
                a(sQLiteDatabase, o, "Cover", "VARCHAR(256)");
            case 4:
                a(sQLiteDatabase, o, "Uid", "INTEGER NOT NULL", "0");
            case 5:
                try {
                    b(sQLiteDatabase);
                    sQLiteDatabase.execSQL("INSERT INTO TDownload(Id, Name, Artist, UserId, User, UserIcon, Format, Duration, Size, Path, Cover, DLStatus, DLLength, DLSize, DLPath, CachePath, DLType, Bitrate, DLQuality) SELECT Id, Name, Artist, UserId, User, UserIcon, Format, Duration, Size, Path, Cover, DLStatus, DLLength, DLSize, DLPath, CachePath, DLType, Bitrate, 0 FROM " + w + ";");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            case 6:
                try {
                    c(sQLiteDatabase);
                    break;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    break;
                }
            case 7:
                break;
            default:
                return;
        }
        try {
            a(sQLiteDatabase);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
        if (r0.isClosed() == false) goto L_0x002f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(android.database.sqlite.SQLiteDatabase r5, java.lang.String r6, java.lang.String r7) {
        /*
            r4 = this;
            r0 = 0
            r1 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x0033, Exception -> 0x0035
            r2.<init>()     // Catch: all -> 0x0033, Exception -> 0x0035
            java.lang.String r3 = "SELECT * FROM "
            r2.append(r3)     // Catch: all -> 0x0033, Exception -> 0x0035
            r2.append(r6)     // Catch: all -> 0x0033, Exception -> 0x0035
            java.lang.String r6 = " LIMIT 0"
            r2.append(r6)     // Catch: all -> 0x0033, Exception -> 0x0035
            java.lang.String r6 = r2.toString()     // Catch: all -> 0x0033, Exception -> 0x0035
            android.database.Cursor r0 = r5.rawQuery(r6, r0)     // Catch: all -> 0x0033, Exception -> 0x0035
            if (r0 == 0) goto L_0x0027
            int r5 = r0.getColumnIndex(r7)     // Catch: all -> 0x0033, Exception -> 0x0035
            r6 = -1
            if (r5 == r6) goto L_0x0027
            r5 = 1
            r1 = 1
        L_0x0027:
            if (r0 == 0) goto L_0x0042
            boolean r5 = r0.isClosed()
            if (r5 != 0) goto L_0x0042
        L_0x002f:
            r0.close()
            goto L_0x0042
        L_0x0033:
            r5 = move-exception
            goto L_0x0043
        L_0x0035:
            r5 = move-exception
            r5.printStackTrace()     // Catch: all -> 0x0033
            if (r0 == 0) goto L_0x0042
            boolean r5 = r0.isClosed()
            if (r5 != 0) goto L_0x0042
            goto L_0x002f
        L_0x0042:
            return r1
        L_0x0043:
            if (r0 == 0) goto L_0x004e
            boolean r6 = r0.isClosed()
            if (r6 != 0) goto L_0x004e
            r0.close()
        L_0x004e:
            goto L_0x0050
        L_0x004f:
            throw r5
        L_0x0050:
            goto L_0x004f
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.e.a.a(android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String):boolean");
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        if (!a(sQLiteDatabase, str, str2)) {
            sQLiteDatabase.execSQL("ALTER TABLE " + str + " ADD COLUMN " + str2 + " " + str3);
        }
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4) {
        if (!a(sQLiteDatabase, str, str2)) {
            sQLiteDatabase.execSQL("ALTER TABLE " + str + " ADD COLUMN " + str2 + " " + str3 + " DEFAULT " + str4);
        }
    }
}
