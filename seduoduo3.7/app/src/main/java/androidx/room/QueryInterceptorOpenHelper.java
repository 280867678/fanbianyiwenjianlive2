package androidx.room;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.RoomDatabase;
import androidx.sqlite.p009db.SupportSQLiteDatabase;
import androidx.sqlite.p009db.SupportSQLiteOpenHelper;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class QueryInterceptorOpenHelper implements SupportSQLiteOpenHelper, DelegatingOpenHelper {

    /* renamed from: a */
    public final SupportSQLiteOpenHelper f5617a;

    /* renamed from: b */
    public final RoomDatabase.QueryCallback f5618b;

    /* renamed from: c */
    public final Executor f5619c;

    public QueryInterceptorOpenHelper(@NonNull SupportSQLiteOpenHelper supportSQLiteOpenHelper, @NonNull RoomDatabase.QueryCallback queryCallback, @NonNull Executor executor) {
        this.f5617a = supportSQLiteOpenHelper;
        this.f5618b = queryCallback;
        this.f5619c = executor;
    }

    @Override // androidx.room.DelegatingOpenHelper
    @NonNull
    /* renamed from: a */
    public SupportSQLiteOpenHelper mo36838a() {
        return this.f5617a;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f5617a.close();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    @Nullable
    public String getDatabaseName() {
        return this.f5617a.getDatabaseName();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    public SupportSQLiteDatabase getReadableDatabase() {
        return new QueryInterceptorDatabase(this.f5617a.getReadableDatabase(), this.f5618b, this.f5619c);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    public SupportSQLiteDatabase getWritableDatabase() {
        return new QueryInterceptorDatabase(this.f5617a.getWritableDatabase(), this.f5618b, this.f5619c);
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.f5617a.setWriteAheadLoggingEnabled(z);
    }
}
