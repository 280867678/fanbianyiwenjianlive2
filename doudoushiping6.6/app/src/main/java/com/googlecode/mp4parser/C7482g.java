package com.googlecode.mp4parser;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.googlecode.mp4parser.g */
/* loaded from: classes4.dex */
public class C7482g implements AbstractC7461e {

    /* renamed from: a */
    FileChannel f24968a;

    /* renamed from: b */
    String f24969b;

    public C7482g(File file) throws FileNotFoundException {
        this.f24968a = new FileInputStream(file).getChannel();
        this.f24969b = file.getName();
    }

    public C7482g(String str) throws FileNotFoundException {
        File file = new File(str);
        this.f24968a = new FileInputStream(file).getChannel();
        this.f24969b = file.getName();
    }

    public C7482g(FileChannel fileChannel) {
        this.f24968a = fileChannel;
        this.f24969b = "unknown";
    }

    public C7482g(FileChannel fileChannel, String str) {
        this.f24968a = fileChannel;
        this.f24969b = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public int mo45078a(ByteBuffer byteBuffer) throws IOException {
        return this.f24968a.read(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public long mo45082a() throws IOException {
        return this.f24968a.size();
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: b */
    public long mo45077b() throws IOException {
        return this.f24968a.position();
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public void mo45081a(long j) throws IOException {
        this.f24968a.position(j);
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public long mo45079a(long j, long j2, WritableByteChannel writableByteChannel) throws IOException {
        return this.f24968a.transferTo(j, j2, writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public ByteBuffer mo45080a(long j, long j2) throws IOException {
        return this.f24968a.map(FileChannel.MapMode.READ_ONLY, j, j2);
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24968a.close();
    }

    public String toString() {
        return this.f24969b;
    }
}
