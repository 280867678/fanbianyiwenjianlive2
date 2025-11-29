package p007b.p012b.p013a.p016c.p017a;

import com.koushikdutta.async.http.Multimap;
import java.util.List;
import java.util.Locale;
import p007b.p012b.p013a.p016c.AbstractC0683g;
import p007b.p012b.p013a.p016c.C0642b;

/* renamed from: b.b.a.c.a.g */
public class C0634g {

    /* renamed from: b */
    public C0642b f202b;

    /* renamed from: c */
    public Multimap f203c;

    static {
        C0634g.class.desiredAssertionStatus();
    }

    public C0634g(C0642b bVar) {
        this.f202b = bVar;
        this.f203c = Multimap.m1972c(this.f202b.mo11333b("Content-Disposition"));
    }

    public C0634g(String str, long j, List<AbstractC0683g> list) {
        this.f202b = new C0642b();
        StringBuilder sb = new StringBuilder(String.format(Locale.ENGLISH, "form-data; name=\"%s\"", str));
        if (list != null) {
            for (AbstractC0683g gVar : list) {
                sb.append(String.format(Locale.ENGLISH, "; %s=\"%s\"", gVar.getName(), gVar.getValue()));
            }
        }
        this.f202b.mo11332b("Content-Disposition", sb.toString());
        this.f203c = Multimap.m1972c(this.f202b.mo11333b("Content-Disposition"));
    }

    /* renamed from: a */
    public String mo11324a() {
        return this.f203c.mo34573b("name");
    }
}
