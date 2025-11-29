package androidx.room.c2;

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

/* compiled from: CopyLock.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class a {
    private static final Map<String, Lock> e = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private final File f1813a;

    /* renamed from: b  reason: collision with root package name */
    private final Lock f1814b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f1815c;

    /* renamed from: d  reason: collision with root package name */
    private FileChannel f1816d;

    public a(@NonNull String str, @NonNull File file, boolean z) {
        this.f1813a = new File(file, str + ".lck");
        this.f1814b = a(this.f1813a.getAbsolutePath());
        this.f1815c = z;
    }

    public void a() {
        this.f1814b.lock();
        if (this.f1815c) {
            try {
                this.f1816d = new FileOutputStream(this.f1813a).getChannel();
                this.f1816d.lock();
            } catch (IOException e2) {
                throw new IllegalStateException("Unable to grab copy lock.", e2);
            }
        }
    }

    public void b() {
        FileChannel fileChannel = this.f1816d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f1814b.unlock();
    }

    private static Lock a(String str) {
        Lock lock;
        synchronized (e) {
            lock = e.get(str);
            if (lock == null) {
                lock = new ReentrantLock();
                e.put(str, lock);
            }
        }
        return lock;
    }
}
