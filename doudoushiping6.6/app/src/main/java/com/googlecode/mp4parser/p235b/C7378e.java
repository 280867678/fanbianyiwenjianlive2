package com.googlecode.mp4parser.p235b;

import com.googlecode.mp4parser.AbstractC7231a;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7396c;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7397d;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.b.e */
/* loaded from: classes4.dex */
public class C7378e extends AbstractC7231a {

    /* renamed from: a */
    public static final String f24520a = "dec3";

    /* renamed from: b */
    List<C7379a> f24521b = new LinkedList();

    /* renamed from: c */
    int f24522c;

    /* renamed from: d */
    int f24523d;

    public C7378e() {
        super(f24520a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    public long mo45215d() {
        long j = 2;
        for (C7379a aVar : this.f24521b) {
            j += aVar.f24530m > 0 ? 4L : 3L;
        }
        return j;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        C7396c cVar = new C7396c(byteBuffer);
        this.f24522c = cVar.m45403a(13);
        this.f24523d = cVar.m45403a(3) + 1;
        for (int i = 0; i < this.f24523d; i++) {
            C7379a aVar = new C7379a();
            aVar.f24524g = cVar.m45403a(2);
            aVar.f24525h = cVar.m45403a(5);
            aVar.f24526i = cVar.m45403a(5);
            aVar.f24527j = cVar.m45403a(3);
            aVar.f24528k = cVar.m45403a(1);
            aVar.f24529l = cVar.m45403a(3);
            aVar.f24530m = cVar.m45403a(4);
            if (aVar.f24530m > 0) {
                aVar.f24531n = cVar.m45403a(9);
            } else {
                aVar.f24532o = cVar.m45403a(1);
            }
            this.f24521b.add(aVar);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    public void mo45216b(ByteBuffer byteBuffer) {
        C7397d dVar = new C7397d(byteBuffer);
        dVar.m45399a(this.f24522c, 13);
        dVar.m45399a(this.f24521b.size() - 1, 3);
        for (C7379a aVar : this.f24521b) {
            dVar.m45399a(aVar.f24524g, 2);
            dVar.m45399a(aVar.f24525h, 5);
            dVar.m45399a(aVar.f24526i, 5);
            dVar.m45399a(aVar.f24527j, 3);
            dVar.m45399a(aVar.f24528k, 1);
            dVar.m45399a(aVar.f24529l, 3);
            dVar.m45399a(aVar.f24530m, 4);
            if (aVar.f24530m > 0) {
                dVar.m45399a(aVar.f24531n, 9);
            } else {
                dVar.m45399a(aVar.f24532o, 1);
            }
        }
    }

    /* renamed from: a */
    public List<C7379a> m45514a() {
        return this.f24521b;
    }

    /* renamed from: a */
    public void m45511a(List<C7379a> list) {
        this.f24521b = list;
    }

    /* renamed from: a */
    public void m45512a(C7379a aVar) {
        this.f24521b.add(aVar);
    }

    /* renamed from: b */
    public int m45510b() {
        return this.f24522c;
    }

    /* renamed from: a */
    public void m45513a(int i) {
        this.f24522c = i;
    }

    /* renamed from: c */
    public int m45508c() {
        return this.f24523d;
    }

    /* renamed from: b */
    public void m45509b(int i) {
        this.f24523d = i;
    }

    /* renamed from: com.googlecode.mp4parser.b.e$a */
    /* loaded from: classes4.dex */
    public static class C7379a {

        /* renamed from: g */
        public int f24524g;

        /* renamed from: h */
        public int f24525h;

        /* renamed from: i */
        public int f24526i;

        /* renamed from: j */
        public int f24527j;

        /* renamed from: k */
        public int f24528k;

        /* renamed from: l */
        public int f24529l;

        /* renamed from: m */
        public int f24530m;

        /* renamed from: n */
        public int f24531n;

        /* renamed from: o */
        public int f24532o;

        public String toString() {
            return "Entry{fscod=" + this.f24524g + ", bsid=" + this.f24525h + ", bsmod=" + this.f24526i + ", acmod=" + this.f24527j + ", lfeon=" + this.f24528k + ", reserved=" + this.f24529l + ", num_dep_sub=" + this.f24530m + ", chan_loc=" + this.f24531n + ", reserved2=" + this.f24532o + '}';
        }
    }
}
