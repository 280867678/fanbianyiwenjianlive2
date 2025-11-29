package org.xutils.cache;

import android.text.TextUtils;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import org.xutils.C21620x;
import org.xutils.DbManager;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.FileUtil;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.common.util.MD5;
import org.xutils.common.util.ProcessLock;
import org.xutils.config.DbConfigs;
import org.xutils.p602db.sqlite.WhereBuilder;
import org.xutils.p603ex.DbException;
import org.xutils.p603ex.FileLockedException;

/* loaded from: classes.dex */
public final class LruDiskCache {

    /* renamed from: a */
    private static final HashMap<String, LruDiskCache> f66774a = new HashMap<>(5);

    /* renamed from: b */
    private static final int f66775b = 5000;

    /* renamed from: c */
    private static final long f66776c = 104857600;

    /* renamed from: d */
    private static final int f66777d = 3000;

    /* renamed from: e */
    private static final String f66778e = "xUtils_cache";

    /* renamed from: f */
    private static final String f66779f = ".tmp";

    /* renamed from: m */
    private static final long f66780m = 1000;

    /* renamed from: g */
    private boolean f66781g;

    /* renamed from: i */
    private File f66783i;

    /* renamed from: j */
    private long f66784j = 104857600;

    /* renamed from: k */
    private final Executor f66785k = new PriorityExecutor(1, true);

    /* renamed from: l */
    private long f66786l = 0;

    /* renamed from: h */
    private final DbManager f66782h = C21620x.getDb(DbConfigs.HTTP.getConfig());

    public static synchronized LruDiskCache getDiskCache(String str) {
        LruDiskCache lruDiskCache;
        synchronized (LruDiskCache.class) {
            if (TextUtils.isEmpty(str)) {
                str = f66778e;
            }
            lruDiskCache = f66774a.get(str);
            if (lruDiskCache == null) {
                lruDiskCache = new LruDiskCache(str);
                f66774a.put(str, lruDiskCache);
            }
        }
        return lruDiskCache;
    }

    private LruDiskCache(String str) {
        this.f66781g = false;
        this.f66783i = FileUtil.getCacheDir(str);
        File file = this.f66783i;
        if (file != null && (file.exists() || this.f66783i.mkdirs())) {
            this.f66781g = true;
        }
        m992c();
    }

    public LruDiskCache setMaxSize(long j) {
        if (j > 0) {
            long diskAvailableSize = FileUtil.getDiskAvailableSize();
            if (diskAvailableSize > j) {
                this.f66784j = j;
            } else {
                this.f66784j = diskAvailableSize;
            }
        }
        return this;
    }

    public DiskCacheEntity get(String str) {
        final DiskCacheEntity diskCacheEntity;
        if (!this.f66781g || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            diskCacheEntity = (DiskCacheEntity) this.f66782h.selector(DiskCacheEntity.class).where(TransferTable.f7663g, "=", str).findFirst();
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
            diskCacheEntity = null;
        }
        if (diskCacheEntity != null) {
            if (diskCacheEntity.getExpires() < System.currentTimeMillis()) {
                return null;
            }
            this.f66785k.execute(new Runnable() { // from class: org.xutils.cache.LruDiskCache.1
                @Override // java.lang.Runnable
                public void run() {
                    DiskCacheEntity diskCacheEntity2 = diskCacheEntity;
                    diskCacheEntity2.setHits(diskCacheEntity2.getHits() + 1);
                    diskCacheEntity.setLastAccess(System.currentTimeMillis());
                    try {
                        LruDiskCache.this.f66782h.update(diskCacheEntity, "hits", "lastAccess");
                    } catch (Throwable th2) {
                        LogUtil.m973e(th2.getMessage(), th2);
                    }
                }
            });
        }
        return diskCacheEntity;
    }

    public void put(DiskCacheEntity diskCacheEntity) {
        if (this.f66781g && diskCacheEntity != null && !TextUtils.isEmpty(diskCacheEntity.getTextContent()) && diskCacheEntity.getExpires() >= System.currentTimeMillis()) {
            try {
                this.f66782h.replace(diskCacheEntity);
            } catch (DbException e) {
                LogUtil.m973e(e.getMessage(), e);
            }
            m1000a();
        }
    }

