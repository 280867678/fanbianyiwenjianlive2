package com.gg.ssp.net.x.d.e;

import android.text.TextUtils;
import com.facebook.cache.disk.DefaultDiskStorage;
import com.gg.ssp.net.x.a.b.d;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.a.b.i;
import com.gg.ssp.net.x.d.f.e;
import com.gg.ssp.net.x.d.m;
import com.gg.ssp.net.x.n.cache.DiskCacheEntity;
import com.gg.ssp.net.x.n.cache.DiskCacheFile;
import com.gg.ssp.net.x.n.cache.LruDiskCache;
import com.liulishuo.okdownload.core.Util;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Date;

/* compiled from: FileLoader */
public class c extends h<File> {
    private m b;
    private String c;
    private String d;
    private boolean e;
    private boolean f;
    private long g;
    private String h;
    private DiskCacheFile i;

    @Override // com.gg.ssp.net.x.d.e.h
    public void b(e eVar) {
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public h<File> a() {
        return new c();
    }

    @Override // com.gg.ssp.net.x.d.e.h
    public void a(m mVar) {
        if (mVar != null) {
            this.b = mVar;
            this.e = mVar.v();
            this.f = mVar.w();
        }
    }

    /* access modifiers changed from: protected */
    public File a(InputStream inputStream) {
        Throwable th;
        BufferedOutputStream bufferedOutputStream;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileInputStream fileInputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(this.c);
            if (!file.isDirectory()) {
                if (!file.exists()) {
                    File parentFile = file.getParentFile();
                    if ((!parentFile.exists() && !parentFile.mkdirs()) || !parentFile.isDirectory()) {
                        throw new IOException("could not create the dir: " + parentFile.getAbsolutePath());
                    }
                }
                long length = file.length();
                if (this.e && length > 0) {
                    long j = length - 512;
                    if (j > 0) {
                        try {
                            fileInputStream = new FileInputStream(file);
                            try {
                                if (Arrays.equals(d.a(inputStream, 0, 512), d.a(fileInputStream, j, 512))) {
                                    this.g -= 512;
                                    d.a((Closeable) fileInputStream);
                                } else {
                                    d.a((Closeable) fileInputStream);
                                    d.a(file);
                                    throw new RuntimeException("need retry");
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                d.a((Closeable) fileInputStream);
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            fileInputStream = null;
                            d.a((Closeable) fileInputStream);
                            throw th2;
                        }
                    } else {
                        d.a(file);
                        throw new RuntimeException("need retry");
                    }
                }
                if (this.e) {
                    fileOutputStream = new FileOutputStream(file, true);
                } else {
                    fileOutputStream = new FileOutputStream(file);
                    length = 0;
                }
                long j2 = this.g + length;
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream);
                    try {
                        if (this.a == null || this.a.a(j2, length, true)) {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int read = bufferedInputStream2.read(bArr);
                                if (read == -1) {
                                    bufferedOutputStream2.flush();
                                    if (this.i != null) {
                                        file = this.i.commit();
                                    }
                                    if (this.a != null) {
                                        this.a.a(j2, length, true);
                                    }
                                    d.a((Closeable) bufferedInputStream2);
                                    d.a(bufferedOutputStream2);
                                    return a(file);
                                } else if (file.getParentFile().exists()) {
                                    bufferedOutputStream2.write(bArr, 0, read);
                                    length = ((long) read) + length;
                                    if (this.a != null && !this.a.a(j2, length, false)) {
                                        bufferedOutputStream2.flush();
                                        throw new com.gg.ssp.net.x.a.d("download stopped!");
                                    }
                                } else {
                                    file.getParentFile().mkdirs();
                                    throw new IOException("parent be deleted!");
                                }
                            }
                        } else {
                            throw new com.gg.ssp.net.x.a.d("download stopped!");
                        }
                    } catch (Throwable th5) {
                        bufferedOutputStream = bufferedOutputStream2;
                        th = th5;
                        bufferedInputStream = bufferedInputStream2;
                        d.a((Closeable) bufferedInputStream);
                        d.a(bufferedOutputStream);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    bufferedOutputStream = null;
                    bufferedInputStream = bufferedInputStream2;
                    d.a((Closeable) bufferedInputStream);
                    d.a(bufferedOutputStream);
                    throw th;
                }
            } else {
                throw new IOException("could not create the file: " + this.c);
            }
        } catch (Throwable th7) {
            th = th7;
            bufferedOutputStream = null;
            d.a((Closeable) bufferedInputStream);
            d.a(bufferedOutputStream);
            throw th;
        }
    }

