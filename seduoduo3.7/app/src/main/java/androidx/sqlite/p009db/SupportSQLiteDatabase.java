package androidx.sqlite.p009db;

import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.Closeable;
import java.util.List;

/* renamed from: androidx.sqlite.db.SupportSQLiteDatabase */
/* loaded from: classes.dex */
public interface SupportSQLiteDatabase extends Closeable {
    /* renamed from: F */
    String mo36751F();

    /* renamed from: I */
    void mo36750I();

    /* renamed from: J */
    List<Pair<String, String>> mo36749J();

    /* renamed from: K */
    void mo36748K();

    /* renamed from: L */
    void mo36747L();

    /* renamed from: M */
    void mo36746M();

    /* renamed from: N */
    boolean mo36745N();

    /* renamed from: O */
    boolean mo36744O();

    /* renamed from: a */
    Cursor mo36742a(SupportSQLiteQuery supportSQLiteQuery);

    /* renamed from: a */
    Cursor mo36741a(SupportSQLiteQuery supportSQLiteQuery, CancellationSignal cancellationSignal);

    /* renamed from: c */
    void mo36740c(String str) throws SQLException;

    /* renamed from: d */
    SupportSQLiteStatement mo36739d(String str);

    boolean isOpen();

    Cursor query(String str);
}
