package tencent.p555r4;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;
import tencent.p583s1.outline;

/* renamed from: tencent.r4.j0 */
/* loaded from: classes.dex */
public final class SchemaManager extends SQLiteOpenHelper {

    /* renamed from: c */
    public static final String f18518c;

    /* renamed from: d */
    public static int f18519d = 5;

    /* renamed from: e */
    public static final AbstractC4744a f18520e;

    /* renamed from: f */
    public static final AbstractC4744a f18521f;

    /* renamed from: g */
    public static final AbstractC4744a f18522g;

    /* renamed from: h */
    public static final AbstractC4744a f18523h;

    /* renamed from: i */
    public static final AbstractC4744a f18524i;

    /* renamed from: j */
    public static final List<AbstractC4744a> f18525j;

    /* renamed from: a */
    public final int f18526a;

    /* renamed from: b */
    public boolean f18527b = false;

    /* compiled from: SchemaManager.java */
    /* renamed from: tencent.r4.j0$a */
    /* loaded from: classes.dex */
    public interface AbstractC4744a {
        /* renamed from: a */
        void mo4422a(SQLiteDatabase sQLiteDatabase);
    }

    static {
        StringBuilder T = outline.m3646T("INSERT INTO global_log_event_state VALUES (");
        T.append(System.currentTimeMillis());
        T.append(")");
        f18518c = T.toString();
        C4754t tVar = C4754t.f18546a;
        f18520e = tVar;
        C4751q qVar = C4751q.f18543a;
        f18521f = qVar;
        C4752r rVar = C4752r.f18544a;
        f18522g = rVar;
        C4753s sVar = C4753s.f18545a;
        f18523h = sVar;
        C4755u uVar = C4755u.f18547a;
        f18524i = uVar;
        f18525j = Arrays.asList(tVar, qVar, rVar, sVar, uVar);
    }

    public SchemaManager(Context context, String str, int i) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        this.f18526a = i;
    }

    /* renamed from: b */
    public final void m4423b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        List<AbstractC4744a> list = f18525j;
        if (i2 <= list.size()) {
            while (i < i2) {
                f18525j.get(i).mo4422a(sQLiteDatabase);
                i++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i + " to " + i2 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f18527b = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        int i = this.f18526a;
        if (!this.f18527b) {
            onConfigure(sQLiteDatabase);
        }
        m4423b(sQLiteDatabase, 0, i);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        if (!this.f18527b) {
            onConfigure(sQLiteDatabase);
        }
        m4423b(sQLiteDatabase, 0, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (!this.f18527b) {
            onConfigure(sQLiteDatabase);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (!this.f18527b) {
            onConfigure(sQLiteDatabase);
        }
        m4423b(sQLiteDatabase, i, i2);
    }
}
