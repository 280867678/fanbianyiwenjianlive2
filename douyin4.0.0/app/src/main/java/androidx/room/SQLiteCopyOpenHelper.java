package androidx.room;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.p046h.p047a.SupportSQLiteOpenHelper;
import androidx.room.p059c.CopyLock;
import androidx.room.p059c.DBUtil;
import androidx.room.p059c.FileUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

/* renamed from: androidx.room.p */
/* loaded from: classes.dex */
class SQLiteCopyOpenHelper implements SupportSQLiteOpenHelper {
    @NonNull

    /* renamed from: a */
    private final Context f8314a;
    @Nullable

    /* renamed from: b */
    private final String f8315b;
    @Nullable

    /* renamed from: c */
    private final File f8316c;

    /* renamed from: d */
    private final int f8317d;
    @NonNull

    /* renamed from: e */
    private final SupportSQLiteOpenHelper f8318e;
    @Nullable

    /* renamed from: f */
    private DatabaseConfiguration f8319f;

    /* renamed from: g */
    private boolean f8320g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SQLiteCopyOpenHelper(@NonNull Context context, @Nullable String str, @Nullable File file, int i, @NonNull SupportSQLiteOpenHelper dVar) {
        this.f8314a = context;
        this.f8315b = str;
        this.f8316c = file;
        this.f8317d = i;
        this.f8318e = dVar;
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper
    /* renamed from: a */
    public String mo35864a() {
        return this.f8318e.mo35864a();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper
    @RequiresApi(api = 16)
    /* renamed from: a */
    public void mo35861a(boolean z) {
        this.f8318e.mo35861a(z);
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper
    /* renamed from: b */
    public synchronized SupportSQLiteDatabase mo35860b() {
        if (!this.f8320g) {
            m35858d();
            this.f8320g = true;
        }
        return this.f8318e.mo35860b();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper
    /* renamed from: c */
    public synchronized SupportSQLiteDatabase mo35859c() {
        if (!this.f8320g) {
            m35858d();
            this.f8320g = true;
        }
        return this.f8318e.mo35859c();
    }

    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f8318e.close();
        this.f8320g = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m35863a(@Nullable DatabaseConfiguration aVar) {
        this.f8319f = aVar;
    }

    /* renamed from: d */
    private void m35858d() {
        String a = mo35864a();
        File databasePath = this.f8314a.getDatabasePath(a);
        DatabaseConfiguration aVar = this.f8319f;
        CopyLock aVar2 = new CopyLock(a, this.f8314a.getFilesDir(), aVar == null || aVar.f8138j);
        try {
            aVar2.m35967a();
            if (!databasePath.exists()) {
                try {
                    m35862a(databasePath);
                    aVar2.m35965b();
                    return;
                } catch (IOException e) {
                    throw new RuntimeException("Unable to copy database file.", e);
                }
            } else if (this.f8319f == null) {
                aVar2.m35965b();
                return;
            } else {
                try {
                    int a2 = DBUtil.m35957a(databasePath);
                    if (a2 == this.f8317d) {
                        aVar2.m35965b();
                        return;
                    } else if (this.f8319f.m35975a(a2, this.f8317d)) {
                        aVar2.m35965b();
                        return;
                    } else {
                        if (this.f8314a.deleteDatabase(a)) {
                            try {
                                m35862a(databasePath);
                            } catch (IOException e2) {
                                Log.w("ROOM", "Unable to copy database file.", e2);
                            }
                        } else {
                            Log.w("ROOM", "Failed to delete database file (" + a + ") for a copy destructive migration.");
                        }
                        aVar2.m35965b();
                        return;
                    }
                } catch (IOException e3) {
                    Log.w("ROOM", "Unable to read database version.", e3);
                    aVar2.m35965b();
                    return;
                }
            }
        } catch (Throwable th) {
            aVar2.m35965b();
            throw th;
        }
        aVar2.m35965b();
        throw th;
    }

    /* renamed from: a */
    private void m35862a(File file) throws IOException {
        ReadableByteChannel readableByteChannel;
        if (this.f8315b != null) {
            readableByteChannel = Channels.newChannel(this.f8314a.getAssets().open(this.f8315b));
        } else {
            File file2 = this.f8316c;
            if (file2 != null) {
                readableByteChannel = new FileInputStream(file2).getChannel();
            } else {
                throw new IllegalStateException("copyFromAssetPath and copyFromFile == null!");
            }
        }
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f8314a.getCacheDir());
        createTempFile.deleteOnExit();
        FileUtil.m35956a(readableByteChannel, new FileOutputStream(createTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        } else if (!createTempFile.renameTo(file)) {
            throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
        }
    }
}
