package com.tencent.liteav.p375f;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.liteav.beauty.C12542d;
import com.tencent.liteav.p372c.C12572h;
import com.tencent.liteav.p372c.C12573i;
import com.tencent.liteav.p372c.C12574j;
import com.tencent.liteav.p372c.C12575k;
import com.tencent.liteav.p373d.C12582a;
import com.tencent.liteav.p373d.C12584c;
import com.tencent.liteav.p373d.C12585d;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.p373d.C12591j;
import com.tencent.liteav.p374e.AbstractC12647l;
import com.tencent.liteav.p374e.AbstractC12655s;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.liteav.p379j.C12779a;
import com.tencent.liteav.p379j.C12782d;
import com.tencent.liteav.p379j.C12783e;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.liteav.f.k */
/* loaded from: classes5.dex */
public class C12690k {

    /* renamed from: a */
    private Context f43969a;

    /* renamed from: b */
    private C12574j f43970b;

    /* renamed from: c */
    private C12542d f43971c;

    /* renamed from: d */
    private AbstractC12655s f43972d;

    /* renamed from: e */
    private AbstractC12647l f43973e;

    /* renamed from: f */
    private C12588g f43974f;

    /* renamed from: g */
    private C12688i f43975g;

    /* renamed from: h */
    private C12691l f43976h;

    /* renamed from: i */
    private C12684e f43977i;

    /* renamed from: j */
    private C12687h f43978j;

    /* renamed from: k */
    private C12685f f43979k;

    /* renamed from: l */
    private C12679a f43980l;

    /* renamed from: m */
    private C12689j f43981m;

    /* renamed from: n */
    private ArrayList<C12542d.C12547d> f43982n;

    /* renamed from: o */
    private C12586e f43983o;

    /* renamed from: p */
    private boolean f43984p;

    /* renamed from: q */
    private int f43985q;

    /* renamed from: r */
    private C12691l f43986r;

    /* renamed from: s */
    private boolean f43987s = false;

    public C12690k(Context context) {
        this.f43969a = context;
    }

    /* renamed from: a */
    public void m28810a() {
        this.f43970b = C12574j.m29429a();
        this.f43971c = new C12542d(this.f43969a, true);
        this.f43977i = new C12684e(this.f43969a);
        this.f43978j = C12687h.m28843a();
        this.f43979k = C12685f.m28858a();
        this.f43980l = C12679a.m28937a();
        this.f43981m = C12689j.m28824a();
    }

    /* renamed from: b */
    public void m28801b() {
        if (!C12572h.m29476a().m29466e()) {
            this.f43975g = new C12688i(false);
            this.f43975g.m28836a();
        }
        this.f43976h = new C12691l(false);
        this.f43976h.m28785a();
        this.f43986r = new C12691l(true);
        this.f43986r.m28785a();
    }

    /* renamed from: c */
    public void m28797c() {
        C12688i iVar = this.f43975g;
        if (iVar != null) {
            iVar.m28829b();
            this.f43975g = null;
        }
        C12691l lVar = this.f43976h;
        if (lVar != null) {
            lVar.m28778b();
            this.f43976h = null;
        }
        C12691l lVar2 = this.f43986r;
        if (lVar2 != null) {
            lVar2.m28778b();
            this.f43986r = null;
        }
    }

    /* renamed from: d */
    public void m28794d() {
        C12684e eVar = this.f43977i;
        if (eVar != null) {
            eVar.m28876a();
        }
        C12542d dVar = this.f43971c;
        if (dVar != null) {
            dVar.m29635a();
            this.f43971c = null;
        }
        ArrayList<C12542d.C12547d> arrayList = this.f43982n;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f43983o = null;
    }

    /* renamed from: a */
    public void m28806a(C12588g gVar) {
        this.f43974f = gVar;
    }

    /* renamed from: a */
    public void m28805a(AbstractC12647l lVar) {
        this.f43973e = lVar;
    }

    /* renamed from: a */
    public void m28804a(AbstractC12655s sVar) {
        this.f43972d = sVar;
    }

    /* renamed from: a */
    public void m28802a(float[] fArr) {
        C12542d dVar = this.f43971c;
        if (dVar != null) {
            dVar.m29615a(fArr);
        }
    }

    /* renamed from: a */
    public void m28803a(boolean z) {
        this.f43984p = z;
        if (z) {
            m28809a(this.f43985q, this.f43983o);
        }
    }

