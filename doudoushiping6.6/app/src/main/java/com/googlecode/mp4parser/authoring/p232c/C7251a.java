package com.googlecode.mp4parser.authoring.p232c;

import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.p119a.AbstractC3905j;
import com.p117c.p118a.p119a.C3820ah;
import com.p117c.p118a.p119a.C3834at;
import com.p117c.p118a.p119a.C3836av;
import com.p117c.p118a.p119a.C3853bf;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.authoring.c.a */
/* loaded from: classes4.dex */
public class C7251a extends AbstractList<AbstractC7257f> {

    /* renamed from: j */
    private static final long f23915j = 268435456;

    /* renamed from: a */
    AbstractC3905j f23916a;

    /* renamed from: b */
    C3853bf f23917b;

    /* renamed from: c */
    ByteBuffer[][] f23918c;

    /* renamed from: d */
    int[] f23919d;

    /* renamed from: e */
    long[] f23920e;

    /* renamed from: f */
    long[] f23921f;

    /* renamed from: g */
    long[][] f23922g;

    /* renamed from: h */
    C3834at f23923h;

    /* renamed from: i */
    int f23924i = 0;

    public C7251a(long j, AbstractC3905j jVar) {
        int i;
        this.f23917b = null;
        this.f23918c = null;
        int i2 = 0;
        this.f23916a = jVar;
        for (C3853bf bfVar : ((C3820ah) jVar.mo45090a(C3820ah.class).get(0)).mo45090a(C3853bf.class)) {
            if (bfVar.m57654a().m57635j() == j) {
                this.f23917b = bfVar;
            }
        }
        C3853bf bfVar2 = this.f23917b;
        if (bfVar2 != null) {
            this.f23920e = bfVar2.m57653b().m57715i().mo57393a();
            long[] jArr = this.f23920e;
            this.f23921f = new long[jArr.length];
            this.f23918c = new ByteBuffer[jArr.length];
            this.f23922g = new long[jArr.length];
            this.f23923h = this.f23917b.m57653b().m57717b();
            List<C3836av.C3837a> c = this.f23917b.m57653b().m57716d().m57709c();
            C3836av.C3837a[] aVarArr = (C3836av.C3837a[]) c.toArray(new C3836av.C3837a[c.size()]);
            C3836av.C3837a aVar = aVarArr[0];
            long a = aVar.m57707a();
            int a2 = C7466c.m45137a(aVar.m57705b());
            int size = size();
            int i3 = 0;
            int i4 = 1;
            int i5 = 0;
            int i6 = 1;
            do {
                i3++;
                if (i3 == a) {
                    if (aVarArr.length > i4) {
                        i4++;
                        C3836av.C3837a aVar2 = aVarArr[i4];
                        a2 = C7466c.m45137a(aVar2.m57705b());
                        i5 = a2;
                        a = aVar2.m57707a();
                    } else {
                        i5 = a2;
                        a2 = -1;
                        a = Long.MAX_VALUE;
                    }
                }
                this.f23922g[i3 - 1] = new long[i5];
                i6 += i5;
            } while (i6 <= size);
            this.f23919d = new int[i3 + 1];
            C3836av.C3837a aVar3 = aVarArr[0];
            long a3 = aVar3.m57707a();
            int a4 = C7466c.m45137a(aVar3.m57705b());
            long j2 = a3;
            int i7 = 1;
            int i8 = 1;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                i = i10 + 1;
                this.f23919d[i10] = i7;
                if (i == j2) {
                    if (aVarArr.length > i8) {
                        i8++;
                        C3836av.C3837a aVar4 = aVarArr[i8];
                        a4 = C7466c.m45137a(aVar4.m57705b());
                        j2 = aVar4.m57707a();
                        i9 = a4;
                    } else {
                        i9 = a4;
                        a4 = -1;
                        j2 = Long.MAX_VALUE;
                    }
                }
                i7 += i9;
                if (i7 > size) {
                    break;
                }
                i10 = i;
            }
            this.f23919d[i] = Integer.MAX_VALUE;
            long j3 = 0;
            for (int i11 = 1; i11 <= this.f23923h.m57720i(); i11++) {
                while (i11 == this.f23919d[i2]) {
                    i2++;
                    j3 = 0;
                }
                long[] jArr2 = this.f23921f;
                int i12 = i2 - 1;
                int i13 = i11 - 1;
                jArr2[i12] = jArr2[i12] + this.f23923h.m57721c(i13);
                this.f23922g[i12][i11 - this.f23919d[i12]] = j3;
                j3 += this.f23923h.m57721c(i13);
            }
            return;
        }
        throw new RuntimeException("This MP4 does not contain track " + j);
    }

    /* renamed from: a */
    synchronized int m45887a(int i) {
        int i2 = i + 1;
        if (i2 >= this.f23919d[this.f23924i] && i2 < this.f23919d[this.f23924i + 1]) {
            return this.f23924i;
        } else if (i2 < this.f23919d[this.f23924i]) {
            this.f23924i = 0;
            while (this.f23919d[this.f23924i + 1] <= i2) {
                this.f23924i++;
            }
            return this.f23924i;
        } else {
            this.f23924i++;
            while (this.f23919d[this.f23924i + 1] <= i2) {
                this.f23924i++;
            }
            return this.f23924i;
        }
    }

    /* renamed from: b */
    public AbstractC7257f get(int i) {
        long j;
        if (i < this.f23923h.m57720i()) {
            int a = m45887a(i);
            int i2 = this.f23919d[a] - 1;
            long j2 = a;
            long j3 = this.f23920e[C7466c.m45137a(j2)];
            long[] jArr = this.f23922g[C7466c.m45137a(j2)];
            long j4 = jArr[i - i2];
            ByteBuffer[] byteBufferArr = this.f23918c[C7466c.m45137a(j2)];
            if (byteBufferArr == null) {
                ArrayList arrayList = new ArrayList();
                long j5 = 0;
                for (int i3 = 0; i3 < jArr.length; i3++) {
                    try {
                        j4 = j4;
                        if ((jArr[i3] + this.f23923h.m57721c(i3 + i2)) - j5 > f23915j) {
                            arrayList.add(this.f23916a.mo45226a(j3 + j5, jArr[i3] - j5));
                            j5 = jArr[i3];
                        }
                    } catch (IOException e) {
                        throw new IndexOutOfBoundsException(e.getMessage());
                    }
                }
                j = j4;
                arrayList.add(this.f23916a.mo45226a(j3 + j5, (-j5) + jArr[jArr.length - 1] + this.f23923h.m57721c((i2 + jArr.length) - 1)));
                byteBufferArr = (ByteBuffer[]) arrayList.toArray(new ByteBuffer[arrayList.size()]);
                this.f23918c[C7466c.m45137a(j2)] = byteBufferArr;
            } else {
                j = j4;
            }
            final ByteBuffer byteBuffer = null;
            int length = byteBufferArr.length;
            final long j6 = j;
            for (int i4 = 0; i4 < length; i4++) {
                byteBuffer = byteBufferArr[i4];
                if (j6 < byteBuffer.limit()) {
                    break;
                }
                j6 -= byteBuffer.limit();
            }
            final long c = this.f23923h.m57721c(i);
            return new AbstractC7257f() { // from class: com.googlecode.mp4parser.authoring.c.a.1
                @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                /* renamed from: a */
                public void mo45516a(WritableByteChannel writableByteChannel) throws IOException {
                    writableByteChannel.write(mo45515b());
                }

                @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                /* renamed from: a */
                public long mo45517a() {
                    return c;
                }

                @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
                /* renamed from: b */
                public ByteBuffer mo45515b() {
                    return (ByteBuffer) ((ByteBuffer) byteBuffer.position(C7466c.m45137a(j6))).slice().limit(C7466c.m45137a(c));
                }

                public String toString() {
                    return "DefaultMp4Sample(size:" + c + ")";
                }
            };
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return C7466c.m45137a(this.f23917b.m57653b().m57717b().m57720i());
    }
}
