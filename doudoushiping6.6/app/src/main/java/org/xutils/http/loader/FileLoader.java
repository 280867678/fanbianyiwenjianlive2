package org.xutils.http.loader;

import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.amazonaws.services.p092s3.Headers;
import com.xiaomi.mipush.sdk.C16737c;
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
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;
import org.fourthline.cling.model.types.BytesRange;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.cache.DiskCacheFile;
import org.xutils.cache.LruDiskCache;
import org.xutils.common.Callback;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.common.util.ProcessLock;
import org.xutils.http.RequestParams;
import org.xutils.http.request.UriRequest;
import org.xutils.p603ex.FileLockedException;
import org.xutils.p603ex.HttpException;

/* loaded from: classes.dex */
public class FileLoader extends Loader<File> {

    /* renamed from: a */
    private static final int f66974a = 512;

    /* renamed from: b */
    private String f66975b;

    /* renamed from: c */
    private String f66976c;

    /* renamed from: d */
    private boolean f66977d;

    /* renamed from: e */
    private boolean f66978e;

    /* renamed from: f */
    private long f66979f;

    /* renamed from: g */
    private String f66980g;

    /* renamed from: h */
    private DiskCacheFile f66981h;

    @Override // org.xutils.http.loader.Loader
    public void save2Cache(UriRequest uriRequest) {
    }

    @Override // org.xutils.http.loader.Loader
    public Loader<File> newInstance() {
        return new FileLoader();
    }

