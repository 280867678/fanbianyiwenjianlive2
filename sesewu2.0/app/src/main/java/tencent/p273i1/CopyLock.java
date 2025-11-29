package tencent.p273i1;

import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import tencent.p583s1.outline;

/* renamed from: tencent.i1.a */
/* loaded from: classes.dex */
public class CopyLock {

    /* renamed from: e */
    public static final Map<String, Lock> f10466e = new HashMap();

    /* renamed from: a */
    public final File f10467a;

    /* renamed from: b */
    public final Lock f10468b;

    /* renamed from: c */
    public final boolean f10469c;

    /* renamed from: d */
    public FileChannel f10470d;

    public CopyLock(String str, File file, boolean z) {
        Lock lock;
        File file2 = new File(file, outline.m3662D(str, ".lck"));
        this.f10467a = file2;
        String absolutePath = file2.getAbsolutePath();
        Map<String, Lock> map = f10466e;
        synchronized (map) {
            lock = map.get(absolutePath);
            if (lock == null) {
                lock = new ReentrantLock();
                map.put(absolutePath, lock);
            }
        }
        this.f10468b = lock;
        this.f10469c = z;
    }

    /* renamed from: a */
    public void m8215a() {
        FileChannel fileChannel = this.f10470d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f10468b.unlock();
    }
}
