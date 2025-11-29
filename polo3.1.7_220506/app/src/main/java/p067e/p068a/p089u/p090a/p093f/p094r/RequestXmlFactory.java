package p067e.p068a.p089u.p090a.p093f.p094r;

import com.lzy.okgo.model.HttpHeaders;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p067e.p068a.p089u.p090a.p091d.XmlWriter;
import p067e.p068a.p089u.p090a.p093f.PartETag;

/* renamed from: e.a.u.a.f.r.f */
/* loaded from: classes.dex */
public class RequestXmlFactory {

    /* compiled from: RequestXmlFactory.java */
    /* renamed from: e.a.u.a.f.r.f$a */
    /* loaded from: classes.dex */
    public static class C3947a implements Comparator<PartETag> {
        /* renamed from: a */
        public int compare(PartETag gVar, PartETag gVar2) {
            if (gVar.m10561b() < gVar2.m10561b()) {
                return -1;
            }
            return gVar.m10561b() > gVar2.m10561b() ? 1 : 0;
        }
    }

    /* renamed from: a */
    public static byte[] m10540a(List<PartETag> list) {
        XmlWriter e0Var = new XmlWriter();
        e0Var.m10602a("CompleteMultipartUpload");
        if (list != null) {
            Collections.sort(list, new C3947a());
            for (PartETag gVar : list) {
                e0Var.m10602a("Part");
                e0Var.m10602a("PartNumber");
                e0Var.m10599b(Integer.toString(gVar.m10561b()));
                e0Var.m10603a();
                e0Var.m10602a(HttpHeaders.HEAD_KEY_E_TAG);
                e0Var.m10599b(gVar.m10562a());
                e0Var.m10603a();
                e0Var.m10603a();
            }
        }
        e0Var.m10603a();
        return e0Var.m10600b();
    }
}
