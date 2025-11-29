package com;

import arm.bn;
import arm.rl;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.xml.transform.OutputKeys;
import org.eclipse.jetty.http.C20551j;

/* compiled from: ۢۢۖۢۢۢۢۢۖۢۖۢۖۖۖۢۖۖۢۢۢۖۖۢۢۖۖۖۖۖ */
/* renamed from: com.ql */
/* loaded from: classes6.dex */
public final class C11405ql implements AbstractC5197gb {

    /* renamed from: e */
    public static final C3492bg f39045e = C3492bg.encodeUtf8("connection");

    /* renamed from: f */
    public static final C3492bg f39046f = C3492bg.encodeUtf8("host");

    /* renamed from: g */
    public static final C3492bg f39047g = C3492bg.encodeUtf8(C20551j.f63430e);

    /* renamed from: h */
    public static final C3492bg f39048h = C3492bg.encodeUtf8("proxy-connection");

    /* renamed from: i */
    public static final C3492bg f39049i = C3492bg.encodeUtf8("transfer-encoding");

    /* renamed from: j */
    public static final C3492bg f39050j = C3492bg.encodeUtf8("te");

    /* renamed from: k */
    public static final C3492bg f39051k = C3492bg.encodeUtf8(OutputKeys.ENCODING);

    /* renamed from: l */
    public static final C3492bg f39052l;

    /* renamed from: m */
    public static final List<bn> f39053m;

    /* renamed from: n */
    public static final List<bn> f39054n;

    /* renamed from: a */
    public final C4547eA f39055a;

    /* renamed from: b */
    public final C4377dQ f39056b;

    /* renamed from: c */
    public final C11388qU f39057c;

    /* renamed from: d */
    public C3994co f39058d;

    static {
        C3492bg encodeUtf8 = C3492bg.encodeUtf8("upgrade");
        f39052l = encodeUtf8;
        f39053m = C8600oh.m42067a(f39045e, f39046f, f39047g, f39048h, f39050j, f39049i, f39051k, encodeUtf8, C8564ny.f27624f, C8564ny.f27625g, C8564ny.f27626h, C8564ny.f27627i);
        f39054n = C8600oh.m42067a(f39045e, f39046f, f39047g, f39048h, f39050j, f39049i, f39051k, f39052l);
    }

    public C11405ql(C4547eA eAVar, C4377dQ dQVar, C11388qU qUVar) {
        this.f39055a = eAVar;
        this.f39056b = dQVar;
        this.f39057c = qUVar;
    }

    @Override // com.AbstractC5197gb
    /* renamed from: a */
    public AbstractC3988ci mo33668a(C5177gH gHVar, long j) {
        return this.f39058d.m57165c();
    }

    @Override // com.AbstractC5197gb
    /* renamed from: a */
    public AbstractC7953jc mo33667a(C7952jb jbVar) {
        return new C7954jd(jbVar.f25988f, C5200ge.m52359a(new C11404qk(this, this.f39058d.f11688g)));
    }

    @Override // com.AbstractC5197gb
    /* renamed from: a */
    public void mo33670a() {
        ((C3989cj) this.f39058d.m57165c()).close();
    }

    @Override // com.AbstractC5197gb
    /* renamed from: b */
    public void mo33665b() {
        this.f39057c.f38987q.flush();
    }

    @Override // com.AbstractC5197gb
    /* renamed from: a */
    public C7734ja mo33666a(boolean z) {
        List<rl> g = this.f39058d.m57160g();
        C3965cf cfVar = new C3965cf();
        int size = g.size();
        C8027kx kxVar = null;
        for (int i = 0; i < size; i++) {
            C8564ny nyVar = g.get(i);
            if (nyVar != null) {
                C3492bg bgVar = nyVar.f27628a;
                String utf8 = nyVar.f27629b.utf8();
                if (bgVar.equals(C8564ny.f27623e)) {
                    kxVar = C8027kx.m43581a("HTTP/1.1 " + utf8);
                } else if (!f39054n.contains(bgVar)) {
                    AbstractC4656ey.f13552a.mo55180a(cfVar, bgVar.utf8(), utf8);
                }
            } else if (kxVar != null && kxVar.f26165b == 100) {
                cfVar = new C3965cf();
                kxVar = null;
            }
        }
        if (kxVar != null) {
            C7734ja jaVar = new C7734ja();
            jaVar.f25673b = EnumC5155fm.HTTP_2;
            jaVar.f25674c = kxVar.f26165b;
            jaVar.f25675d = kxVar.f26166c;
            List<String> list = cfVar.f11649a;
            C3965cf cfVar2 = new C3965cf();
            Collections.addAll(cfVar2.f11649a, (String[]) list.toArray(new String[list.size()]));
            jaVar.f25677f = cfVar2;
            if (z) {
                if (((C4657ez) AbstractC4656ey.f13552a) == null) {
                    throw null;
                } else if (jaVar.f25674c == 100) {
                    return null;
                }
            }
            return jaVar;
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // com.AbstractC5197gb
    /* renamed from: a */
    public void mo33669a(C5177gH gHVar) {
        if (this.f39058d == null) {
            boolean z = gHVar.f15412d != null;
            C3966cg cgVar = gHVar.f15411c;
            ArrayList arrayList = new ArrayList(cgVar.m57187b() + 4);
            arrayList.add(new C8564ny(C8564ny.f27624f, gHVar.f15410b));
            arrayList.add(new C8564ny(C8564ny.f27625g, C11458rl.m33506a(gHVar.f15409a)));
            String a = gHVar.f15411c.m57188a("Host");
            if (a != null) {
                arrayList.add(new C8564ny(C8564ny.f27627i, a));
            }
            arrayList.add(new C8564ny(C8564ny.f27626h, gHVar.f15409a.f13103a));
            int b = cgVar.m57187b();
            for (int i = 0; i < b; i++) {
                C3492bg encodeUtf8 = C3492bg.encodeUtf8(cgVar.m57189a(i).toLowerCase(Locale.US));
                if (!f39053m.contains(encodeUtf8)) {
                    arrayList.add(new C8564ny(encodeUtf8, cgVar.m57186b(i)));
                }
            }
            C3994co a2 = this.f39057c.m33698a(0, arrayList, z);
            this.f39058d = a2;
            a2.f11690i.mo43465a(this.f39055a.f13246y, TimeUnit.MILLISECONDS);
            this.f39058d.f11691j.mo43465a(this.f39055a.f13247z, TimeUnit.MILLISECONDS);
        }
    }
}
