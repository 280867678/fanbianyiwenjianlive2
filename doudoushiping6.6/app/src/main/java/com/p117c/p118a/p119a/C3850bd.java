package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.c.a.a.bd */
/* loaded from: classes2.dex */
public class C3850bd extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11311a = "stts";

    /* renamed from: b */
    List<C3851a> f11314b = Collections.emptyList();

    /* renamed from: d */
    static final /* synthetic */ boolean f11313d = !C3850bd.class.desiredAssertionStatus();

    /* renamed from: c */
    static Map<List<C3851a>, SoftReference<long[]>> f11312c = new WeakHashMap();

    public C3850bd() {
        super(f11311a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (this.f11314b.size() * 8) + 8;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        int a = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        this.f11314b = new ArrayList(a);
        for (int i = 0; i < a; i++) {
            this.f11314b.add(new C3851a(C3928g.m57280b(byteBuffer), C3928g.m57280b(byteBuffer)));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11314b.size());
        for (C3851a aVar : this.f11314b) {
            C3930i.m57260b(byteBuffer, aVar.m57662a());
            C3930i.m57260b(byteBuffer, aVar.m57660b());
        }
    }

    /* renamed from: c */
    public List<C3851a> m57663c() {
        return this.f11314b;
    }

    /* renamed from: a */
    public void m57665a(List<C3851a> list) {
        this.f11314b = list;
    }

    public String toString() {
        return "TimeToSampleBox[entryCount=" + this.f11314b.size() + "]";
    }

    /* renamed from: com.c.a.a.bd$a */
    /* loaded from: classes2.dex */
    public static class C3851a {

        /* renamed from: a */
        long f11315a;

        /* renamed from: b */
        long f11316b;

        public C3851a(long j, long j2) {
            this.f11315a = j;
            this.f11316b = j2;
        }

        /* renamed from: a */
        public long m57662a() {
            return this.f11315a;
        }

        /* renamed from: b */
        public long m57660b() {
            return this.f11316b;
        }

        /* renamed from: a */
        public void m57661a(long j) {
            this.f11315a = j;
        }

        /* renamed from: b */
        public void m57659b(long j) {
            this.f11316b = j;
        }

        public String toString() {
            return "Entry{count=" + this.f11315a + ", delta=" + this.f11316b + '}';
        }
    }

    /* renamed from: b */
    public static synchronized long[] m57664b(List<C3851a> list) {
        long[] jArr;
        synchronized (C3850bd.class) {
            SoftReference<long[]> softReference = f11312c.get(list);
            if (!(softReference == null || (jArr = softReference.get()) == null)) {
                return jArr;
            }
            long j = 0;
            for (C3851a aVar : list) {
                j += aVar.m57662a();
            }
            if (!f11313d && j > 2147483647L) {
                throw new AssertionError();
            }
            long[] jArr2 = new long[(int) j];
            int i = 0;
            for (C3851a aVar2 : list) {
                int i2 = i;
                for (int i3 = 0; i3 < aVar2.m57662a(); i3++) {
                    i2++;
                    jArr2[i2] = aVar2.m57660b();
                }
                i = i2;
            }
            f11312c.put(list, new SoftReference<>(jArr2));
            return jArr2;
        }
    }
}
