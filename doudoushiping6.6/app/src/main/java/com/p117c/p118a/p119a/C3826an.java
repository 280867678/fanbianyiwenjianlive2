package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.c.a.a.an */
/* loaded from: classes2.dex */
public class C3826an extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11254a = "pdin";

    /* renamed from: b */
    List<C3827a> f11255b = Collections.emptyList();

    public C3826an() {
        super(f11254a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (this.f11255b.size() * 8) + 4;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        for (C3827a aVar : this.f11255b) {
            C3930i.m57260b(byteBuffer, aVar.m57750a());
            C3930i.m57260b(byteBuffer, aVar.m57748b());
        }
    }

    /* renamed from: c */
    public List<C3827a> m57751c() {
        return this.f11255b;
    }

    /* renamed from: a */
    public void m57752a(List<C3827a> list) {
        this.f11255b = list;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11255b = new LinkedList();
        while (byteBuffer.remaining() >= 8) {
            this.f11255b.add(new C3827a(C3928g.m57280b(byteBuffer), C3928g.m57280b(byteBuffer)));
        }
    }

    /* renamed from: com.c.a.a.an$a */
    /* loaded from: classes2.dex */
    public static class C3827a {

        /* renamed from: a */
        long f11256a;

        /* renamed from: b */
        long f11257b;

        public C3827a(long j, long j2) {
            this.f11256a = j;
            this.f11257b = j2;
        }

        /* renamed from: a */
        public long m57750a() {
            return this.f11256a;
        }

        /* renamed from: a */
        public void m57749a(long j) {
            this.f11256a = j;
        }

        /* renamed from: b */
        public long m57748b() {
            return this.f11257b;
        }

        /* renamed from: b */
        public void m57747b(long j) {
            this.f11257b = j;
        }

        public String toString() {
            return "Entry{rate=" + this.f11256a + ", initialDelay=" + this.f11257b + '}';
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C3827a aVar = (C3827a) obj;
            return this.f11257b == aVar.f11257b && this.f11256a == aVar.f11256a;
        }

        public int hashCode() {
            long j = this.f11256a;
            long j2 = this.f11257b;
            return (((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)));
        }
    }

    public String toString() {
        return "ProgressiveDownloadInfoBox{entries=" + this.f11255b + '}';
    }
}
