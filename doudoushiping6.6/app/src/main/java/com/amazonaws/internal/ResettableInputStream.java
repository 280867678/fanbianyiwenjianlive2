package com.amazonaws.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: classes2.dex */
public class ResettableInputStream extends ReleasableInputStream {

    /* renamed from: a */
    private static final Log f6347a = LogFactory.m65837a(ResettableInputStream.class);

    /* renamed from: b */
    private final File f6348b;

    /* renamed from: c */
    private final FileInputStream f6349c;

    /* renamed from: d */
    private final FileChannel f6350d;

    /* renamed from: e */
    private long f6351e;

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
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
        this.f6348b = file;
        this.f6349c = fileInputStream;
        this.f6350d = fileInputStream.getChannel();
        this.f6351e = this.f6350d.position();
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        m65899f();
        try {
            this.f6351e = this.f6350d.position();
            if (f6347a.mo65845d()) {
                Log log = f6347a;
                log.mo65853a("File input stream marked at position " + this.f6351e);
            }
        } catch (IOException e) {
            throw new AmazonClientException("Failed to mark the file position", e);
        }
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        m65899f();
        this.f6350d.position(this.f6351e);
        if (f6347a.mo65845d()) {
            Log log = f6347a;
            log.mo65853a("Reset to position " + this.f6351e);
        }
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        m65899f();
        return this.f6349c.available();
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        m65899f();
        return this.f6349c.read();
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        m65899f();
        return this.f6349c.skip(j);
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        m65899f();
        return this.f6349c.read(bArr, i, i2);
    }

    /* renamed from: e */
    public File m65904e() {
        return this.f6348b;
    }

    /* renamed from: a */
    public static ResettableInputStream m65908a(File file) {
        return m65907a(file, (String) null);
    }

    /* renamed from: a */
    public static ResettableInputStream m65907a(File file, String str) {
        try {
            return new ResettableInputStream(file);
        } catch (IOException e) {
            if (str == null) {
                throw new AmazonClientException(e);
            }
            throw new AmazonClientException(str, e);
        }
    }

    /* renamed from: a */
    public static ResettableInputStream m65906a(FileInputStream fileInputStream) {
        return m65905a(fileInputStream, (String) null);
    }

    /* renamed from: a */
    public static ResettableInputStream m65905a(FileInputStream fileInputStream, String str) {
        try {
            return new ResettableInputStream(fileInputStream);
        } catch (IOException e) {
            throw new AmazonClientException(str, e);
        }
    }
}
