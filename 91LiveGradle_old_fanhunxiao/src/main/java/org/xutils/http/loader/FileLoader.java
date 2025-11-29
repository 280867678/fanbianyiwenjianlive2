package org.xutils.http.loader;

import android.text.TextUtils;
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
import org.xutils.cache.DiskCacheEntity;
import org.xutils.cache.DiskCacheFile;
import org.xutils.cache.LruDiskCache;
import org.xutils.common.Callback;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.common.util.ProcessLock;
import org.xutils.http.RequestParams;
import org.xutils.http.request.UriRequest;
import org.xutils.p122ex.FileLockedException;
import org.xutils.p122ex.HttpException;

public class FileLoader extends Loader<File> {
    private long contentLength;
    private DiskCacheFile diskCacheFile;
    private boolean isAutoRename;
    private boolean isAutoResume;
    private String responseFileName;
    private String saveFilePath;
    private String tempSaveFilePath;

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
            this.isAutoResume = requestParams.isAutoResume();
            this.isAutoRename = requestParams.isAutoRename();
        }
    }

    @Override // org.xutils.http.loader.Loader
    public File load(InputStream inputStream) throws Throwable {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        FileInputStream fileInputStream;
        Throwable th2;
        BufferedOutputStream bufferedOutputStream3 = null;
        try {
            File file = new File(this.tempSaveFilePath);
            if (file.isDirectory()) {
                IOUtil.deleteFileOrDir(file);
            }
            if (!file.exists()) {
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    if (!parentFile.mkdirs()) {
                        throw new IOException("can not create dir: " + parentFile.getAbsolutePath());
                    }
                }
            }
            long length = file.length();
            if (this.isAutoResume && length > 0) {
                long j = length - 512;
                if (j > 0) {
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            if (Arrays.equals(IOUtil.readBytes(inputStream, 0, 512), IOUtil.readBytes(fileInputStream, j, 512))) {
                                this.contentLength -= 512;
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
                    } catch (Throwable th4) {
                        th2 = th4;
                        fileInputStream = null;
                        IOUtil.closeQuietly(fileInputStream);
                        throw th2;
                    }
                } else {
                    IOUtil.deleteFileOrDir(file);
                    throw new RuntimeException("need retry");
                }
            }
            if (this.isAutoResume) {
                fileOutputStream = new FileOutputStream(file, true);
            } else {
                fileOutputStream = new FileOutputStream(file);
                length = 0;
            }
            long j2 = this.contentLength + length;
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
            } catch (Throwable th5) {
                th = th5;
                IOUtil.closeQuietly(bufferedInputStream);
                IOUtil.closeQuietly(bufferedOutputStream3);
                throw th;
            }
            try {
                if (this.progressHandler != null) {
                    bufferedOutputStream2 = bufferedOutputStream;
                    try {
                        if (!this.progressHandler.updateProgress(j2, length, true)) {
                            throw new Callback.CancelledException("download stopped!");
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedOutputStream3 = bufferedOutputStream2;
                        IOUtil.closeQuietly(bufferedInputStream);
                        IOUtil.closeQuietly(bufferedOutputStream3);
                        throw th;
                    }
                } else {
                    bufferedOutputStream2 = bufferedOutputStream;
                }
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = bufferedInputStream.read(bArr);
                    if (read == -1) {
                        bufferedOutputStream2.flush();
                        if (this.diskCacheFile != null) {
                            file = this.diskCacheFile.commit();
                        }
                        if (this.progressHandler != null) {
                            this.progressHandler.updateProgress(j2, length, true);
                        }
                        IOUtil.closeQuietly(bufferedInputStream);
                        IOUtil.closeQuietly(bufferedOutputStream2);
                        return autoRename(file);
                    } else if (file.getParentFile().exists()) {
                        bufferedOutputStream2.write(bArr, 0, read);
                        length = ((long) read) + length;
                        if (this.progressHandler != null) {
                            if (!this.progressHandler.updateProgress(j2, length, false)) {
                                bufferedOutputStream2.flush();
                                throw new Callback.CancelledException("download stopped!");
                            }
                        }
                    } else {
                        file.getParentFile().mkdirs();
                        throw new IOException("parent be deleted!");
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedOutputStream2 = bufferedOutputStream;
                bufferedOutputStream3 = bufferedOutputStream2;
                IOUtil.closeQuietly(bufferedInputStream);
                IOUtil.closeQuietly(bufferedOutputStream3);
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            bufferedInputStream = null;
            IOUtil.closeQuietly(bufferedInputStream);
            IOUtil.closeQuietly(bufferedOutputStream3);
            throw th;
        }
    }

    @Override // org.xutils.http.loader.Loader
    public File load(UriRequest uriRequest) throws Throwable {
        File file;
        File file2;
        ProcessLock processLock = null;
        try {
            this.saveFilePath = this.params.getSaveFilePath();
            this.diskCacheFile = null;
            if (!TextUtils.isEmpty(this.saveFilePath)) {
                this.tempSaveFilePath = this.saveFilePath + ".tmp";
            } else if (this.progressHandler == null || this.progressHandler.updateProgress(0, 0, false)) {
                initDiskCacheFile(uriRequest);
            } else {
                throw new Callback.CancelledException("download stopped!");
            }
            if (this.progressHandler == null || this.progressHandler.updateProgress(0, 0, false)) {
                processLock = ProcessLock.tryLock(this.saveFilePath + "_lock", true);
                if (processLock == null || !processLock.isValid()) {
                    throw new FileLockedException("download exists: " + this.saveFilePath);
                }
                this.params = uriRequest.getParams();
                long j = 0;
                if (this.isAutoResume) {
                    File file3 = new File(this.tempSaveFilePath);
                    long length = file3.length();
                    if (length <= 512) {
                        IOUtil.deleteFileOrDir(file3);
                    } else {
                        j = length - 512;
                    }
                }
                RequestParams requestParams = this.params;
                requestParams.setHeader("RANGE", "bytes=" + j + "-");
                if (this.progressHandler == null || this.progressHandler.updateProgress(0, 0, false)) {
                    uriRequest.sendRequest();
                    this.contentLength = uriRequest.getContentLength();
                    if (this.isAutoRename) {
                        this.responseFileName = getResponseFileName(uriRequest);
                    }
                    if (this.isAutoResume) {
                        this.isAutoResume = isSupportRange(uriRequest);
                    }
                    if (this.progressHandler == null || this.progressHandler.updateProgress(0, 0, false)) {
                        if (this.diskCacheFile != null) {
                            DiskCacheEntity cacheEntity = this.diskCacheFile.getCacheEntity();
                            cacheEntity.setLastAccess(System.currentTimeMillis());
                            cacheEntity.setEtag(uriRequest.getETag());
                            cacheEntity.setExpires(uriRequest.getExpiration());
                            cacheEntity.setLastModify(new Date(uriRequest.getLastModified()));
                        }
                        file = load(uriRequest.getInputStream());
                        IOUtil.closeQuietly(processLock);
                        IOUtil.closeQuietly(this.diskCacheFile);
                        return file;
                    }
                    throw new Callback.CancelledException("download stopped!");
                }
                throw new Callback.CancelledException("download stopped!");
            }
            throw new Callback.CancelledException("download stopped!");
        } catch (HttpException e) {
            if (e.getCode() == 416) {
                if (this.diskCacheFile != null) {
                    file2 = this.diskCacheFile.commit();
                } else {
                    file2 = new File(this.tempSaveFilePath);
                }
                if (file2 == null || !file2.exists()) {
                    IOUtil.deleteFileOrDir(file2);
                    throw new IllegalStateException("cache file not found" + uriRequest.getCacheKey());
                }
                if (this.isAutoRename) {
                    this.responseFileName = getResponseFileName(uriRequest);
                }
                file = autoRename(file2);
            } else {
                throw e;
            }
        } catch (Throwable th) {
            IOUtil.closeQuietly((Closeable) null);
            IOUtil.closeQuietly(this.diskCacheFile);
            throw th;
        }
    }

    private void initDiskCacheFile(UriRequest uriRequest) throws Throwable {
        DiskCacheEntity diskCacheEntity = new DiskCacheEntity();
        diskCacheEntity.setKey(uriRequest.getCacheKey());
        this.diskCacheFile = LruDiskCache.getDiskCache(this.params.getCacheDirName()).createDiskCacheFile(diskCacheEntity);
        DiskCacheFile diskCacheFile2 = this.diskCacheFile;
        if (diskCacheFile2 != null) {
            this.saveFilePath = diskCacheFile2.getAbsolutePath();
            this.tempSaveFilePath = this.saveFilePath;
            this.isAutoRename = false;
            return;
        }
        throw new IOException("create cache file error:" + uriRequest.getCacheKey());
    }

    private File autoRename(File file) {
        if (this.isAutoRename && file.exists() && !TextUtils.isEmpty(this.responseFileName)) {
            File file2 = new File(file.getParent(), this.responseFileName);
            while (file2.exists()) {
                String parent = file.getParent();
                file2 = new File(parent, System.currentTimeMillis() + this.responseFileName);
            }
            return file.renameTo(file2) ? file2 : file;
        } else if (this.saveFilePath.equals(this.tempSaveFilePath)) {
            return file;
        } else {
            File file3 = new File(this.saveFilePath);
            return file.renameTo(file3) ? file3 : file;
        }
    }

    private static String getResponseFileName(UriRequest uriRequest) {
        int indexOf;
        if (uriRequest == null) {
            return null;
        }
        String responseHeader = uriRequest.getResponseHeader("Content-Disposition");
        if (!TextUtils.isEmpty(responseHeader) && (indexOf = responseHeader.indexOf("filename=")) > 0) {
            int i = indexOf + 9;
            int indexOf2 = responseHeader.indexOf(";", i);
            if (indexOf2 < 0) {
                indexOf2 = responseHeader.length();
            }
            if (indexOf2 > i) {
                try {
                    String decode = URLDecoder.decode(responseHeader.substring(i, indexOf2), uriRequest.getParams().getCharset());
                    return (!decode.startsWith("\"") || !decode.endsWith("\"")) ? decode : decode.substring(1, decode.length() - 1);
                } catch (UnsupportedEncodingException e) {
                    LogUtil.m3353e(e.getMessage(), e);
                }
            }
        }
        return null;
    }

    private static boolean isSupportRange(UriRequest uriRequest) {
        if (uriRequest == null) {
            return false;
        }
        String responseHeader = uriRequest.getResponseHeader("Accept-Ranges");
        if (responseHeader != null) {
            return responseHeader.contains("bytes");
        }
        String responseHeader2 = uriRequest.getResponseHeader("Content-Range");
        if (responseHeader2 == null || !responseHeader2.contains("bytes")) {
            return false;
        }
        return true;
    }

    @Override // org.xutils.http.loader.Loader
    public File loadFromCache(DiskCacheEntity diskCacheEntity) throws Throwable {
        return LruDiskCache.getDiskCache(this.params.getCacheDirName()).getDiskCacheFile(diskCacheEntity.getKey());
    }
}
