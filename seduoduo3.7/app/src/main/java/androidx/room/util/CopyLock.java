package androidx.room.util;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public class CopyLock {

    /* renamed from: a */
    public static final Map<String, Lock> f5726a = new HashMap();

    /* renamed from: b */
    public final File f5727b;

    /* renamed from: c */
    public final Lock f5728c;

    /* renamed from: d */
    public final boolean f5729d;

    /* renamed from: e */
    public FileChannel f5730e;

    public CopyLock(@NonNull String str, @NonNull File file, boolean z) {
        this.f5727b = new File(file, str + ".lck");
        this.f5728c = m36828a(this.f5727b.getAbsolutePath());
        this.f5729d = z;
    }

    /* renamed from: a */
    public void m36829a() {
        this.f5728c.lock();
        if (this.f5729d) {
            try {
                this.f5730e = new FileOutputStream(this.f5727b).getChannel();
                this.f5730e.lock();
            } catch (IOException e) {
                throw new IllegalStateException("Unable to grab copy lock.", e);
            }
        }
    }

    /* renamed from: b */
    public void m36827b() {
        FileChannel fileChannel = this.f5730e;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f5728c.unlock();
    }

    /* renamed from: a */
    public static Lock m36828a(String str) {
        Lock lock;
        synchronized (f5726a) {
            lock = f5726a.get(str);
            if (lock == null) {
                lock = new ReentrantLock();
                f5726a.put(str, lock);
            }
        }
        return lock;
    }
}
