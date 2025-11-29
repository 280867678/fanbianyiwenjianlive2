package androidx.room;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.SQLException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.util.Function;
import androidx.room.AutoClosingRoomOpenHelper;
import androidx.room.util.SneakyThrow;
import androidx.sqlite.p009db.SupportSQLiteDatabase;
import androidx.sqlite.p009db.SupportSQLiteOpenHelper;
import androidx.sqlite.p009db.SupportSQLiteQuery;
import androidx.sqlite.p009db.SupportSQLiteStatement;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p001a.p002a.C0002c;
import p001a.p002a.C0003d;
import p001a.p002a.C0006g;
import p001a.p002a.C0016q;
import p001a.p002a.C0017r;
import p001a.p002a.lambda;

/* loaded from: classes.dex */
public final class AutoClosingRoomOpenHelper implements SupportSQLiteOpenHelper, DelegatingOpenHelper {
    @NonNull

    /* renamed from: a */
    public final SupportSQLiteOpenHelper f5530a;
    @NonNull

    /* renamed from: b */
    public final AutoClosingSupportSQLiteDatabase f5531b;
    @NonNull

    /* renamed from: c */
    public final AutoCloser f5532c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class AutoClosingSupportSQLiteDatabase implements SupportSQLiteDatabase {
        @NonNull

        /* renamed from: a */
        public final AutoCloser f5533a;

        public AutoClosingSupportSQLiteDatabase(@NonNull AutoCloser autoCloser) {
            this.f5533a = autoCloser;
        }

        /* renamed from: b */
        public static /* synthetic */ Object m36937b(SupportSQLiteDatabase supportSQLiteDatabase) {
            return null;
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        /* renamed from: F */
        public String mo36751F() {
            return (String) this.f5533a.m36948a(C0017r.f24a);
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        /* renamed from: I */
        public void mo36750I() {
            try {
                this.f5533a.m36943d().mo36750I();
            } catch (Throwable th) {
                this.f5533a.m36945b();
                throw th;
            }
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        /* renamed from: J */
        public List<Pair<String, String>> mo36749J() {
            return (List) this.f5533a.m36948a(C0006g.f7a);
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        /* renamed from: K */
        public void mo36748K() {
            SupportSQLiteDatabase c = this.f5533a.m36944c();
            if (c != null) {
                c.mo36748K();
                return;
            }
            throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        /* renamed from: L */
        public void mo36747L() {
            try {
                this.f5533a.m36943d().mo36747L();
            } catch (Throwable th) {
                this.f5533a.m36945b();
                throw th;
            }
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        /* renamed from: M */
        public void mo36746M() {
            if (this.f5533a.m36944c() != null) {
                try {
                    this.f5533a.m36944c().mo36746M();
                } finally {
                    this.f5533a.m36945b();
                }
            } else {
                throw new IllegalStateException("End transaction called but delegateDb is null");
            }
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        /* renamed from: N */
        public boolean mo36745N() {
            if (this.f5533a.m36944c() == null) {
                return false;
            }
            return ((Boolean) this.f5533a.m36948a(C0016q.f23a)).booleanValue();
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        @SuppressLint({"UnsafeNewApiCall"})
        /* renamed from: O */
        public boolean mo36744O() {
            return ((Boolean) this.f5533a.m36948a(C0002c.f2a)).booleanValue();
        }

        /* renamed from: a */
        public void m36940a() {
            this.f5533a.m36948a(C0003d.f3a);
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        /* renamed from: c */
        public void mo36740c(final String str) throws SQLException {
            this.f5533a.m36948a(new Function() { // from class: a.a.e
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return ((SupportSQLiteDatabase) obj).mo36740c(str);
                }
            });
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f5533a.m36949a();
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        /* renamed from: d */
        public SupportSQLiteStatement mo36739d(String str) {
            return new AutoClosingSupportSqliteStatement(str, this.f5533a);
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        public boolean isOpen() {
            SupportSQLiteDatabase c = this.f5533a.m36944c();
            if (c == null) {
                return false;
            }
            return c.isOpen();
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        public Cursor query(String str) {
            try {
                return new KeepAliveCursor(this.f5533a.m36943d().query(str), this.f5533a);
            } catch (Throwable th) {
                this.f5533a.m36945b();
                throw th;
            }
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        /* renamed from: a */
        public Cursor mo36742a(SupportSQLiteQuery supportSQLiteQuery) {
            try {
                return new KeepAliveCursor(this.f5533a.m36943d().mo36742a(supportSQLiteQuery), this.f5533a);
            } catch (Throwable th) {
                this.f5533a.m36945b();
                throw th;
            }
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteDatabase
        /* renamed from: a */
        public Cursor mo36741a(SupportSQLiteQuery supportSQLiteQuery, CancellationSignal cancellationSignal) {
            try {
                return new KeepAliveCursor(this.f5533a.m36943d().mo36741a(supportSQLiteQuery, cancellationSignal), this.f5533a);
            } catch (Throwable th) {
                this.f5533a.m36945b();
                throw th;
            }
        }

        /* renamed from: a */
        public static /* synthetic */ Boolean m36939a(SupportSQLiteDatabase supportSQLiteDatabase) {
            if (Build.VERSION.SDK_INT >= 16) {
                return Boolean.valueOf(supportSQLiteDatabase.mo36744O());
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class AutoClosingSupportSqliteStatement implements SupportSQLiteStatement {

        /* renamed from: a */
        public final String f5534a;

        /* renamed from: b */
        public final ArrayList<Object> f5535b = new ArrayList<>();

        /* renamed from: c */
        public final AutoCloser f5536c;

        public AutoClosingSupportSqliteStatement(String str, AutoCloser autoCloser) {
            this.f5534a = str;
            this.f5536c = autoCloser;
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteStatement
        /* renamed from: G */
        public int mo36727G() {
            return ((Integer) m36935a(lambda.f0a)).intValue();
        }

        /* renamed from: a */
        public final <T> T m36935a(final Function<SupportSQLiteStatement, T> function) {
            return (T) this.f5536c.m36948a(new Function() { // from class: a.a.f
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSqliteStatement.this.m36934a(function, (SupportSQLiteDatabase) obj);
                }
            });
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteProgram
        /* renamed from: d */
        public void mo36728d(int i) {
            m36936a(i, (Object) null);
        }

        /* renamed from: a */
        public /* synthetic */ Object m36934a(Function function, SupportSQLiteDatabase supportSQLiteDatabase) {
            SupportSQLiteStatement d = supportSQLiteDatabase.mo36739d(this.f5534a);
            m36933a(d);
            return function.apply(d);
        }

        /* renamed from: a */
        public final void m36933a(SupportSQLiteStatement supportSQLiteStatement) {
            int i = 0;
            while (i < this.f5535b.size()) {
                int i2 = i + 1;
                Object obj = this.f5535b.get(i);
                if (obj == null) {
                    supportSQLiteStatement.mo36728d(i2);
                } else if (obj instanceof Long) {
                    supportSQLiteStatement.mo36731a(i2, ((Long) obj).longValue());
                } else if (obj instanceof Double) {
                    supportSQLiteStatement.mo36732a(i2, ((Double) obj).doubleValue());
                } else if (obj instanceof String) {
                    supportSQLiteStatement.mo36730a(i2, (String) obj);
                } else if (obj instanceof byte[]) {
                    supportSQLiteStatement.mo36729a(i2, (byte[]) obj);
                }
                i = i2;
            }
        }

        /* renamed from: a */
        public final void m36936a(int i, Object obj) {
            int i2 = i - 1;
            if (i2 >= this.f5535b.size()) {
                for (int size = this.f5535b.size(); size <= i2; size++) {
                    this.f5535b.add(null);
                }
            }
            this.f5535b.set(i2, obj);
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteProgram
        /* renamed from: a */
        public void mo36731a(int i, long j) {
            m36936a(i, Long.valueOf(j));
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteProgram
        /* renamed from: a */
        public void mo36732a(int i, double d) {
            m36936a(i, Double.valueOf(d));
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteProgram
        /* renamed from: a */
        public void mo36730a(int i, String str) {
            m36936a(i, (Object) str);
        }

        @Override // androidx.sqlite.p009db.SupportSQLiteProgram
        /* renamed from: a */
        public void mo36729a(int i, byte[] bArr) {
            m36936a(i, (Object) bArr);
        }
    }

    /* loaded from: classes.dex */
    private static final class KeepAliveCursor implements Cursor {

        /* renamed from: a */
        public final Cursor f5537a;

        /* renamed from: b */
        public final AutoCloser f5538b;

        public KeepAliveCursor(Cursor cursor, AutoCloser autoCloser) {
            this.f5537a = cursor;
            this.f5538b = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f5537a.close();
            this.f5538b.m36945b();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
            this.f5537a.copyStringToBuffer(i, charArrayBuffer);
        }

        @Override // android.database.Cursor
        @Deprecated
        public void deactivate() {
            this.f5537a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i) {
            return this.f5537a.getBlob(i);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.f5537a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.f5537a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) throws IllegalArgumentException {
            return this.f5537a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i) {
            return this.f5537a.getColumnName(i);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.f5537a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.f5537a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i) {
            return this.f5537a.getDouble(i);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.f5537a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i) {
            return this.f5537a.getFloat(i);
        }

        @Override // android.database.Cursor
        public int getInt(int i) {
            return this.f5537a.getInt(i);
        }

        @Override // android.database.Cursor
        public long getLong(int i) {
            return this.f5537a.getLong(i);
        }

        @Override // android.database.Cursor
        @SuppressLint({"UnsafeNewApiCall"})
        public Uri getNotificationUri() {
            return this.f5537a.getNotificationUri();
        }

        @Override // android.database.Cursor
        @Nullable
        @SuppressLint({"UnsafeNewApiCall"})
        public List<Uri> getNotificationUris() {
            return this.f5537a.getNotificationUris();
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.f5537a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i) {
            return this.f5537a.getShort(i);
        }

        @Override // android.database.Cursor
        public String getString(int i) {
            return this.f5537a.getString(i);
        }

        @Override // android.database.Cursor
        public int getType(int i) {
            return this.f5537a.getType(i);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.f5537a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.f5537a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.f5537a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.f5537a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.f5537a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.f5537a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i) {
            return this.f5537a.isNull(i);
        }

        @Override // android.database.Cursor
        public boolean move(int i) {
            return this.f5537a.move(i);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.f5537a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.f5537a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.f5537a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i) {
            return this.f5537a.moveToPosition(i);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.f5537a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.f5537a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f5537a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        @Deprecated
        public boolean requery() {
            return this.f5537a.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.f5537a.respond(bundle);
        }

        @Override // android.database.Cursor
        @SuppressLint({"UnsafeNewApiCall"})
        public void setExtras(Bundle bundle) {
            this.f5537a.setExtras(bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f5537a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        @SuppressLint({"UnsafeNewApiCall"})
        public void setNotificationUris(@NonNull ContentResolver contentResolver, @NonNull List<Uri> list) {
            this.f5537a.setNotificationUris(contentResolver, list);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f5537a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f5537a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public AutoClosingRoomOpenHelper(@NonNull SupportSQLiteOpenHelper supportSQLiteOpenHelper, @NonNull AutoCloser autoCloser) {
        this.f5530a = supportSQLiteOpenHelper;
        this.f5532c = autoCloser;
        autoCloser.m36947a(this.f5530a);
        this.f5531b = new AutoClosingSupportSQLiteDatabase(this.f5532c);
    }

    @Override // androidx.room.DelegatingOpenHelper
    @NonNull
    /* renamed from: a */
    public SupportSQLiteOpenHelper mo36838a() {
        return this.f5530a;
    }

    @NonNull
    /* renamed from: b */
    public AutoCloser m36941b() {
        return this.f5532c;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f5531b.close();
        } catch (IOException e) {
            SneakyThrow.m36817a((Exception) e);
            throw null;
        }
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    @Nullable
    public String getDatabaseName() {
        return this.f5530a.getDatabaseName();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    @NonNull
    public SupportSQLiteDatabase getReadableDatabase() {
        this.f5531b.m36940a();
        return this.f5531b;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    @NonNull
    public SupportSQLiteDatabase getWritableDatabase() {
        this.f5531b.m36940a();
        return this.f5531b;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.f5530a.setWriteAheadLoggingEnabled(z);
    }
}
