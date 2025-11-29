package com.gg.ssp.net.x.n.cache;

import android.text.TextUtils;
import com.RNFetchBlob.RNFetchBlobConst;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.gg.ssp.net.x.a.a.d;
import com.gg.ssp.net.x.a.b.c;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.a.b.g;
import com.gg.ssp.net.x.a.b.i;
import com.gg.ssp.net.x.f.a;
import com.gg.ssp.net.x.n.db.sqlite.WhereBuilder;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;

public final class LruDiskCache {
    private static final String CACHE_DIR_NAME = "ssp_cache";
    private static final HashMap<String, LruDiskCache> DISK_CACHE_MAP = new HashMap<>(5);
    private static final int LIMIT_COUNT = 5000;
    private static final long LIMIT_SIZE = 104857600;
    private static final int LOCK_WAIT = 3000;
    private static final String TEMP_FILE_SUFFIX = ".tmp";
    private static final long TRIM_TIME_SPAN = 1000;
    private boolean available = false;
    private a cacheDb;
    private File cacheDir;
    private long diskCacheSize = LIMIT_SIZE;
    private long lastTrimTime = 0;
    private final Executor trimExecutor = new d(1, true);

    public static synchronized LruDiskCache getDiskCache(String str) {
        LruDiskCache lruDiskCache;
        synchronized (LruDiskCache.class) {
            if (TextUtils.isEmpty(str)) {
                str = CACHE_DIR_NAME;
            }
            lruDiskCache = DISK_CACHE_MAP.get(str);
            if (lruDiskCache == null) {
                lruDiskCache = new LruDiskCache(str);
                DISK_CACHE_MAP.put(str, lruDiskCache);
            }
        }
        return lruDiskCache;
    }

    private LruDiskCache(String str) {
        try {
            this.cacheDir = c.a(str);
            if (this.cacheDir != null && (this.cacheDir.exists() || this.cacheDir.mkdirs())) {
                this.available = true;
            }
            this.cacheDb = com.gg.ssp.net.x.a.a(com.gg.ssp.net.x.b.a.HTTP.a());
        } catch (Throwable th) {
            this.available = false;
            f.b(th.getMessage(), th);
        }
        deleteNoIndexFiles();
    }

    public LruDiskCache setMaxSize(long j) {
        if (j > 0) {
            long b = c.b();
            if (b > j) {
                this.diskCacheSize = j;
            } else {
                this.diskCacheSize = b;
            }
        }
        return this;
    }

    public DiskCacheEntity get(String str) {
        final DiskCacheEntity diskCacheEntity;
        if (!this.available || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            diskCacheEntity = (DiskCacheEntity) this.cacheDb.selector(DiskCacheEntity.class).where(TransferTable.COLUMN_KEY, "=", str).findFirst();
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
            diskCacheEntity = null;
        }
        if (diskCacheEntity != null) {
            if (diskCacheEntity.getExpires() < System.currentTimeMillis()) {
                return null;
            }
            this.trimExecutor.execute(new Runnable() {
                /* class com.gg.ssp.net.x.n.cache.LruDiskCache.AnonymousClass1 */

                public void run() {
                    DiskCacheEntity diskCacheEntity = diskCacheEntity;
                    diskCacheEntity.setHits(diskCacheEntity.getHits() + 1);
                    diskCacheEntity.setLastAccess(System.currentTimeMillis());
                    try {
                        LruDiskCache.this.cacheDb.update(diskCacheEntity, "hits", "lastAccess");
                    } catch (Throwable th) {
                        f.b(th.getMessage(), th);
                    }
                }
            });
        }
        return diskCacheEntity;
    }

    public void put(DiskCacheEntity diskCacheEntity) {
        if (this.available && diskCacheEntity != null && !TextUtils.isEmpty(diskCacheEntity.getTextContent()) && diskCacheEntity.getExpires() >= System.currentTimeMillis()) {
            try {
                this.cacheDb.replace(diskCacheEntity);
            } catch (Throwable th) {
                f.b(th.getMessage(), th);
            }
            trimSize();
        }
    }

    public DiskCacheFile getDiskCacheFile(String str) {
        DiskCacheEntity diskCacheEntity;
        i a;
        if (!this.available || TextUtils.isEmpty(str) || (diskCacheEntity = get(str)) == null || !new File(diskCacheEntity.getPath()).exists() || (a = i.a(diskCacheEntity.getPath(), false, 3000L)) == null || !a.a()) {
            return null;
        }
        DiskCacheFile diskCacheFile = new DiskCacheFile(diskCacheEntity.getPath(), diskCacheEntity, a);
        if (diskCacheFile.exists()) {
            return diskCacheFile;
        }
        try {
            this.cacheDb.delete(diskCacheEntity);
            return null;
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
            return null;
        }
    }

