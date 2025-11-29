package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.c.a.a.r */
/* loaded from: classes2.dex */
public class C3913r extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11545a = "elst";

    /* renamed from: b */
    private List<C3914a> f11546b = new LinkedList();

    public C3913r() {
        super(f11545a);
    }

    /* renamed from: c */
    public List<C3914a> m57329c() {
        return this.f11546b;
    }

    /* renamed from: a */
    public void m57330a(List<C3914a> list) {
        this.f11546b = list;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        int i;
        if (mo45085n_() == 1) {
            i = this.f11546b.size() * 20;
        } else {
            i = this.f11546b.size() * 12;
        }
        return i + 8;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        int a = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        this.f11546b = new LinkedList();
        for (int i = 0; i < a; i++) {
            this.f11546b.add(new C3914a(this, byteBuffer));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11546b.size());
        for (C3914a aVar : this.f11546b) {
            aVar.m57325a(byteBuffer);
        }
    }

    public String toString() {
        return "EditListBox{entries=" + this.f11546b + '}';
    }

    /* renamed from: com.c.a.a.r$a */
    /* loaded from: classes2.dex */
    public static class C3914a {

        /* renamed from: a */
        C3913r f11547a;

        /* renamed from: b */
        private long f11548b;

        /* renamed from: c */
        private long f11549c;

        /* renamed from: d */
        private double f11550d;

        public C3914a(C3913r rVar, long j, long j2, double d) {
            this.f11548b = j;
            this.f11549c = j2;
            this.f11550d = d;
            this.f11547a = rVar;
        }

        public C3914a(C3913r rVar, ByteBuffer byteBuffer) {
            if (rVar.mo45085n_() == 1) {
                this.f11548b = C3928g.m57274h(byteBuffer);
                this.f11549c = byteBuffer.getLong();
                this.f11550d = C3928g.m57273i(byteBuffer);
            } else {
                this.f11548b = C3928g.m57280b(byteBuffer);
                this.f11549c = byteBuffer.getInt();
                this.f11550d = C3928g.m57273i(byteBuffer);
            }
            this.f11547a = rVar;
        }

        /* renamed from: a */
        public long m57328a() {
            return this.f11548b;
        }

        /* renamed from: a */
        public void m57326a(long j) {
            this.f11548b = j;
        }

        /* renamed from: b */
        public long m57324b() {
            return this.f11549c;
        }

        /* renamed from: b */
        public void m57323b(long j) {
            this.f11549c = j;
        }

        /* renamed from: c */
        public double m57322c() {
            return this.f11550d;
        }

        /* renamed from: a */
        public void m57327a(double d) {
            this.f11550d = d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C3914a aVar = (C3914a) obj;
            return this.f11549c == aVar.f11549c && this.f11548b == aVar.f11548b;
        }

        public int hashCode() {
            long j = this.f11548b;
            long j2 = this.f11549c;
            return (((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)));
        }

        /* renamed from: a */
        public void m57325a(ByteBuffer byteBuffer) {
            if (this.f11547a.mo45085n_() == 1) {
                C3930i.m57264a(byteBuffer, this.f11548b);
                byteBuffer.putLong(this.f11549c);
            } else {
                C3930i.m57260b(byteBuffer, C7466c.m45137a(this.f11548b));
                byteBuffer.putInt(C7466c.m45137a(this.f11549c));
            }
            C3930i.m57266a(byteBuffer, this.f11550d);
        }

        public String toString() {
            return "Entry{segmentDuration=" + this.f11548b + ", mediaTime=" + this.f11549c + ", mediaRate=" + this.f11550d + '}';
        }
    }
}
