package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.c.a.a.ar */
/* loaded from: classes2.dex */
public class C3831ar extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11266a = "sdtp";

    /* renamed from: b */
    private List<C3832a> f11267b = new ArrayList();

    /* renamed from: com.c.a.a.ar$a */
    /* loaded from: classes2.dex */
    public static class C3832a {

        /* renamed from: a */
        private int f11268a;

        public C3832a(int i) {
            this.f11268a = i;
        }

        /* renamed from: a */
        public int m57734a() {
            return (this.f11268a >> 6) & 3;
        }

        /* renamed from: a */
        public void m57733a(int i) {
            this.f11268a = ((i & 3) << 6) | (this.f11268a & 63);
        }

        /* renamed from: b */
        public int m57731b() {
            return (this.f11268a >> 4) & 3;
        }

        /* renamed from: b */
        public void m57730b(int i) {
            this.f11268a = ((i & 3) << 4) | (this.f11268a & 207);
        }

        /* renamed from: c */
        public int m57729c() {
            return (this.f11268a >> 2) & 3;
        }

        /* renamed from: c */
        public void m57728c(int i) {
            this.f11268a = ((i & 3) << 2) | (this.f11268a & 243);
        }

        /* renamed from: d */
        public int m57727d() {
            return this.f11268a & 3;
        }

        /* renamed from: d */
        public void m57726d(int i) {
            this.f11268a = (i & 3) | (this.f11268a & 252);
        }

        public String toString() {
            return "Entry{reserved=" + m57734a() + ", sampleDependsOn=" + m57731b() + ", sampleIsDependentOn=" + m57729c() + ", sampleHasRedundancy=" + m57727d() + '}';
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f11268a == ((C3832a) obj).f11268a;
        }

        public int hashCode() {
            return this.f11268a;
        }
    }

    public C3831ar() {
        super(f11266a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return this.f11267b.size() + 4;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        for (C3832a aVar : this.f11267b) {
            C3930i.m57254d(byteBuffer, aVar.f11268a);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        while (byteBuffer.remaining() > 0) {
            this.f11267b.add(new C3832a(C3928g.m57276f(byteBuffer)));
        }
    }

    /* renamed from: c */
    public List<C3832a> m57735c() {
        return this.f11267b;
    }

    /* renamed from: a */
    public void m57736a(List<C3832a> list) {
        this.f11267b = list;
    }

    public String toString() {
        return "SampleDependencyTypeBox{entries=" + this.f11267b + '}';
    }
}
