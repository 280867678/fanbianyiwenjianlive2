package com.googlecode.mp4parser;

import com.googlecode.mp4parser.p254f.C7466c;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.googlecode.mp4parser.f */
/* loaded from: classes4.dex */
public class C7463f implements AbstractC7461e {

    /* renamed from: a */
    private static final int f24928a = 8192;

    /* renamed from: b */
    private RandomAccessFile f24929b;

    /* renamed from: c */
    private String f24930c;

    public C7463f(File file) throws IOException {
        this.f24929b = new RandomAccessFile(file, "r");
        this.f24930c = file.getName();
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public int mo45078a(ByteBuffer byteBuffer) throws IOException {
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[8192];
        int i = 0;
        int i2 = 0;
        while (i < remaining) {
            i2 = this.f24929b.read(bArr, 0, Math.min(remaining - i, 8192));
            if (i2 < 0) {
                break;
            }
            i += i2;
            byteBuffer.put(bArr, 0, i2);
        }
        if (i2 >= 0 || i != 0) {
            return i;
        }
        return -1;
    }

    /* renamed from: b */
    public int m45138b(ByteBuffer byteBuffer) throws IOException {
        byte[] bArr = new byte[byteBuffer.remaining()];
        int read = this.f24929b.read(bArr);
        byteBuffer.put(bArr, 0, read);
        return read;
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public long mo45082a() throws IOException {
        return this.f24929b.length();
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: b */
    public long mo45077b() throws IOException {
        return this.f24929b.getFilePointer();
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public void mo45081a(long j) throws IOException {
        this.f24929b.seek(j);
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public long mo45079a(long j, long j2, WritableByteChannel writableByteChannel) throws IOException {
        return writableByteChannel.write(mo45080a(j, j2));
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public ByteBuffer mo45080a(long j, long j2) throws IOException {
        this.f24929b.seek(j);
        byte[] bArr = new byte[C7466c.m45137a(j2)];
        this.f24929b.readFully(bArr);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24929b.close();
    }

    public String toString() {
        return this.f24930c;
    }
}
