package b.b.a.c.a;

import b.b.a.c.b;
import com.koushikdutta.async.http.Multimap;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class g {

    /* renamed from: b  reason: collision with root package name */
    public b f69b;
    public Multimap c;

    static {
        g.class.desiredAssertionStatus();
    }

    public g(b bVar) {
        this.f69b = bVar;
        this.c = Multimap.c(this.f69b.b("Content-Disposition"));
    }

    public g(String str, long j, List<b.b.a.c.g> list) {
        this.f69b = new b();
        StringBuilder sb = new StringBuilder(String.format(Locale.ENGLISH, "form-data; name=\"%s\"", str));
        if (list != null) {
            for (b.b.a.c.g gVar : list) {
                sb.append(String.format(Locale.ENGLISH, "; %s=\"%s\"", gVar.getName(), gVar.getValue()));
            }
        }
        this.f69b.b("Content-Disposition", sb.toString());
        this.c = Multimap.c(this.f69b.b("Content-Disposition"));
    }

    public String a() {
        return this.c.b("name");
    }
}
