package f.a.a.c;

import a.b.a.g0;
import android.text.TextUtils;
import com.taobao.tao.remotebusiness.b.e;
import f.a.a.d;
import f.c.a.b.b;
import f.c.d.i;
import f.c.j.a;
import f.c.j.g;

/* compiled from: NetworkConvertBeforeFilter.java */
/* loaded from: classes.dex */
public final class c implements d {

    /* renamed from: a  reason: collision with root package name */
    private b f11415a;

    public c(@g0 b bVar) {
        this.f11415a = bVar;
    }

    @Override // f.a.a.f
    public final String a() {
        return "mtopsdk.NetworkConvertBeforeFilter";
    }

    @Override // f.a.a.d
    public final String b(e eVar) {
        mtopsdk.network.domain.d a2 = this.f11415a.a(eVar);
        g gVar = eVar.g;
        a2.p = gVar.d0;
        String j2 = gVar.j();
        if (!TextUtils.isEmpty(j2)) {
            a2.f12935c.put("c-launch-info", j2);
        }
        eVar.j = a2;
        eVar.g.e0 = a2.f12933a;
        if (a2 != null) {
            return "CONTINUE";
        }
        eVar.c = new i(eVar.b.a(), eVar.b.e(), a.ERRCODE_NETWORK_REQUEST_CONVERT_ERROR, a.ERRMSG_NETWORK_REQUEST_CONVERT_ERROR);
        f.a.c.a.a(eVar);
        return "STOP";
    }
}
