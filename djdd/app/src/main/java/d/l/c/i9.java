package d.l.c;

import android.content.Context;
import d.l.a.a.a.c;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class i9 {

    /* renamed from: e  reason: collision with root package name */
    private static final Set<String> f10371e = Collections.synchronizedSet(new HashSet());

    /* renamed from: a  reason: collision with root package name */
    private Context f10372a;

    /* renamed from: b  reason: collision with root package name */
    private FileLock f10373b;

    /* renamed from: c  reason: collision with root package name */
    private String f10374c;

    /* renamed from: d  reason: collision with root package name */
    private RandomAccessFile f10375d;

    private i9(Context context) {
        this.f10372a = context;
    }

    public static i9 a(Context context, File file) {
        c.c("Locking: " + file.getAbsolutePath());
        String str = file.getAbsolutePath() + ".LOCK";
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.getParentFile().mkdirs();
            file2.createNewFile();
        }
        if (f10371e.add(str)) {
            i9 i9Var = new i9(context);
            i9Var.f10374c = str;
            try {
                i9Var.f10375d = new RandomAccessFile(file2, "rw");
                i9Var.f10373b = i9Var.f10375d.getChannel().lock();
                c.c("Locked: " + str + " :" + i9Var.f10373b);
                return i9Var;
            } finally {
                if (i9Var.f10373b == null) {
                    RandomAccessFile randomAccessFile = i9Var.f10375d;
                    if (randomAccessFile != null) {
                        m9.a(randomAccessFile);
                    }
                    f10371e.remove(i9Var.f10374c);
                }
            }
        } else {
            throw new IOException("abtain lock failure");
        }
    }

    public void a() {
        c.c("unLock: " + this.f10373b);
        FileLock fileLock = this.f10373b;
        if (fileLock != null && fileLock.isValid()) {
            try {
                this.f10373b.release();
            } catch (IOException unused) {
            }
            this.f10373b = null;
        }
        RandomAccessFile randomAccessFile = this.f10375d;
        if (randomAccessFile != null) {
            m9.a(randomAccessFile);
        }
        f10371e.remove(this.f10374c);
    }
}
