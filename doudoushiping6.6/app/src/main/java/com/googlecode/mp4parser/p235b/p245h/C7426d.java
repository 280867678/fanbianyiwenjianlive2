package com.googlecode.mp4parser.p235b.p245h;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.C3858bk;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.googlecode.mp4parser.b.h.d */
/* loaded from: classes4.dex */
public class C7426d extends AbstractC7434c {

    /* renamed from: a */
    public List<C7427a> f24744a = new ArrayList();

    public C7426d() {
        super(C3858bk.f11338b);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: w */
    public byte[] mo45268w() {
        return new byte[]{-44, C19592n.f60139a, 126, -14, -54, 57, 70, -107, -114, 84, 38, -53, -98, 70, -89, -97};
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (this.f24744a.size() * (mo45085n_() == 1 ? 16 : 8)) + 5;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57254d(byteBuffer, this.f24744a.size());
        for (C7427a aVar : this.f24744a) {
            if (mo45085n_() == 1) {
                C3930i.m57264a(byteBuffer, aVar.f24745a);
                C3930i.m57264a(byteBuffer, aVar.f24746b);
            } else {
                C3930i.m57260b(byteBuffer, aVar.f24745a);
                C3930i.m57260b(byteBuffer, aVar.f24746b);
            }
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        int f = C3928g.m57276f(byteBuffer);
        for (int i = 0; i < f; i++) {
            C7427a aVar = new C7427a();
            if (mo45085n_() == 1) {
                aVar.f24745a = C3928g.m57274h(byteBuffer);
                aVar.f24746b = C3928g.m57274h(byteBuffer);
            } else {
                aVar.f24745a = C3928g.m57280b(byteBuffer);
                aVar.f24746b = C3928g.m57280b(byteBuffer);
            }
            this.f24744a.add(aVar);
        }
    }

    /* renamed from: c */
    public long m45280c() {
        return this.f24744a.size();
    }

    /* renamed from: i */
    public List<C7427a> m45279i() {
        return this.f24744a;
    }

    public String toString() {
        return "TfrfBox{entries=" + this.f24744a + '}';
    }

    /* renamed from: com.googlecode.mp4parser.b.h.d$a */
    /* loaded from: classes4.dex */
    public class C7427a {

        /* renamed from: a */
        long f24745a;

        /* renamed from: b */
        long f24746b;

        public C7427a() {
        }

        /* renamed from: a */
        public long m45278a() {
            return this.f24745a;
        }

        /* renamed from: b */
        public long m45277b() {
            return this.f24746b;
        }

        public String toString() {
            return "Entry{fragmentAbsoluteTime=" + this.f24745a + ", fragmentAbsoluteDuration=" + this.f24746b + '}';
        }
    }
}
