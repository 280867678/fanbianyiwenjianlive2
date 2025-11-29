package tencent.p211g1;

import android.content.Context;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p273i1.CopyLock;
import tencent.p273i1.DBUtil;
import tencent.p335k1.SupportSQLiteDatabase;
import tencent.p335k1.SupportSQLiteOpenHelper;
import tencent.p583s1.outline;

/* renamed from: tencent.g1.l */
/* loaded from: classes.dex */
public class SQLiteCopyOpenHelper implements SupportSQLiteOpenHelper, DelegatingOpenHelper {

    /* renamed from: a */
    public final Context f9570a;

    /* renamed from: b */
    public final String f9571b;

    /* renamed from: c */
    public final File f9572c;

    /* renamed from: d */
    public final Callable<InputStream> f9573d;

    /* renamed from: e */
    public final int f9574e;

    /* renamed from: f */
    public final SupportSQLiteOpenHelper f9575f;

    /* renamed from: g */
    public DatabaseConfiguration f9576g;

    /* renamed from: h */
    public boolean f9577h;

    public SQLiteCopyOpenHelper(Context context, String str, File file, Callable<InputStream> callable, int i, SupportSQLiteOpenHelper cVar) {
        this.f9570a = context;
        this.f9571b = str;
        this.f9572c = file;
        this.f9573d = callable;
        this.f9574e = i;
        this.f9575f = cVar;
    }

    @Override // tencent.p211g1.DelegatingOpenHelper
    /* renamed from: b */
    public SupportSQLiteOpenHelper mo8498b() {
        return this.f9575f;
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f9575f.close();
        this.f9577h = false;
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper
    public String getDatabaseName() {
        return this.f9575f.getDatabaseName();
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper
    public synchronized SupportSQLiteDatabase getWritableDatabase() {
        if (!this.f9577h) {
            m8496s(true);
            this.f9577h = true;
        }
        return this.f9575f.getWritableDatabase();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: q */
    public final void m8497q(File file, boolean z) {
        ReadableByteChannel readableByteChannel;
        if (this.f9571b != null) {
            readableByteChannel = Channels.newChannel(this.f9570a.getAssets().open(this.f9571b));
        } else if (this.f9572c != null) {
            readableByteChannel = new FileInputStream(this.f9572c).getChannel();
        } else {
            Callable<InputStream> callable = this.f9573d;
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
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f9570a.getCacheDir());
        createTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(createTempFile).getChannel();
        try {
            channel.transferFrom(readableByteChannel, 0L, RecyclerView.FOREVER_NS);
            channel.force(false);
            readableByteChannel.close();
            channel.close();
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                StringBuilder T = outline.m3646T("Failed to create directories for ");
                T.append(file.getAbsolutePath());
                throw new IOException(T.toString());
            } else if (!createTempFile.renameTo(file)) {
                StringBuilder T2 = outline.m3646T("Failed to move intermediate file (");
                T2.append(createTempFile.getAbsolutePath());
                T2.append(") to destination (");
                T2.append(file.getAbsolutePath());
                T2.append(").");
                throw new IOException(T2.toString());
            }
        } catch (Throwable th) {
            readableByteChannel.close();
            channel.close();
            throw th;
        }
    }

    /* renamed from: s */
    public final void m8496s(boolean z) {
        boolean z2;
        String databaseName = getDatabaseName();
        File databasePath = this.f9570a.getDatabasePath(databaseName);
        DatabaseConfiguration bVar = this.f9576g;
        if (bVar != null) {
            Objects.requireNonNull(bVar);
            z2 = false;
        } else {
            z2 = true;
        }
        CopyLock aVar = new CopyLock(databaseName, this.f9570a.getFilesDir(), z2);
        try {
            aVar.f10468b.lock();
            if (aVar.f10469c) {
                try {
                    FileChannel channel = new FileOutputStream(aVar.f10467a).getChannel();
                    aVar.f10470d = channel;
                    channel.lock();
                } catch (IOException e) {
                    throw new IllegalStateException("Unable to grab copy lock.", e);
                }
            }
            if (!databasePath.exists()) {
                try {
                    m8497q(databasePath, z);
                    aVar.m8215a();
                    return;
                } catch (IOException e2) {
                    throw new RuntimeException("Unable to copy database file.", e2);
                }
            } else if (this.f9576g == null) {
                aVar.m8215a();
                return;
            } else {
                try {
                    int b = DBUtil.m8213b(databasePath);
                    int i = this.f9574e;
                    if (b == i) {
                        aVar.m8215a();
                        return;
                    } else if (this.f9576g.m8518a(b, i)) {
                        aVar.m8215a();
                        return;
                    } else {
                        if (this.f9570a.deleteDatabase(databaseName)) {
                            try {
                                m8497q(databasePath, z);
                            } catch (IOException e3) {
                                Log.w("ROOM", "Unable to copy database file.", e3);
                            }
                        } else {
                            Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                        }
                        aVar.m8215a();
                        return;
                    }
                } catch (IOException e4) {
                    Log.w("ROOM", "Unable to read database version.", e4);
                    aVar.m8215a();
                    return;
                }
            }
        } catch (Throwable th) {
            aVar.m8215a();
            throw th;
        }
        aVar.m8215a();
        throw th;
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.f9575f.setWriteAheadLoggingEnabled(z);
    }
}
