package com;

import android.support.p019v4.app.NotificationCompat;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: ۢۖۖۖۖۢۢۖۢۖۖۢۖۢۖۢۢۖۖۢۖۢۢۖۢۖۢۖۢۖ */
/* renamed from: com.ga */
/* loaded from: classes6.dex */
public final class C5196ga implements AbstractC4684fZ {

    /* renamed from: a */
    public final C4547eA f15451a;

    /* renamed from: b */
    public final C7719jL f15452b;

    /* renamed from: c */
    public final C5177gH f15453c;

    /* renamed from: d */
    public final boolean f15454d;

    /* renamed from: e */
    public boolean f15455e;

    public C5196ga(C4547eA eAVar, C5177gH gHVar, boolean z) {
        AbstractC2411ae aeVar = eAVar.f13228g;
        this.f15451a = eAVar;
        this.f15453c = gHVar;
        this.f15454d = z;
        this.f15452b = new C7719jL(eAVar, z);
        AbstractC12068tK tKVar = ((C2412af) aeVar).f4537a;
    }

    /* renamed from: a */
    public void m52365a(AbstractC5904gl glVar) {
        synchronized (this) {
            if (!this.f15455e) {
                this.f15455e = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        this.f15452b.f25665d = C7631hx.f25459a.mo44267a("response.body().close()");
        this.f15451a.f13222a.m33467a(new C4683fY(this, glVar));
    }

    /* renamed from: b */
    public C7952jb m52364b() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f15451a.f13226e);
        arrayList.add(this.f15452b);
        arrayList.add(new C4548eB(this.f15451a.f13230i));
        arrayList.add(new C11403qj(this.f15451a.f13232k));
        arrayList.add(new C12156tc(this.f15451a));
        if (!this.f15454d) {
            arrayList.addAll(this.f15451a.f13227f);
        }
        arrayList.add(new C5156fn(this.f15454d));
        return new C7696ip(arrayList, null, null, null, 0, this.f15453c).m44066a(this.f15453c);
    }

    /* renamed from: c */
    public String m52363c() {
        C4490dd ddVar = this.f15453c.f15409a;
        if (ddVar != null) {
            C4489dc dcVar = new C4489dc();
            if (dcVar.m55579a(ddVar, "/...") != EnumC4488db.SUCCESS) {
                dcVar = null;
            }
            if (dcVar != null) {
                dcVar.f13095b = C4490dd.m55569a("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                dcVar.f13096c = C4490dd.m55569a("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return dcVar.m55580a().f13110h;
            }
            throw null;
        }
        throw null;
    }

    public Object clone() {
        return new C5196ga(this.f15451a, this.f15453c, this.f15454d);
    }

    /* renamed from: d */
    public String m52362d() {
        StringBuilder sb = new StringBuilder();
        if (this.f15452b != null) {
            sb.append("");
            sb.append(this.f15454d ? "web socket" : NotificationCompat.CATEGORY_CALL);
            sb.append(" to ");
            sb.append(m52363c());
            return sb.toString();
        }
        throw null;
    }

    /* renamed from: a */
    public C7952jb m52366a() {
        synchronized (this) {
            if (!this.f15455e) {
                this.f15455e = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        this.f15452b.f25665d = C7631hx.f25459a.mo44267a("response.body().close()");
        try {
            this.f15451a.f13222a.m33466a(this);
            C7952jb b = m52364b();
            if (b != null) {
                return b;
            }
            throw new IOException("Canceled");
        } finally {
            C11479sF sFVar = this.f15451a.f13222a;
            sFVar.m33465a(sFVar.f39289f, this, false);
        }
    }
}
