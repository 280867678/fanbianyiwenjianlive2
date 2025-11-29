package androidx.room;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import b.k.a.c;
import b.k.a.d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SQLiteCopyOpenHelper.java */
/* loaded from: classes.dex */
public class w1 implements d, c1 {
    @NonNull
    private final Context o0;
    @Nullable
    private final String p0;
    @Nullable
    private final File q0;
    @Nullable
    private final Callable<InputStream> r0;
    private final int s0;
    @NonNull
    private final d t0;
    @Nullable
    private b1 u0;
    private boolean v0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SQLiteCopyOpenHelper.java */
    /* loaded from: classes.dex */
    public class a extends d.a {
        a(int i) {
            super(i);
        }

        @Override // b.k.a.d.a
        public void b(@NonNull c cVar, int i, int i2) {
        }

        @Override // b.k.a.d.a
        public void c(@NonNull c cVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w1(@NonNull Context context, @Nullable String str, @Nullable File file, @Nullable Callable<InputStream> callable, int i, @NonNull d dVar) {
        this.o0 = context;
        this.p0 = str;
        this.q0 = file;
        this.r0 = callable;
        this.s0 = i;
        this.t0 = dVar;
    }

    private void b(boolean z) {
        String B = B();
        File databasePath = this.o0.getDatabasePath(B);
        b1 b1Var = this.u0;
        androidx.room.c2.a aVar = new androidx.room.c2.a(B, this.o0.getFilesDir(), b1Var == null || b1Var.l);
        try {
            aVar.a();
            if (!databasePath.exists()) {
                try {
                    a(databasePath, z);
                    aVar.b();
                    return;
                } catch (IOException e) {
                    throw new RuntimeException("Unable to copy database file.", e);
                }
            } else if (this.u0 == null) {
                aVar.b();
                return;
            } else {
                try {
                    int a2 = androidx.room.c2.c.a(databasePath);
                    if (a2 == this.s0) {
                        aVar.b();
                        return;
                    } else if (this.u0.a(a2, this.s0)) {
                        aVar.b();
                        return;
                    } else {
                        if (this.o0.deleteDatabase(B)) {
                            try {
                                a(databasePath, z);
                            } catch (IOException e2) {
                                Log.w("ROOM", "Unable to copy database file.", e2);
                            }
                        } else {
                            Log.w("ROOM", "Failed to delete database file (" + B + ") for a copy destructive migration.");
                        }
                        aVar.b();
                        return;
                    }
                } catch (IOException e3) {
                    Log.w("ROOM", "Unable to read database version.", e3);
                    aVar.b();
                    return;
                }
            }
        } catch (Throwable th) {
            aVar.b();
            throw th;
        }
        aVar.b();
        throw th;
    }

    @Override // b.k.a.d
    public synchronized c A() {
        if (!this.v0) {
            b(true);
            this.v0 = true;
        }
        return this.t0.A();
    }

    @Override // b.k.a.d
    public String B() {
        return this.t0.B();
    }

    @Override // b.k.a.d
    @RequiresApi(api = 16)
    public void a(boolean z) {
        this.t0.a(z);
    }

    @Override // b.k.a.d, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.t0.close();
        this.v0 = false;
    }

    @Override // androidx.room.c1
    @NonNull
    public d getDelegate() {
        return this.t0;
    }

    @Override // b.k.a.d
    public synchronized c z() {
        if (!this.v0) {
            b(false);
            this.v0 = true;
        }
        return this.t0.z();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@Nullable b1 b1Var) {
        this.u0 = b1Var;
    }

    private void a(File file, boolean z) throws IOException {
        ReadableByteChannel readableByteChannel;
        if (this.p0 != null) {
            readableByteChannel = Channels.newChannel(this.o0.getAssets().open(this.p0));
        } else {
            File file2 = this.q0;
            if (file2 != null) {
                readableByteChannel = new FileInputStream(file2).getChannel();
            } else {
                Callable<InputStream> callable = this.r0;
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
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.o0.getCacheDir());
        createTempFile.deleteOnExit();
        androidx.room.c2.d.a(readableByteChannel, new FileOutputStream(createTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
            b(createTempFile, z);
            if (!createTempFile.renameTo(file)) {
                throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
            }
            return;
        }
        throw new IOException("Failed to create directories for " + file.getAbsolutePath());
    }

    private void b(File file, boolean z) {
        c cVar;
        b1 b1Var = this.u0;
        if (b1Var != null && b1Var.f != null) {
            d a2 = a(file);
            try {
                if (z) {
                    cVar = a2.A();
                } else {
                    cVar = a2.z();
                }
                this.u0.f.a(cVar);
            } finally {
                a2.close();
            }
        }
    }

    private d a(File file) {
        try {
            return new b.k.a.i.c().a(d.b.a(this.o0).a(file.getName()).a(new a(androidx.room.c2.c.a(file))).a());
        } catch (IOException e) {
            throw new RuntimeException("Malformed database file, unable to read version.", e);
        }
    }
}
