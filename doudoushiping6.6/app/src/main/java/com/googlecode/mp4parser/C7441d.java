package com.googlecode.mp4parser;

import com.alipay.sdk.util.C2794j;
import com.googlecode.mp4parser.p254f.AbstractC7475j;
import com.googlecode.mp4parser.p254f.C7466c;
import com.googlecode.mp4parser.p254f.C7473i;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3905j;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: com.googlecode.mp4parser.d */
/* loaded from: classes4.dex */
public class C7441d implements AbstractC3905j, Closeable, Iterator<AbstractC3879d> {

    /* renamed from: a */
    private static final AbstractC3879d f24781a = new AbstractC7231a("eof ") { // from class: com.googlecode.mp4parser.d.1
        @Override // com.googlecode.mp4parser.AbstractC7231a
        /* renamed from: a */
        protected void mo45217a(ByteBuffer byteBuffer) {
        }

        @Override // com.googlecode.mp4parser.AbstractC7231a
        /* renamed from: b */
        protected void mo45216b(ByteBuffer byteBuffer) {
        }

        @Override // com.googlecode.mp4parser.AbstractC7231a
        /* renamed from: d */
        protected long mo45215d() {
            return 0L;
        }
    };

    /* renamed from: b */
    private static AbstractC7475j f24782b = AbstractC7475j.m45117a(C7441d.class);

    /* renamed from: r */
    protected AbstractC3924c f24784r;

    /* renamed from: s */
    protected AbstractC7461e f24785s;

    /* renamed from: t */
    AbstractC3879d f24786t = null;

    /* renamed from: u */
    long f24787u = 0;

    /* renamed from: v */
    long f24788v = 0;

    /* renamed from: w */
    long f24789w = 0;

    /* renamed from: c */
    private List<AbstractC3879d> f24783c = new ArrayList();

    @Override // com.p117c.p118a.p119a.AbstractC3905j
    /* renamed from: c */
    public List<AbstractC3879d> mo45220c() {
        if (this.f24785s == null || this.f24786t == f24781a) {
            return this.f24783c;
        }
        return new C7473i(this.f24783c, this);
    }

