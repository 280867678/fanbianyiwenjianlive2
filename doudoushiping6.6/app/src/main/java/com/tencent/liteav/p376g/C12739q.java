package com.tencent.liteav.p376g;

import android.content.Context;
import com.tencent.liteav.beauty.C12542d;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.p374e.AbstractC12647l;
import com.tencent.liteav.p375f.C12691l;

/* renamed from: com.tencent.liteav.g.q */
/* loaded from: classes5.dex */
public class C12739q {

    /* renamed from: a */
    private Context f44228a;

    /* renamed from: b */
    private C12542d f44229b;

    /* renamed from: c */
    private C12691l f44230c;

    /* renamed from: d */
    private C12691l f44231d;

    /* renamed from: e */
    private AbstractC12647l f44232e;

    /* renamed from: f */
    private C12588g f44233f;

    public C12739q(Context context) {
        this.f44228a = context;
    }

    /* renamed from: a */
    public void m28528a() {
        this.f44229b = new C12542d(this.f44228a, true);
    }

    /* renamed from: b */
    public void m28522b() {
        this.f44230c = new C12691l(false);
        this.f44230c.m28785a();
        this.f44231d = new C12691l(true);
        this.f44231d.m28785a();
    }

    /* renamed from: c */
    public void m28520c() {
        C12691l lVar = this.f44230c;
        if (lVar != null) {
            lVar.m28778b();
            this.f44230c = null;
        }
        C12691l lVar2 = this.f44231d;
        if (lVar2 != null) {
            lVar2.m28778b();
            this.f44231d = null;
        }
    }

    /* renamed from: d */
    public void m28518d() {
        C12542d dVar = this.f44229b;
        if (dVar != null) {
            dVar.m29635a();
            this.f44229b = null;
        }
    }

    /* renamed from: a */
    public void m28524a(AbstractC12647l lVar) {
        this.f44232e = lVar;
    }

    /* renamed from: a */
    public void m28525a(C12588g gVar) {
        this.f44233f = gVar;
    }

    /* renamed from: a */
    public void m28523a(float[] fArr) {
        C12542d dVar = this.f44229b;
        if (dVar != null) {
            dVar.m29615a(fArr);
        }
    }

    /* renamed from: a */
    public void m28527a(int i, C12586e eVar) {
        if (this.f44229b != null && eVar != null) {
            int c = m28519c(i, eVar);
            C12586e a = m28526a(eVar);
            this.f44229b.m29632a(0);
            int a2 = this.f44229b.m29629a(c, a.m29315m(), a.m29313n(), 0, 0, 0);
            AbstractC12647l lVar = this.f44232e;
            if (lVar != null) {
                a2 = lVar.mo28489b(a2, a);
            }
            int b = m28521b(a2, a);
            AbstractC12647l lVar2 = this.f44232e;
            if (lVar2 != null) {
                lVar2.mo28490a(b, a);
            }
        }
    }

    /* renamed from: a */
    private C12586e m28526a(C12586e eVar) {
        int h = 360 - eVar.m29325h();
        if (h == 90 || h == 270) {
            int n = eVar.m29313n();
            eVar.m29318k(eVar.m29315m());
            eVar.m29320j(n);
        }
        return eVar;
    }

    /* renamed from: b */
    private int m28521b(int i, C12586e eVar) {
        if (this.f44230c == null || eVar.m29315m() == 0 || eVar.m29313n() == 0) {
            return i;
        }
        this.f44230c.m28784a(C12749s.m28483r().f44260t);
        this.f44230c.m28776b(eVar.m29315m(), eVar.m29313n());
        this.f44230c.m28783a(this.f44233f.f43455a, this.f44233f.f43456b);
        return this.f44230c.m28772d(i);
    }

    /* renamed from: c */
    private int m28519c(int i, C12586e eVar) {
        if (this.f44231d == null || eVar.m29315m() == 0 || eVar.m29313n() == 0) {
            return i;
        }
        this.f44231d.m28784a(C12749s.m28483r().f44260t);
        int h = 360 - eVar.m29325h();
        this.f44231d.m28777b(h);
        this.f44231d.m28776b(eVar.m29315m(), eVar.m29313n());
        if (h == 90 || h == 270) {
            this.f44231d.m28783a(eVar.m29313n(), eVar.m29315m());
        } else {
            this.f44231d.m28783a(eVar.m29315m(), eVar.m29313n());
        }
        return this.f44231d.m28772d(i);
    }
}
