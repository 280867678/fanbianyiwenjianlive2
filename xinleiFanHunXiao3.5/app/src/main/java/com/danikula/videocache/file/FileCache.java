package com.danikula.videocache.file;

import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.danikula.videocache.server.Cache;
import com.danikula.videocache.server.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import timber.log.Timber;

/* loaded from: classes7.dex */
public class FileCache implements Cache {
    private static final String TEMP_POSTFIX = ".download";
    public RandomAccessFile dataFile;
    private final DiskUsage diskUsage;
    public File file;

    public FileCache(File file) throws ProxyCacheException {
        this(file, new UnlimitedDiskUsage());
    }

    public FileCache(File file, DiskUsage diskUsage) throws ProxyCacheException {
        File file2;
        try {
            if (diskUsage != null) {
                this.diskUsage = diskUsage;
                Files.makeDir(file.getParentFile());
                String name = file.getName();
                if (file.exists() && name.endsWith(".m3u8") && !ProxyCacheDefaultManager.getInstance().isDownloadPlay()) {
                    file.delete();
                }
                boolean exists = file.exists();
                if (exists) {
                    file2 = file;
                } else {
                    File parentFile = file.getParentFile();
                    file2 = new File(parentFile, name + TEMP_POSTFIX);
                }
                this.file = file2;
                this.dataFile = new RandomAccessFile(this.file, exists ? "r" : "rw");
                return;
            }
            throw new NullPointerException();
        } catch (IOException e) {
            e.printStackTrace();
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e);
        } catch (Exception e2) {
            e2.printStackTrace();
            throw new ProxyCacheException("Error using file " + file + " as disc cache", e2);
        }
    }

    @Override // com.danikula.videocache.server.Cache
    public synchronized long available() throws ProxyCacheException {
        try {
        } catch (IOException e) {
            throw new ProxyCacheException("Error reading length of file " + this.file, e);
        } catch (Exception e2) {
            e2.printStackTrace();
            throw new ProxyCacheException("Error reading length of file " + this.file, e2);
        }
        return (int) this.dataFile.length();
    }

    @Override // com.danikula.videocache.server.Cache
    public synchronized int read(byte[] bArr, long j, int i) throws ProxyCacheException {
        try {
            try {
                this.dataFile.seek(j);
            } catch (IOException e) {
                throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(available()), Integer.valueOf(bArr.length)), e);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            throw new ProxyCacheException(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(available()), Integer.valueOf(bArr.length)), e2);
        }
        return this.dataFile.read(bArr, 0, i);
    }

    @Override // com.danikula.videocache.server.Cache
    public synchronized void append(byte[] bArr, int i) throws ProxyCacheException {
        try {
            if (!isCompleted()) {
                this.dataFile.seek(available());
                this.dataFile.write(bArr, 0, i);
            } else {
                throw new ProxyCacheException("Error append cache: cache file " + this.file + " is completed!");
            }
        } catch (IOException e) {
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.dataFile, Integer.valueOf(bArr.length)), e);
        } catch (Exception e2) {
            e2.printStackTrace();
            throw new ProxyCacheException(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.dataFile, Integer.valueOf(bArr.length)), e2);
        }
    }

    @Override // com.danikula.videocache.server.Cache
    public synchronized void close() throws ProxyCacheException {
        try {
            this.dataFile.close();
            this.diskUsage.touch(this.file);
        } catch (IOException e) {
            throw new ProxyCacheException("Error closing file " + this.file, e);
        } catch (Exception e2) {
            e2.printStackTrace();
            throw new ProxyCacheException("Error closing file " + this.file, e2);
        }
    }

    @Override // com.danikula.videocache.server.Cache
    public synchronized void complete() throws ProxyCacheException {
        if (!isCompleted()) {
            close();
            File file = new File(this.file.getParentFile(), this.file.getName().substring(0, this.file.getName().length() - 9));
            if (this.file.renameTo(file)) {
                this.file = file;
                try {
                    try {
                        this.dataFile = new RandomAccessFile(this.file, "r");
                        this.diskUsage.touch(this.file);
                    } catch (Exception e) {
                        e.printStackTrace();
                        throw new ProxyCacheException("Error opening " + this.file + " as disc cache", e);
                    }
                } catch (IOException e2) {
                    throw new ProxyCacheException("Error opening " + this.file + " as disc cache", e2);
                }
            } else {
                throw new ProxyCacheException("Error renaming file " + this.file + " to " + file + " for completion!");
            }
        }
    }

    @Override // com.danikula.videocache.server.Cache
    public synchronized boolean isCompleted() {
        return !isTempFile(this.file);
    }

    public File getFile() {
        return this.file;
    }

    private boolean isTempFile(File file) {
        return file.getName().endsWith(TEMP_POSTFIX);
    }

    @Override // com.danikula.videocache.server.Cache
    public void removeCache() {
        if (this.file != null && !isCompleted()) {
            try {
                if (this.file.exists()) {
                    Timber.Tree tag = Timber.tag("TTT");
                    tag.mo18i("delete cache file:" + this.file.getName(), new Object[0]);
                    this.file.delete();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