    @Override // com.p117c.p118a.p119a.AbstractC3905j
    /* renamed from: a */
    public void mo45222a(List<AbstractC3879d> list) {
        this.f24783c = new ArrayList(list);
        this.f24786t = f24781a;
        this.f24785s = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: u */
    public long m45219u() {
        long j = 0;
        for (int i = 0; i < mo45220c().size(); i++) {
            j += this.f24783c.get(i).mo44137f();
        }
        return j;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3905j
    /* renamed from: a */
    public <T extends AbstractC3879d> List<T> mo45090a(Class<T> cls) {
        List<AbstractC3879d> c = mo45220c();
        ArrayList arrayList = null;
        AbstractC3879d dVar = null;
        for (int i = 0; i < c.size(); i++) {
            AbstractC3879d dVar2 = c.get(i);
            if (cls.isInstance(dVar2)) {
                if (dVar == null) {
                    dVar = dVar2;
                } else {
                    if (arrayList == null) {
                        arrayList = new ArrayList(2);
                        arrayList.add(dVar);
                    }
                    arrayList.add(dVar2);
                }
            }
        }
        if (arrayList != null) {
            return arrayList;
        }
        if (dVar != null) {
            return Collections.singletonList(dVar);
        }
        return Collections.emptyList();
    }

    @Override // com.p117c.p118a.p119a.AbstractC3905j
    /* renamed from: a */
    public <T extends AbstractC3879d> List<T> mo45223a(Class<T> cls, boolean z) {
        ArrayList arrayList = new ArrayList(2);
        List<AbstractC3879d> c = mo45220c();
        for (int i = 0; i < c.size(); i++) {
            AbstractC3879d dVar = c.get(i);
            if (cls.isInstance(dVar)) {
                arrayList.add(dVar);
            }
            if (z && (dVar instanceof AbstractC3905j)) {
                arrayList.addAll(((AbstractC3905j) dVar).mo45223a(cls, z));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void mo45225a(AbstractC3879d dVar) {
        if (dVar != null) {
            this.f24783c = new ArrayList(mo45220c());
            dVar.mo44143a(this);
            this.f24783c.add(dVar);
        }
    }

    /* renamed from: a */
    public void mo45224a(AbstractC7461e eVar, long j, AbstractC3924c cVar) throws IOException {
        this.f24785s = eVar;
        long b = eVar.mo45077b();
        this.f24788v = b;
        this.f24787u = b;
        eVar.mo45081a(eVar.mo45077b() + j);
        this.f24789w = eVar.mo45077b();
        this.f24784r = cVar;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        AbstractC3879d dVar = this.f24786t;
        if (dVar == f24781a) {
            return false;
        }
        if (dVar != null) {
            return true;
        }
        try {
            this.f24786t = next();
            return true;
        } catch (NoSuchElementException unused) {
            this.f24786t = f24781a;
            return false;
        }
    }

    /* renamed from: v */
    public AbstractC3879d next() {
        AbstractC3879d a;
        AbstractC3879d dVar = this.f24786t;
        if (dVar == null || dVar == f24781a) {
            AbstractC7461e eVar = this.f24785s;
            if (eVar == null || this.f24787u >= this.f24789w) {
                this.f24786t = f24781a;
                throw new NoSuchElementException();
            }
            try {
                synchronized (eVar) {
                    this.f24785s.mo45081a(this.f24787u);
                    a = this.f24784r.mo57293a(this.f24785s, this);
                    this.f24787u = this.f24785s.mo45077b();
                }
                return a;
            } catch (EOFException unused) {
                throw new NoSuchElementException();
            } catch (IOException unused2) {
                throw new NoSuchElementException();
            }
        } else {
            this.f24786t = null;
            return dVar;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("[");
        for (int i = 0; i < this.f24783c.size(); i++) {
            if (i > 0) {
                sb.append(C2794j.f5764b);
            }
            sb.append(this.f24783c.get(i).toString());
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // com.p117c.p118a.p119a.AbstractC3905j
    /* renamed from: b */
    public final void mo45221b(WritableByteChannel writableByteChannel) throws IOException {
        for (AbstractC3879d dVar : mo45220c()) {
            dVar.mo44141a(writableByteChannel);
        }
    }

    @Override // com.p117c.p118a.p119a.AbstractC3905j
    /* renamed from: a */
    public ByteBuffer mo45226a(long j, long j2) throws IOException {
        ByteBuffer a;
        AbstractC7461e eVar = this.f24785s;
        if (eVar != null) {
            synchronized (eVar) {
                a = this.f24785s.mo45080a(this.f24788v + j, j2);
            }
            return a;
        }
        ByteBuffer allocate = ByteBuffer.allocate(C7466c.m45137a(j2));
        long j3 = j + j2;
        long j4 = 0;
        for (AbstractC3879d dVar : this.f24783c) {
            long f = dVar.mo44137f() + j4;
            if (f > j && j4 < j3) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                WritableByteChannel newChannel = Channels.newChannel(byteArrayOutputStream);
                dVar.mo44141a(newChannel);
                newChannel.close();
                if (j4 >= j && f <= j3) {
                    allocate.put(byteArrayOutputStream.toByteArray());
                } else if (j4 < j && f > j3) {
                    long j5 = j - j4;
                    allocate.put(byteArrayOutputStream.toByteArray(), C7466c.m45137a(j5), C7466c.m45137a((dVar.mo44137f() - j5) - (f - j3)));
                } else if (j4 < j && f <= j3) {
                    long j6 = j - j4;
                    allocate.put(byteArrayOutputStream.toByteArray(), C7466c.m45137a(j6), C7466c.m45137a(dVar.mo44137f() - j6));
                } else if (j4 >= j && f > j3) {
                    allocate.put(byteArrayOutputStream.toByteArray(), 0, C7466c.m45137a(dVar.mo44137f() - (f - j3)));
                }
            }
            j4 = f;
        }
        return (ByteBuffer) allocate.rewind();
    }

    public void close() throws IOException {
        this.f24785s.close();
    }
}
