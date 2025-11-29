package tencent.p558r7;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.q */
/* loaded from: classes.dex */
public final class C4956q {

    /* renamed from: a */
    public final String f19303a;

    /* renamed from: b */
    public final String f19304b;

    /* renamed from: c */
    public final String f19305c;

    /* renamed from: d */
    public final long f19306d;

    /* renamed from: e */
    public final long f19307e;

    /* renamed from: f */
    public final C4992t f19308f;

    public C4956q(C4866i5 i5Var, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        C4992t tVar;
        C5817h0.m2436n(str2);
        C5817h0.m2436n(str3);
        this.f19303a = str2;
        this.f19304b = str3;
        this.f19305c = true == TextUtils.isEmpty(str) ? null : str;
        this.f19306d = j;
        this.f19307e = j2;
        if (j2 != 0 && j2 > j) {
            i5Var.mo4174d().f19581i.m3908b("Event created with reverse previous/current timestamps. appId", C5068z3.m3890t(str2));
        }
        if (!bundle.isEmpty()) {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    i5Var.mo4174d().f19578f.m3909a("Param name can't be null");
                    it.remove();
                } else {
                    Object o = i5Var.m4178A().m3997o(next, bundle2.get(next));
                    if (o == null) {
                        i5Var.mo4174d().f19581i.m3908b("Param value can't be null", i5Var.f18961m.m3922e(next));
                        it.remove();
                    } else {
                        i5Var.m4178A().m4037B(bundle2, next, o);
                    }
                }
            }
            tVar = new C4992t(bundle2);
        } else {
            tVar = new C4992t(new Bundle());
        }
        this.f19308f = tVar;
    }

    /* renamed from: a */
    public final C4956q m3971a(C4866i5 i5Var, long j) {
        return new C4956q(i5Var, this.f19305c, this.f19303a, this.f19304b, this.f19306d, j, this.f19308f);
    }

    public final String toString() {
        String str = this.f19303a;
        String str2 = this.f19304b;
        return outline.m3653M(outline.m3642X("Event{appId='", str, "', name='", str2, "', params="), this.f19308f.toString(), "}");
    }

    public C4956q(C4866i5 i5Var, String str, String str2, String str3, long j, long j2, C4992t tVar) {
        C5817h0.m2436n(str2);
        C5817h0.m2436n(str3);
        Objects.requireNonNull(tVar, "null reference");
        this.f19303a = str2;
        this.f19304b = str3;
        this.f19305c = true == TextUtils.isEmpty(str) ? null : str;
        this.f19306d = j;
        this.f19307e = j2;
        if (j2 != 0 && j2 > j) {
            i5Var.mo4174d().f19581i.m3907c("Event created with reverse previous/current timestamps. appId, name", C5068z3.m3890t(str2), C5068z3.m3890t(str3));
        }
        this.f19308f = tVar;
    }
}