    @Override // org.xutils.http.loader.Loader
    public void setParams(RequestParams requestParams) {
        if (requestParams != null) {
            this.params = requestParams;
            this.f66977d = requestParams.isAutoResume();
            this.f66978e = requestParams.isAutoRename();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.xutils.http.loader.Loader
    public File load(InputStream inputStream) throws Throwable {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        FileInputStream fileInputStream;
        Throwable th2;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            File file = new File(this.f66975b);
            if (file.isDirectory()) {
                IOUtil.deleteFileOrDir(file);
            }
            if (!file.exists()) {
                File parentFile = file.getParentFile();
                if (!parentFile.exists() && !parentFile.mkdirs()) {
                    throw new IOException("can not create dir: " + parentFile.getAbsolutePath());
                }
            }
            long length = file.length();
            if (this.f66977d && length > 0) {
                long j = length - 512;
                try {
                    if (j > 0) {
                        fileInputStream = new FileInputStream(file);
                        try {
                            if (Arrays.equals(IOUtil.readBytes(inputStream, 0L, 512), IOUtil.readBytes(fileInputStream, j, 512))) {
                                this.f66979f -= 512;
                                IOUtil.closeQuietly(fileInputStream);
                            } else {
                                IOUtil.closeQuietly(fileInputStream);
                                IOUtil.deleteFileOrDir(file);
                                throw new RuntimeException("need retry");
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            IOUtil.closeQuietly(fileInputStream);
                            throw th2;
                        }
                    } else {
                        IOUtil.deleteFileOrDir(file);
                        throw new RuntimeException("need retry");
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    fileInputStream = null;
                }
            }
            if (this.f66977d) {
                fileOutputStream = new FileOutputStream(file, true);
            } else {
                fileOutputStream = new FileOutputStream(file);
                length = 0;
            }
            long j2 = this.f66979f + length;
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(fileOutputStream);
                try {
                    if (this.progressHandler != null) {
                        bufferedOutputStream = bufferedOutputStream3;
                        try {
                            if (!this.progressHandler.updateProgress(j2, length, true)) {
                                throw new Callback.CancelledException("download stopped!");
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            bufferedOutputStream2 = bufferedOutputStream;
                            IOUtil.closeQuietly(bufferedInputStream);
                            IOUtil.closeQuietly(bufferedOutputStream2);
                            throw th;
                        }
                    } else {
                        bufferedOutputStream = bufferedOutputStream3;
                    }
                    byte[] bArr = new byte[4096];
                    while (true) {
                        long j3 = length;
                        int read = bufferedInputStream.read(bArr);
                        if (read == -1) {
                            bufferedOutputStream.flush();
                            if (this.f66981h != null) {
                                file = this.f66981h.commit();
                            }
                            if (this.progressHandler != null) {
                                this.progressHandler.updateProgress(j2, j3, true);
                            }
                            IOUtil.closeQuietly(bufferedInputStream);
                            IOUtil.closeQuietly(bufferedOutputStream);
                            return m903a(file);
                        } else if (file.getParentFile().exists()) {
                            bufferedOutputStream.write(bArr, 0, read);
                            length = read + j3;
                            if (this.progressHandler != null && !this.progressHandler.updateProgress(j2, length, false)) {
                                bufferedOutputStream.flush();
                                throw new Callback.CancelledException("download stopped!");
                            }
                        } else {
                            file.getParentFile().mkdirs();
                            throw new IOException("parent be deleted!");
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    bufferedOutputStream = bufferedOutputStream3;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            bufferedInputStream = null;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.xutils.http.loader.Loader
    public File load(UriRequest uriRequest) throws Throwable {
        File file;
        File file2;
        ProcessLock processLock = null;
        try {
            try {
                this.f66976c = this.params.getSaveFilePath();
                this.f66981h = null;
                if (TextUtils.isEmpty(this.f66976c)) {
                    if (this.progressHandler != null && !this.progressHandler.updateProgress(0L, 0L, false)) {
                        throw new Callback.CancelledException("download stopped!");
                    }
                    m902a(uriRequest);
                } else {
                    this.f66975b = this.f66976c + ".tmp";
                }
                if (this.progressHandler != null && !this.progressHandler.updateProgress(0L, 0L, false)) {
                    throw new Callback.CancelledException("download stopped!");
                }
                processLock = ProcessLock.tryLock(this.f66976c + "_lock", true);
            } catch (HttpException e) {
                if (e.getCode() == 416) {
                    if (this.f66981h != null) {
                        file2 = this.f66981h.commit();
                    } else {
                        file2 = new File(this.f66975b);
                    }
                    if (file2 == null || !file2.exists()) {
                        IOUtil.deleteFileOrDir(file2);
                        throw new IllegalStateException("cache file not found" + uriRequest.getCacheKey());
                    }
                    if (this.f66978e) {
                        this.f66980g = m901b(uriRequest);
                    }
                    file = m903a(file2);
                } else {
                    throw e;
                }
            }
            if (processLock == null || !processLock.isValid()) {
                throw new FileLockedException("download exists: " + this.f66976c);
            }
            this.params = uriRequest.getParams();
            long j = 0;
            if (this.f66977d) {
                File file3 = new File(this.f66975b);
                long length = file3.length();
                if (length <= 512) {
                    IOUtil.deleteFileOrDir(file3);
                } else {
                    j = length - 512;
                }
            }
            RequestParams requestParams = this.params;
            requestParams.setHeader("RANGE", BytesRange.PREFIX + j + C16737c.f52603s);
            if (this.progressHandler != null && !this.progressHandler.updateProgress(0L, 0L, false)) {
                throw new Callback.CancelledException("download stopped!");
            }
            uriRequest.sendRequest();
            this.f66979f = uriRequest.getContentLength();
            if (this.f66978e) {
                this.f66980g = m901b(uriRequest);
            }
            if (this.f66977d) {
                this.f66977d = m900c(uriRequest);
            }
            if (this.progressHandler != null && !this.progressHandler.updateProgress(0L, 0L, false)) {
                throw new Callback.CancelledException("download stopped!");
            }
            if (this.f66981h != null) {
                DiskCacheEntity cacheEntity = this.f66981h.getCacheEntity();
                cacheEntity.setLastAccess(System.currentTimeMillis());
                cacheEntity.setEtag(uriRequest.getETag());
                cacheEntity.setExpires(uriRequest.getExpiration());
                cacheEntity.setLastModify(new Date(uriRequest.getLastModified()));
            }
            file = load(uriRequest.getInputStream());
            return file;
        } finally {
            IOUtil.closeQuietly((Closeable) null);
            IOUtil.closeQuietly(this.f66981h);
        }
    }

    /* renamed from: a */
    private void m902a(UriRequest uriRequest) throws Throwable {
        DiskCacheEntity diskCacheEntity = new DiskCacheEntity();
        diskCacheEntity.setKey(uriRequest.getCacheKey());
        this.f66981h = LruDiskCache.getDiskCache(this.params.getCacheDirName()).createDiskCacheFile(diskCacheEntity);
        DiskCacheFile diskCacheFile = this.f66981h;
        if (diskCacheFile != null) {
            this.f66976c = diskCacheFile.getAbsolutePath();
            this.f66975b = this.f66976c;
            this.f66978e = false;
            return;
        }
        throw new IOException("create cache file error:" + uriRequest.getCacheKey());
    }

    /* renamed from: a */
    private File m903a(File file) {
        if (this.f66978e && file.exists() && !TextUtils.isEmpty(this.f66980g)) {
            File file2 = new File(file.getParent(), this.f66980g);
            while (file2.exists()) {
                String parent = file.getParent();
                file2 = new File(parent, System.currentTimeMillis() + this.f66980g);
            }
            return file.renameTo(file2) ? file2 : file;
        } else if (this.f66976c.equals(this.f66975b)) {
            return file;
        } else {
            File file3 = new File(this.f66976c);
            return file.renameTo(file3) ? file3 : file;
        }
    }

    /* renamed from: b */
    private static String m901b(UriRequest uriRequest) {
        int indexOf;
        if (uriRequest == null) {
            return null;
        }
        String responseHeader = uriRequest.getResponseHeader(Headers.f8278b);
        if (!TextUtils.isEmpty(responseHeader) && (indexOf = responseHeader.indexOf("filename=")) > 0) {
            int i = indexOf + 9;
            int indexOf2 = responseHeader.indexOf(C2794j.f5764b, i);
            if (indexOf2 < 0) {
                indexOf2 = responseHeader.length();
            }
            if (indexOf2 > i) {
                try {
                    String decode = URLDecoder.decode(responseHeader.substring(i, indexOf2), uriRequest.getParams().getCharset());
                    return (!decode.startsWith("\"") || !decode.endsWith("\"")) ? decode : decode.substring(1, decode.length() - 1);
                } catch (UnsupportedEncodingException e) {
                    LogUtil.m973e(e.getMessage(), e);
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    private static boolean m900c(UriRequest uriRequest) {
        if (uriRequest == null) {
            return false;
        }
        String responseHeader = uriRequest.getResponseHeader(C20552k.f63473V);
        if (responseHeader != null) {
            return responseHeader.contains(C20551j.f63434i);
        }
        String responseHeader2 = uriRequest.getResponseHeader("Content-Range");
        return responseHeader2 != null && responseHeader2.contains(C20551j.f63434i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.xutils.http.loader.Loader
    public File loadFromCache(DiskCacheEntity diskCacheEntity) throws Throwable {
        return LruDiskCache.getDiskCache(this.params.getCacheDirName()).getDiskCacheFile(diskCacheEntity.getKey());
    }
}