    /* renamed from: a */
    public void m28809a(int i, C12586e eVar) {
        int i2;
        if (this.f43971c != null && eVar != null) {
            if (this.f43987s) {
                int c = m28796c(i, eVar);
                C12586e b = m28799b(eVar);
                m28790e(c, b);
                this.f43983o = b;
                this.f43985q = i;
                return;
            }
            this.f43982n = new ArrayList<>();
            if (C12575k.m29418a().m29413d() == 1) {
                int c2 = m28796c(i, eVar);
                eVar = m28799b(eVar);
                i2 = c2;
            } else {
                i2 = i;
            }
            this.f43980l.m28883c(eVar);
            this.f43979k.m28883c(eVar);
            this.f43978j.m28883c(eVar);
            m28791e();
            m28786g();
            m28788f();
            if (!this.f43984p) {
                m28789e(eVar);
                m28792d(eVar);
                m28795c(eVar);
            }
            m28807a(eVar);
            this.f43971c.m29632a(0);
            this.f43971c.m29618a(this.f43982n);
            this.f43971c.m29613b(eVar.m29308s());
            int d = m28793d(this.f43971c.m29629a(i2, eVar.m29315m(), eVar.m29313n(), 0, 0, 0), eVar);
            AbstractC12647l lVar = this.f43973e;
            if (lVar != null) {
                d = lVar.mo28489b(d, eVar);
            }
            int b2 = m28800b(d, eVar);
            AbstractC12647l lVar2 = this.f43973e;
            if (lVar2 != null) {
                lVar2.mo28490a(b2, eVar);
            }
            m28787f(b2, eVar);
            this.f43983o = eVar;
            this.f43985q = i;
        }
    }

    /* renamed from: a */
    private void m28807a(C12586e eVar) {
        List<C12757a.C12767j> h;
        if (!(!this.f43981m.m28821b() || (h = this.f43981m.m28815h()) == null || h.size() == 0)) {
            long a = C12783e.m28429a(eVar) / 1000;
            for (C12757a.C12767j jVar : h) {
                if (a <= jVar.f44379c) {
                    return;
                }
                if (a > jVar.f44379c && a <= jVar.f44380d) {
                    this.f43982n.add(m28808a(jVar.f44377a, jVar.f44378b));
                }
            }
        }
    }

    /* renamed from: b */
    private C12586e m28799b(C12586e eVar) {
        int h = (360 - eVar.m29325h()) - C12574j.m29429a().m29421e();
        if (h == 90 || h == 270) {
            int n = eVar.m29313n();
            eVar.m29318k(eVar.m29315m());
            eVar.m29320j(n);
            eVar.m29330e(0);
        }
        return eVar;
    }

    /* renamed from: b */
    private int m28800b(int i, C12586e eVar) {
        if (this.f43976h == null || eVar.m29315m() == 0 || eVar.m29313n() == 0) {
            return i;
        }
        this.f43976h.m28784a(C12573i.m29459a().f43369s);
        this.f43976h.m28776b(eVar.m29315m(), eVar.m29313n());
        this.f43976h.m28783a(this.f43974f.f43455a, this.f43974f.f43456b);
        return this.f43976h.m28772d(i);
    }

    /* renamed from: c */
    private int m28796c(int i, C12586e eVar) {
        if (this.f43986r == null || eVar.m29315m() == 0 || eVar.m29313n() == 0) {
            return i;
        }
        this.f43986r.m28784a(C12573i.m29459a().f43369s);
        int h = (360 - eVar.m29325h()) - C12574j.m29429a().m29421e();
        this.f43986r.m28777b(h);
        this.f43986r.m28776b(eVar.m29315m(), eVar.m29313n());
        if (h == 90 || h == 270) {
            this.f43986r.m28783a(eVar.m29313n(), eVar.m29315m());
        } else {
            this.f43986r.m28783a(eVar.m29315m(), eVar.m29313n());
        }
        return this.f43986r.m28772d(i);
    }

    /* renamed from: d */
    private int m28793d(int i, C12586e eVar) {
        C12684e eVar2 = this.f43977i;
        if (eVar2 == null) {
            return i;
        }
        eVar2.m28873a(eVar);
        return this.f43977i.m28872a(eVar, i);
    }

    /* renamed from: c */
    private void m28795c(C12586e eVar) {
        Bitmap decodeFile;
        List<C12582a> b = this.f43980l.m28932b();
        if (b == null || b.size() == 0) {
            this.f43980l.m28886a(this.f43974f);
            this.f43980l.m28936a(eVar);
            b = this.f43980l.m28932b();
        }
        for (C12582a aVar : b) {
            long e = eVar.m29331e() / 1000;
            if (e > aVar.f43439c && e <= aVar.f43440d && (decodeFile = BitmapFactory.decodeFile(aVar.f43437a)) != null) {
                if (aVar.f43441e == 0.0f) {
                    this.f43982n.add(m28808a(decodeFile, aVar.f43438b));
                } else {
                    this.f43982n.add(m28808a(C12779a.m28449a(aVar.f43441e, decodeFile), aVar.f43438b));
                }
            }
        }
    }

    /* renamed from: d */
    private void m28792d(C12586e eVar) {
        List<C12757a.C12762e> b = this.f43979k.m28854b();
        if (b == null || b.size() == 0) {
            this.f43979k.m28886a(this.f43974f);
            this.f43979k.m28857a(eVar);
            b = this.f43979k.m28854b();
        }
        for (C12757a.C12762e eVar2 : b) {
            long e = eVar.m29331e() / 1000;
            if (e >= eVar2.f44364c && e <= eVar2.f44365d) {
                this.f43982n.add(m28808a(eVar2.f44362a, eVar2.f44363b));
            }
        }
    }

