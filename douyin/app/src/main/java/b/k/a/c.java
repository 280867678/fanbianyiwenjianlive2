package b.k.a;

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

/* compiled from: SupportSQLiteDatabase.java */
/* loaded from: classes.dex */
public interface c extends Closeable {
    void C();

    List<Pair<String, String>> D();

    @RequiresApi(api = 16)
    void E();

    boolean F();

    long G();

    boolean H();

    void I();

    long J();

    void K();

    boolean L();

    boolean M();

    void N();

    boolean O();

    @RequiresApi(api = 16)
    boolean P();

    int a(String str, int i, ContentValues contentValues, String str2, Object[] objArr);

    int a(String str, String str2, Object[] objArr);

    long a(String str, int i, ContentValues contentValues) throws SQLException;

    Cursor a(f fVar);

    @RequiresApi(api = 16)
    Cursor a(f fVar, CancellationSignal cancellationSignal);

    Cursor a(String str, Object[] objArr);

    void a(SQLiteTransactionListener sQLiteTransactionListener);

    void a(Locale locale);

    void b(SQLiteTransactionListener sQLiteTransactionListener);

    void b(String str) throws SQLException;

    void b(String str, Object[] objArr) throws SQLException;

    @RequiresApi(api = 16)
    void b(boolean z);

    h c(String str);

    Cursor d(String str);

    void e(int i);

    boolean f(int i);

    void g(int i);

    int getVersion();

    boolean isOpen();

    boolean isReadOnly();

    boolean j(long j);

    long k(long j);

    void l(long j);

    String t();
}
