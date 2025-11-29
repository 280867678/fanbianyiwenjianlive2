package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.c.a.a.av */
/* loaded from: classes2.dex */
public class C3836av extends AbstractC7434c {

    /* renamed from: b */
    public static final String f11278b = "stsc";

    /* renamed from: a */
    List<C3837a> f11279a = Collections.emptyList();

    public C3836av() {
        super(f11278b);
    }

    /* renamed from: c */
    public List<C3837a> m57709c() {
        return this.f11279a;
    }

    /* renamed from: a */
    public void m57710a(List<C3837a> list) {
        this.f11279a = list;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (this.f11279a.size() * 12) + 8;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        int a = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        this.f11279a = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.f11279a.add(new C3837a(C3928g.m57280b(byteBuffer), C3928g.m57280b(byteBuffer), C3928g.m57280b(byteBuffer)));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11279a.size());
        for (C3837a aVar : this.f11279a) {
            C3930i.m57260b(byteBuffer, aVar.m57707a());
            C3930i.m57260b(byteBuffer, aVar.m57705b());
            C3930i.m57260b(byteBuffer, aVar.m57703c());
        }
    }

    public String toString() {
        return "SampleToChunkBox[entryCount=" + this.f11279a.size() + "]";
    }

    /* renamed from: c */
    public long[] m57708c(int i) {
        long[] jArr = new long[i];
        LinkedList linkedList = new LinkedList(this.f11279a);
        Collections.reverse(linkedList);
        Iterator it2 = linkedList.iterator();
        C3837a aVar = (C3837a) it2.next();
        for (int length = jArr.length; length > 1; length--) {
            jArr[length - 1] = aVar.m57705b();
            if (length == aVar.m57707a()) {
                aVar = (C3837a) it2.next();
            }
        }
        jArr[0] = aVar.m57705b();
        return jArr;
    }

    /* renamed from: com.c.a.a.av$a */
    /* loaded from: classes2.dex */
    public static class C3837a {

        /* renamed from: a */
        long f11280a;

        /* renamed from: b */
        long f11281b;

        /* renamed from: c */
        long f11282c;

        public C3837a(long j, long j2, long j3) {
            this.f11280a = j;
            this.f11281b = j2;
            this.f11282c = j3;
        }

        /* renamed from: a */
        public long m57707a() {
            return this.f11280a;
        }

        /* renamed from: a */
        public void m57706a(long j) {
            this.f11280a = j;
        }

        /* renamed from: b */
        public long m57705b() {
            return this.f11281b;
        }

        /* renamed from: b */
        public void m57704b(long j) {
            this.f11281b = j;
        }

        /* renamed from: c */
        public long m57703c() {
            return this.f11282c;
        }

        /* renamed from: c */
        public void m57702c(long j) {
            this.f11282c = j;
        }

        public String toString() {
            return "Entry{firstChunk=" + this.f11280a + ", samplesPerChunk=" + this.f11281b + ", sampleDescriptionIndex=" + this.f11282c + '}';
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C3837a aVar = (C3837a) obj;
            return this.f11280a == aVar.f11280a && this.f11282c == aVar.f11282c && this.f11281b == aVar.f11281b;
        }

        public int hashCode() {
            long j = this.f11280a;
            long j2 = this.f11281b;
            long j3 = this.f11282c;
            return (((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)));
        }
    }
}
