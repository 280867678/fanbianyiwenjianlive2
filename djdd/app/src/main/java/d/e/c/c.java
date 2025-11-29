package d.e.c;

import com.duoduo.data.model.b;
import com.duoduo.data.model.h;
import com.duoduo.data.model.r;
import com.duoduo.data.model.t;
import com.duoduo.service.DDService;
import com.duoduo.util.f0;
import com.duoduo.util.i;
import com.duoduo.util.v0.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DlMgr.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    private static final String f8209b = "DlMgr";

    /* renamed from: a  reason: collision with root package name */
    private i f8210a;

    public c(i iVar) {
        this.f8210a = iVar;
    }

    public static void a(String str) {
        f0.b("SP_DOWNLOAD_DIR_PATH", str);
    }

    public static int c() {
        return f0.a("SP_DOWNLOAD_DIR_TYPE", 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String d() {
        int c2 = c();
        if (c2 == 0) {
            return i.a(2);
        }
        if (c2 == 1) {
            return i.a(15);
        }
        return f0.a("SP_DOWNLOAD_DIR_PATH", i.a(2));
    }

    public static void e(int i2) {
        f0.b("SP_DOWNLOAD_DIR_TYPE", i2);
    }

    public static String f() {
        return f0.a("SP_DOWNLOAD_DIR_PATH", i.a(2));
    }

    public boolean b(int i2) {
        i iVar = this.f8210a;
        return iVar != null && iVar.b(i2);
    }

    public boolean a(int i2, int i3) {
        i iVar = this.f8210a;
        return iVar != null && iVar.a(i2, i3);
    }

    public boolean b(r rVar) {
        if (rVar == null) {
            return false;
        }
        return a(new h(rVar), false);
    }

    public boolean c(int i2) {
        i iVar = this.f8210a;
        return iVar != null && iVar.d(i2);
    }

    public void e(t tVar) {
        i iVar = this.f8210a;
        if (iVar != null) {
            iVar.f(tVar);
        }
    }

    public void f(t tVar) {
        i iVar = this.f8210a;
        if (iVar != null) {
            iVar.c(tVar);
        }
    }

    public void a(h hVar) {
        i iVar;
        if (hVar != null && (iVar = this.f8210a) != null) {
            iVar.a(hVar);
        }
    }

    public h c(t tVar) {
        i iVar = this.f8210a;
        if (iVar == null) {
            return null;
        }
        return iVar.d(tVar);
    }

    public static c e() {
        if (DDService.g() != null) {
            return DDService.g();
        }
        a.b(f8209b, "还没有初始化完，不应该调用这里");
        return new c(null);
    }

    public void b(t tVar) {
        i iVar = this.f8210a;
        if (iVar != null) {
            iVar.e(tVar);
        }
    }

    public boolean a(r rVar) {
        if (rVar == null) {
            return false;
        }
        return a(new h(rVar), true);
    }

    public h d(t tVar) {
        i iVar = this.f8210a;
        if (iVar == null) {
            return null;
        }
        return iVar.a(tVar);
    }

    public void b() {
        i iVar = this.f8210a;
        if (iVar != null) {
            iVar.a();
            this.f8210a = null;
        }
    }

    public boolean a(r rVar, b bVar) {
        if (rVar == null) {
            return false;
        }
        return a(new h(rVar, bVar), true);
    }

    public h d(int i2) {
        i iVar = this.f8210a;
        if (iVar == null) {
            return null;
        }
        return iVar.a(i2);
    }

    private boolean a(h hVar, boolean z) {
        i iVar;
        return (hVar == null || (iVar = this.f8210a) == null || !iVar.a(hVar, z)) ? false : true;
    }

    public List<h> a() {
        i iVar = this.f8210a;
        if (iVar == null) {
            return null;
        }
        return iVar.b();
    }

    public static List<r> a(List<h> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (h hVar : list) {
                if (hVar != null && hVar.f3640j.a(h.DOWNLOAD)) {
                    arrayList.add(hVar.e());
                }
            }
        }
        return arrayList;
    }

    public h a(int i2) {
        List<h> b2;
        i iVar = this.f8210a;
        if (!(iVar == null || (b2 = iVar.b()) == null || b2.size() == 0)) {
            for (int i3 = 0; i3 < b2.size(); i3++) {
                if (b2.get(i3).f3631a.f3687a == i2) {
                    return b2.get(i3);
                }
            }
        }
        return null;
    }

    public void a(t tVar) {
        i iVar = this.f8210a;
        if (iVar != null) {
            iVar.b(tVar);
        }
    }
}