    public DiskCacheFile createDiskCacheFile(DiskCacheEntity diskCacheEntity) {
        if (!this.available || diskCacheEntity == null) {
            return null;
        }
        diskCacheEntity.setPath(new File(this.cacheDir, g.a(diskCacheEntity.getKey())).getAbsolutePath());
        String str = diskCacheEntity.getPath() + ".tmp";
        i a = i.a(str, true);
        if (a == null || !a.a()) {
            throw new com.gg.ssp.net.x.c.c(diskCacheEntity.getPath());
        }
        DiskCacheFile diskCacheFile = new DiskCacheFile(str, diskCacheEntity, a);
        if (!diskCacheFile.getParentFile().exists()) {
            diskCacheFile.mkdirs();
        }
        return diskCacheFile;
    }

    public void clearCacheFiles() {
        com.gg.ssp.net.x.a.b.d.a(this.cacheDir);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003d, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003e, code lost:
        r1 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0072, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0073, code lost:
        r1 = r4;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0072 A[ExcHandler: InterruptedException (e java.lang.InterruptedException), Splitter:B:13:0x0031] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00af  */
    public DiskCacheFile commitDiskCacheFile(DiskCacheFile diskCacheFile) {
        DiskCacheFile diskCacheFile2;
        i iVar;
        Throwable th;
        InterruptedException e;
        if (!this.available || diskCacheFile == null) {
            return diskCacheFile;
        }
        DiskCacheEntity cacheEntity = diskCacheFile.getCacheEntity();
        if (!diskCacheFile.getName().endsWith(".tmp")) {
            return diskCacheFile;
        }
        DiskCacheFile diskCacheFile3 = null;
        try {
            String path = cacheEntity.getPath();
            iVar = i.a(path, true, 3000L);
            if (iVar != null) {
                try {
                    if (iVar.a()) {
                        diskCacheFile2 = new DiskCacheFile(path, cacheEntity, iVar);
                        try {
                            if (diskCacheFile.renameTo(diskCacheFile2)) {
                                try {
                                    this.cacheDb.replace(cacheEntity);
                                } catch (Throwable th2) {
                                    f.b(th2.getMessage(), th2);
                                }
                                trimSize();
                                com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile);
                                com.gg.ssp.net.x.a.b.d.a((File) diskCacheFile);
                                return diskCacheFile2;
                            }
                            throw new IOException("rename:" + diskCacheFile.getAbsolutePath());
                        } catch (InterruptedException e2) {
                        } catch (Throwable th3) {
                            th = th3;
                            if (diskCacheFile3 == null) {
                            }
                            throw th;
                        }
                    }
                } catch (InterruptedException e3) {
                    e = e3;
                    try {
                        f.b(e.getMessage(), e);
                        if (diskCacheFile == null) {
                            com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile3);
                            com.gg.ssp.net.x.a.b.d.a(iVar);
                            com.gg.ssp.net.x.a.b.d.a((File) diskCacheFile3);
                            return diskCacheFile;
                        }
                        com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile);
                        com.gg.ssp.net.x.a.b.d.a((File) diskCacheFile);
                        return diskCacheFile;
                    } catch (Throwable th4) {
                        th = th4;
                        diskCacheFile2 = diskCacheFile3;
                        diskCacheFile3 = diskCacheFile;
                        if (diskCacheFile3 == null) {
                            com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile2);
                            com.gg.ssp.net.x.a.b.d.a(iVar);
                            com.gg.ssp.net.x.a.b.d.a((File) diskCacheFile2);
                        } else {
                            com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile);
                            com.gg.ssp.net.x.a.b.d.a((File) diskCacheFile);
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    diskCacheFile2 = null;
                    if (diskCacheFile3 == null) {
                    }
                    throw th;
                }
            }
            throw new com.gg.ssp.net.x.c.c(path);
        } catch (InterruptedException e4) {
            e = e4;
            iVar = null;
            f.b(e.getMessage(), e);
            if (diskCacheFile == null) {
            }
        } catch (Throwable th6) {
            th = th6;
            iVar = null;
            diskCacheFile2 = null;
            if (diskCacheFile3 == null) {
            }
            throw th;
        }
    }

    private void trimSize() {
        this.trimExecutor.execute(new Runnable() {
            /* class com.gg.ssp.net.x.n.cache.LruDiskCache.AnonymousClass2 */

            public void run() {
                List<DiskCacheEntity> findAll;
                if (LruDiskCache.this.available) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - LruDiskCache.this.lastTrimTime >= 1000) {
                        LruDiskCache.this.lastTrimTime = currentTimeMillis;
                        LruDiskCache.this.deleteExpiry();
                        try {
                            int count = (int) LruDiskCache.this.cacheDb.selector(DiskCacheEntity.class).count();
                            if (count > 5010 && (findAll = LruDiskCache.this.cacheDb.selector(DiskCacheEntity.class).orderBy("lastAccess").orderBy("hits").limit(count - 5000).offset(0).findAll()) != null && findAll.size() > 0) {
                                for (DiskCacheEntity diskCacheEntity : findAll) {
                                    try {
                                        LruDiskCache.this.cacheDb.delete(diskCacheEntity);
                                        String path = diskCacheEntity.getPath();
                                        if (!TextUtils.isEmpty(path)) {
                                            LruDiskCache.this.deleteFileWithLock(path);
                                            LruDiskCache lruDiskCache = LruDiskCache.this;
                                            lruDiskCache.deleteFileWithLock(path + ".tmp");
                                        }
                                    } catch (Throwable th) {
                                        f.b(th.getMessage(), th);
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            f.b(th2.getMessage(), th2);
                        }
                        while (c.a(LruDiskCache.this.cacheDir) > LruDiskCache.this.diskCacheSize) {
                            try {
                                List<DiskCacheEntity> findAll2 = LruDiskCache.this.cacheDb.selector(DiskCacheEntity.class).orderBy("lastAccess").orderBy("hits").limit(10).offset(0).findAll();
                                if (findAll2 != null && findAll2.size() > 0) {
                                    for (DiskCacheEntity diskCacheEntity2 : findAll2) {
                                        try {
                                            LruDiskCache.this.cacheDb.delete(diskCacheEntity2);
                                            String path2 = diskCacheEntity2.getPath();
                                            if (!TextUtils.isEmpty(path2)) {
                                                LruDiskCache.this.deleteFileWithLock(path2);
                                                LruDiskCache lruDiskCache2 = LruDiskCache.this;
                                                lruDiskCache2.deleteFileWithLock(path2 + ".tmp");
                                            }
                                        } catch (Throwable th3) {
                                            f.b(th3.getMessage(), th3);
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                f.b(th4.getMessage(), th4);
                                return;
                            }
                        }
                    }
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void deleteExpiry() {
        if (this.available) {
            try {
                WhereBuilder b = WhereBuilder.b("expires", "<", Long.valueOf(System.currentTimeMillis()));
                List<DiskCacheEntity> findAll = this.cacheDb.selector(DiskCacheEntity.class).where(b).findAll();
                this.cacheDb.delete(DiskCacheEntity.class, b);
                if (findAll != null && findAll.size() > 0) {
                    for (DiskCacheEntity diskCacheEntity : findAll) {
                        String path = diskCacheEntity.getPath();
                        if (!TextUtils.isEmpty(path)) {
                            deleteFileWithLock(path);
                        }
                    }
                }
            } catch (Throwable th) {
                f.b(th.getMessage(), th);
            }
        }
    }

    private void deleteNoIndexFiles() {
        this.trimExecutor.execute(new Runnable() {
            /* class com.gg.ssp.net.x.n.cache.LruDiskCache.AnonymousClass3 */

            public void run() {
                if (LruDiskCache.this.available) {
                    try {
                        File[] listFiles = LruDiskCache.this.cacheDir.listFiles();
                        if (listFiles != null) {
                            for (File file : listFiles) {
                                try {
                                    if (LruDiskCache.this.cacheDb.selector(DiskCacheEntity.class).where(RNFetchBlobConst.RNFB_RESPONSE_PATH, "=", file.getAbsolutePath()).count() < 1) {
                                        com.gg.ssp.net.x.a.b.d.a(file);
                                    }
                                } catch (Throwable th) {
                                    f.b(th.getMessage(), th);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        f.b(th2.getMessage(), th2);
                    }
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean deleteFileWithLock(String str) {
        Throwable th;
        i iVar;
        try {
            iVar = i.a(str, true);
            if (iVar != null) {
                try {
                    if (iVar.a()) {
                        boolean a = com.gg.ssp.net.x.a.b.d.a(new File(str));
                        com.gg.ssp.net.x.a.b.d.a(iVar);
                        return a;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    com.gg.ssp.net.x.a.b.d.a(iVar);
                    throw th;
                }
            }
            com.gg.ssp.net.x.a.b.d.a(iVar);
            return false;
        } catch (Throwable th3) {
            th = th3;
            iVar = null;
            com.gg.ssp.net.x.a.b.d.a(iVar);
            throw th;
        }
    }
}
