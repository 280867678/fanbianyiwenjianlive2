package com.googlecode.mp4parser.p248c;

import com.googlecode.mp4parser.p235b.p245h.AbstractC7425c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* renamed from: com.googlecode.mp4parser.c.b */
/* loaded from: classes4.dex */
public class C7436b extends AbstractC7425c {

    /* renamed from: b */
    public static UUID f24774b = UUID.fromString("9A04F079-9840-4286-AB92-E65BE0885F95");

    /* renamed from: c */
    private long f24775c;

    /* renamed from: d */
    private List<AbstractC7437a> f24776d;

    static {
        f24743a.put(f24774b, C7436b.class);
    }

    @Override // com.googlecode.mp4parser.p235b.p245h.AbstractC7425c
    /* renamed from: a */
    public UUID mo45236a() {
        return f24774b;
    }

    @Override // com.googlecode.mp4parser.p235b.p245h.AbstractC7425c
    /* renamed from: a */
    public void mo45235a(ByteBuffer byteBuffer) {
        this.f24775c = C3928g.m57282a(byteBuffer);
        this.f24776d = AbstractC7437a.m45231a(byteBuffer, C3928g.m57277e(byteBuffer));
    }

    @Override // com.googlecode.mp4parser.p235b.p245h.AbstractC7425c
    /* renamed from: b */
    public ByteBuffer mo45233b() {
        int i = 6;
        for (AbstractC7437a aVar : this.f24776d) {
            i = i + 4 + aVar.mo45230a().rewind().limit();
        }
        ByteBuffer allocate = ByteBuffer.allocate(i);
        C3930i.m57256c(allocate, i);
        C3930i.m57257c(allocate, this.f24776d.size());
        for (AbstractC7437a aVar2 : this.f24776d) {
            C3930i.m57257c(allocate, aVar2.f24777a);
            C3930i.m57257c(allocate, aVar2.mo45230a().limit());
            allocate.put(aVar2.mo45230a());
        }
        return allocate;
    }

    /* renamed from: a */
    public void m45234a(List<AbstractC7437a> list) {
        this.f24776d = list;
    }

    /* renamed from: c */
    public List<AbstractC7437a> m45232c() {
        return Collections.unmodifiableList(this.f24776d);
    }

    @Override // com.googlecode.mp4parser.p235b.p245h.AbstractC7425c
    public String toString() {
        return "PlayReadyHeader{length=" + this.f24775c + ", recordCount=" + this.f24776d.size() + ", records=" + this.f24776d + '}';
    }

    /* renamed from: com.googlecode.mp4parser.c.b$a */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC7437a {

        /* renamed from: a */
        int f24777a;

        /* renamed from: a */
        public abstract ByteBuffer mo45230a();

        /* renamed from: a */
        public abstract void mo45228a(ByteBuffer byteBuffer);

        public AbstractC7437a(int i) {
            this.f24777a = i;
        }

        /* renamed from: a */
        public static List<AbstractC7437a> m45231a(ByteBuffer byteBuffer, int i) {
            AbstractC7437a aVar;
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                int e = C3928g.m57277e(byteBuffer);
                int e2 = C3928g.m57277e(byteBuffer);
                if (e == 1) {
                    aVar = new C7440c();
                } else if (e == 2) {
                    aVar = new C7438a(2);
                } else if (e != 3) {
                    aVar = new C7438a(e);
                } else {
                    aVar = new C7439b();
                }
                aVar.mo45228a((ByteBuffer) byteBuffer.slice().limit(e2));
                byteBuffer.position(byteBuffer.position() + e2);
                arrayList.add(aVar);
            }
            return arrayList;
        }

        public String toString() {
            return "PlayReadyRecord{type=" + this.f24777a + ", length=" + mo45230a().limit() + '}';
        }

        /* renamed from: com.googlecode.mp4parser.c.b$a$c */
        /* loaded from: classes4.dex */
        public static class C7440c extends AbstractC7437a {

            /* renamed from: b */
            String f24780b;

            public C7440c() {
                super(1);
            }

            @Override // com.googlecode.mp4parser.p248c.C7436b.AbstractC7437a
            /* renamed from: a */
            public void mo45228a(ByteBuffer byteBuffer) {
                try {
                    byte[] bArr = new byte[byteBuffer.slice().limit()];
                    byteBuffer.get(bArr);
                    this.f24780b = new String(bArr, "UTF-16LE");
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException(e);
                }
            }

            @Override // com.googlecode.mp4parser.p248c.C7436b.AbstractC7437a
            /* renamed from: a */
            public ByteBuffer mo45230a() {
                try {
                    return ByteBuffer.wrap(this.f24780b.getBytes("UTF-16LE"));
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException(e);
                }
            }

            /* renamed from: a */
            public void m45229a(String str) {
                this.f24780b = str;
            }

            /* renamed from: b */
            public String m45227b() {
                return this.f24780b;
            }

            @Override // com.googlecode.mp4parser.p248c.C7436b.AbstractC7437a
            public String toString() {
                return "RMHeader{length=" + mo45230a().limit() + ", header='" + this.f24780b + "'}";
            }
        }

        /* renamed from: com.googlecode.mp4parser.c.b$a$b */
        /* loaded from: classes4.dex */
        public static class C7439b extends AbstractC7437a {

            /* renamed from: b */
            ByteBuffer f24779b;

            public C7439b() {
                super(3);
            }

            @Override // com.googlecode.mp4parser.p248c.C7436b.AbstractC7437a
            /* renamed from: a */
            public void mo45228a(ByteBuffer byteBuffer) {
                this.f24779b = byteBuffer.duplicate();
            }

            @Override // com.googlecode.mp4parser.p248c.C7436b.AbstractC7437a
            /* renamed from: a */
            public ByteBuffer mo45230a() {
                return this.f24779b;
            }

            @Override // com.googlecode.mp4parser.p248c.C7436b.AbstractC7437a
            public String toString() {
                return "EmeddedLicenseStore{length=" + mo45230a().limit() + '}';
            }
        }

        /* renamed from: com.googlecode.mp4parser.c.b$a$a */
        /* loaded from: classes4.dex */
        public static class C7438a extends AbstractC7437a {

            /* renamed from: b */
            ByteBuffer f24778b;

            public C7438a(int i) {
                super(i);
            }

            @Override // com.googlecode.mp4parser.p248c.C7436b.AbstractC7437a
            /* renamed from: a */
            public void mo45228a(ByteBuffer byteBuffer) {
                this.f24778b = byteBuffer.duplicate();
            }

            @Override // com.googlecode.mp4parser.p248c.C7436b.AbstractC7437a
            /* renamed from: a */
            public ByteBuffer mo45230a() {
                return this.f24778b;
            }
        }
    }
}
