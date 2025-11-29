package b.b.a.c.a;

import android.text.TextUtils;
import b.b.a.c.b;
import b.b.a.c.c.r;
import b.b.a.n;
import b.b.a.p;
import b.b.a.w;
import com.koushikdutta.async.http.Multimap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class f extends r implements b.b.a.c.a.a<Multimap> {
    public w k;
    public b l;
    public n m;
    public g n;
    public a p;
    public ArrayList<g> q;

    /* loaded from: classes2.dex */
    public interface a {
        void a(g gVar);
    }

    public f(String str) {
        String b2 = Multimap.c(str).b("boundary");
        if (b2 == null) {
            b(new Exception("No boundary found for multipart/form-data"));
        } else {
            a(b2);
        }
    }

    public void a(g gVar) {
        if (this.q == null) {
            this.q = new ArrayList<>();
        }
        this.q.add(gVar);
    }

    @Override // b.b.a.c.a.a
    public void a(p pVar, b.b.a.a.a aVar) {
        a(pVar);
        a(aVar);
    }

    @Override // b.b.a.c.a.a
    public boolean h() {
        return false;
    }

    @Override // b.b.a.c.c.r
    public void k() {
        super.k();
        n();
    }

    @Override // b.b.a.c.c.r
    public void l() {
        b bVar = new b();
        this.k = new w();
        this.k.a(new e(this, bVar));
        a(this.k);
    }

    public List<g> m() {
        ArrayList<g> arrayList = this.q;
        if (arrayList == null) {
            return null;
        }
        return new ArrayList(arrayList);
    }

    public void n() {
        if (this.m != null) {
            if (this.l == null) {
                this.l = new b();
            }
            String j = this.m.j();
            String a2 = TextUtils.isEmpty(this.n.a()) ? "unnamed" : this.n.a();
            k kVar = new k(a2, j);
            kVar.f81b = this.n.f81b;
            a(kVar);
            this.l.a(a2, j);
            this.n = null;
            this.m = null;
        }
    }

    public String toString() {
        Iterator<g> it2 = m().iterator();
        return it2.hasNext() ? it2.next().toString() : "multipart content is empty";
    }
}
