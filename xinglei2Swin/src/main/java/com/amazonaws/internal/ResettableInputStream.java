package com.amazonaws.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

public class ResettableInputStream extends ReleasableInputStream {
    private static final Log log = LogFactory.getLog(ResettableInputStream.class);
    private final File file;
    private final FileChannel fileChannel;
    private final FileInputStream fis;
    private long markPos;

    public final boolean markSupported() {
        return true;
    }

    public ResettableInputStream(File file) throws IOException {
        this(new FileInputStream(file), file);
    }

    public ResettableInputStream(FileInputStream fileInputStream) throws IOException {
        this(fileInputStream, null);
    }

    private ResettableInputStream(FileInputStream fileInputStream, File file) throws IOException {
        super(fileInputStream);
        this.file = file;
        this.fis = fileInputStream;
        this.fileChannel = fileInputStream.getChannel();
        this.markPos = this.fileChannel.position();
    }

    public void mark(int i) {
        abortIfNeeded();
        try {
            this.markPos = this.fileChannel.position();
            if (log.isTraceEnabled() != 0) {
                i = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("File input stream marked at position ");
                stringBuilder.append(this.markPos);
                i.trace(stringBuilder.toString());
            }
        } catch (int i2) {
            throw new AmazonClientException("Failed to mark the file position", i2);
        }
    }

    public void reset() throws IOException {
        abortIfNeeded();
        this.fileChannel.position(this.markPos);
        if (log.isTraceEnabled()) {
            Log log = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Reset to position ");
            stringBuilder.append(this.markPos);
            log.trace(stringBuilder.toString());
        }
    }

    public int available() throws IOException {
        abortIfNeeded();
        return this.fis.available();
    }

    public int read() throws IOException {
        abortIfNeeded();
        return this.fis.read();
    }

    public long skip(long j) throws IOException {
        abortIfNeeded();
        return this.fis.skip(j);
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        abortIfNeeded();
        return this.fis.read(bArr, i, i2);
    }

    public File getFile() {
        return this.file;
    }

    public static ResettableInputStream newResettableInputStream(File file) {
        return newResettableInputStream(file, null);
    }

    public static ResettableInputStream newResettableInputStream(File file, String str) {
        try {
            return new ResettableInputStream(file);
        } catch (Throwable e) {
            throw (str == null ? new AmazonClientException(e) : new AmazonClientException(str, e));
        }
    }

    public static ResettableInputStream newResettableInputStream(FileInputStream fileInputStream) {
        return newResettableInputStream(fileInputStream, null);
    }

    public static ResettableInputStream newResettableInputStream(FileInputStream fileInputStream, String str) {
        try {
            return new ResettableInputStream(fileInputStream);
        } catch (FileInputStream fileInputStream2) {
            throw new AmazonClientException(str, fileInputStream2);
        }
    }
}