    /* renamed from: e */
    private void m28789e(C12586e eVar) {
        List<C12757a.C12767j> b = this.f43978j.m28839b();
        if (b == null || b.size() == 0) {
            this.f43978j.m28886a(this.f43974f);
            this.f43978j.m28842a(eVar);
            b = this.f43978j.m28839b();
        }
        for (C12757a.C12767j jVar : b) {
            long e = eVar.m29331e() / 1000;
            if (e >= jVar.f44379c && e <= jVar.f44380d) {
                this.f43982n.add(m28808a(jVar.f44377a, jVar.f44378b));
            }
        }
    }

    /* renamed from: e */
    private void m28790e(int i, C12586e eVar) {
        if (this.f43972d != null) {
            C12572h a = C12572h.m29476a();
            if (!a.m29466e()) {
                if (eVar.m29311p()) {
                    do {
                        int h = a.m29463h();
                        C12586e eVar2 = this.f43983o;
                        if (eVar2 != null) {
                            long e = eVar2.m29331e();
                            C12588g d = a.m29467d();
                            C12688i iVar = this.f43975g;
                            if (iVar != null) {
                                iVar.m28827b(this.f43983o.m29315m(), this.f43983o.m29313n());
                                this.f43975g.m28834a(d.f43455a, d.f43456b);
                                Bitmap a2 = C12782d.m28432a(this.f43975g.m28828b(i), d.f43455a, d.f43456b);
                                AbstractC12655s sVar = this.f43972d;
                                if (sVar != null) {
                                    sVar.mo29048a(h, e, a2);
                                }
                            }
                        }
                    } while (!a.m29466e());
                    return;
                }
                int h2 = a.m29463h();
                long g = a.m29464g();
                C12588g d2 = a.m29467d();
                C12688i iVar2 = this.f43975g;
                if (iVar2 != null) {
                    iVar2.m28827b(eVar.m29315m(), eVar.m29313n());
                    this.f43975g.m28834a(d2.f43455a, d2.f43456b);
                    this.f43972d.mo29048a(h2, g, C12782d.m28432a(this.f43975g.m28828b(i), d2.f43455a, d2.f43456b));
                }
            }
        }
    }

    /* renamed from: f */
    private void m28787f(int i, C12586e eVar) {
        if (this.f43972d != null) {
            C12572h a = C12572h.m29476a();
            if (!a.m29466e()) {
                if (eVar.m29311p()) {
                    do {
                        int h = a.m29463h();
                        a.m29464g();
                        C12586e eVar2 = this.f43983o;
                        if (eVar2 != null) {
                            long e = eVar2.m29331e();
                            C12588g d = a.m29467d();
                            C12688i iVar = this.f43975g;
                            if (iVar != null) {
                                iVar.m28827b(this.f43983o.m29315m(), this.f43983o.m29313n());
                                this.f43975g.m28834a(d.f43455a, d.f43456b);
                                Bitmap a2 = C12782d.m28432a(this.f43975g.m28828b(i), d.f43455a, d.f43456b);
                                AbstractC12655s sVar = this.f43972d;
                                if (sVar != null) {
                                    sVar.mo29048a(h, e, a2);
                                }
                            }
                        }
                    } while (!a.m29466e());
                    return;
                }
                long e2 = eVar.m29331e();
                if (C12573i.m29459a().f43368r || a.m29460k() || e2 >= a.m29465f()) {
                    int h2 = a.m29463h();
                    long g = a.m29464g();
                    C12588g d2 = a.m29467d();
                    C12688i iVar2 = this.f43975g;
                    if (iVar2 != null) {
                        iVar2.m28827b(eVar.m29315m(), eVar.m29313n());
                        this.f43975g.m28834a(d2.f43455a, d2.f43456b);
                        this.f43972d.mo29048a(h2, g, C12782d.m28432a(this.f43975g.m28828b(i), d2.f43455a, d2.f43456b));
                    }
                }
            }
        }
    }

    /* renamed from: e */
    private void m28791e() {
        C12584c c = this.f43970b.m29423c();
        if (c != null && c.m29357a()) {
            this.f43971c.m29610c(c.f43445a);
            this.f43971c.m29609d(c.f43446b);
        }
    }

    /* renamed from: f */
    private void m28788f() {
        C12585d d = this.f43970b.m29422d();
        if (d != null) {
            float d2 = d.m29351d();
            Bitmap e = d.m29350e();
            Bitmap f = d.m29349f();
            this.f43971c.m29633a(d2, e, d.m29354b(), f, d.m29352c());
        }
    }

    /* renamed from: g */
    private void m28786g() {
        C12591j b = this.f43970b.m29424b();
        if (b != null) {
            this.f43982n.add(m28808a(b.m29298c(), b.m29297d()));
        }
    }

    /* renamed from: a */
    private C12542d.C12547d m28808a(Bitmap bitmap, C12757a.C12764g gVar) {
        C12542d.C12547d dVar = new C12542d.C12547d();
        dVar.f43244a = bitmap;
        dVar.f43245b = gVar.f44368a;
        dVar.f43246c = gVar.f44369b;
        dVar.f43247d = gVar.f44370c;
        return dVar;
    }

    /* renamed from: b */
    public void m28798b(boolean z) {
        this.f43987s = z;
    }
}
