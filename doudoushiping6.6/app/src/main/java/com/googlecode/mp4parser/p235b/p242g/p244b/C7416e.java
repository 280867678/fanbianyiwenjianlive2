package com.googlecode.mp4parser.p235b.p242g.p244b;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p137d.p138a.p140b.C4331f;
import com.p137d.p138a.p140b.C4332g;
import com.p137d.p138a.p140b.C4333h;
import com.p137d.p138a.p140b.C4334i;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.b.g.b.e */
/* loaded from: classes4.dex */
public class C7416e extends AbstractC7434c {

    /* renamed from: a */
    public static final String f24725a = "sgpd";

    /* renamed from: b */
    private int f24726b;

    /* renamed from: c */
    private List<AbstractC7412b> f24727c = new LinkedList();

    public C7416e() {
        super(f24725a);
        mo45086b_(1);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        long j = (mo45085n_() == 1 ? 12L : 8L) + 4;
        for (AbstractC7412b bVar : this.f24727c) {
            if (mo45085n_() == 1 && this.f24726b == 0) {
                j += 4;
            }
            j += bVar.mo45334f();
        }
        return j;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        byteBuffer.put(C3927f.m57287a(this.f24727c.get(0).mo45296a()));
        if (mo45085n_() == 1) {
            C3930i.m57260b(byteBuffer, this.f24726b);
        }
        C3930i.m57260b(byteBuffer, this.f24727c.size());
        for (AbstractC7412b bVar : this.f24727c) {
            if (mo45085n_() == 1 && this.f24726b == 0) {
                C3930i.m57260b(byteBuffer, bVar.mo45292b().limit());
            }
            byteBuffer.put(bVar.mo45292b());
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        if (mo45085n_() == 1) {
            String m = C3928g.m57269m(byteBuffer);
            if (mo45085n_() == 1) {
                this.f24726b = C7466c.m45137a(C3928g.m57280b(byteBuffer));
            }
            long b = C3928g.m57280b(byteBuffer);
            while (true) {
                b--;
                if (b > 0) {
                    int i = this.f24726b;
                    if (mo45085n_() == 1) {
                        if (this.f24726b == 0) {
                            i = C7466c.m45137a(C3928g.m57280b(byteBuffer));
                        }
                        int position = byteBuffer.position() + i;
                        ByteBuffer slice = byteBuffer.slice();
                        slice.limit(i);
                        this.f24727c.add(m45315a(slice, m));
                        byteBuffer.position(position);
                    } else {
                        throw new RuntimeException("This should be implemented");
                    }
                } else {
                    return;
                }
            }
        } else {
            throw new RuntimeException("SampleGroupDescriptionBox are only supported in version 1");
        }
    }

    /* renamed from: a */
    private AbstractC7412b m45315a(ByteBuffer byteBuffer, String str) {
        AbstractC7412b bVar;
        if (C7415d.f24723a.equals(str)) {
            bVar = new C7415d();
        } else if (C7413c.f24714a.equals(str)) {
            bVar = new C7413c();
        } else if (C7411a.f24710a.equals(str)) {
            bVar = new C7411a();
        } else if (C7421i.f24739a.equals(str)) {
            bVar = new C7421i();
        } else if (C7419g.f24734a.equals(str)) {
            bVar = new C7419g();
        } else if (C4332g.f12696a.equals(str)) {
            bVar = new C4332g();
        } else if (C4333h.f12699a.equals(str)) {
            bVar = new C4333h();
        } else if (C4334i.f12711a.equals(str)) {
            bVar = new C4334i();
        } else if (C4331f.f12695a.equals(str)) {
            bVar = new C4331f();
        } else {
            bVar = new C7420h(str);
        }
        bVar.mo45295a(byteBuffer);
        return bVar;
    }

    /* renamed from: c */
    public int m45313c() {
        return this.f24726b;
    }

    /* renamed from: c */
    public void m45312c(int i) {
        this.f24726b = i;
    }

    /* renamed from: i */
    public List<AbstractC7412b> m45311i() {
        return this.f24727c;
    }

    /* renamed from: a */
    public void m45314a(List<AbstractC7412b> list) {
        this.f24727c = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7416e eVar = (C7416e) obj;
        if (this.f24726b != eVar.f24726b) {
            return false;
        }
        List<AbstractC7412b> list = this.f24727c;
        return list == null ? eVar.f24727c == null : list.equals(eVar.f24727c);
    }

    public int hashCode() {
        int i = 0;
        int i2 = (this.f24726b + 0) * 31;
        List<AbstractC7412b> list = this.f24727c;
        if (list != null) {
            i = list.hashCode();
        }
        return i2 + i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SampleGroupDescriptionBox{groupingType='");
        sb.append(this.f24727c.size() > 0 ? this.f24727c.get(0).mo45296a() : "????");
        sb.append('\'');
        sb.append(", defaultLength=");
        sb.append(this.f24726b);
        sb.append(", groupEntries=");
        sb.append(this.f24727c);
        sb.append('}');
        return sb.toString();
    }
}
