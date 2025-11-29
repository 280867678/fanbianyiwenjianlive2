package f.a.a.a;

import android.text.TextUtils;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.b.e;
import f.a.a.b;
import f.c.c.e;
import f.c.d.i;
import f.c.j.g;
import java.util.HashMap;

/* compiled from: ExecuteCallbackAfterFilter.java */
/* loaded from: classes.dex */
public final class c implements b {
    @Override // f.a.a.f
    public final String a() {
        return "mtopsdk.ExecuteCallbackAfterFilter";
    }

    @Override // f.a.a.b
    public final String a(e eVar) {
        g gVar = eVar.g;
        i iVar = eVar.c;
        gVar.K = System.currentTimeMillis();
        String str = eVar.h;
        f.c.c.g gVar2 = new f.c.c.g(iVar);
        gVar2.f11489b = str;
        gVar.V = com.taobao.tao.remotebusiness.b.a(iVar.f(), "x-s-traceid");
        gVar.W = com.taobao.tao.remotebusiness.b.a(iVar.f(), "eagleeye-traceid");
        gVar.u = iVar.l();
        gVar.t = iVar.i();
        gVar.w = iVar.g();
        gVar.k();
        f.c.c.i iVar2 = eVar.e;
        try {
            boolean z = !(eVar.k instanceof MtopBusiness);
            if (z) {
                gVar.L = System.currentTimeMillis();
            }
            if (iVar2 instanceof e.b) {
                ((e.b) iVar2).onFinished(gVar2, eVar.d.R);
            }
            if (f.c.i.b.a() != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("key_data_response", eVar.c.j());
                hashMap.put("key_data_seq", eVar.h);
                f.c.i.b.a();
            }
            if (f.c.i.b.b() != null) {
                String a2 = com.taobao.tao.remotebusiness.b.a(eVar.c.f(), "MTOP-x-ali-ab");
                if (!TextUtils.isEmpty(a2)) {
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("MTOP-x-ali-ab", a2);
                    hashMap2.put("key_data_seq", eVar.h);
                    f.c.i.b.b();
                }
            }
            if (!z) {
                return "CONTINUE";
            }
            gVar.M = System.currentTimeMillis();
            gVar.a();
            return "CONTINUE";
        } catch (Throwable th) {
            f.b.c.e.a("mtopsdk.ExecuteCallbackAfterFilter", str, "call MtopFinishListener error,apiKey=" + eVar.b.c(), th);
            return "CONTINUE";
        }
    }
}
