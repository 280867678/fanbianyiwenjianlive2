package p007b.p012b.p013a.p016c.p017a;

import android.text.TextUtils;
import com.koushikdutta.async.http.Multimap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p007b.p012b.p013a.AbstractC0710p;
import p007b.p012b.p013a.C0707n;
import p007b.p012b.p013a.C0718w;
import p007b.p012b.p013a.p014a.AbstractC0603a;
import p007b.p012b.p013a.p016c.C0642b;
import p007b.p012b.p013a.p016c.p019c.C0675r;

/* renamed from: b.b.a.c.a.f */
public class C0632f extends C0675r implements AbstractC0627a<Multimap> {

    /* renamed from: k */
    public C0718w f196k;

    /* renamed from: l */
    public C0642b f197l;

    /* renamed from: m */
    public C0707n f198m;

    /* renamed from: n */
    public C0634g f199n;

    /* renamed from: p */
    public AbstractC0633a f200p;

    /* renamed from: q */
    public ArrayList<C0634g> f201q;

    /* renamed from: b.b.a.c.a.f$a */
    public interface AbstractC0633a {
        /* renamed from: a */
        void mo11323a(C0634g gVar);
    }

    public C0632f(String str) {
        String b = Multimap.m1972c(str).mo34573b("boundary");
        if (b == null) {
            mo11341b(new Exception("No boundary found for multipart/form-data"));
        } else {
            mo11404a(b);
        }
    }

    /* renamed from: a */
    public void mo11317a(C0634g gVar) {
        if (this.f201q == null) {
            this.f201q = new ArrayList<>();
        }
        this.f201q.add(gVar);
    }

    @Override // p007b.p012b.p013a.p016c.p017a.AbstractC0627a
    /* renamed from: a */
    public void mo11313a(AbstractC0710p pVar, AbstractC0603a aVar) {
        mo11474a(pVar);
        mo11408a(aVar);
    }

    @Override // p007b.p012b.p013a.p016c.p017a.AbstractC0627a
    /* renamed from: h */
    public boolean mo11314h() {
        return false;
    }

    @Override // p007b.p012b.p013a.p016c.p019c.C0675r
    /* renamed from: k */
    public void mo11318k() {
        super.mo11318k();
        mo11321n();
    }

    @Override // p007b.p012b.p013a.p016c.p019c.C0675r
    /* renamed from: l */
    public void mo11319l() {
        C0642b bVar = new C0642b();
        this.f196k = new C0718w();
        this.f196k.mo11475a(new C0631e(this, bVar));
        mo11373a(this.f196k);
    }

    /* renamed from: m */
    public List<C0634g> mo11320m() {
        ArrayList<C0634g> arrayList = this.f201q;
        if (arrayList == null) {
            return null;
        }
        return new ArrayList(arrayList);
    }

    /* renamed from: n */
    public void mo11321n() {
        if (this.f198m != null) {
            if (this.f197l == null) {
                this.f197l = new C0642b();
            }
            String j = this.f198m.mo11460j();
            String a = TextUtils.isEmpty(this.f199n.mo11324a()) ? "unnamed" : this.f199n.mo11324a();
            C0638k kVar = new C0638k(a, j);
            kVar.f202b = this.f199n.f202b;
            mo11317a(kVar);
            this.f197l.mo11329a(a, j);
            this.f199n = null;
            this.f198m = null;
        }
    }

    public String toString() {
        Iterator<C0634g> it = mo11320m().iterator();
        return it.hasNext() ? it.next().toString() : "multipart content is empty";
    }
}
