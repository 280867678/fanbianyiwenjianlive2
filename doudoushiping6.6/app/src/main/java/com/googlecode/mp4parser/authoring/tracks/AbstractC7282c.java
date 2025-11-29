package com.googlecode.mp4parser.authoring.tracks;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.authoring.AbstractC7234a;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.C7258g;
import com.googlecode.mp4parser.authoring.C7260i;
import com.p117c.p118a.p119a.C3831ar;
import com.p117c.p118a.p119a.C3903i;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.c */
/* loaded from: classes4.dex */
public abstract class AbstractC7282c extends AbstractC7234a {

    /* renamed from: d */
    static int f24208d = 67107840;

    /* renamed from: e_ */
    protected long[] f24209e_;

    /* renamed from: f_ */
    protected List<C3903i.C3904a> f24210f_ = new ArrayList();

    /* renamed from: g_ */
    protected List<C3831ar.C3832a> f24211g_ = new ArrayList();

    /* renamed from: h_ */
    protected List<Integer> f24212h_ = new ArrayList();

    /* renamed from: i_ */
    C7260i f24213i_ = new C7260i();

    /* renamed from: j */
    private AbstractC7461e f24214j;

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: o */
    public C7260i mo45729o() {
        return this.f24213i_;
    }

    public AbstractC7282c(AbstractC7461e eVar) {
        super(eVar.toString());
        this.f24214j = eVar;
    }

    /* renamed from: com.googlecode.mp4parser.authoring.tracks.c$a */
    /* loaded from: classes4.dex */
    public static class C7283a {

        /* renamed from: a */
        long f24215a = 0;

        /* renamed from: b */
        int f24216b = 0;

        /* renamed from: c */
        AbstractC7461e f24217c;

        /* renamed from: d */
        ByteBuffer f24218d;

        /* renamed from: e */
        long f24219e;

        /* renamed from: a */
        public void m45801a() throws IOException {
            AbstractC7461e eVar = this.f24217c;
            this.f24218d = eVar.mo45080a(this.f24215a, Math.min(eVar.mo45082a() - this.f24215a, AbstractC7282c.f24208d));
        }

        public C7283a(AbstractC7461e eVar) throws IOException {
            this.f24217c = eVar;
            m45801a();
        }

        /* renamed from: b */
        public boolean m45800b() throws IOException {
            int limit = this.f24218d.limit();
            int i = this.f24216b;
            if (limit - i >= 3) {
                return this.f24218d.get(i) == 0 && this.f24218d.get(this.f24216b + 1) == 0 && this.f24218d.get(this.f24216b + 2) == 1;
            }
            if (this.f24215a + i + 3 < this.f24217c.mo45082a()) {
                return false;
            }
            throw new EOFException();
        }

        /* renamed from: c */
        public boolean m45799c() throws IOException {
            int limit = this.f24218d.limit();
            int i = this.f24216b;
            if (limit - i >= 3) {
                if (this.f24218d.get(i) == 0 && this.f24218d.get(this.f24216b + 1) == 0) {
                    return this.f24218d.get(this.f24216b + 2) == 0 || this.f24218d.get(this.f24216b + 2) == 1;
                }
                return false;
            } else if (this.f24215a + i + 3 > this.f24217c.mo45082a()) {
                return this.f24215a + ((long) this.f24216b) == this.f24217c.mo45082a();
            } else {
                this.f24215a = this.f24219e;
                this.f24216b = 0;
                m45801a();
                return m45799c();
            }
        }

        /* renamed from: d */
        public void m45798d() {
            this.f24216b++;
        }

        /* renamed from: e */
        public void m45797e() {
            this.f24216b += 3;
            this.f24219e = this.f24215a + this.f24216b;
        }

        /* renamed from: f */
        public ByteBuffer m45796f() {
            long j = this.f24219e;
            long j2 = this.f24215a;
            if (j >= j2) {
                this.f24218d.position((int) (j - j2));
                ByteBuffer slice = this.f24218d.slice();
                slice.limit((int) (this.f24216b - (this.f24219e - this.f24215a)));
                return slice;
            }
            throw new RuntimeException("damn! NAL exceeds buffer");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public ByteBuffer m45805a(C7283a aVar) throws IOException {
        while (!aVar.m45800b()) {
            try {
                aVar.m45798d();
            } catch (EOFException unused) {
                return null;
            }
        }
        aVar.m45797e();
        while (!aVar.m45799c()) {
            aVar.m45798d();
        }
        return aVar.m45796f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public AbstractC7257f m45802a(List<? extends ByteBuffer> list) {
        byte[] bArr = new byte[list.size() * 4];
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        for (ByteBuffer byteBuffer : list) {
            wrap.putInt(byteBuffer.remaining());
        }
        ByteBuffer[] byteBufferArr = new ByteBuffer[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            int i2 = i * 2;
            byteBufferArr[i2] = ByteBuffer.wrap(bArr, i * 4, 4);
            byteBufferArr[i2 + 1] = list.get(i);
        }
        return new C7258g(byteBufferArr);
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: m */
    public long[] mo45731m() {
        return this.f24209e_;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: a */
    public List<C3903i.C3904a> mo45737a() {
        return this.f24210f_;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: b */
    public long[] mo45736b() {
        long[] jArr = new long[this.f24212h_.size()];
        for (int i = 0; i < this.f24212h_.size(); i++) {
            jArr[i] = this.f24212h_.get(i).intValue();
        }
        return jArr;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractC7234a, com.googlecode.mp4parser.authoring.AbstractC7259h
    /* renamed from: c */
    public List<C3831ar.C3832a> mo45735c() {
        return this.f24211g_;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static InputStream m45804a(InputStream inputStream) {
        return new C7293k(inputStream);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static byte[] m45803a(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        byte[] bArr = new byte[duplicate.remaining()];
        duplicate.get(bArr, 0, bArr.length);
        return bArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24214j.close();
    }
}