    public DiskCacheFile getDiskCacheFile(String str) throws InterruptedException {
        DiskCacheEntity diskCacheEntity;
        ProcessLock tryLock;
        if (!this.f66781g || TextUtils.isEmpty(str) || (diskCacheEntity = get(str)) == null || !new File(diskCacheEntity.getPath()).exists() || (tryLock = ProcessLock.tryLock(diskCacheEntity.getPath(), false, 3000L)) == null || !tryLock.isValid()) {
            return null;
        }
        DiskCacheFile diskCacheFile = new DiskCacheFile(diskCacheEntity, diskCacheEntity.getPath(), tryLock);
        if (diskCacheFile.exists()) {
            return diskCacheFile;
        }
        try {
            this.f66782h.delete(diskCacheEntity);
            return null;
        } catch (DbException e) {
            LogUtil.m973e(e.getMessage(), e);
            return null;
        }
    }

    public DiskCacheFile createDiskCacheFile(DiskCacheEntity diskCacheEntity) throws IOException {
        if (!this.f66781g || diskCacheEntity == null) {
            return null;
        }
        diskCacheEntity.setPath(new File(this.f66783i, MD5.md5(diskCacheEntity.getKey())).getAbsolutePath());
        String str = diskCacheEntity.getPath() + f66779f;
        ProcessLock tryLock = ProcessLock.tryLock(str, true);
        if (tryLock == null || !tryLock.isValid()) {
            throw new FileLockedException(diskCacheEntity.getPath());
        }
        DiskCacheFile diskCacheFile = new DiskCacheFile(diskCacheEntity, str, tryLock);
        if (!diskCacheFile.getParentFile().exists()) {
            diskCacheFile.mkdirs();
        }
        return diskCacheFile;
    }

