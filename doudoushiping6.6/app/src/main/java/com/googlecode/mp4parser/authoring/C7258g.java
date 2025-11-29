package com.googlecode.mp4parser.authoring;

import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.p119a.AbstractC3905j;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.googlecode.mp4parser.authoring.g */
/* loaded from: classes4.dex */
public class C7258g implements AbstractC7257f {

    /* renamed from: a */
    private final long f23955a;

    /* renamed from: b */
    private final long f23956b;

    /* renamed from: c */
    private ByteBuffer[] f23957c;

    /* renamed from: d */
    private final AbstractC3905j f23958d;

    public C7258g(ByteBuffer byteBuffer) {
        this.f23955a = -1L;
        this.f23956b = byteBuffer.limit();
        this.f23957c = new ByteBuffer[]{byteBuffer};
        this.f23958d = null;
    }

    public C7258g(ByteBuffer[] byteBufferArr) {
        this.f23955a = -1L;
        int i = 0;
        for (ByteBuffer byteBuffer : byteBufferArr) {
            i += byteBuffer.remaining();
        }
        this.f23956b = i;
        this.f23957c = byteBufferArr;
        this.f23958d = null;
    }

    public C7258g(long j, long j2, ByteBuffer byteBuffer) {
        this.f23955a = j;
        this.f23956b = j2;
        this.f23957c = new ByteBuffer[]{byteBuffer};
        this.f23958d = null;
    }

    public C7258g(long j, long j2, AbstractC3905j jVar) {
        this.f23955a = j;
        this.f23956b = j2;
        this.f23957c = null;
        this.f23958d = jVar;
    }

    /* renamed from: c */
    protected void m45872c() {
        if (this.f23957c == null) {
            AbstractC3905j jVar = this.f23958d;
            if (jVar != null) {
                try {
                    this.f23957c = new ByteBuffer[]{jVar.mo45226a(this.f23955a, this.f23956b)};
                } catch (IOException e) {
                    throw new RuntimeException("couldn't read sample " + this, e);
                }
            } else {
                throw new RuntimeException("Missing parent container, can't read sample " + this);
            }
        }
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
    /* renamed from: a */
    public void mo45516a(WritableByteChannel writableByteChannel) throws IOException {
        m45872c();
        for (ByteBuffer byteBuffer : this.f23957c) {
            writableByteChannel.write(byteBuffer.duplicate());
        }
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
    /* renamed from: a */
    public long mo45517a() {
        return this.f23956b;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
    /* renamed from: b */
    public ByteBuffer mo45515b() {
        m45872c();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C7466c.m45137a(this.f23956b)]);
        for (ByteBuffer byteBuffer : this.f23957c) {
            wrap.put(byteBuffer.duplicate());
        }
        wrap.rewind();
        return wrap;
    }

    public String toString() {
        return "SampleImpl{offset=" + this.f23955a + "{size=" + this.f23956b + '}';
    }
}
