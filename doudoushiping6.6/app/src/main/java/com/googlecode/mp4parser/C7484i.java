package com.googlecode.mp4parser;

import com.googlecode.mp4parser.p254f.C7466c;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.googlecode.mp4parser.i */
/* loaded from: classes4.dex */
public class C7484i implements AbstractC7461e {

    /* renamed from: a */
    ByteBuffer f24973a;

    @Override // com.googlecode.mp4parser.AbstractC7461e, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    public C7484i(byte[] bArr) {
        this.f24973a = ByteBuffer.wrap(bArr);
    }

    public C7484i(ByteBuffer byteBuffer) {
        this.f24973a = byteBuffer;
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public int mo45078a(ByteBuffer byteBuffer) throws IOException {
        if (this.f24973a.remaining() == 0 && byteBuffer.remaining() != 0) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), this.f24973a.remaining());
        if (byteBuffer.hasArray()) {
            byteBuffer.put(this.f24973a.array(), this.f24973a.position(), min);
            ByteBuffer byteBuffer2 = this.f24973a;
            byteBuffer2.position(byteBuffer2.position() + min);
        } else {
            byte[] bArr = new byte[min];
            this.f24973a.get(bArr);
            byteBuffer.put(bArr);
        }
        return min;
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public long mo45082a() throws IOException {
        return this.f24973a.capacity();
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: b */
    public long mo45077b() throws IOException {
        return this.f24973a.position();
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public void mo45081a(long j) throws IOException {
        this.f24973a.position(C7466c.m45137a(j));
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public long mo45079a(long j, long j2, WritableByteChannel writableByteChannel) throws IOException {
        return writableByteChannel.write((ByteBuffer) ((ByteBuffer) this.f24973a.position(C7466c.m45137a(j))).slice().limit(C7466c.m45137a(j2)));
    }

    @Override // com.googlecode.mp4parser.AbstractC7461e
    /* renamed from: a */
    public ByteBuffer mo45080a(long j, long j2) throws IOException {
        int position = this.f24973a.position();
        this.f24973a.position(C7466c.m45137a(j));
        ByteBuffer slice = this.f24973a.slice();
        slice.limit(C7466c.m45137a(j2));
        this.f24973a.position(position);
        return slice;
    }
}
