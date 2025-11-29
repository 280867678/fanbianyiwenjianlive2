package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.c.a.a.ba */
/* loaded from: classes2.dex */
public class C3845ba extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11300a = "subs";

    /* renamed from: b */
    private List<C3846a> f11301b = new ArrayList();

    public C3845ba() {
        super(f11300a);
    }

    /* renamed from: c */
    public List<C3846a> m57680c() {
        return this.f11301b;
    }

    /* renamed from: a */
    public void m57681a(List<C3846a> list) {
        this.f11301b = list;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        long j = 8;
        for (C3846a aVar : this.f11301b) {
            j = j + 4 + 2;
            for (int i = 0; i < aVar.m57676c().size(); i++) {
                j = (mo45085n_() == 1 ? j + 4 : j + 2) + 2 + 4;
            }
        }
        return j;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        long b = C3928g.m57280b(byteBuffer);
        for (int i = 0; i < b; i++) {
            C3846a aVar = new C3846a();
            aVar.m57678a(C3928g.m57280b(byteBuffer));
            int d = C3928g.m57278d(byteBuffer);
            for (int i2 = 0; i2 < d; i2++) {
                C3846a.C3847a aVar2 = new C3846a.C3847a();
                aVar2.m57673a(mo45085n_() == 1 ? C3928g.m57280b(byteBuffer) : C3928g.m57278d(byteBuffer));
                aVar2.m57674a(C3928g.m57276f(byteBuffer));
                aVar2.m57671b(C3928g.m57276f(byteBuffer));
                aVar2.m57670b(C3928g.m57280b(byteBuffer));
                aVar.m57676c().add(aVar2);
            }
            this.f11301b.add(aVar);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11301b.size());
        for (C3846a aVar : this.f11301b) {
            C3930i.m57260b(byteBuffer, aVar.m57679a());
            C3930i.m57261b(byteBuffer, aVar.m57677b());
            for (C3846a.C3847a aVar2 : aVar.m57676c()) {
                if (mo45085n_() == 1) {
                    C3930i.m57260b(byteBuffer, aVar2.m57675a());
                } else {
                    C3930i.m57261b(byteBuffer, C7466c.m45137a(aVar2.m57675a()));
                }
                C3930i.m57254d(byteBuffer, aVar2.m57672b());
                C3930i.m57254d(byteBuffer, aVar2.m57669c());
                C3930i.m57260b(byteBuffer, aVar2.m57668d());
            }
        }
    }

    public String toString() {
        return "SubSampleInformationBox{entryCount=" + this.f11301b.size() + ", entries=" + this.f11301b + '}';
    }

    /* renamed from: com.c.a.a.ba$a */
    /* loaded from: classes2.dex */
    public static class C3846a {

        /* renamed from: a */
        private long f11302a;

        /* renamed from: b */
        private List<C3847a> f11303b = new ArrayList();

        /* renamed from: a */
        public long m57679a() {
            return this.f11302a;
        }

        /* renamed from: a */
        public void m57678a(long j) {
            this.f11302a = j;
        }

        /* renamed from: b */
        public int m57677b() {
            return this.f11303b.size();
        }

        /* renamed from: c */
        public List<C3847a> m57676c() {
            return this.f11303b;
        }

        /* renamed from: com.c.a.a.ba$a$a */
        /* loaded from: classes2.dex */
        public static class C3847a {

            /* renamed from: a */
            private long f11304a;

            /* renamed from: b */
            private int f11305b;

            /* renamed from: c */
            private int f11306c;

            /* renamed from: d */
            private long f11307d;

            /* renamed from: a */
            public long m57675a() {
                return this.f11304a;
            }

            /* renamed from: a */
            public void m57673a(long j) {
                this.f11304a = j;
            }

            /* renamed from: b */
            public int m57672b() {
                return this.f11305b;
            }

            /* renamed from: a */
            public void m57674a(int i) {
                this.f11305b = i;
            }

            /* renamed from: c */
            public int m57669c() {
                return this.f11306c;
            }

            /* renamed from: b */
            public void m57671b(int i) {
                this.f11306c = i;
            }

            /* renamed from: d */
            public long m57668d() {
                return this.f11307d;
            }

            /* renamed from: b */
            public void m57670b(long j) {
                this.f11307d = j;
            }

            public String toString() {
                return "SubsampleEntry{subsampleSize=" + this.f11304a + ", subsamplePriority=" + this.f11305b + ", discardable=" + this.f11306c + ", reserved=" + this.f11307d + '}';
            }
        }

        public String toString() {
            return "SampleEntry{sampleDelta=" + this.f11302a + ", subsampleCount=" + this.f11303b.size() + ", subsampleEntries=" + this.f11303b + '}';
        }
    }
}
