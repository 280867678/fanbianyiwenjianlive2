package androidx.room.p059c;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.room.c.a */
/* loaded from: classes.dex */
public class CopyLock {

    /* renamed from: a */
    private static final Map<String, Lock> f8151a = new HashMap();

    /* renamed from: b */
    private final File f8152b;

    /* renamed from: c */
    private final Lock f8153c;

    /* renamed from: d */
    private final boolean f8154d;

    /* renamed from: e */
    private FileChannel f8155e;

    public CopyLock(@NonNull String str, @NonNull File file, boolean z) {
        this.f8152b = new File(file, str + ".lck");
        this.f8153c = m35966a(this.f8152b.getAbsolutePath());
        this.f8154d = z;
    }

    /* renamed from: a */
    public void m35967a() {
        this.f8153c.lock();
        if (this.f8154d) {
            try {
                this.f8155e = new FileOutputStream(this.f8152b).getChannel();
                this.f8155e.lock();
            } catch (IOException e) {
                throw new IllegalStateException("Unable to grab copy lock.", e);
            }
        }
    }

    /* renamed from: b */
    public void m35965b() {
        FileChannel fileChannel = this.f8155e;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f8153c.unlock();
    }

    /* renamed from: a */
    private static Lock m35966a(String str) {
        Lock lock;
        synchronized (f8151a) {
            lock = f8151a.get(str);
            if (lock == null) {
                lock = new ReentrantLock();
                f8151a.put(str, lock);
            }
        }
        return lock;
    }
}