    public void clearCacheFiles() {
        IOUtil.deleteFileOrDir(this.f66783i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c0  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.xutils.cache.DiskCacheFile m998a(org.xutils.cache.DiskCacheFile r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L11
            long r1 = r7.length()
            r3 = 1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 >= 0) goto L11
            org.xutils.common.util.IOUtil.closeQuietly(r7)
            return r0
        L11:
            boolean r1 = r6.f66781g
            if (r1 == 0) goto Lc8
            if (r7 != 0) goto L19
            goto Lc8
        L19:
            org.xutils.cache.DiskCacheEntity r1 = r7.cacheEntity
            java.lang.String r2 = r7.getName()
            java.lang.String r3 = ".tmp"
            boolean r2 = r2.endsWith(r3)
            if (r2 == 0) goto Lc7
            java.lang.String r2 = r1.getPath()     // Catch: java.lang.Throwable -> L8f java.lang.InterruptedException -> L93
            r3 = 1
            r4 = 3000(0xbb8, double:1.482E-320)
            org.xutils.common.util.ProcessLock r3 = org.xutils.common.util.ProcessLock.tryLock(r2, r3, r4)     // Catch: java.lang.Throwable -> L8f java.lang.InterruptedException -> L93
            if (r3 == 0) goto L83
            boolean r4 = r3.isValid()     // Catch: java.lang.Throwable -> L89 java.lang.InterruptedException -> L8c
            if (r4 == 0) goto L83
            org.xutils.cache.DiskCacheFile r4 = new org.xutils.cache.DiskCacheFile     // Catch: java.lang.Throwable -> L89 java.lang.InterruptedException -> L8c
            r4.<init>(r1, r2, r3)     // Catch: java.lang.Throwable -> L89 java.lang.InterruptedException -> L8c
            boolean r2 = r7.renameTo(r4)     // Catch: java.lang.Throwable -> L7f java.lang.InterruptedException -> L81
            if (r2 == 0) goto L64
            org.xutils.DbManager r0 = r6.f66782h     // Catch: java.lang.Throwable -> L4b org.xutils.p603ex.DbException -> L50 java.lang.InterruptedException -> L81
            r0.replace(r1)     // Catch: java.lang.Throwable -> L4b org.xutils.p603ex.DbException -> L50 java.lang.InterruptedException -> L81
            goto L58
        L4b:
            r0 = move-exception
            r1 = r0
            r0 = r4
            goto Lb4
        L50:
            r0 = move-exception
            java.lang.String r1 = r0.getMessage()     // Catch: java.lang.Throwable -> L4b java.lang.InterruptedException -> L81
            org.xutils.common.util.LogUtil.m973e(r1, r0)     // Catch: java.lang.Throwable -> L4b java.lang.InterruptedException -> L81
        L58:
            r6.m1000a()     // Catch: java.lang.Throwable -> L4b java.lang.InterruptedException -> L81
            org.xutils.common.util.IOUtil.closeQuietly(r7)
            org.xutils.common.util.IOUtil.deleteFileOrDir(r7)
            r7 = r4
            goto Lc7
        L64:
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L7f java.lang.InterruptedException -> L81
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7f java.lang.InterruptedException -> L81
            r2.<init>()     // Catch: java.lang.Throwable -> L7f java.lang.InterruptedException -> L81
            java.lang.String r5 = "rename:"
            r2.append(r5)     // Catch: java.lang.Throwable -> L7f java.lang.InterruptedException -> L81
            java.lang.String r5 = r7.getAbsolutePath()     // Catch: java.lang.Throwable -> L7f java.lang.InterruptedException -> L81
            r2.append(r5)     // Catch: java.lang.Throwable -> L7f java.lang.InterruptedException -> L81
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L7f java.lang.InterruptedException -> L81
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L7f java.lang.InterruptedException -> L81
            throw r1     // Catch: java.lang.Throwable -> L7f java.lang.InterruptedException -> L81
        L7f:
            r1 = move-exception
            goto Lb4
        L81:
            r0 = move-exception
            goto L97
        L83:
            org.xutils.ex.FileLockedException r1 = new org.xutils.ex.FileLockedException     // Catch: java.lang.Throwable -> L89 java.lang.InterruptedException -> L8c
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L89 java.lang.InterruptedException -> L8c
            throw r1     // Catch: java.lang.Throwable -> L89 java.lang.InterruptedException -> L8c
        L89:
            r1 = move-exception
            r4 = r0
            goto Lb4
        L8c:
            r1 = move-exception
            r4 = r0
            goto L96
        L8f:
            r1 = move-exception
            r3 = r0
            r4 = r3
            goto Lb4
        L93:
            r1 = move-exception
            r3 = r0
            r4 = r3
        L96:
            r0 = r1
        L97:
            java.lang.String r1 = r0.getMessage()     // Catch: java.lang.Throwable -> Lb1
            org.xutils.common.util.LogUtil.m973e(r1, r0)     // Catch: java.lang.Throwable -> Lb1
            if (r7 != 0) goto Laa
            org.xutils.common.util.IOUtil.closeQuietly(r4)
            org.xutils.common.util.IOUtil.closeQuietly(r3)
            org.xutils.common.util.IOUtil.deleteFileOrDir(r4)
            goto Lc7
        Laa:
            org.xutils.common.util.IOUtil.closeQuietly(r7)
            org.xutils.common.util.IOUtil.deleteFileOrDir(r7)
            goto Lc7
        Lb1:
            r0 = move-exception
            r1 = r0
            r0 = r7
        Lb4:
            if (r0 != 0) goto Lc0
            org.xutils.common.util.IOUtil.closeQuietly(r4)
            org.xutils.common.util.IOUtil.closeQuietly(r3)
            org.xutils.common.util.IOUtil.deleteFileOrDir(r4)
            goto Lc6
        Lc0:
            org.xutils.common.util.IOUtil.closeQuietly(r7)
            org.xutils.common.util.IOUtil.deleteFileOrDir(r7)
        Lc6:
            throw r1
        Lc7:
            return r7
        Lc8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xutils.cache.LruDiskCache.m998a(org.xutils.cache.DiskCacheFile):org.xutils.cache.DiskCacheFile");
    }

    /* renamed from: a */
    private void m1000a() {
        this.f66785k.execute(new Runnable() { // from class: org.xutils.cache.LruDiskCache.2
            @Override // java.lang.Runnable
            public void run() {
                List<DiskCacheEntity> findAll;
                if (LruDiskCache.this.f66781g) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - LruDiskCache.this.f66786l >= 1000) {
                        LruDiskCache.this.f66786l = currentTimeMillis;
                        LruDiskCache.this.m994b();
                        try {
                            int count = (int) LruDiskCache.this.f66782h.selector(DiskCacheEntity.class).count();
                            if (count > 5010 && (findAll = LruDiskCache.this.f66782h.selector(DiskCacheEntity.class).orderBy("lastAccess").orderBy("hits").limit(count - 5000).offset(0).findAll()) != null && findAll.size() > 0) {
                                for (DiskCacheEntity diskCacheEntity : findAll) {
                                    try {
                                        LruDiskCache.this.f66782h.delete(diskCacheEntity);
                                        String path = diskCacheEntity.getPath();
                                        if (!TextUtils.isEmpty(path)) {
                                            LruDiskCache.this.m999a(path);
                                            LruDiskCache lruDiskCache = LruDiskCache.this;
                                            lruDiskCache.m999a(path + LruDiskCache.f66779f);
                                        }
                                    } catch (DbException e) {
                                        LogUtil.m973e(e.getMessage(), e);
                                    }
                                }
                            }
                        } catch (DbException e2) {
                            LogUtil.m973e(e2.getMessage(), e2);
                        }
                        while (FileUtil.getFileOrDirSize(LruDiskCache.this.f66783i) > LruDiskCache.this.f66784j) {
                            try {
                                List<DiskCacheEntity> findAll2 = LruDiskCache.this.f66782h.selector(DiskCacheEntity.class).orderBy("lastAccess").orderBy("hits").limit(10).offset(0).findAll();
                                if (findAll2 != null && findAll2.size() > 0) {
                                    for (DiskCacheEntity diskCacheEntity2 : findAll2) {
                                        try {
                                            LruDiskCache.this.f66782h.delete(diskCacheEntity2);
                                            String path2 = diskCacheEntity2.getPath();
                                            if (!TextUtils.isEmpty(path2)) {
                                                LruDiskCache.this.m999a(path2);
                                                LruDiskCache lruDiskCache2 = LruDiskCache.this;
                                                lruDiskCache2.m999a(path2 + LruDiskCache.f66779f);
                                            }
                                        } catch (DbException e3) {
                                            LogUtil.m973e(e3.getMessage(), e3);
                                        }
                                    }
                                }
                            } catch (DbException e4) {
                                LogUtil.m973e(e4.getMessage(), e4);
                                return;
                            }
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m994b() {
        try {
            WhereBuilder b = WhereBuilder.m942b("expires", "<", Long.valueOf(System.currentTimeMillis()));
            List<DiskCacheEntity> findAll = this.f66782h.selector(DiskCacheEntity.class).where(b).findAll();
            this.f66782h.delete(DiskCacheEntity.class, b);
            if (findAll != null && findAll.size() > 0) {
                for (DiskCacheEntity diskCacheEntity : findAll) {
                    String path = diskCacheEntity.getPath();
                    if (!TextUtils.isEmpty(path)) {
                        m999a(path);
                    }
                }
            }
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
    }

    /* renamed from: c */
    private void m992c() {
        this.f66785k.execute(new Runnable() { // from class: org.xutils.cache.LruDiskCache.3
            @Override // java.lang.Runnable
            public void run() {
                if (LruDiskCache.this.f66781g) {
                    try {
                        File[] listFiles = LruDiskCache.this.f66783i.listFiles();
                        if (listFiles != null) {
                            for (File file : listFiles) {
                                if (LruDiskCache.this.f66782h.selector(DiskCacheEntity.class).where("path", "=", file.getAbsolutePath()).count() < 1) {
                                    IOUtil.deleteFileOrDir(file);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        LogUtil.m973e(th.getMessage(), th);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m999a(String str) {
        Throwable th;
        ProcessLock processLock;
        try {
            processLock = ProcessLock.tryLock(str, true);
            if (processLock != null) {
                try {
                    if (processLock.isValid()) {
                        boolean deleteFileOrDir = IOUtil.deleteFileOrDir(new File(str));
                        IOUtil.closeQuietly(processLock);
                        return deleteFileOrDir;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    IOUtil.closeQuietly(processLock);
                    throw th;
                }
            }
            IOUtil.closeQuietly(processLock);
            return false;
        } catch (Throwable th3) {
            th = th3;
            processLock = null;
        }
    }
}
