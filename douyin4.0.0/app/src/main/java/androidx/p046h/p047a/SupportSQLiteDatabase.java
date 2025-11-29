package androidx.p046h.p047a;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import java.io.Closeable;
import java.util.List;
import java.util.Locale;

/* renamed from: androidx.h.a.c */
/* loaded from: classes.dex */
public interface SupportSQLiteDatabase extends Closeable {
    /* renamed from: a */
    int mo37278a(String str, int i, ContentValues contentValues, String str2, Object[] objArr);

    /* renamed from: a */
    int mo37277a(String str, String str2, Object[] objArr);

    /* renamed from: a */
    long mo37279a(String str, int i, ContentValues contentValues) throws SQLException;

    /* renamed from: a */
    Cursor mo37282a(SupportSQLiteQuery fVar);

    @RequiresApi(api = 16)
    /* renamed from: a */
    Cursor mo37281a(SupportSQLiteQuery fVar, CancellationSignal cancellationSignal);

    /* renamed from: a */
    Cursor mo37276a(String str, Object[] objArr);

    /* renamed from: a */
    SupportSQLiteStatement mo37280a(String str);

    /* renamed from: a */
    void mo37286a();

    /* renamed from: a */
    void mo37285a(int i);

    /* renamed from: a */
    void mo37283a(SQLiteTransactionListener sQLiteTransactionListener);

    /* renamed from: a */
    void mo37275a(Locale locale);

    @RequiresApi(api = 16)
    /* renamed from: a */
    void mo37274a(boolean z);

    /* renamed from: a */
    boolean mo37284a(long j);

    /* renamed from: b */
    long mo37271b(long j);

    /* renamed from: b */
    Cursor mo37269b(String str);

    /* renamed from: b */
    void mo37273b();

    /* renamed from: b */
    void mo37270b(SQLiteTransactionListener sQLiteTransactionListener);

    /* renamed from: b */
    void mo37268b(String str, Object[] objArr) throws SQLException;

    /* renamed from: b */
    boolean mo37272b(int i);

    /* renamed from: c */
    void mo37267c();

    /* renamed from: c */
    void mo37266c(int i);

    /* renamed from: c */
    void mo37265c(long j);

    /* renamed from: c */
    void mo37264c(String str) throws SQLException;

    /* renamed from: d */
    void mo37263d();

    /* renamed from: e */
    boolean mo37262e();

    /* renamed from: f */
    boolean mo37261f();

    /* renamed from: g */
    boolean mo37260g();

    /* renamed from: h */
    int mo37259h();

    /* renamed from: i */
    long mo37258i();

    /* renamed from: j */
    long mo37257j();

    /* renamed from: k */
    boolean mo37256k();

    /* renamed from: l */
    boolean mo37255l();

    /* renamed from: m */
    String mo37254m();

    /* renamed from: n */
    boolean mo37253n();

    @RequiresApi(api = 16)
    /* renamed from: o */
    void mo37252o();

    @RequiresApi(api = 16)
    /* renamed from: p */
    boolean mo37251p();

    /* renamed from: q */
    List<Pair<String, String>> mo37250q();

    /* renamed from: r */
    boolean mo37249r();
}