    /* renamed from: a */
    public File c(e eVar) {
        File file;
        File file2;
        i iVar = null;
        try {
            this.d = this.b.x();
            this.i = null;
            if (!TextUtils.isEmpty(this.d)) {
                this.c = this.d + DefaultDiskStorage.FileType.TEMP;
            } else if (this.a == null || this.a.a(0, 0, false)) {
                d(eVar);
            } else {
                throw new com.gg.ssp.net.x.a.d("download stopped!");
            }
            if (this.a == null || this.a.a(0, 0, false)) {
                iVar = i.a(this.d + "_lock", true);
                if (iVar == null || !iVar.a()) {
                    throw new com.gg.ssp.net.x.c.c("download exists: " + this.d);
                }
                this.b = eVar.o();
                long j = 0;
                if (this.e) {
                    File file3 = new File(this.c);
                    long length = file3.length();
                    if (length <= 512) {
                        d.a(file3);
                    } else {
                        j = length - 512;
                    }
                }
                m mVar = this.b;
                mVar.a("Range", "bytes=" + j + "-");
                if (this.a == null || this.a.a(0, 0, false)) {
                    eVar.c();
                    this.g = eVar.i();
                    if (this.f) {
                        this.h = e(eVar);
                    }
                    if (this.e) {
                        this.e = f(eVar);
                    }
                    if (this.a == null || this.a.a(0, 0, false)) {
                        if (this.i != null) {
                            try {
                                DiskCacheEntity cacheEntity = this.i.getCacheEntity();
                                cacheEntity.setLastAccess(System.currentTimeMillis());
                                cacheEntity.setEtag(eVar.n());
                                cacheEntity.setExpires(eVar.l());
                                cacheEntity.setLastModify(new Date(eVar.m()));
                            } catch (Throwable th) {
                                f.b(th.getMessage(), th);
                            }
                        }
                        file = a(eVar.a());
                        d.a(iVar);
                        d.a((Closeable) this.i);
                        return file;
                    }
                    throw new com.gg.ssp.net.x.a.d("download stopped!");
                }
                throw new com.gg.ssp.net.x.a.d("download stopped!");
            }
            throw new com.gg.ssp.net.x.a.d("download stopped!");
        } catch (com.gg.ssp.net.x.c.d e2) {
            if (e2.a() == 416) {
                if (this.i != null) {
                    file2 = this.i.commit();
                } else {
                    file2 = new File(this.c);
                }
                if (file2 == null || !file2.exists()) {
                    d.a(file2);
                    throw new IllegalStateException("cache file not found" + eVar.e());
                }
                if (this.f) {
                    this.h = e(eVar);
                }
                file = a(file2);
            } else {
                throw e2;
            }
        } catch (Throwable th2) {
            d.a((Closeable) null);
            d.a((Closeable) this.i);
            throw th2;
        }
    }

    private void d(e eVar) {
        DiskCacheEntity diskCacheEntity = new DiskCacheEntity();
        diskCacheEntity.setKey(eVar.e());
        this.i = LruDiskCache.getDiskCache(this.b.r()).createDiskCacheFile(diskCacheEntity);
        DiskCacheFile diskCacheFile = this.i;
        if (diskCacheFile != null) {
            this.d = diskCacheFile.getAbsolutePath();
            this.c = this.d;
            this.f = false;
            return;
        }
        throw new IOException("create cache file error:" + eVar.e());
    }

    private File a(File file) {
        if (this.f && file.exists() && !TextUtils.isEmpty(this.h)) {
            File file2 = new File(file.getParent(), this.h);
            while (file2.exists()) {
                String parent = file.getParent();
                file2 = new File(parent, System.currentTimeMillis() + this.h);
            }
            return file.renameTo(file2) ? file2 : file;
        } else if (this.d.equals(this.c)) {
            return file;
        } else {
            File file3 = new File(this.d);
            return file.renameTo(file3) ? file3 : file;
        }
    }

    private static String e(e eVar) {
        int indexOf;
        if (eVar == null) {
            return null;
        }
        String a = eVar.a("Content-Disposition");
        if (!TextUtils.isEmpty(a) && (indexOf = a.indexOf("filename=")) > 0) {
            int i2 = indexOf + 9;
            int indexOf2 = a.indexOf(";", i2);
            if (indexOf2 < 0) {
                indexOf2 = a.length();
            }
            if (indexOf2 > i2) {
                try {
                    String decode = URLDecoder.decode(a.substring(i2, indexOf2), eVar.o().a());
                    return (!decode.startsWith("\"") || !decode.endsWith("\"")) ? decode : decode.substring(1, decode.length() - 1);
                } catch (UnsupportedEncodingException e2) {
                    f.b(e2.getMessage(), e2);
                }
            }
        }
        return null;
    }

    private static boolean f(e eVar) {
        if (eVar == null) {
            return false;
        }
        String a = eVar.a(Util.ACCEPT_RANGES);
        if (a != null) {
            return a.contains("bytes");
        }
        String a2 = eVar.a("Content-Range");
        if (a2 == null || !a2.contains("bytes")) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public File b(DiskCacheEntity diskCacheEntity) {
        return LruDiskCache.getDiskCache(this.b.r()).getDiskCacheFile(diskCacheEntity.getKey());
    }
}
