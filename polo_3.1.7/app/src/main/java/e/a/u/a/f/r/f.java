package e.a.u.a.f.r;

import com.lzy.okgo.model.HttpHeaders;
import e.a.u.a.d.e0;
import e.a.u.a.f.g;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: RequestXmlFactory.java */
/* loaded from: classes.dex */
public class f {

    /* compiled from: RequestXmlFactory.java */
    /* loaded from: classes.dex */
    public static class a implements Comparator<g> {
        /* renamed from: a */
        public int compare(g gVar, g gVar2) {
            if (gVar.b() < gVar2.b()) {
                return -1;
            }
            return gVar.b() > gVar2.b() ? 1 : 0;
        }
    }

    public static byte[] a(List<g> list) {
        e0 e0Var = new e0();
        e0Var.a("CompleteMultipartUpload");
        if (list != null) {
            Collections.sort(list, new a());
            for (g gVar : list) {
                e0Var.a("Part");
                e0Var.a("PartNumber");
                e0Var.b(Integer.toString(gVar.b()));
                e0Var.a();
                e0Var.a(HttpHeaders.HEAD_KEY_E_TAG);
                e0Var.b(gVar.a());
                e0Var.a();
                e0Var.a();
            }
        }
        e0Var.a();
        return e0Var.b();
    }
}
