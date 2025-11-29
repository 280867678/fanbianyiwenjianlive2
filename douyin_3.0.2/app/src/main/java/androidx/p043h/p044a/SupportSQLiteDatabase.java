package androidx.p043h.p044a;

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
    int mo33602a(String str, int i, ContentValues contentValues, String str2, Object[] objArr);

    /* renamed from: a */
    int mo33601a(String str, String str2, Object[] objArr);

    /* renamed from: a */
    long mo33603a(String str, int i, ContentValues contentValues) throws SQLException;

    /* renamed from: a */
    Cursor mo33606a(SupportSQLiteQuery fVar);

    @RequiresApi(api = 16)
    /* renamed from: a */
    Cursor mo33605a(SupportSQLiteQuery fVar, CancellationSignal cancellationSignal);

    /* renamed from: a */
    Cursor mo33600a(String str, Object[] objArr);

    /* renamed from: a */
    SupportSQLiteStatement mo33604a(String str);

    /* renamed from: a */
    void mo33610a();

    /* renamed from: a */
    void mo33609a(int i);

    /* renamed from: a */
    void mo33607a(SQLiteTransactionListener sQLiteTransactionListener);

    /* renamed from: a */
    void mo33599a(Locale locale);

    @RequiresApi(api = 16)
    /* renamed from: a */
    void mo33598a(boolean z);

    /* renamed from: a */
    boolean mo33608a(long j);

    /* renamed from: b */
    long mo33595b(long j);

    /* renamed from: b */
    Cursor mo33593b(String str);

    /* renamed from: b */
    void mo33597b();

    /* renamed from: b */
    void mo33594b(SQLiteTransactionListener sQLiteTransactionListener);

    /* renamed from: b */
    void mo33592b(String str, Object[] objArr) throws SQLException;

    /* renamed from: b */
    boolean mo33596b(int i);

    /* renamed from: c */
    void mo33591c();

    /* renamed from: c */
    void mo33590c(int i);

    /* renamed from: c */
    void mo33589c(long j);

    /* renamed from: c */
    void mo33588c(String str) throws SQLException;

    /* renamed from: d */
    void mo33587d();

    /* renamed from: e */
    boolean mo33586e();

    /* renamed from: f */
    boolean mo33585f();

    /* renamed from: g */
    boolean mo33584g();

    /* renamed from: h */
    int mo33583h();

    /* renamed from: i */
    long mo33582i();

    /* renamed from: j */
    long mo33581j();

    /* renamed from: k */
    boolean mo33580k();

    /* renamed from: l */
    boolean mo33579l();

    /* renamed from: m */
    String mo33578m();

    /* renamed from: n */
    boolean mo33577n();

    @RequiresApi(api = 16)
    /* renamed from: o */
    void mo33576o();

    @RequiresApi(api = 16)
    /* renamed from: p */
    boolean mo33575p();

    /* renamed from: q */
    List<Pair<String, String>> mo33574q();

    /* renamed from: r */
    boolean mo33573r();
}
