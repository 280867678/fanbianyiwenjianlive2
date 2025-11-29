package f.a.c;

import android.os.Handler;
import com.taobao.tao.remotebusiness.b.e;
import f.a.a.a.b;
import f.c.c.e;
import f.c.c.g;
import f.c.d.h;
import f.c.d.i;
import f.c.j.d;

/* compiled from: FilterUtils.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final b f11429a = new b();

    public static void a(e eVar) {
        i iVar = eVar.c;
        if (iVar != null && (eVar.e instanceof e.b)) {
            iVar.a(eVar.g);
            g gVar = new g(iVar);
            gVar.f11489b = eVar.h;
            eVar.g.K = System.currentTimeMillis();
            f11429a.a(eVar);
            a(eVar.d.Q, new b(eVar, iVar, gVar), eVar.h.hashCode());
        }
    }

    public static void a(Handler handler, Runnable runnable, int i2) {
        if (handler != null) {
            handler.post(runnable);
        } else {
            d.a(i2, runnable);
        }
    }

    public static void a(i iVar) {
        if (iVar != null) {
            String a2 = com.taobao.tao.remotebusiness.b.a(iVar.f(), "x-retcode");
            iVar.o = com.taobao.tao.remotebusiness.b.a(iVar.f(), "x-mapping-code");
            if (f.b.c.d.c(a2)) {
                iVar.b(a2);
            } else {
                iVar.B();
            }
        }
    }

    public static void a(f.a.b.b bVar, com.taobao.tao.remotebusiness.b.e eVar) {
        if (bVar == null) {
            i iVar = new i(f.c.j.a.ERRCODE_MTOPSDK_INIT_ERROR, f.c.j.a.ERRMSG_MTOPSDK_INIT_ERROR);
            h hVar = eVar.b;
            if (hVar != null) {
                iVar.a(hVar.a());
                iVar.d(eVar.b.e());
            }
            eVar.c = iVar;
            a(eVar);
        }
    }
}
