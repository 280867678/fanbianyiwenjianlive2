package androidx.room;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.util.CopyLock;
import androidx.room.util.DBUtil;
import androidx.room.util.FileUtil;
import androidx.sqlite.p009db.SupportSQLiteDatabase;
import androidx.sqlite.p009db.SupportSQLiteOpenHelper;
import androidx.sqlite.p009db.framework.FrameworkSQLiteOpenHelperFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public class SQLiteCopyOpenHelper implements SupportSQLiteOpenHelper, DelegatingOpenHelper {
    @NonNull

    /* renamed from: a */
    public final Context f5710a;
    @Nullable

    /* renamed from: b */
    public final String f5711b;
    @Nullable

    /* renamed from: c */
    public final File f5712c;
    @Nullable

    /* renamed from: d */
    public final Callable<InputStream> f5713d;

    /* renamed from: e */
    public final int f5714e;
    @NonNull

    /* renamed from: f */
    public final SupportSQLiteOpenHelper f5715f;
    @Nullable

    /* renamed from: g */
    public DatabaseConfiguration f5716g;

    /* renamed from: h */
    public boolean f5717h;

    public SQLiteCopyOpenHelper(@NonNull Context context, @Nullable String str, @Nullable File file, @Nullable Callable<InputStream> callable, int i, @NonNull SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        this.f5710a = context;
        this.f5711b = str;
        this.f5712c = file;
        this.f5713d = callable;
        this.f5714e = i;
        this.f5715f = supportSQLiteOpenHelper;
    }

    @Override // androidx.room.DelegatingOpenHelper
    @NonNull
    /* renamed from: a */
    public SupportSQLiteOpenHelper mo36838a() {
        return this.f5715f;
    }

    /* renamed from: b */
    public final void m36833b(File file, boolean z) {
        SupportSQLiteDatabase supportSQLiteDatabase;
        DatabaseConfiguration databaseConfiguration = this.f5716g;
        if (databaseConfiguration != null && databaseConfiguration.f5546f != null) {
            SupportSQLiteOpenHelper a = m36836a(file);
            try {
                if (z) {
                    supportSQLiteDatabase = a.getWritableDatabase();
                } else {
                    supportSQLiteDatabase = a.getReadableDatabase();
                }
                this.f5716g.f5546f.m36856a(supportSQLiteDatabase);
            } finally {
                a.close();
            }
        }
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f5715f.close();
        this.f5717h = false;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    public String getDatabaseName() {
        return this.f5715f.getDatabaseName();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    public synchronized SupportSQLiteDatabase getReadableDatabase() {
        if (!this.f5717h) {
            m36834a(false);
            this.f5717h = true;
        }
        return this.f5715f.getReadableDatabase();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    public synchronized SupportSQLiteDatabase getWritableDatabase() {
        if (!this.f5717h) {
            m36834a(true);
            this.f5717h = true;
        }
        return this.f5715f.getWritableDatabase();
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.f5715f.setWriteAheadLoggingEnabled(z);
    }

    /* renamed from: a */
    public void m36837a(@Nullable DatabaseConfiguration databaseConfiguration) {
        this.f5716g = databaseConfiguration;
    }

    /* renamed from: a */
    public final void m36834a(boolean z) {
        String databaseName = getDatabaseName();
        File databasePath = this.f5710a.getDatabasePath(databaseName);
        DatabaseConfiguration databaseConfiguration = this.f5716g;
        CopyLock copyLock = new CopyLock(databaseName, this.f5710a.getFilesDir(), databaseConfiguration == null || databaseConfiguration.f5552l);
        try {
            copyLock.m36829a();
            if (!databasePath.exists()) {
                try {
                    m36835a(databasePath, z);
                    copyLock.m36827b();
                    return;
                } catch (IOException e) {
                    throw new RuntimeException("Unable to copy database file.", e);
                }
            } else if (this.f5716g == null) {
                copyLock.m36827b();
                return;
            } else {
                try {
                    int a = DBUtil.m36819a(databasePath);
                    if (a == this.f5714e) {
                        copyLock.m36827b();
                        return;
                    } else if (this.f5716g.m36932a(a, this.f5714e)) {
                        copyLock.m36827b();
                        return;
                    } else {
                        if (this.f5710a.deleteDatabase(databaseName)) {
                            try {
                                m36835a(databasePath, z);
                            } catch (IOException e2) {
                                Log.w("ROOM", "Unable to copy database file.", e2);
                            }
                        } else {
                            Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                        }
                        copyLock.m36827b();
                        return;
                    }
                } catch (IOException e3) {
                    Log.w("ROOM", "Unable to read database version.", e3);
                    copyLock.m36827b();
                    return;
                }
            }
        } catch (Throwable th) {
            copyLock.m36827b();
            throw th;
        }
        copyLock.m36827b();
        throw th;
    }

    /* renamed from: a */
    public final void m36835a(File file, boolean z) throws IOException {
        ReadableByteChannel readableByteChannel;
        if (this.f5711b != null) {
            readableByteChannel = Channels.newChannel(this.f5710a.getAssets().open(this.f5711b));
        } else {
            File file2 = this.f5712c;
            if (file2 != null) {
                readableByteChannel = new FileInputStream(file2).getChannel();
            } else {
                Callable<InputStream> callable = this.f5713d;
                if (callable != null) {
                    try {
                        readableByteChannel = Channels.newChannel(callable.call());
                    } catch (Exception e) {
                        throw new IOException("inputStreamCallable exception on call", e);
                    }
                } else {
                    throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
                }
            }
        }
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f5710a.getCacheDir());
        createTempFile.deleteOnExit();
        FileUtil.m36818a(readableByteChannel, new FileOutputStream(createTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
            m36833b(createTempFile, z);
            if (!createTempFile.renameTo(file)) {
                throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
            }
            return;
        }
        throw new IOException("Failed to create directories for " + file.getAbsolutePath());
    }

    /* renamed from: a */
    public final SupportSQLiteOpenHelper m36836a(File file) {
        try {
            return new FrameworkSQLiteOpenHelperFactory().mo36733a(SupportSQLiteOpenHelper.Configuration.m36757a(this.f5710a).m36754a(file.getName()).m36755a(new SupportSQLiteOpenHelper.Callback(DBUtil.m36819a(file)) { // from class: androidx.room.SQLiteCopyOpenHelper.1
                @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper.Callback
                /* renamed from: b */
                public void mo36760b(@NonNull SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2) {
                }

                @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper.Callback
                /* renamed from: c */
                public void mo36759c(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
                }
            }).m36756a());
        } catch (IOException e) {
            throw new RuntimeException("Malformed database file, unable to read version.", e);
        }
    }
}
