package tencent.p337k3;

import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import tencent.p306j3.HttpProxyCacheDebuger;

/* renamed from: tencent.k3.f */
/* loaded from: classes.dex */
public abstract class LruDiskUsage implements DiskUsage {

    /* renamed from: a */
    public final ExecutorService f12379a = Executors.newSingleThreadExecutor();

    /* compiled from: LruDiskUsage.java */
    /* renamed from: tencent.k3.f$a */
    /* loaded from: classes.dex */
    public class CallableC2825a implements Callable<Void> {

        /* renamed from: a */
        public final File f12380a;

        public CallableC2825a(File file) {
            this.f12380a = file;
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            LruDiskUsage fVar = LruDiskUsage.this;
            File file = this.f12380a;
            Objects.requireNonNull(fVar);
            long j = 0;
            if (file.exists()) {
                long currentTimeMillis = System.currentTimeMillis();
                if (!file.setLastModified(currentTimeMillis)) {
                    long length = file.length();
                    if (length != 0) {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
                        long j2 = length - 1;
                        randomAccessFile.seek(j2);
                        byte readByte = randomAccessFile.readByte();
                        randomAccessFile.seek(j2);
                        randomAccessFile.write(readByte);
                        randomAccessFile.close();
                    } else if (!file.delete() || !file.createNewFile()) {
                        throw new IOException("Error recreate zero-size file " + file);
                    }
                    if (file.lastModified() < currentTimeMillis) {
                        HttpProxyCacheDebuger.m7883c("Last modified date {} is not set for file {}", new Date(file.lastModified()).toString() + "\n" + file.getAbsolutePath());
                    }
                }
            }
            File parentFile = file.getParentFile();
            List<File> linkedList = new LinkedList();
            File[] listFiles = parentFile.listFiles();
            if (listFiles != null) {
                linkedList = Arrays.asList(listFiles);
                Collections.sort(linkedList, new C2824e(null));
            }
            for (File file2 : linkedList) {
                j += file2.length();
            }
            int size = linkedList.size();
            for (File file3 : linkedList) {
                if (!fVar.mo7506a(file3, j, size)) {
                    long length2 = file3.length();
                    if (file3.delete()) {
                        size--;
                        j -= length2;
                        HttpProxyCacheDebuger.m7884b("Cache file " + file3 + " is deleted because it exceeds cache limit");
                    } else {
                        String str = "Error deleting file " + file3 + " for trimming cache";
                        if (!TextUtils.isEmpty(str)) {
                            Log.e("HttpProxyCacheDebuger", str);
                        }
                    }
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public abstract boolean mo7506a(File file, long j, int i);

    /* renamed from: b */
    public void m7508b(File file) {
        this.f12379a.submit(new CallableC2825a(file));
    }
}
