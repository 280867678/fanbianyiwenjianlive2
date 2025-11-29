package tencent.p211g1;

import java.io.IOException;
import java.util.Objects;
import tencent.p335k1.SupportSQLiteDatabase;
import tencent.p335k1.SupportSQLiteOpenHelper;

/* renamed from: tencent.g1.a */
/* loaded from: classes.dex */
public final class AutoClosingRoomOpenHelper implements SupportSQLiteOpenHelper, DelegatingOpenHelper {

    /* renamed from: a */
    public final SupportSQLiteOpenHelper f9501a;

    /* renamed from: b */
    public final C2075a f9502b;

    /* compiled from: AutoClosingRoomOpenHelper.java */
    /* renamed from: tencent.g1.a$a */
    /* loaded from: classes.dex */
    public static final class C2075a implements SupportSQLiteDatabase {
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw null;
        }
    }

    @Override // tencent.p211g1.DelegatingOpenHelper
    /* renamed from: b */
    public SupportSQLiteOpenHelper mo8498b() {
        return this.f9501a;
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f9502b.close();
        } catch (IOException e) {
            throw e;
        }
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper
    public String getDatabaseName() {
        return this.f9501a.getDatabaseName();
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper
    public SupportSQLiteDatabase getWritableDatabase() {
        Objects.requireNonNull(this.f9502b);
        throw null;
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.f9501a.setWriteAheadLoggingEnabled(z);
    }
}
